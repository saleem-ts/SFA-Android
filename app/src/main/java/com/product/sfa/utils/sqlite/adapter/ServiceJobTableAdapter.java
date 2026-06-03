package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicejob.ServiceJobDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ServiceJobTableAdapter {

    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_SERVICE_JOB_HEADER_REQUEST = "tb_service_job_header";
    //Columns
    private static final String ID = "id";

    private static final String REQ_ID = "req_id";
    private static final String REQ_NUMBER = "req_Number";
    private static final String ASSET_NAME = "asset_name";
    private static final String COMPLAINT_TITLE = "complaint_title";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String REMARK = "remark";
    private static final String IMG = "img";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CUS_ID = "cus_id";
    private static final String IMG_UPLOAD_STATUS = "img_upload_status";
    private static final String STATUS = "status";
    private static final String SERVICE_TYPE = "service_type";
    private static final String WARRANTY = "warranty";
    private static final String ACTION_TYPE = "action_type";
    private static final String REMARK_AT = "remark_at";
    private static final String WORKING_STATUS = "working_status";
    private static final String SCHEDULE_FLAG = "schedule_flag";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";


    private static final String CREATE_SERVICE_JOB_HEADER_TABLE = "CREATE TABLE " + TABLE_SERVICE_JOB_HEADER_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REQ_ID + " TEXT,"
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
            + WORKING_STATUS + " TEXT,"
            + SCHEDULE_FLAG + " TEXT,"
            + REMARK_AT + " TEXT,"
            + ACTION_TYPE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_JOB_HEADER_REQUEST);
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


    public static int insertAllCustomerRequest(ServiceRequestDetailDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int pKey=0;
        try {
            String reqId = model.getReq_ID();

            // Check if a record with the same req_id exists
            Cursor cursor = db.query(TABLE_SERVICE_JOB_HEADER_REQUEST, new String[]{REQ_ID}, REQ_ID + " = ?", new String[]{reqId}, null, null, null);

            if (cursor.getCount() > 0) {
                // If a record with the same req_id exists, delete it
                db.delete(TABLE_SERVICE_JOB_HEADER_REQUEST, REQ_ID + " = ?", new String[]{reqId});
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
            values.put(REMARK_AT, model.getRemarkAt());
            values.put(ACTION_TYPE, model.getActionType());
            values.put(SERVICE_TYPE, model.getSelectedValue());
            values.put(WARRANTY, model.getSelectedWarranty());
            values.put(WORKING_STATUS, model.getWorkingStatus());
            values.put(SCHEDULE_FLAG, model.getSchedule_flag());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            pKey = (int) db.insert(TABLE_SERVICE_JOB_HEADER_REQUEST, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertOrUpdateCustomerRequest exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }


    public static ArrayList<ServiceRequestDetailDataModel> getAllJobHeaderData(String cusId, String transId,String reqId) {

        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE "  + CUS_ID + " = ? and " +TRANSACTION_ID + " =?  and "+REQ_ID+" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{cusId, transId,reqId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel data = new ServiceRequestDetailDataModel();
                data.setAsset_Name(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setComplaint_title(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSelectedValue(cursor.getString(cursor.getColumnIndex(SERVICE_TYPE)));
                data.setSelectedWarranty(cursor.getString(cursor.getColumnIndex(WARRANTY)));
                data.setWorkingStatus(cursor.getString(cursor.getColumnIndex(WORKING_STATUS)));
                data.setWorkingStatus(cursor.getString(cursor.getColumnIndex(SCHEDULE_FLAG)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setRemarkAt(cursor.getString(cursor.getColumnIndex(REMARK_AT)));
                data.setActionType(cursor.getString(cursor.getColumnIndex(ACTION_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ServiceJobDataModel getStatus(String cusID) {

        ServiceJobDataModel model = new ServiceJobDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + REQ_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<ServiceRequestDetailDataModel> getNotUploadData() {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + UPLOAD_STATUS + " = ?" + "";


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
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static boolean CheckIsDataAlreadyInDBorNot() {

        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }


    public static ArrayList<ServiceRequestDetailDataModel> getSurveyDetailValueNotUpload(String headeid) {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headeid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));

                list.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setSelectedValue(cursor.getString(cursor.getColumnIndex(SERVICE_TYPE)));
                list.setSelectedWarranty(cursor.getString(cursor.getColumnIndex(WARRANTY)));
                list.setWorkingStatus(cursor.getString(cursor.getColumnIndex(WORKING_STATUS)));
                list.setWorkingStatus(cursor.getString(cursor.getColumnIndex(SCHEDULE_FLAG)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));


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
            id = db.update(TABLE_SERVICE_JOB_HEADER_REQUEST, values,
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
    public static long updateRemarkActionTaken(String reqId,String remark,String actionType) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(REMARK_AT, remark);
            values.put(ACTION_TYPE, actionType);
            id = db.update(TABLE_SERVICE_JOB_HEADER_REQUEST, values,
                    ID + " = " + reqId, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }



    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + IMG_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(REQ_ID)));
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
            values.put(IMG_UPLOAD_STATUS, "Y");
            id = db.update(TABLE_SERVICE_JOB_HEADER_REQUEST, values,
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
    public  static boolean IsSurveyData(String transactionID,String cusID,String srmId) {

        String selectQuery = "SELECT 1 FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + TRANSACTION_ID + " = ?  AND " + CUS_ID + " = ? AND "+ REQ_ID +" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,cusID,srmId});
        boolean chk=false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }
    public static int getSurveyHeaderID(String transactionId,String reqId,String cusID) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT ID FROM " + TABLE_SERVICE_JOB_HEADER_REQUEST + " WHERE " + TRANSACTION_ID + " = ? and " + REQ_ID + " = ? and "+CUS_ID+"= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,reqId,cusID});
        int id=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                id= cursor.getInt(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return id;
    }
    public static void deleteOneRecord(String transId,String custID,String id) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SERVICE_JOB_HEADER_REQUEST,TRANSACTION_ID + " = ? " + "AND " + CUS_ID + " = ? " + "AND " + ID + " = ? ",
                new String[]{transId, custID,id});

        db.close();

    }
    public static void deleteOneRecordTakeAction(String transId,String custID,String status) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SERVICE_JOB_HEADER_REQUEST,TRANSACTION_ID + " = ? " + "AND " + CUS_ID + " = ? " + "AND " + STATUS + " = ? ",
                new String[]{transId, custID,status});

        db.close();

    }
//    public static void deleteOneRecordHeader() {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_SERVICE_JOB_HEADER_REQUEST,TRANSACTION_ID + " = ? " + "AND " + CUS_ID + " = ? " + "AND " + REQ_ID + " = ? ",
//                new String[]{transId, custID,id});
//
//        db.close();
//
//    }
    public static void deleteRecord() {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SERVICE_JOB_HEADER_REQUEST,null,
                null);

        db.close();

    }
}
