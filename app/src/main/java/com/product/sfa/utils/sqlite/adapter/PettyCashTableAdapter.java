package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.settlement.payment.PettyCashDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class PettyCashTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_PETTY_CASH_ = "tb_PettyCash";
    //Columns
    private static final String ID = "id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String DESC = "description";
    private static final String AMOUNT = "amount";

    //Create table query
    private static final String CREATE_CREDIT_NOTE_IMAGE_TABLE = "CREATE TABLE " + TABLE_PETTY_CASH_
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + IMAGE_DATA + " BLOB,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + DESC + " TEXT,"
            + AMOUNT + " TEXT"
            + ")";

    private static DatabaseHelper DBHelper = null;

    public static void init(Context context) {
        if (DBHelper == null) {
            DBHelper = DatabaseHelper.getInstance(context);
        }
    }
    private static synchronized SQLiteDatabase open() throws SQLException {
        return DBHelper.getWritableDatabase();
    }

    public static void onCreate(SQLiteDatabase db) {
        Loggable.d(TAG, "CaptureImageTableAdapter onCreate: ");
        db.execSQL(CREATE_CREDIT_NOTE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PETTY_CASH_);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PETTY_CASH_ + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PETTY_CASH_);
    }
    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PETTY_CASH_);
        onCreate(db);
    }

    public static void insertAllCaptureImage(PettyCashDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,model.getItem_img());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(DESC,model.getDesc());
            values.put(AMOUNT,model.getAmount());
            db.insert(TABLE_PETTY_CASH_, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }




    public static ArrayList<PettyCashDataModel> getAllListByImageNotUploaded() {

        ArrayList<PettyCashDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PETTY_CASH_ + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PettyCashDataModel data = new PettyCashDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static ArrayList<PettyCashDataModel> getAllList() {

        ArrayList<PettyCashDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PETTY_CASH_ ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PettyCashDataModel data = new PettyCashDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static void updateUploadStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_PETTY_CASH_,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}

