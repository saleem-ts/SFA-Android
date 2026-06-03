package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class SettlementReceiptImageTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_SETTLEMENT_IMAGE = "tb_Settlement_Image";
    //Columns
    private static final String ID = "id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String REMARKS = "remarks";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_SETTLEMENT_IMAGE_TABLE = "CREATE TABLE " + TABLE_SETTLEMENT_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + FLAG + " TEXT,"
            + REMARKS + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_SETTLEMENT_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SETTLEMENT_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SETTLEMENT_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SETTLEMENT_IMAGE);
    }

    public static void insertAllCaptureImage(ImageDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,model.getImage());
            values.put(REMARKS,model.getRemark());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_SETTLEMENT_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static ArrayList<ImageDataModel> getListOfImage(String imageCaptureFlag, String transID) {
//
//        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SETTLEMENT_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag,transID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ImageDataModel data = new ImageDataModel();
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                imageCaptureList.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }


//    public static void deleteOneRecord(String flag) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_SETTLEMENT_IMAGE,FLAG + " = ? " ,
//                new String[]{flag});
//
//        db.close();
//
//    }
//    public static void deleteOneRecord(String flag,String transaction_id) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_SETTLEMENT_IMAGE,FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ",
//                new String[]{flag,transaction_id});
//
//        db.close();
//
//    }


    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SETTLEMENT_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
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
            db.update(TABLE_SETTLEMENT_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

}
