package com.product.sfa.utils.sqlite.adapter;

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
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;

import java.util.ArrayList;

public class CustomerVisitStatusTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_VISIT_STATUS = "tb_Customer_visit_status";

    //Columns
    private static final String ID = "id";
    private static final String CSE_ID = "cse_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_id";
    private static final String USER_ID = "user_id";
    private static final String CUS_START_DATETIME = "cus_start_datetime";
    private static final String CUS_VISIT_START_STATUS = "cus_start_status";
    private static final String CREATED_START_DATE = "created_start_date";
    private static final String CREATED_START_TIME = "created_start_time";

    private static final String UPLOAD_START_STATUS = "upload_start_status";
    private static final String CUS_END_DATETIME = "cus_end_datetime";
    private static final String CUS_VISIT_END_STATUS = "cus_end_status";
    private static final String UPLOAD_END_STATUS = "upload_end_status";
    private static final String CUS_CREATED_DATE = "cus_created_date";
    private static final String UDP_ID = "udp_id";
    private static final String GEO_LOCATION_ACCURACY = "geo_loc_accuracy";
    private static final String START_GEO_CODE = "start_geo_code";
    private static final String START_GEO_CODE_NAME = "start_geo_code_name";
    private static final String END_GEO_CODE = "end_geo_code";
    private static final String END_GEO_CODE_NAME = "end_geo_code_name";
    private static final String START_MODE = "start_mode";
    private static final String END_MODE = "end_mode";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String IS_TRAN = "is_tran";
    private static final String NO_TRAN_REASON_CODE = "no_tran_reason_code";
    private static final String CUS_START_TYPE = "cus_start_type";
    private static final String CUS_UNSCH_START_REASON_ID = "cus_start_reason_id";
    private static final String CUS_UNSCH_START = "cus_unsch_start";
    private static final String IS_START_SEQ = "is_start_seq";
    private static final String MANUAL_START_REASON_ID = "man_start_reason_id";
    private static final String EXIT_FLAG = "exit_flag";
    private static final String SEL_OVERRIDE_KEY = "SelectionOverrideKey";
    private static final String SEL_OVERRIDE_PASS = "SelectionOverridePass";
    private static final String OVERRIDE_SEL_TYPE = "OverrideSelectionType";
    private static final String IS_OUTSIDE_FENCE = "IsOutsideFence";
    private static final String IS_PRODUCTIVE = "IsProductive";
    //Create table query
    private static final String CREATE_CUSTOMER_STATUS_ACTIVITY_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_VISIT_STATUS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CSE_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + USER_ID + " TEXT,"
            + CUS_START_DATETIME + " TEXT,"
            + CUS_VISIT_START_STATUS + " TEXT,"
            + UPLOAD_START_STATUS + " TEXT,"
            + CUS_END_DATETIME + " TEXT,"
            + CUS_VISIT_END_STATUS + " TEXT,"
            + UPLOAD_END_STATUS + " TEXT,"
            + CUS_CREATED_DATE + " TEXT,"
            + UDP_ID + " TEXT,"
            + GEO_LOCATION_ACCURACY + " TEXT,"
            + START_GEO_CODE + " TEXT,"
            + START_GEO_CODE_NAME + " TEXT,"
            + END_GEO_CODE + " TEXT,"
            + END_GEO_CODE_NAME + " TEXT,"
            + START_MODE + " TEXT,"
            + END_MODE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + IS_TRAN + " TEXT,"
            + NO_TRAN_REASON_CODE + " TEXT,"
            + CUS_START_TYPE + " TEXT,"
            + CUS_UNSCH_START_REASON_ID + " TEXT,"
            + CUS_UNSCH_START + " TEXT,"
            + MANUAL_START_REASON_ID + " TEXT,"
            + IS_START_SEQ + " TEXT,"
            + EXIT_FLAG + " TEXT,"
            + SEL_OVERRIDE_KEY + " TEXT,"
            + SEL_OVERRIDE_PASS + " TEXT,"
            + OVERRIDE_SEL_TYPE + " TEXT,"
            + CREATED_START_DATE + " TEXT,"
            + CREATED_START_TIME + " TEXT,"
            + IS_OUTSIDE_FENCE + " TEXT,"
            + IS_PRODUCTIVE + " TEXT"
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

        db.execSQL(CREATE_CUSTOMER_STATUS_ACTIVITY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_VISIT_STATUS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_VISIT_STATUS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertCustomerStartVisit(CustomerVisitStatusDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusID());
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(CUS_START_DATETIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CUS_VISIT_START_STATUS, "Y");
            values.put(UPLOAD_START_STATUS, "N");
            values.put(CUS_VISIT_END_STATUS, "N");
            values.put(UPLOAD_END_STATUS, "N");
            values.put(CUS_CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UDP_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(GEO_LOCATION_ACCURACY, model.getGeo_loc_accuracy());
            values.put(START_GEO_CODE, model.getStartGeoCode());
            values.put(START_GEO_CODE_NAME, model.getStartGeoCodeName());
            values.put(START_MODE, model.getMode());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(CREATED_START_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(CREATED_START_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_SS));
            values.put(STATUS, "Y");
            values.put(IS_TRAN, "0");
            values.put(NO_TRAN_REASON_CODE, "0");
            values.put(CUS_START_TYPE, model.getCusStartType());
            values.put(CUS_UNSCH_START, model.getCus_unsch_start());
            values.put(CUS_UNSCH_START_REASON_ID, model.getCus_start_reason_id());
            values.put(MANUAL_START_REASON_ID, model.getMan_start_res_id());
            values.put(EXIT_FLAG, "N");
            values.put(SEL_OVERRIDE_KEY, model.getSel_override_key());
            values.put(SEL_OVERRIDE_PASS, model.getSel_override_pass());
            values.put(OVERRIDE_SEL_TYPE, model.getOverride_sel_type());
            values.put(IS_OUTSIDE_FENCE, model.getIsoutsidefence());
            values.put(IS_PRODUCTIVE, "N");
            pKey = (int) db.insert(TABLE_CUSTOMER_VISIT_STATUS, null, values);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "insertCustomerStartVisit exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static int updateExitStatus(String cusId) {
        int noOfRowUpdate = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(EXIT_FLAG, "Y");
            noOfRowUpdate = db.update(TABLE_CUSTOMER_VISIT_STATUS, values, CUS_ID + " = " + cusId, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return noOfRowUpdate;
    }

    public static int updateStartReason(String reasonID, String transactionID) {
        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(CUS_UNSCH_START_REASON_ID, reasonID);
        updated = db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{transactionID});
        db.close();
        return updated;
    }

    public static int updateCustomerEndVisit(CustomerVisitStatusDataModel model) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(CUS_END_DATETIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        contentValues.put(CUS_VISIT_END_STATUS, "Y");
        contentValues.put(END_GEO_CODE, model.getExitGeoCode());
        contentValues.put(END_GEO_CODE_NAME, model.getExitGeoCodeName());
        contentValues.put(END_MODE, model.getMode());
        updated = db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{model.getTransactionID()});
        db.close();
        return updated;
    }

    public static void updateStartEndUploadStatus(String transactionID, String status, String cseID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        ContentValues contentValues = new ContentValues();
        if (status.equals("start")) {
            contentValues.put(UPLOAD_START_STATUS, "Y");
        } else {
            contentValues.put(UPLOAD_END_STATUS, "Y");
        }
        contentValues.put(CSE_ID, cseID);
        db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{transactionID});
        db.close();
    }

    public static void updateStartEndTrasnStatus(String transactionID, String transstatus) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        ContentValues contentValues = new ContentValues();
        contentValues.put(IS_TRAN, transstatus);
        db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{transactionID});
        db.close();
    }

    public static void updateProductiveStatus(String transactionID, String transstatus) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        ContentValues contentValues = new ContentValues();
        contentValues.put(IS_PRODUCTIVE, transstatus);
        db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{transactionID});
        db.close();
    }

    public static void updateStartEndNoTrasnReasoncode(String transactionID, String reasoncode) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        ContentValues contentValues = new ContentValues();
        contentValues.put(NO_TRAN_REASON_CODE, reasoncode);
        db.update(TABLE_CUSTOMER_VISIT_STATUS, contentValues, TRANSACTION_ID + " = ?",
                new String[]{transactionID});
        db.close();
    }

    public static ArrayList<CustomerVisitStatusDataModel> getOnGoingTransaction() {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CUS_VISIT_END_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }


    public static ArrayList<CustomerVisitStatusDataModel> getOpenedCustomer() {
        ArrayList<CustomerVisitStatusDataModel> list = new ArrayList<>();

        String selectQuery =
                "SELECT c.customer_id,c.customer_code, c.customer_name, c.cus_NameArabic, t.transaction_id FROM tb_Customer c\n" +
                " JOIN tb_Customer_visit_status t ON c.customer_id = t.cus_id WHERE t.cus_end_status = 'N'";
//                "SELECT customer_id, customer_code, customer_name, cus_NameArabic " +
//                        "FROM tb_Customer " +
//                        "WHERE customer_id IN ( " +
//                        "   SELECT cus_id FROM tb_Customer_visit_status t WHERE cus_end_status = 'N' " +
//                        ")";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, null);

            if (cursor.moveToFirst()) {
                while (!cursor.isAfterLast()) {
                    CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();

                    model.setCusID(cursor.getString(cursor.getColumnIndex("customer_id")));
                    model.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                    model.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                    model.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                    model.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));

                    list.add(model);
                    cursor.moveToNext();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
        }

        return list;
    }


    public static ArrayList<CustomerVisitStatusDataModel> getAllStartNotUploaded () {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + UPLOAD_START_STATUS + " = ?";
        String selectQuery = "SELECT id,cus_id,transaction_id,cus_start_datetime,user_id," +
                "cus_created_date,udp_id,ifnull(geo_loc_accuracy,'') as geo_loc_accuracy," +
                "ifnull(start_geo_code,'') as start_geo_code,ifnull(start_geo_code_name,'') as start_geo_code_name," +
                "start_mode,is_tran," +
                "no_tran_reason_code," +
                "cus_start_type,cus_unsch_start,cus_start_reason_id,man_start_reason_id," +
                "ifnull(SelectionOverrideKey,'') as SelectionOverrideKey,ifnull(SelectionOverridePass,'')" +
                " as SelectionOverridePass,ifnull(OverrideSelectionType,'') as OverrideSelectionType" +
                ",ifnull(IsOutsideFence,'') as IsOutsideFence FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + UPLOAD_START_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex(CUS_START_DATETIME)));
                data.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setCusCreatedDate(cursor.getString(cursor.getColumnIndex(CUS_CREATED_DATE)));
                data.setUdpID(cursor.getString(cursor.getColumnIndex(UDP_ID)));
                data.setGeo_loc_accuracy(cursor.getString(cursor.getColumnIndex(GEO_LOCATION_ACCURACY)));
                data.setStartGeoCode(cursor.getString(cursor.getColumnIndex(START_GEO_CODE)));
                data.setStartGeoCodeName(cursor.getString(cursor.getColumnIndex(START_GEO_CODE_NAME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(START_MODE)));
                data.setIstran(cursor.getString(cursor.getColumnIndex(IS_TRAN)));
                data.setNotranreasoncode(cursor.getString(cursor.getColumnIndex(NO_TRAN_REASON_CODE)));
                data.setCusStartType(cursor.getString(cursor.getColumnIndex(CUS_START_TYPE)));
                data.setCus_unsch_start(cursor.getString(cursor.getColumnIndex(CUS_UNSCH_START)));
                data.setCus_start_reason_id(cursor.getString(cursor.getColumnIndex(CUS_UNSCH_START_REASON_ID)));
                data.setMan_start_res_id(cursor.getString(cursor.getColumnIndex(MANUAL_START_REASON_ID)));
                data.setSel_override_key(cursor.getString(cursor.getColumnIndex(SEL_OVERRIDE_KEY)));
                data.setSel_override_pass(cursor.getString(cursor.getColumnIndex(SEL_OVERRIDE_PASS)));
                data.setOverride_sel_type(cursor.getString(cursor.getColumnIndex(OVERRIDE_SEL_TYPE)));
                data.setIsoutsidefence(cursor.getString(cursor.getColumnIndex(IS_OUTSIDE_FENCE)));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getAllExitNotUploaded() {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + UPLOAD_END_STATUS +
        //        " = ? AND " + CUS_VISIT_END_STATUS + " = ?  ";
        String selectQuery = "SELECT id,cus_id,transaction_id,cus_end_datetime,user_id," +
                "cus_created_date,udp_id,ifnull(end_geo_code,'') as end_geo_code,ifnull(end_geo_code_name,'') as end_geo_code_name," +
                "cse_id,end_mode,is_tran," +
                "no_tran_reason_code," +
                "ifnull(SelectionOverrideKey,'') as SelectionOverrideKey,ifnull(SelectionOverridePass,'')" +
                " as SelectionOverridePass,ifnull(OverrideSelectionType,'') as OverrideSelectionType" +
                ",ifnull(IsProductive,'N') as IsProductive FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + UPLOAD_END_STATUS +
                " = ? AND " + CUS_VISIT_END_STATUS + " = ?  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N", "Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex(CUS_END_DATETIME)));
                data.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setCusCreatedDate(cursor.getString(cursor.getColumnIndex(CUS_CREATED_DATE)));
                data.setUdpID(cursor.getString(cursor.getColumnIndex(UDP_ID)));
                data.setExitGeoCode(cursor.getString(cursor.getColumnIndex(END_GEO_CODE)));
                data.setExitGeoCodeName(cursor.getString(cursor.getColumnIndex(END_GEO_CODE_NAME)));
                data.setCseID(cursor.getString(cursor.getColumnIndex(CSE_ID)));
                data.setMode(cursor.getString(cursor.getColumnIndex(END_MODE)));
                data.setIstran(cursor.getString(cursor.getColumnIndex(IS_TRAN)));
                data.setNotranreasoncode(cursor.getString(cursor.getColumnIndex(NO_TRAN_REASON_CODE)));
                data.setSel_override_key(cursor.getString(cursor.getColumnIndex(SEL_OVERRIDE_KEY)));
                data.setSel_override_pass(cursor.getString(cursor.getColumnIndex(SEL_OVERRIDE_PASS)));
                data.setOverride_sel_type(cursor.getString(cursor.getColumnIndex(OVERRIDE_SEL_TYPE)));
                data.setIs_Productive(cursor.getString(cursor.getColumnIndex(IS_PRODUCTIVE)));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getAllEndTransaction() {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CUS_VISIT_END_STATUS + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }


    public static String getSingleCseId(String transID) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(CSE_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    public static String getCustomerid(String transID) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(CUS_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    public static String getTransId(String cseid) {

        String trans_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CSE_ID + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cseid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                trans_id = cursor.getString(cursor.getColumnIndex(TRANSACTION_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return trans_id;
    }

    public static String getSingleTrans(String transID) {

        String cse_id = "";
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ? order by cus_start_datetime desc ";
        String selectQuery = "SELECT transaction_id FROM tb_Customer_visit_status WHERE cus_id = ? ORDER BY transaction_id DESC LIMIT 1";
//  String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex("transaction_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }

    public static String getSingleExitStatus(String cusID) {

        String exit_status = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                exit_status = cursor.getString(cursor.getColumnIndex(CUS_VISIT_END_STATUS));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return exit_status;
    }


    public static String getStartTime(String tranid) {

        String exit_status = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                exit_status = cursor.getString(cursor.getColumnIndex(CREATED_START_TIME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return exit_status;
    }

    public static String getSingleUdpId(String transID) {

        String udp_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                udp_id = cursor.getString(cursor.getColumnIndex(UDP_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return udp_id;
    }

    public static int getTotalCustomerVisitTime() {
        int totalSec = 0;

        String selectQuery = "select sum(Cast ((julianday(cusEnd) - julianday(cusStart)) * 24 * 60 * 60 As Integer)) totalSec from (" +
                "select substr(cus_start_datetime, 1, 4)||'-'||substr(cus_start_datetime, 5,2)||'-'||substr(cus_start_datetime, 7,2) || ' ' || substr(cus_start_datetime, 10,8) as cusStart, " +
                "substr(cus_end_datetime, 1, 4)||'-'||substr(cus_end_datetime, 5,2)||'-'|| substr(cus_end_datetime, 7,2) || ' ' || substr(cus_end_datetime, 10,8)  as cusEnd" +
                " FROM " + TABLE_CUSTOMER_VISIT_STATUS + " ) A ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                totalSec = cursor.getInt(cursor.getColumnIndex("totalSec"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        return totalSec;
    }

    public static int getTotalVisitCount() {
        int count = 0;
        String sumQuery = "Select Count( distinct cus_id) TOTAL from " + TABLE_CUSTOMER_VISIT_STATUS;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getScheduledVisitCount() {
        int count = 0;
        String sumQuery = "Select COUNT(distinct A.cus_id) TOTAL from " + TABLE_CUSTOMER_VISIT_STATUS + " A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id" +
                " where B.isScheduled = 'Y'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getUnScheduledVisitCount() {
        int count = 0;
        String sumQuery = "Select Count(distinct A.cus_id) TOTAL from " + TABLE_CUSTOMER_VISIT_STATUS + " A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id" +
                " where B.isScheduled = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }


    public static float CheckIfMerchandisingDoneForCustomer(String transactionId) {
        float amount = 0;

        String sumQuery = "select cu.transaction_id,ia.transaction_id,sh.transaction_id,ca.transaction_ID,ct.transaction_id,ci.transaction_id,oh.transaction_id,oi.transaction_id from tb_coolerUpdate cu " +
                "inner join tb_item_availability ia on ia.transaction_id = ? " +
                "inner join tb_Customer_survey_header sh on sh.transaction_id = ? " +
                "inner join tb_Competitor_Activities ca on ca.transaction_ID = ? " +
                "inner join tb_Customer_Completed_Task ct on ct.transaction_id = ? " +
                "inner join tb_CaptureImage ci on ci.transaction_id = ? " +
                "inner join tb_OOS_ItemPricing_header oh on oh.transaction_id = ? " +
                "inner join tb_out_of_stock_CaptureImage oi on oi.transaction_id = ? " +
                "where cu.transaction_id = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId, transactionId, transactionId, transactionId, transactionId, transactionId, transactionId, transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getCount();
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

    public static int getPendingVisitCount() {
        int count = 0;

        String sumQuery = "Select COUNT(A.customer_id) TOTAL from tb_Customer A " +
                "where A.isScheduled = 'Y' and A.customer_id not in (select B.cus_id from tb_Customer_visit_status B )";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getCustomerSelectionActionHistory(String endStatus) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query
        //  String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CUS_VISIT_END_STATUS +  " = ?";
        String selectQuery = "select V.id ,cus_id ,transaction_id ,cus_start_datetime ,cus_end_datetime ,created_start_date ,created_start_time ,C.customer_name ,C.cus_NameArabic,C.customer_code from tb_Customer_visit_status V" +
                " inner join tb_Customer C on V.cus_id = C.customer_id where V.cus_end_status = ? ORDER BY V.created_date desc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{endStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static int getNonProductiveScheduledVisitCount(String rotprodmodes) {
        int count = 0;
//        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0'  and B.isScheduled = 'Y')";

        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.IsProductive='Y'  and B.isScheduled = 'Y')";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }


    public static int getNonProductiveScheduledVisitCount() {
        int count = 0;
        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " where B.isScheduled = 'Y'  and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.isProductive= 'Y'   and B.isScheduled = 'Y')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getNonProductiveUnScheduledVisitCount(String rotprodmode) {
        int count = 0;
//        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id" +
//                " where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id  where C.trans_type = '"+rotprodmode+"' and A.void_flag='0'  and B.isScheduled = 'N' )";

        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id" +
                " where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id  where A.IsProductive='Y'  and B.isScheduled = 'N' )";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static int getNonProductiveUnScheduledVisitCount() {
        int count = 0;
        String sumQuery = " Select COUNT(distinct A.cus_id) TOTAL from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id" +
                " where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id  where A.IsProductive = 'Y'  and B.isScheduled = 'N' )";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getScheduledCustomerProductiveCount() {
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct D.cus_id from " +
                "tb_Customer B " +
                "inner join tb_customer_visit_status D on B.customer_id = D.cus_id " +
                " where D.IsProductive = 'Y'  and  B.isScheduled = 'Y') A";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }

    public static int getUnScheduledCustomerProductiveCount() {
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct D.cus_id from " +
                "tb_Customer B " +
                "inner join tb_customer_visit_status D on B.customer_id = D.cus_id " +
                " where D.IsProductive = 'Y'  and  B.isScheduled = 'N') A";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }



    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveData(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query  //A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//               " inner join tb_Customer B on A.cus_id = B.customer_id " +
//               " where A.cus_id in(Select A.cus_id from tb_InvoiceHeader A "+
//               " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0') ";

        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ProductiveTot' as pageType from( " +
                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where A.cus_id in(Select D.cus_id from tb_customer_visit_status D where D.IsProductive = 'Y'))P " +
                "left outer JOIN " +
                "       (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where A.transaction_id in(Select D.transaction_id  from tb_customer_visit_status D where D.IsProductive = 'Y') " +
                " group by A.cus_id ) Q " +
                "on Q.cus_id=P.cus_id";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveDataCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where A.transaction_id in(Select distinct  D.transaction_id  from tb_customer_visit_status D where D.IsProductive = 'Y') and A.cus_id = "+cusId+" order by A.cus_start_datetime desc ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveDataScheduled(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query  //A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//               " inner join tb_Customer B on A.cus_id = B.customer_id " +
//               " where A.cus_id in(Select A.cus_id from tb_InvoiceHeader A "+
//               " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0') ";

//        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ProductiveSche' as pageType from(  " +
//                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_InvoiceHeader A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id and A.transaction_id=D.transaction_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"'  and  B.isScheduled = 'Y'  " +
//                "and A.void_flag = '0')P " +
//                "left outer join (Select  A.cus_id ,count( distinct A.transaction_id) as count1 from tb_InvoiceHeader A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id and A.transaction_id=D.transaction_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"'  and  " +
//                "B.isScheduled = 'Y' and A.void_flag = '0' group by A.cus_id ) Q " +
//                "on Q.cus_id=P.cus_id";


        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ProductiveSche' as pageType from(  " +
                "Select distinct D.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer B " +
                "inner join tb_customer_visit_status D on D.cus_id = B.customer_id and D.IsProductive='Y'  and  B.isScheduled = 'Y'  " +
                ")P " +
                "left outer join (Select  D.cus_id ,count( distinct D.transaction_id) as count1 from " +
                "tb_Customer B " +
                "inner join tb_customer_visit_status D on D.cus_id = B.customer_id and D.IsProductive='Y'  and  " +
                "B.isScheduled = 'Y'  group by D.cus_id ) Q " +
                "on Q.cus_id=P.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveDataScheduledCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

//        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where A.transaction_id in(Select distinct A.transaction_id from tb_InvoiceHeader A "+
//                " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and  B.isScheduled = 'Y'  and A.void_flag='0') and A.cus_id = "+cusId+"  order by A.cus_start_datetime desc ";
        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " where A.transaction_id in(Select distinct A.transaction_id from " +
                "   tb_Customer B inner join tb_customer_visit_status   A on A.cus_id = B.customer_id where A.IsProductive='Y' and  B.isScheduled = 'Y'  ) and A.cus_id = "+cusId+"  order by A.cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveDataUnScheduled(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query  //A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//               " inner join tb_Customer B on A.cus_id = B.customer_id " +
//               " where A.cus_id in(Select A.cus_id from tb_InvoiceHeader A "+
//               " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0') ";

//        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ProductiveUnSche' as pageType from(  " +
//                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_InvoiceHeader A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id and A.transaction_id=D.transaction_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"'  and  B.isScheduled = 'N'  " +
//                "and A.void_flag = '0')P " +
//                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_InvoiceHeader A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id and A.transaction_id=D.transaction_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"'  and  " +
//                "B.isScheduled = 'N' and A.void_flag = '0' group by A.cus_id ) Q " +
//                "on Q.cus_id=P.cus_id";

        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ProductiveUnSche' as pageType from(  " +
                "Select distinct D.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from " +
                "tb_Customer B inner join tb_customer_visit_status D on D.cus_id = B.customer_id where D.IsProductive='Y'" +
                "  and  B.isScheduled = 'N'  " +
                ")P " +
                "left outer join (Select  D.cus_id ,count(*) as count1 from  tb_Customer B " +
                "inner join tb_customer_visit_status D on B.customer_id = D.cus_id where D.IsProductive='Y'  and  " +
                "B.isScheduled = 'N'  group by D.cus_id ) Q " +
                "on Q.cus_id=P.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalProductiveDataUnScheduledCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

//        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where A.transaction_id in(Select distinct A.transaction_id from tb_InvoiceHeader A "+
//                " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and  B.isScheduled = 'N'  and A.void_flag='0') and A.cus_id = "+cusId+"  order by A.cus_start_datetime desc ";

        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime ,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " where A.transaction_id in(Select distinct A.transaction_id from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id" +
                " where A.IsProductive='Y' and   B.isScheduled = 'N' ) and A.cus_id = "+cusId+"  order by A.cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveData(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query   //,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A "+
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0' ) ";

//        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveTot' as pageType from( "+
//                " Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A "+
//                "inner join tb_Customer B on A.cus_id = B.customer_id "+
//                "where A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A "+
//                "      inner join tb_Customer B on A.cus_id = B.customer_id "+
//                "       inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0' ))P "+
//                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A "+
//                "inner join tb_Customer B on A.cus_id = B.customer_id "+
//                "where A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A "+
//                "     inner join tb_Customer B on A.cus_id = B.customer_id  "+
//                "      inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0' ) group by A.cus_id ) Q "+
//                " on Q.cus_id=P.cus_id";

        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveTot' as pageType from( "+
                " Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id "+
                "where A.cus_id not in(Select D.cus_id from tb_customer_visit_status D where D.IsProductive = 'Y'))P "+
                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id "+
                "where A.cus_id not in(Select D.cus_id from tb_customer_visit_status D where D.IsProductive = 'Y' ) group by A.cus_id ) Q "+
                " on Q.cus_id=P.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                // data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveDataCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

//        String selectQuery = " Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where A.transaction_id not in(Select distinct A.transaction_id from tb_InvoiceHeader A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL'  and A.void_flag='0' ) and A.cus_id = "+cusId+" order by A.cus_start_datetime desc ";
        String selectQuery = " Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where A.transaction_id not in(Select distinct A.transaction_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                " where A.IsProductive='Y' ) and A.cus_id = "+cusId+" order by A.cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveDataScheduled(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query   //,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A "+
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0' ) ";

//        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveSche' as pageType from( " +
//                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0'  and B.isScheduled = 'Y'))P " +
//                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0'  " +
//                "and B.isScheduled = 'Y') group by A.cus_id ) Q " +
//                "on Q.cus_id=P.cus_id";

        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveSche' as pageType from( " +
                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A inner join" +
                "  tb_Customer B on A.cus_id = B.customer_id " +
                "where A.IsProductive='Y'  and B.isScheduled = 'Y'))P " +
                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A inner join " +
                "tb_Customer B on A.cus_id = B.customer_id " +
                " where A.IsProductive='Y'   " +
                "and B.isScheduled = 'Y') group by A.cus_id ) Q " +
                "on Q.cus_id=P.cus_id";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                // data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }
    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveDataScheduledCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

//        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'Y' and  A.transaction_id not in(Select A.transaction_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = 'SL' and A.void_flag='0' and B.isScheduled = 'Y' ) and A.cus_id = "+cusId+" order by A.cus_start_datetime desc  ";

        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' and  A.transaction_id not in(Select A.transaction_id from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.isProductive='Y' and B.isScheduled = 'Y' ) and A.cus_id = "+cusId+" order by A.cus_start_datetime desc  ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveDataUnScheduled(String rotprodmodes) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        // Select All Query   //,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
//        String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " where A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A "+
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                " inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = 'SL' and A.void_flag='0' ) ";

//        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveUnSche' as pageType from( " +
//                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0'  and B.isScheduled = 'N'))P " +
//                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = '"+rotprodmodes+"' and A.void_flag='0'  " +
//                "and B.isScheduled = 'N') group by A.cus_id ) Q " +
//                "on Q.cus_id=P.cus_id";
        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'NonProductiveUnSche' as pageType from( " +
                "Select distinct A.cus_id ,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A  "+
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.IsProductive='Y'   and B.isScheduled = 'N'))P " +
                "left outer join (Select  A.cus_id ,count(*) as count1 from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' and  A.cus_id not in(Select A.cus_id from tb_Customer_visit_status A  " +
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.IsProductive='Y'   "+
                "and B.isScheduled = 'N') group by A.cus_id ) Q " +
                "on Q.cus_id=P.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                // data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalNonProductiveDataUnScheduledCustomer(String cusId) {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

//        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "where B.isScheduled = 'N' and  A.transaction_id not in(Select A.transaction_id from tb_InvoiceHeader A " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id " +
//                "inner join tb_Customer B on A.cus_id = B.customer_id where C.trans_type = 'SL' and A.void_flag='0'  and B.isScheduled = 'N')  and A.cus_id = "+cusId+" order by A.cus_start_datetime desc ";
        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo ,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' and  A.transaction_id not in(Select A.transaction_id from tb_Customer_visit_status A "+
                "inner join tb_Customer B on A.cus_id = B.customer_id where A.IsProductive='Y'   and B.isScheduled = 'N')  and A.cus_id = "+cusId+" order by A.cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisit() {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
        //String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //       " inner join tb_Customer B on A.cus_id = B.customer_id ";
        String selectQuery = " Select P.*,Q.count1 as CustVisitCount,'ActualTot' as pageType from ( " +
                "     Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic, " +
                "    B.customer_code from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id ) P " +
                "left outer join (   " +
                "        Select  A.cus_id ,count(*) as count1   from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id group by  A.cus_id " +
                "		)Q on Q.cus_id=P.cus_id ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisitCustomer(String cusId) {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                " Where " + CUS_ID + " = ? order by A.cus_start_datetime desc ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisitScheduled() {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
        //String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //       " inner join tb_Customer B on A.cus_id = B.customer_id ";
        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ActualSche' as pageType from ( " +
                "Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code " +
                "from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' " +
                ") P " +
                "left outer join ( " +
                "       Select  A.cus_id ,count(*) as count1  from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' group by  A.cus_id " +
                "		)Q on Q.cus_id=P.cus_id ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }




    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisitScheduledCustomer(String cusId) {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'Y' AND " + CUS_ID + " = ? order by A.cus_start_datetime desc ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisitUnScheduled() {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
//,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id
        //String selectQuery = "Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
        //       " inner join tb_Customer B on A.cus_id = B.customer_id ";
        String selectQuery = "Select P.*,Q.count1 as CustVisitCount,'ActualUnSche' as pageType from ( " +
                "Select distinct A.cus_id ,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code " +
                "from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' " +
                ") P " +
                "left outer join ( " +
                "       Select  A.cus_id ,count(*) as count1  from tb_Customer_visit_status A " +
                "inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' group by  A.cus_id " +
                "		)Q on Q.cus_id=P.cus_id ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                //data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                //data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                data.setCustvisitcount(cursor.getString(cursor.getColumnIndex("CustVisitCount")));
                data.setPageType(cursor.getString(cursor.getColumnIndex("pageType")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getTotalActualVisitUnScheduledCustomer(String cusId) {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

        String selectQuery = "Select  A.cus_id,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.isScheduled = 'N' AND " + CUS_ID + " = ?  order by A.cus_start_datetime desc ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSeqNo(cursor.getString(cursor.getColumnIndex("visit_seqNo")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static ArrayList<CustomerVisitStatusDataModel> getCusDuration() {
        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
        String selectQuery = "Select distinct A.cus_id ,A.cus_start_datetime ,A.cus_end_datetime,A.transaction_id,B.visit_seqNo,B.customer_name ,B.cus_NameArabic,B.customer_code from tb_Customer_visit_status A " +
                " inner join tb_Customer B on A.cus_id = B.customer_id ORDER BY A.created_date desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerVisitStatusDataModel data = new CustomerVisitStatusDataModel();
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusStartDateTime(cursor.getString(cursor.getColumnIndex("cus_start_datetime")));
                data.setCusExitDateTime(cursor.getString(cursor.getColumnIndex("cus_end_datetime")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCusCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                customerVisitStatusActivityList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerVisitStatusActivityList;
    }

    public static String getCustomerExit(String cusID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT cus_end_status FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CUS_VISIT_END_STATUS));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;


    }
    public static String getCusUnschStartReasonId(String transID) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ? order by cus_start_datetime desc ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(CUS_UNSCH_START_REASON_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    public static String getStartDateTime(String tranid) {
        String startTime = "";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_VISIT_STATUS + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranid});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                startTime = cursor.getString(cursor.getColumnIndex(CUS_START_DATETIME));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return startTime;
    }

}