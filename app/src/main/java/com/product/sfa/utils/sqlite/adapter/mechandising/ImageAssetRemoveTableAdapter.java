package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ImageAssetRemoveTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_IMAGE = "tb_Image_Asset_Remove";
    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String PROCESS_ID = "PROCESS_ID";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String AST_ID = "ast_id";
    private static final String AST_TYPE_ID = "ast_type_id";
    private static final String REASON_ID = "reason_id";
    private static final String AST_UNIQUE_ID = "ast_unique_id";
    private static final String REMARK = "remark";
    private static final String SERIAL_NO = "serialName";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String REM_DATE = "remDate";

    //Create table query
    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + FLAG + " TEXT,"
            + PROCESS_ID + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + AST_ID + " TEXT,"
            + AST_TYPE_ID + " TEXT,"
            + AST_UNIQUE_ID + " TEXT,"
            + REASON_ID + " TEXT,"
            + REMARK + " TEXT,"
            + SERIAL_NO + " TEXT,"
            + REM_DATE + " TEXT,"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGE);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_IMAGE);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(ImageDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID,model.getTransactionId());
            values.put(CUS_ID,model.getCusId());
            values.put(IMAGE_DATA,model.getImage());
            values.put(FLAG,model.getFlag());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(AST_ID,model.getAst_id());
            values.put(AST_TYPE_ID,model.getAst_type_id());
            values.put(AST_UNIQUE_ID,model.getAst_unique_id());
            values.put(REASON_ID,model.getReasonid());
            values.put(REMARK,model.getRemark());
            values.put(SERIAL_NO,model.getSeq_no());
            values.put(REM_DATE,model.getDate());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            long rowId = db.insert(TABLE_IMAGE, null, values);
            if (rowId != -1) {
                Log.d(TAG, "insertAllCaptureImage: Insert successful, rowId = " + rowId);
            } else {
                Log.e(TAG, "insertAllCaptureImage: Insert failed.");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getListOfImage(String imageCaptureFlag, String transID) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag,transID});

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


    public static void deleteOneRecord(String flag) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE,FLAG + " = ? " ,
                new String[]{flag});

        db.close();

    }
    public static void deleteOneRecord(String flag,String transaction_id) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE,FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ",
                new String[]{flag,transaction_id});

        db.close();

    }

    public static void deleteSurveyRecord(String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE, TRANSACTION_ID + " = ? ",
                new String[]{transId});

        db.close();

    }

        public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAst_type_id(cursor.getString(cursor.getColumnIndex(AST_TYPE_ID)));
                data.setAst_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                data.setReasonid(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex(AST_UNIQUE_ID)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSeq_no(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setDate(cursor.getString(cursor.getColumnIndex(REM_DATE)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

        public static void updateUploadStatus(String uploadStatus,String url,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            values.put(IMAGE_URL,url);
            db.update(TABLE_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getListforUploadAll(String flag,String transId) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ImageDataModel> getListByImageNotUploaded(String flag,String transId) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + IS_IMAGE_UPLOAD_STATUS + " = 0 " + " AND " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setFlag(flag);
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ImageDataModel> getListForSurvey(String flag,String transId) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<ImageDataModel> getListOfImageForAhHome(String imageCaptureFlag) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " ;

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
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE  " + FLAG + " = ? ";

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

        db.delete(TABLE_IMAGE,CUS_ID + " = ? ",
                new String[]{dlnid});

        db.close();

    }
    public static void deleteOneUploadRecordWithDlnid(String dlnid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE,PROCESS_ID + " = ? ",
                new String[]{dlnid});

        db.close();

    }

    public static String getListforUploadedAllwithdlnid(String dln_ID) {

        String CusId = "";
        // Select All Query
        String selectQuery = "SELECT is_image_upload_status FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " ;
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
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + IS_IMAGE_UPLOAD_STATUS + " = 0 ";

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
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? AND  "+ FLAG + " = ? ";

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
            db.update(TABLE_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateUploadStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static float getAssetRemoveRequestCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_IMAGE + " WHERE " + TRANSACTION_ID + " = ?";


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



}
