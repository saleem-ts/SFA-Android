package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.customer.newCustomerList.ScheduleServicejobArrayList;
import com.product.sfa.fieldservice.servicejob.ServiceJobDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


import static android.net.wifi.WifiConfiguration.Status.strings;

public class ServiceJobHeaderTableAdapter {

    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_SERVICE_REQUEST_HEADER = "tb_service_job";
    //Columns
    private static final String ID = "id";


    private static final String REQ_ID = "ReqID";
    private static final String REQ_NUMBER = "req_no";
    private static final String ASSET_ID = "AssetID";
    private static final String ASSET_NAME = "asset_name";
    private static final String ASSET_CODE = "AssetCode";
    private static final String COMPLAINT_TYPE_ID = "ComplaintTypeID";
    private static final String COMPLAINT_ID = "ComplaintType";
    private static final String REMARKS = "Remarks";
    private static final String CUS_ID = "cus_ID";
    private static final String IMAGES = "Images";
    private static final String STATUS = "status";
    private static final String JOB_ID = "job_id";
    private static final String ASSET_SERIAL_NO = "asset_serial_no";
    private static final String JOB_NUMBER = "job_number";
    private static final String SCHEDULED_DATE = "ScheduledDate";
    private static final String SCHEDULED_DATE_NEW = "ScheduledDateNew";
    private static final String ACTUAL_START_TIME = "ActualStartTime";
    private static final String ACTUAL_END_TIME = "ActualEndTime";
    private static final String ESTIMATE_START_TIME = "EstimateStartTime";
    private static final String ESTIMATE_END_TIME = "EstimateEndTime";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String COMPLAINT_TITLE = "ComplaintTitle";
    private static final String RESOLVE_STATUS = "resolve_status";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String EXPECTED_DURATION = "ExpectedDuration";
    private static final String ACTUAL_DURATION = "ActualDuration";
    private static final String BACKEND_INSTRUCTION = "BackendInstruction";
    private static final String ASSET_NAME_AR = "Assetname_ar";
    private static final String STATUSAR = "ArStatus";
    private static final String ASSET_SERIAL_NO_AR = "asset_serial_no_ar";
    private static final String TOTAL_REQUIRED_PARTS = "TotalRequiredParts";
    private static final String COMPLAINT_TITLE_AR = "ComplaintTitle_ar";
    private static final String BACKEND_INSTRUCTION_AR = "BackendInstruction_ar";
    private static final String COMPLAINT_ID_AR = "ComplaintType_ar";


    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_SERVICE_REQUEST_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REQ_ID + " TEXT,"
            + REQ_NUMBER + " TEXT,"
            + ASSET_ID + " TEXT ,"
            + ASSET_NAME + " TEXT ,"
            + ASSET_CODE + " TEXT ,"
            + COMPLAINT_TYPE_ID + " TEXT ,"
            + COMPLAINT_ID + " TEXT ,"
            + REMARKS + " TEXT ,"
            + CUS_ID + " TEXT ,"
            + IMAGES+ " TEXT ,"
            + STATUS + " TEXT,"
            + JOB_ID + " TEXT,"
            + JOB_NUMBER + " TEXT,"
            + SCHEDULED_DATE + " TEXT,"
            + SCHEDULED_DATE_NEW + " TEXT,"
            + ACTUAL_START_TIME + " TEXT,"
            + ACTUAL_END_TIME + " TEXT,"
            + ESTIMATE_START_TIME + " TEXT,"
            + ESTIMATE_END_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + COMPLAINT_TITLE + " TEXT,"
            + RESOLVE_STATUS + " TEXT,"
            + ASSET_SERIAL_NO + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + EXPECTED_DURATION + " TEXT,"
            + ACTUAL_DURATION + " TEXT,"
            + BACKEND_INSTRUCTION +" TEXT ,"
            + ASSET_NAME_AR+" TEXT ,"
            + STATUSAR+" TEXT ,"
            + ASSET_SERIAL_NO_AR+" TEXT ,"
            + TOTAL_REQUIRED_PARTS+" TEXT ,"
            + COMPLAINT_TITLE_AR+" TEXT ,"
            + BACKEND_INSTRUCTION_AR+" TEXT ,"
            + COMPLAINT_ID_AR+" TEXT "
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
        db.execSQL(CREATE_IMAGE_TABLE);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SERVICE_REQUEST_HEADER);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "NewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_REQUEST_HEADER);
        onCreate(db);
    }


    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_SERVICE_REQUEST_HEADER,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(REQ_ID, object.get("ReqID") == null || object.get("ReqID").isJsonNull() ? "" : object.get("ReqID").getAsString());
                    values.put(REQ_NUMBER, object.get("RequestID") == null || object.get("RequestID").isJsonNull() ? "" : object.get("RequestID").getAsString());
                    values.put(ASSET_ID, object.get("AssetID") == null || object.get("AssetID").isJsonNull() ? "" : object.get("AssetID").getAsString());
                    values.put(ASSET_NAME, object.get("AssetName") == null || object.get("AssetName").isJsonNull() ? "" : object.get("AssetName").getAsString());
                    values.put(ASSET_CODE, object.get("AssetCode") == null || object.get("AssetCode").isJsonNull() ? "" : object.get("AssetCode").getAsString());
                    values.put(COMPLAINT_TYPE_ID, object.get("ComplaintTypeID") == null || object.get("ComplaintTypeID").isJsonNull() ? "" : object.get("ComplaintTypeID").getAsString());
                    values.put(COMPLAINT_ID, object.get("ComplaintType") == null || object.get("ComplaintType").isJsonNull() ? "" : object.get("ComplaintType").getAsString());
                    values.put(REMARKS, object.get("Remarks") == null || object.get("Remarks").isJsonNull() ? "" : object.get("Remarks").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(IMAGES, object.get("Images") == null || object.get("Images").isJsonNull() ? "" : object.get("Images").getAsString());
                    values.put(STATUS, object.get("Status") == null || object.get("Status").isJsonNull() ? "" : object.get("Status").getAsString());
                    values.put(CREATED_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
                    values.put(COMPLAINT_TITLE, object.get("ComplaintTitle") == null || object.get("ComplaintTitle").isJsonNull() ? "" : object.get("ComplaintTitle").getAsString());
                    values.put(JOB_ID, object.get("jobID") == null || object.get("jobID").isJsonNull() ? "" : object.get("jobID").getAsString());
                    values.put(JOB_NUMBER, object.get("jobNumber") == null || object.get("jobNumber").isJsonNull() ? "" : object.get("jobNumber").getAsString());
                    values.put(ASSET_SERIAL_NO, object.get("SerialNo") == null || object.get("SerialNo").isJsonNull() ? "" : object.get("SerialNo").getAsString());
                    values.put(EXPECTED_DURATION, object.get("ExpectedDuration") == null || object.get("ExpectedDuration").isJsonNull() ? "" : object.get("ExpectedDuration").getAsString());
                    values.put(ACTUAL_DURATION, object.get("ActualDuration") == null || object.get("ActualDuration").isJsonNull() ? "" : object.get("ActualDuration").getAsString());
                    values.put(SCHEDULED_DATE, object.get("ScheduledDate") == null || object.get("ScheduledDate").isJsonNull() ? "" : object.get("ScheduledDate").getAsString());
                    values.put(BACKEND_INSTRUCTION, object.get("BackendInstruction") == null || object.get("BackendInstruction").isJsonNull() ? "" : object.get("BackendInstruction").getAsString());
                    values.put(ASSET_NAME_AR, object.get("AssetArName") == null || object.get("AssetArName").isJsonNull() ? "" : object.get("AssetArName").getAsString());
                    values.put(STATUSAR, object.get("ArStatus") == null || object.get("ArStatus").isJsonNull() ? "" : object.get("ArStatus").getAsString());
                    values.put(ASSET_SERIAL_NO_AR, object.get("ArSerialNo") == null || object.get("ArSerialNo").isJsonNull() ? "" : object.get("ArSerialNo").getAsString());
                    values.put(TOTAL_REQUIRED_PARTS, object.get("TotalRequiredParts") == null || object.get("TotalRequiredParts").isJsonNull() ? "" : object.get("TotalRequiredParts").getAsString());


                    String dateStr = object.get("ScheduledDate") == null || object.get("ScheduledDate").isJsonNull() ? "" : object.get("ScheduledDate").getAsString();

                    // Parse the date string to a LocalDate object
//                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH);
                    LocalDate dateObj = LocalDate.parse(dateStr, formatter);

                    // Format the LocalDate object as desired
                    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

                    String S=dateObj.format(outputFormatter);

                    values.put(SCHEDULED_DATE_NEW,S );

                    values.put(ESTIMATE_START_TIME, object.get("EstimateStartTime") == null || object.get("EstimateStartTime").isJsonNull() ? "" : object.get("EstimateStartTime").getAsString());
                    values.put(ESTIMATE_END_TIME, object.get("EstimateEndTime") == null || object.get("EstimateEndTime").isJsonNull() ? "" : object.get("EstimateEndTime").getAsString());

                    values.put(ACTUAL_START_TIME, object.get("ActualStartTime") == null || object.get("ActualStartTime").isJsonNull() ? "" : object.get("ActualStartTime").getAsString());
                    values.put(ACTUAL_END_TIME, object.get("ActualEndTime") == null || object.get("ActualEndTime").isJsonNull() ? "" : object.get("ActualEndTime").getAsString());
                    values.put(RESOLVE_STATUS, "");
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    db.insert(TABLE_SERVICE_REQUEST_HEADER, null, values);
                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllCustomerRequest(ServiceJobDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
       //db.delete("tb_service_job","req_no = ? ", null);

        try {

            ContentValues values = new ContentValues();
            values.put(REQ_NUMBER, model.getServiceNumber());
            values.put(REQ_ID, model.getReq_id());
            values.put(ASSET_NAME, model.getAssetName());
            values.put(ASSET_ID, model.getAsset_id());
            values.put(COMPLAINT_ID, model.getComplaint_id());
            values.put(COMPLAINT_TYPE_ID, model.getComplaintCode());
            values.put(STATUS, model.getStatus());
            values.put(RESOLVE_STATUS, model.getResolve_status());
            values.put(ESTIMATE_START_TIME, model.getEstimateStartTime());
            values.put(ESTIMATE_END_TIME, model.getEstimateEndTime());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            //values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TOTAL_REQUIRED_PARTS, model.getTotalRequiredParts());
//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");

            db.insert(TABLE_SERVICE_REQUEST_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<ServiceJobDataModel> getAllJobHeaderData(String cusId) {

        ArrayList<ServiceJobDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +" where cus_ID="+cusId+"" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceJobDataModel data = new ServiceJobDataModel();
                data.setRequest_id(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setComplaintTitle(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAssetCode(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(IMAGES)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setJobNumber(cursor.getString(cursor.getColumnIndex(JOB_NUMBER)));
                data.setAssetSerialNo(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO)));
                data.setScheduled_date(cursor.getString(cursor.getColumnIndex(SCHEDULED_DATE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                data.setEstimateStartTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_START_TIME)));
                data.setEstimateEndTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_END_TIME)));
                data.setActDuration(cursor.getString(cursor.getColumnIndex(ACTUAL_DURATION)));
                data.setExpDuration(cursor.getString(cursor.getColumnIndex(EXPECTED_DURATION)));
               data.setBackendInstruction(cursor.getString(cursor.getColumnIndex(BACKEND_INSTRUCTION)));
               data.setAssetNameAR(cursor.getString(cursor.getColumnIndex(ASSET_NAME_AR)));
               data.setAssetSerialNo_ar(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO_AR)));
               data.setStatusAr(cursor.getString(cursor.getColumnIndex(STATUSAR)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<ServiceJobDataModel> getAllJobHeaderDataCalender() {

        ArrayList<ServiceJobDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +" where status='Open'" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceJobDataModel data = new ServiceJobDataModel();
                data.setRequest_id(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setComplaintTitle(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAssetCode(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(IMAGES)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setJobNumber(cursor.getString(cursor.getColumnIndex(JOB_NUMBER)));
                data.setAssetSerialNo(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO)));
                data.setScheduled_date(cursor.getString(cursor.getColumnIndex(SCHEDULED_DATE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                data.setEstimateStartTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_START_TIME)));
                data.setEstimateEndTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_END_TIME)));
                data.setActDuration(cursor.getString(cursor.getColumnIndex(ACTUAL_DURATION)));
                data.setExpDuration(cursor.getString(cursor.getColumnIndex(EXPECTED_DURATION)));
               data.setBackendInstruction(cursor.getString(cursor.getColumnIndex(BACKEND_INSTRUCTION)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<ServiceJobDataModel> getAllJobHeaderDataforKpi() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
        String todayDate = sdf.format(new Date());


        ArrayList<ServiceJobDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER ;
        String selectQuery =
                "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +
                        " WHERE ScheduledDate = '" + todayDate + "'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceJobDataModel data = new ServiceJobDataModel();
                data.setRequest_id(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setComplaintTitle(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAssetCode(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(IMAGES)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setJobNumber(cursor.getString(cursor.getColumnIndex(JOB_NUMBER)));
                data.setAssetSerialNo(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO)));
                data.setScheduled_date(cursor.getString(cursor.getColumnIndex(SCHEDULED_DATE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                data.setEstimateStartTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_START_TIME)));
                data.setEstimateEndTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_END_TIME)));
                data.setActDuration(cursor.getString(cursor.getColumnIndex(ACTUAL_DURATION)));
                data.setExpDuration(cursor.getString(cursor.getColumnIndex(EXPECTED_DURATION)));
                data.setBackendInstruction(cursor.getString(cursor.getColumnIndex(BACKEND_INSTRUCTION)));
                data.setAssetNameAR(cursor.getString(cursor.getColumnIndex(ASSET_NAME_AR)));
                data.setComplaintTitleAr(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setStatusAr(cursor.getString(cursor.getColumnIndex(STATUSAR)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int updateStatus(String id,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(STATUS, status);
        updated = db.update(TABLE_SERVICE_REQUEST_HEADER, contentValues, REQ_ID + " = " + id, null);
        db.close();
        return updated;
    }
//    public static long updateStatus(String ids,String StratTime,String endTime) {
//        long id = -1;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(ACTUAL_START_TIME, StratTime);
//            values.put(ACTUAL_END_TIME, endTime);
//            id = db.update(TABLE_SERVICE_REQUEST_HEADER, values,
//                    REQ_ID + " = " + ids, null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//
//        return id;
//
//    }

    public static long updateStatus(String ids,String StratTime,String endTime) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(ACTUAL_START_TIME, StratTime);
            values.put(ACTUAL_END_TIME, endTime);
            id = db.update(TABLE_SERVICE_REQUEST_HEADER, values,
                    REQ_ID + " = ?", new String[]{ids});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return id;
    }


    @SuppressLint("Range")
    public static ArrayList<ServiceJobDataModel> getAllJobHeaderDataCalender(String cusId,String selectedDate) {

        ArrayList<ServiceJobDataModel> model = new ArrayList<>();
        //  String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +" where cus_ID="+cusId+"" ;
//        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +
//                " WHERE "+//cus_ID = " + cusId +
//                //" AND " +
//                ESTIMATE_START_TIME + " LIKE '" + selectedDate + "%'"; ;
        String selectQuery = "SELECT s.*\n" +
                "FROM tb_service_job s\n" +
                "WHERE s.EstimateStartTime LIKE '" + selectedDate + "%'" +
                "  AND s.cus_ID IN (\n" +
                "      SELECT DISTINCT c.customer_id\n" +
                "      FROM tb_Customer c\n" +
                "      INNER JOIN tb_service_job sj ON sj.cus_ID = c.customer_id\n" +
                "      LEFT OUTER JOIN (\n" +
                "          SELECT DISTINCT cus_id\n" +
                "          FROM tb_Customer_visit_status\n" +
                "          WHERE IFNULL(cus_end_status,'')='Y'\n" +
                "      ) cvs ON cvs.cus_id = c.customer_id\n" +
                "      LEFT OUTER JOIN tb_Area Area ON Area.are_ID = c.cus_Area\n" +
                "      LEFT OUTER JOIN tb_Type type ON type.cls_id = c.cus_Type\n" +
                "      WHERE c.rcs_cusType IN ('CS','CR','TC')\n" +
                "  )\n" +
                "ORDER BY s.EstimateStartTime ASC, s.EstimateEndTime ASC";

        Log.d("dateselectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceJobDataModel data = new ServiceJobDataModel();
                data.setRequest_id(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setComplaintTitle(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAssetCode(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(IMAGES)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setJobNumber(cursor.getString(cursor.getColumnIndex(JOB_NUMBER)));
                data.setAssetSerialNo(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO)));
                data.setScheduled_date(cursor.getString(cursor.getColumnIndex(SCHEDULED_DATE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                data.setEstimateStartTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_START_TIME)));
                data.setEstimateEndTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_END_TIME)));
                data.setActDuration(cursor.getString(cursor.getColumnIndex(ACTUAL_DURATION)));
                data.setExpDuration(cursor.getString(cursor.getColumnIndex(EXPECTED_DURATION)));
                data.setBackendInstruction(cursor.getString(cursor.getColumnIndex(BACKEND_INSTRUCTION)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<ServiceJobDataModel> getJobCalender(String cusId) {

        ArrayList<ServiceJobDataModel> model = new ArrayList<>();
        //  String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +" where cus_ID="+cusId+"" ;
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST_HEADER +
                " WHERE " + JOB_NUMBER + " = '" + cusId + "'";

        Log.d("date",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceJobDataModel data = new ServiceJobDataModel();
                data.setRequest_id(cursor.getString(cursor.getColumnIndex(REQ_NUMBER)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setComplaintTitle(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAssetCode(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(IMAGES)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setJobId(cursor.getString(cursor.getColumnIndex(JOB_ID)));
                data.setJobNumber(cursor.getString(cursor.getColumnIndex(JOB_NUMBER)));
                data.setAssetSerialNo(cursor.getString(cursor.getColumnIndex(ASSET_SERIAL_NO)));
                data.setScheduled_date(cursor.getString(cursor.getColumnIndex(SCHEDULED_DATE)));
                data.setActualStartTime(cursor.getString(cursor.getColumnIndex(ACTUAL_START_TIME)));
                data.setActualEndTime(cursor.getString(cursor.getColumnIndex(ACTUAL_END_TIME)));
                data.setEstimateStartTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_START_TIME)));
                data.setEstimateEndTime(cursor.getString(cursor.getColumnIndex(ESTIMATE_END_TIME)));
                data.setActDuration(cursor.getString(cursor.getColumnIndex(ACTUAL_DURATION)));
                data.setExpDuration(cursor.getString(cursor.getColumnIndex(EXPECTED_DURATION)));
                data.setBackendInstruction(cursor.getString(cursor.getColumnIndex(BACKEND_INSTRUCTION)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getTodayScheduledJobCount() {
        int count = 0;

        // Format today's date as "14 Nov 2025"
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
        String today = sdf.format(new Date());

        String query = "SELECT COUNT(*) FROM " + TABLE_SERVICE_REQUEST_HEADER +
                " WHERE " + SCHEDULED_DATE + " = ?";

        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = open();
            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);   // If no match → this will be 0
            }
        } catch (Exception e) {
            e.printStackTrace();  // Optional: log the error
            count = 0;            // Ensure fallback
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return count;
    }
    public static int getTodayNonOpenStatusCount() {
        int count = 0;

        // Convert today's date to "dd MMM yyyy"
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
        String today = sdf.format(new Date());

        String query =
                "SELECT COUNT(*) FROM " + TABLE_SERVICE_REQUEST_HEADER +
                        " WHERE " + SCHEDULED_DATE + " = ?" +
                        " AND ( " +
                        STATUS + " IS NULL OR " +               // NULL case
                        "TRIM(" + STATUS + ") = '' OR " +       // empty string / spaces
                        "LOWER(" + STATUS + ") != LOWER('Open')" + // not Open
                        " )";

        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = open();
            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
            count = 0;
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return count;
    }

    public static ArrayList<ScheduleServicejobArrayList> getJobsByCustomerId(String cusId) {
        ArrayList<ScheduleServicejobArrayList> list = new ArrayList<>();
        SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            String query = "SELECT " +
                    REQ_NUMBER + ", " +
                    ASSET_NAME + ", " +
                    ASSET_CODE + ", " +
                    COMPLAINT_TITLE + ", " +
                    ASSET_SERIAL_NO + ", " +
                    BACKEND_INSTRUCTION + ", " +
                    COMPLAINT_ID + ", " +
                    ASSET_NAME_AR + ", " +
                    COMPLAINT_ID_AR + ", " +
                    BACKEND_INSTRUCTION_AR + ", " +
                    COMPLAINT_TITLE_AR + ", " +
                    TOTAL_REQUIRED_PARTS +
                    " FROM " + TABLE_SERVICE_REQUEST_HEADER +
                    " WHERE " + CUS_ID + " = ?";

            cursor = db.rawQuery(query, new String[]{cusId});

            while (cursor.moveToNext()) {
                ScheduleServicejobArrayList model = new ScheduleServicejobArrayList();
                model.setReq_id(cursor.getString(cursor.getColumnIndexOrThrow(REQ_NUMBER)));
                model.setAssetName(cursor.getString(cursor.getColumnIndexOrThrow(ASSET_NAME)));
                model.setAssetCode(cursor.getString(cursor.getColumnIndexOrThrow(ASSET_CODE)));
                model.setComplaintTitle(cursor.getString(cursor.getColumnIndexOrThrow(COMPLAINT_TITLE)));
                model.setComplaint(cursor.getString(cursor.getColumnIndexOrThrow(COMPLAINT_ID)));
                model.setAssetSerialNo(cursor.getString(cursor.getColumnIndexOrThrow(ASSET_SERIAL_NO)));
                model.setBackendInstruction(cursor.getString(cursor.getColumnIndexOrThrow(BACKEND_INSTRUCTION)));
                model.setTotalRequiredParts(cursor.getString(cursor.getColumnIndexOrThrow(TOTAL_REQUIRED_PARTS)));
                model.setAssetNameAR(cursor.getString(cursor.getColumnIndexOrThrow(ASSET_NAME_AR)));
                model.setComplaintTitleAr(cursor.getString(cursor.getColumnIndexOrThrow(COMPLAINT_TITLE_AR)));
                model.setComplaintTypeAr(cursor.getString(cursor.getColumnIndexOrThrow(COMPLAINT_ID_AR)));
                model.setBackendInstructionAr(cursor.getString(cursor.getColumnIndexOrThrow(BACKEND_INSTRUCTION_AR)));

                list.add(model); // adds multiple rows to list
            }

        } catch (Exception e) {
            Log.e("DBAdapter", "Error fetching data: ", e);
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return list;
    }



}
