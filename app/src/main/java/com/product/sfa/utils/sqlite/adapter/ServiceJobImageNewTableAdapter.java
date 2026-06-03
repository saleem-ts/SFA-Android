package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ServiceJobImageNewTableAdapter {
    private static final String TAG = "DBImageSurveyAdapters";
    //Table Name
    private static final String TABLE_SERVICE_JOB_IMG_NEW_TABLE = "tb_service_job_image_new";

    //Columns
    private static final String ID = "id";
    private static final String HEADERID = "headerid";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String REQ_ID = "req_id";
    private static final String USER_ID = "user_id";
    private static final String CUST_ID = "cust_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String JOB_ID= "job_id";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_SERVICE_JOB_IMAGE_TABLE = "CREATE TABLE " + TABLE_SERVICE_JOB_IMG_NEW_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADERID + " INTEGER NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + REQ_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT ,"
            + CUST_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + JOB_ID + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT ,"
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
        db.execSQL(CREATE_SERVICE_JOB_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageSurveyTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_JOB_IMG_NEW_TABLE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SERVICE_JOB_IMG_NEW_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllServiceJobImage(CaptureImageAssetTrackingArrayList model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(HEADERID,model.getHeadId());
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(TRANSACTION_ID,model.getTransaction_id());
            values.put(REQ_ID,model.getReqId());
            values.put(CUST_ID,model.getCusID());
            values.put(IMAGE_DATA,model.getImages());
            values.put(JOB_ID,model.getJobId());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_SERVICE_JOB_IMG_NEW_TABLE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_IMG_NEW_TABLE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static long updateImageStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS, "Y");
            id = db.update(TABLE_SERVICE_JOB_IMG_NEW_TABLE, values,
                    ID + " = " + ids, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }

}
