package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ServiceJobHeaderNewTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_SERVICE_JOB_HEADER_NEW = "tb_service_job_header_new";
    //Columns
    private static final String ID = "id";

    private static final String REQ_ID = "req_id";
    private static final String REQ_NUMBER = "req_Number";
    private static final String ASSET_NAME = "asset_name";
    private static final String COMPLAINT_TITLE = "complaint_title";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String REMARK = "remark";
    private static final String JOB_ID = "job_id";
    private static final String IMG = "img";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CUS_ID = "cus_id";
    private static final String IMG_UPLOAD_STATUS = "img_upload_status";
    private static final String STATUS = "status";
    private static final String SERVICE_TYPE = "service_type";
    private static final String WARRANTY = "warranty";
    private static final String REMARK_AT = "remark_at";
    private static final String ACTION_TYPE = "action_type";
    private static final String WORKING_STATUS = "working_status";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String ACTUAL_START_TIME = "ActualStartTime";
    private static final String ACTUAL_END_TIME = "ActualEndTime";
    private static final String SIGNATURE_IMG = "signature_img";


    private static final String CREATE_SERVICE_JOB_HEADER_TABLE = "CREATE TABLE " + TABLE_SERVICE_JOB_HEADER_NEW
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REQ_ID + " TEXT,"
            + JOB_ID+ " TEXT,"
            + REQ_NUMBER + " TEXT,"
            + ASSET_NAME + " TEXT ,"
            + COMPLAINT_TITLE + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + REMARK + " TEXT,"
            + IMG + " BLOB,"
            + UPLOAD_STATUS + " TEXT,"
            + CUS_ID + " TEXT,"
            + IMG_UPLOAD_STATUS + " TEXT,"
            + STATUS + " TEXT,"
            + SERVICE_TYPE + " TEXT,"
            + WARRANTY + " TEXT,"
            + REMARK_AT + " TEXT,"
            + ACTION_TYPE + " TEXT,"
            + WORKING_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + ACTUAL_START_TIME + " TEXT,"
            + ACTUAL_END_TIME + " TEXT,"
            + SIGNATURE_IMG + " BLOB"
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
        Loggable.d(TAG, "NewRequestTableAdapter onCreate: ");
        db.execSQL(CREATE_SERVICE_JOB_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "NewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_JOB_HEADER_NEW);
        onCreate(db);
    }


//    public static void insertAllCustomerRequest(ServiceRequestDetailDataModel model) {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//
//            ContentValues values = new ContentValues();
//            values.put(REQ_ID, model.getReq_ID());
//            values.put(REQ_NUMBER, model.getReq_ID());
//            values.put(ASSET_NAME, model.getAsset_Name());
//            values.put(COMPLAINT_TITLE, model.getComplaint_title());
//            values.put(TRANSACTION_ID, model.getTransaction_id());
//            values.put(REMARK, model.getRemark());
//            values.put(IMG, model.getImages());
//            values.put(UPLOAD_STATUS, "N");
//            values.put(CUS_ID, model.getCus_ID());
//            values.put(IMG_UPLOAD_STATUS, "N");
//            values.put(STATUS, "Resolved");
//            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
//            //values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3));
//            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
////            values.put(IMAGE_DATA,model.getImage());
//
////            values.put(IS_IMAGE_UPLOAD_STATUS,"0");
//
//            db.insert(TABLE_SERVICE_REQUEST, null, values);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
//


    public static int insertAllServiceJobData(ServiceRequestDetailDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int pKey=0;
        try {
            String reqId = model.getReq_ID();

            // Check if a record with the same req_id exists
            Cursor cursor = db.query(TABLE_SERVICE_JOB_HEADER_NEW, new String[]{REQ_ID}, REQ_ID + " = ?", new String[]{reqId}, null, null, null);

            if (cursor.getCount() > 0) {
                // If a record with the same req_id exists, delete it
                db.delete(TABLE_SERVICE_JOB_HEADER_NEW, REQ_ID + " = ?", new String[]{reqId});
            }

            ContentValues values = new ContentValues();
            values.put(REQ_ID, reqId);
            values.put(REQ_NUMBER, model.getRequestNumber());
            values.put(ASSET_NAME, model.getAsset_Name());
            values.put(COMPLAINT_TITLE, model.getComplaint_title());
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(REMARK, model.getRemark());
            values.put(IMG, model.getImages());
            values.put(UPLOAD_STATUS, "N");
            values.put(CUS_ID, model.getCus_ID());
            values.put(IMG_UPLOAD_STATUS, "N");
            values.put(STATUS, model.getStatus());
            values.put(SERVICE_TYPE, model.getSelectedValue());
            values.put(WARRANTY, model.getSelectedWarranty());
            values.put(WORKING_STATUS, model.getWorkingStatus());
            values.put(REMARK_AT, model.getRemarkAt());
            values.put(ACTION_TYPE, model.getActionType());
            values.put(JOB_ID, model.getJobId());
            values.put(ACTUAL_START_TIME, model.getActualStartTime());
            values.put(ACTUAL_END_TIME, model.getActualEndTime());
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            pKey = (int) db.insert(TABLE_SERVICE_JOB_HEADER_NEW, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertOrUpdateCustomerRequest exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static ArrayList<ServiceRequestDetailDataModel> getNotUploadData() {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_NEW + " WHERE " + UPLOAD_STATUS + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel data = new ServiceRequestDetailDataModel();
                data.setAsset_Name(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex(IMG));
                data.setImages(imageData);
                byte[] signData = cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG));
                data.setSign(signData);
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK_AT)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setActionType(cursor.getString(cursor.getColumnIndex(ACTION_TYPE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<ServiceRequestDetailDataModel> getSurveyDetailValueNotUpload(String headeid) {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_NEW + " WHERE " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headeid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setSelectedValue(cursor.getString(cursor.getColumnIndex(SERVICE_TYPE)));
                list.setSelectedWarranty(cursor.getString(cursor.getColumnIndex(WARRANTY)));
                list.setWorkingStatus(cursor.getString(cursor.getColumnIndex(WORKING_STATUS)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setRemarkAt(cursor.getString(cursor.getColumnIndex(REMARK_AT)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static long updateStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            id = db.update(TABLE_SERVICE_JOB_HEADER_NEW, values,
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
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_SERVICE_JOB_HEADER_NEW + " WHERE " + TRANSACTION_ID + " = ?";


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
    public static ArrayList<ServiceRequestDetailDataModel> getServiceJobHeaderData(String jobId,String cusID) {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_NEW + " WHERE " + JOB_ID + " = ? AND " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{jobId,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
//                list.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setSelectedValue(cursor.getString(cursor.getColumnIndex(SERVICE_TYPE)));
                list.setSelectedWarranty(cursor.getString(cursor.getColumnIndex(WARRANTY)));
                list.setWorkingStatus(cursor.getString(cursor.getColumnIndex(WORKING_STATUS)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setRemarkAt(cursor.getString(cursor.getColumnIndex(REMARK_AT)));
                list.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                list.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
