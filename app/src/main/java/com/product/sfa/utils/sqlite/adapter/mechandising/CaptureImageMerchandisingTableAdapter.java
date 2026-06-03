package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;

import java.util.ArrayList;

public class CaptureImageMerchandisingTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CAPTUREIMAGE = "tb_CaptureImage";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String REMARK = "remark";
    private static final String PROCESS_ID = "PROCESS_ID";
    private static final String TYPE = "TYPE";

    //    private static final String IMAGE_DATA = "image_data";
//    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String UPLOAD_STATUS = "upload_status";
    //    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";





    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;



    }


    public static boolean IsImagCapture(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk = false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk = true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }


    //Create table query
    private static final String CREATE_CAPTUREIMAGE_TABLE = "CREATE TABLE " + TABLE_CAPTUREIMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT ,"
            + DPH_ID + " TEXT,"
            + CUST_ID + " TEXT NOT NULL,"
            + REMARK + " TEXT,"
            + PROCESS_ID + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
//            + IMAGE_DATA + " BLOB,"
//            + IMAGE_URL + " TEXT,"
            + TYPE + " TEXT,"
            + FLAG + " TEXT,"
//            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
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
        db.execSQL(CREATE_CAPTUREIMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CAPTUREIMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CAPTUREIMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(CaptureImageMerchandizingDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(USER_ID, LoginSharedPref.getUsrId());
//            values.put(DPH_ID, StartEndDayProcessSharedPref.getDphId());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(CUST_ID, model.getCustId());
            values.put(REMARK, model.getRemark());
            values.put(FLAG, model.getFlag());
            values.put(PROCESS_ID, model.getPROCESS_ID());
            values.put(UPLOAD_STATUS, "N");
            values.put(TYPE, model.getCaptureType());
//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_CAPTUREIMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String getNote(String flag) {

        String note = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + PROCESS_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex(REMARK));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }
    public static String getNote(String flag, String transaction_id) {

        String note = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transaction_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex(REMARK));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }

    public static String getCaptureType(String flag, String transaction_id) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transaction_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                type = cursor.getString(cursor.getColumnIndex(TYPE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }

    public static void deleteOneRecord(String flag) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CAPTUREIMAGE,PROCESS_ID + " = ? ",
                new String[]{flag });

        db.close();

    }
    public static void deleteOneRecord(String flag, String transaction_id) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CAPTUREIMAGE,FLAG + " = ? "+ " AND " + TRANSACTION_ID + " = ? " ,
                new String[]{flag,transaction_id });

        db.close();

    }

    public static ArrayList<CaptureImageMerchandizingDataModel> getListByNotUpoladed() {

        ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setCaptureType(cursor.getString(cursor.getColumnIndex(TYPE)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

//    public static ArrayList<CaptureImageMerchandizingDataModel> getListByImageCaptureTime(String imageCaptureTime,String transID) {
//
//        ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureTime,transID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                imageCaptureList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }

//    public static ArrayList<CaptureImageMerchandizingDataModel> getListforUploadAll(String imageCaptureTime,String custID) {
//
//        ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + CUST_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureTime,custID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
//
//                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
//                data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
//                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
//                imageCaptureList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }

    public static void updateUploadStatus(String uploadStatus,String pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_CAPTUREIMAGE,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateUploadStatusForStamped(String uploadStatus,String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {



            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,uploadStatus);
           // values.put(IMAGE_URL,url);
            String updateQuery = "UPDATE " + TABLE_CAPTUREIMAGE + " SET " + UPLOAD_STATUS + " = '" + uploadStatus + "' WHERE " + PROCESS_ID + " = '" + id + "'";
            Log.d(TAG, "Update query: " + updateQuery);
            Cursor cursor = db.rawQuery(updateQuery,new String[]{});
          //  db.update(TABLE_CAPTUREIMAGE, values, PROCESS_ID + " = " + id, null);
         //   db.update(TABLE_CAPTUREIMAGE,values,PROCESS_ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId,String flag) {

        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID +
                " = ? AND " + FLAG + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId,flag});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static String getNoteForAhHome(String flag) {

        String note = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ?  ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex(REMARK));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome(String flag) {

        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE "  + FLAG + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{flag});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CaptureImageMerchandisingArrayList> getItemData() {

        ArrayList<CaptureImageMerchandisingArrayList> model = new ArrayList<>();
//        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_CAPTUREIMAGE + " GROUP BY  " + CUST_ID + " ORDER BY " + CREATED_DATE + " DESC";
        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " GROUP BY  " + TRANSACTION_ID + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageMerchandisingArrayList data = new CaptureImageMerchandisingArrayList();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void deleteOneRecordwithdlnid(String dlnID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CAPTUREIMAGE,CUST_ID + " = ? ",
                new String[]{dlnID});

        db.close();

    }
    public static void deleteUploadOneRecordwithdlnid(String dlnID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CAPTUREIMAGE,PROCESS_ID + " = ? ",
                new String[]{dlnID});

        db.close();

    }
}
