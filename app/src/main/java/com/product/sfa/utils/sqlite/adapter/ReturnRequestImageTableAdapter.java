package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.creditNoteRequest.creditNoteRequestComplete.CreditNoteNewRequestDataModel;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ReturnRequestImageTableAdapter  {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_RETURN_IMAGE = "tb_Return_Image";
    //Columns
    private static final String ID = "id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String ITEM_ID = "item_id";

    //Create table query
    private static final String CREATE_CREDIT_NOTE_IMAGE_TABLE = "CREATE TABLE " + TABLE_RETURN_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + IMAGE_DATA + " BLOB,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + ITEM_ID + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RETURN_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_IMAGE);
    }

    public static void insertAllCaptureImage(ReturnRequestDetailDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,model.getItem_img());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(ITEM_ID,model.getPrd_id());
            db.insert(TABLE_RETURN_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }




    public static ArrayList<ReturnRequestDetailDataModel> getAllListByImageNotUploaded() {

        ArrayList<ReturnRequestDetailDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnRequestDetailDataModel data = new ReturnRequestDetailDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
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
            db.update(TABLE_RETURN_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}
