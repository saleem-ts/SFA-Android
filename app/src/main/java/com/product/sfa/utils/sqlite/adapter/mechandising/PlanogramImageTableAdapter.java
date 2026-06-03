package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.planogram.PlanogramImageArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class PlanogramImageTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_PLANOGRAM = "tb_Planogram";
    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";

    private static final String CUS_ID = "cus_id";
    private static final String PLG_ID = "plg_id";
    private static final String PLG_CODE = "plg_code";
    private static final String PLG_NAME = "plg_name";
    private static final String REMARKS = "remarks";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String IS_FROM_WEB = "is_from_web";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_PLANOGRAM
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + PLG_ID + " TEXT,"
            + PLG_CODE + " TEXT,"
            + PLG_NAME + " TEXT,"
            + REMARKS + " TEXT,"
            + FLAG + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + IS_FROM_WEB + " TEXT,"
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
        db.execSQL(CREATE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PLANOGRAM);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_PLANOGRAM);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PLANOGRAM + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(PlanogramImageArrayList model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(CUS_ID,model.getCusId());
            values.put(IMAGE_DATA,model.getImage2());
            values.put(PLG_ID,model.getPlgId());
            values.put(PLG_CODE,model.getPlgCode());
            values.put(PLG_NAME,model.getPlgName());
            values.put(TRANSACTION_ID,model.getTransactionId());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(IS_FROM_WEB,model.getIsFromWeb());

            values.put(REMARKS,model.getRemarks());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_PLANOGRAM, null, values);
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
//        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ";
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


    public static void deleteOneRecord(String flag) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_PLANOGRAM,FLAG + " = ? " ,
                new String[]{flag});

        db.close();

    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PLANOGRAM,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

        public static ArrayList<PlanogramImageArrayList> getAllListByImageNotUploaded() {

        ArrayList<PlanogramImageArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?" + " AND " + IS_FROM_WEB + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PlanogramImageArrayList data = new PlanogramImageArrayList();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage2(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPlgId(cursor.getString(cursor.getColumnIndex(PLG_ID)));
                data.setPlgCode(cursor.getString(cursor.getColumnIndex(PLG_CODE)));
                data.setPlgName(cursor.getString(cursor.getColumnIndex(PLG_NAME)));

                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static ArrayList<PlanogramImageArrayList> getImageData(String plgId) {

        ArrayList<PlanogramImageArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + PLG_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{plgId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PlanogramImageArrayList data = new PlanogramImageArrayList();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage2(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPlgId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPlgCode(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPlgName(cursor.getString(cursor.getColumnIndex(CUS_ID)));

                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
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
//            values.put(IMAGE_URL,url);
            db.update(TABLE_PLANOGRAM,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<ImageDataModel> getListOfImageForAhHome(String imageCaptureFlag) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + FLAG + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<ImageDataModel> getListOfImageWithDlnID(String DlnID) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE  " + FLAG + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{DlnID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static void deleteOneRecordWithDlnid(String dlnid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_PLANOGRAM,CUS_ID + " = ? ",
                new String[]{dlnid});

        db.close();

    }
//    public static void deleteOneUploadRecordWithDlnid(String dlnid) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_IMAGE,PROCESS_ID + " = ? ",
//                new String[]{dlnid});
//
//        db.close();
//
//    }

    public static String getListforUploadedAllwithdlnid(String dln_ID) {

        String CusId = "";
        // Select All Query
        String selectQuery = "SELECT is_image_upload_status FROM " + TABLE_PLANOGRAM + " WHERE " + FLAG + " = ? " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                CusId = cursor.getString(cursor.getColumnIndex("is_image_upload_status"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return CusId;
    }

    public static ArrayList<ImageDataModel> getListByImageNotUploadedWithDlnID(String dln_id) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + FLAG + " = ? " + " AND " + IS_IMAGE_UPLOAD_STATUS + " = 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setFlag("");
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ImageDataModel> getAllListByImageNotUploadedKPI(String dln_id) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? AND  "+ FLAG + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N",dln_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                //String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)), Base64.DEFAULT);
                //data.setImageArray(img1Base64);
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;

    }
    public static void updateUploadStatusRemove(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_PLANOGRAM,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static void updateUploadStatus(String uploadStatus,int id){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
//            db.update(TABLE_PLANOGRAM,values,ID + " = "+ id,null);
//            db.setTransactionSuccessful();
//
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

//    public static float getAssetRemoveRequestCount(String transactionId) {
//        float amount = 0;
//
//        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
//                + TABLE_IMAGE + " WHERE " + TRANSACTION_ID + " = ?";
//
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});
//
//        if (cursor != null && cursor.getColumnCount() != 0) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return amount;
//    }
public static float getAssetRemoveRequestCount(String transactionId) {
    float amount = 0;

    String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
            + TABLE_PLANOGRAM + " WHERE " + TRANSACTION_ID + " = ?";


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
    public static ArrayList<PlanogramImageArrayList> getListOfImage(String plgId, String transID) {

        ArrayList<PlanogramImageArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + PLG_ID + " = ? " + " AND " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{plgId,transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PlanogramImageArrayList data = new PlanogramImageArrayList();
                data.setImage2(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static String getRemarks(String plgId) {

        String remarks = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PLANOGRAM + " WHERE " + PLG_ID + " = ? " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{plgId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                remarks = cursor.getString(cursor.getColumnIndex("remarks"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return remarks;
    }


}
