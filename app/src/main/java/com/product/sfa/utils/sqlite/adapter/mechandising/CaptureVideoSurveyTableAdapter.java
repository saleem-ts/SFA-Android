package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CaptureVideoSurveyDataModel;

import java.util.ArrayList;

public class CaptureVideoSurveyTableAdapter {
    private static final String TAG = "DBImageSurveyAdapters";
    //Table Name
    private static final String TABLE_CAPTURE_VIDEO_SURVEY = "tb_CaptureVideo_Survey";

    //Columns
    private static final String ID = "id";
    private static final String HEADERID = "headerid";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String SRM_ID = "srm_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String QID = "qid";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String LAST_CHUNK = "last_chunk";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String SURVEY_NUMBER = "SurveyNumber";

    //Create table query
    private static final String CREATE_CAPTUREIMAGE_SURVEY_TABLE = "CREATE TABLE " + TABLE_CAPTURE_VIDEO_SURVEY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADERID + " INTEGER NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + SRM_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT ,"
            + DPH_ID + " TEXT ,"
            + CUST_ID + " TEXT NOT NULL,"
            + QID + " TEXT ,"
            + IMAGE_DATA + " TEXT,"
            + IMAGE_URL + " TEXT,"
            + LAST_CHUNK + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT ,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SURVEY_NUMBER + " TEXT"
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
        db.execSQL(CREATE_CAPTUREIMAGE_SURVEY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageSurveyTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CAPTURE_VIDEO_SURVEY);
        onCreate(db);
    }
    private static final Object dbLock = new Object();
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CAPTURE_VIDEO_SURVEY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(CaptureVideoSurveyDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(HEADERID,model.getHeaderid());
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(TRANSACTION_ID,model.getTransactionId());
            values.put(SRM_ID,model.getSrmId());
            values.put(CUST_ID,model.getCustId());
            values.put(QID,model.getQid());
            values.put(IMAGE_DATA,model.getVideoPath());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(SURVEY_NUMBER, model.getSurveyNumber());
            db.insert(TABLE_CAPTURE_VIDEO_SURVEY, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CaptureVideoSurveyDataModel> getImgData(String transaction,String qsm_id,String srmID) {

        ArrayList<CaptureVideoSurveyDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTURE_VIDEO_SURVEY + " WHERE " + TRANSACTION_ID + " = ? AND " + QID + " = ? AND " + SRM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transaction,qsm_id,srmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureVideoSurveyDataModel data = new CaptureVideoSurveyDataModel();
                data.setVideoPath(cursor.getString(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<CaptureVideoSurveyDataModel> getAllImgDataNotUploaded() {

        ArrayList<CaptureVideoSurveyDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTURE_VIDEO_SURVEY + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureVideoSurveyDataModel data = new CaptureVideoSurveyDataModel();
                data.setVideoPath(cursor.getString(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setSrmId(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                data.setQid(cursor.getString(cursor.getColumnIndex(QID)));
                data.setSurveyNumber(cursor.getString(cursor.getColumnIndex(SURVEY_NUMBER)));

                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void deleteOneRecord(String transId,String custID,String ID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CAPTURE_VIDEO_SURVEY,TRANSACTION_ID + " = ? " + "AND " + CUST_ID + " = ? " + "AND " + HEADERID + " = ?",
                new String[]{transId, custID,ID});

        db.close();

    }

    public static void updateUploadStatus(String uploadStatus, String url, int id) {
        synchronized (dbLock) {
            SQLiteDatabase db = null;
            try {
                db = open();
                db.beginTransaction();

                ContentValues values = new ContentValues();
                values.put(IS_IMAGE_UPLOAD_STATUS, uploadStatus);
                values.put(IMAGE_URL, url);

                int rows = db.update(
                        TABLE_CAPTURE_VIDEO_SURVEY,
                        values,
                        ID + " = ?",
                        new String[]{String.valueOf(id)}
                );

                Loggable.d(TAG, "updateUploadStatus: Rows updated = " + rows);
                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "updateUploadStatus exception: " + e.getMessage());
            } finally {
                if (db != null) {
                    try {
                        db.endTransaction();
                    } catch (IllegalStateException e) {
                        Loggable.d(TAG, "endTransaction error: " + e.getMessage());
                    }
                    db.close();
                }
            }
        }
    }




//
//    public static void updateUploadStatus(String uploadStatus,String url,int id){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
//            values.put(IMAGE_URL,url);
//            db.update(TABLE_CAPTURE_VIDEO_SURVEY,values,ID + " = "+ id,null);
//            db.setTransactionSuccessful();
//
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }


    public static ArrayList<CaptureVideoSurveyDataModel> getImgUrl(String id) {

        ArrayList<CaptureVideoSurveyDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTURE_VIDEO_SURVEY + " WHERE " + SRM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureVideoSurveyDataModel data = new CaptureVideoSurveyDataModel();
                data.setVideoPath(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<CaptureVideoSurveyDataModel> getImgurlData(String qid,String headerid) {

        ArrayList<CaptureVideoSurveyDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTURE_VIDEO_SURVEY + " WHERE " + QID + " = ? AND " + HEADERID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{qid,headerid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureVideoSurveyDataModel data = new CaptureVideoSurveyDataModel();
                data.setVideoPath(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<CaptureVideoSurveyDataModel> getImgDataForAhHome(String qsm_id,String srmID) {

        ArrayList<CaptureVideoSurveyDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CAPTURE_VIDEO_SURVEY + " WHERE "  + QID + " = ? AND " + SRM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{qsm_id,srmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureVideoSurveyDataModel data = new CaptureVideoSurveyDataModel();
                data.setVideoPath(cursor.getString(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

}
