package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class NewRequestTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_NEW_REQUEST = "tb_New_Request_Table";
    //Columns
    private static final String ID = "id";

    private static final String CUST_ID = "cust_id";
    private static final String TYPE_ID = "Req_ID";
    private static final String REQ_CODE = "Req_Code";
    private static final String REMARK = "Remark";
    private static final String RES_REMARK = "res_Remark";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String STATUS_ARABIC = "StatusAr";
    private static final String STATUS = "Status";
    private static final String REQ_RESPONSE_TYPE = "req_ResponseType";
    private static final String REQ_RESPONSE_TYPE_AR = "req_ResponseTypeAr";
    private static final String REQ_IMG = "req_Image";
    private static final String RESPONSE_IMG = "rei_Image";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String DATE = "Date";
    private static final String REQ_TRANS_ID = "req_trans_id";


    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_NEW_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUST_ID + " TEXT,"
            + TYPE_ID + " TEXT ,"
            + REQ_CODE + " TEXT ,"
            + REMARK + " TEXT,"
            + RES_REMARK + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + STATUS + " TEXT,"
            + STATUS_ARABIC + " TEXT,"
            + REQ_RESPONSE_TYPE + " TEXT,"
            + REQ_RESPONSE_TYPE_AR + " TEXT,"
            + REQ_IMG + " TEXT,"
            + RESPONSE_IMG + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + DATE + " TEXT,"
            + REQ_TRANS_ID + " TEXT"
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

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "NewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_REQUEST);
        onCreate(db);
    }

    public static void insertAllResponseTypeData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                long tskDetailId = IsIdExits(strings[0], db);
                if (tskDetailId == 0) {
                    values.put(REQ_CODE, strings[0]);
                    values.put(REMARK, strings[1]);
                    values.put(TYPE_ID, strings[2]);
                    values.put(REQ_RESPONSE_TYPE, strings[3]);
                    values.put(REQ_RESPONSE_TYPE_AR, strings[10]);
                    values.put(RESPONSE_IMG, strings[8]);
                    values.put(REQ_IMG, strings[4]);
                    values.put(STATUS, strings[5]);
                    values.put(STATUS_ARABIC, strings[11]);
                    values.put(CUST_ID, strings[6]);
                    values.put(RES_REMARK, strings[7]);
                    values.put(UPLOAD_STATUS, "Y");
                    String date = "";
                    DateTimeModel model1 = new DateTimeModel();
                    model1.setValue(strings[9]);
                    model1.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2);
                    model1.setToFormat(DateTimeModel.DD_MMM_YY_HH_MM);
                    String dateTime = DateTimeUtils.parseTwoDateFormats(model1);
                    values.put(CREATED_DATE,dateTime);
                    String[] dateTimeParts = dateTime.split("\\|");
                    date = dateTimeParts[0].trim();
                    values.put(DATE,date);
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(strings[9]);
                    model2.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2);
                    model2.setToFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
                    String dateTime1 = DateTimeUtils.parseTwoDateFormats(model2);
                    values.put(CREATED_DATE_TIME,dateTime1);
                    db.insert(TABLE_NEW_REQUEST, null, values);
                    saveDoneResponse(strings,db);
                }
                else{
                    values.put(STATUS, strings[5]);
                    values.put(RES_REMARK, strings[7]);
                    values.put(RESPONSE_IMG, strings[8]);
                    values.put(REQ_IMG, strings[4]);
                    values.put(REQ_RESPONSE_TYPE, strings[3]);
                    db.update(TABLE_NEW_REQUEST,values,REQ_CODE + " = ?",new String[]{strings[0]});
                    saveDoneResponse(strings,db);
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert Request type exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllCustomerRequest(CustomerRequestDataModel model, String HeaderId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(CUST_ID, model.getCustId());
            values.put(TYPE_ID, model.getReq_ID());
            values.put(REQ_CODE, HeaderId);
            values.put(REMARK, model.getRemark());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(REQ_TRANS_ID, model.getReqTransID());
            //  values.put(FLAG, model.getFlag());
            values.put(UPLOAD_STATUS, "N");
            String currentLanguage = Locale.getDefault().getLanguage();
            if (currentLanguage.equals("ar")) {
                values.put(STATUS, "مفتوح");
            } else {
                values.put(STATUS, "Open");
            }
//            values.put(STATUS, "Open");
            String date_time_string= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY) ;
            String date = "";
            String[] dateTimeParts = date_time_string.split("\\|");
            date = dateTimeParts[0].trim();
            values.put(DATE,date);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YY_HH_MM));
            values.put(DATE, date);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));


            db.insert(TABLE_NEW_REQUEST, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDatacusVisit(String cusID,String tranID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND transaction_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setStatusArabic(cursor.getString(cursor.getColumnIndex(STATUS_ARABIC)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setReq_responseArabic(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE_AR)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderData(String cusID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setStatusArabic(cursor.getString(cursor.getColumnIndex(STATUS_ARABIC)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setReq_responseArabic(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE_AR)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataOutsideCustomer() {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDateCusVisit(String cusID,String date,String tranID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Date = ? AND transaction_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,date,tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setStatusArabic(cursor.getString(cursor.getColumnIndex(STATUS_ARABIC)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setReq_responseArabic(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE_AR)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDate(String cusID,String date) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Date = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,date});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setStatusArabic(cursor.getString(cursor.getColumnIndex(STATUS_ARABIC)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setReq_responseArabic(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE_AR)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDateOutsideCus(String date) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Date = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{date});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByReqIDCusVisit(String cusID,String Date,String transID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Req_ID = ? AND transaction_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,Date,transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByReqID(String cusID,String Date) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Req_ID = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,Date});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByReqIDOutsideCus(String Date) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Req_ID = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Date});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDateAndReqIDCusVisit(String cusID,String date,String type,String transID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Date = ? AND Req_ID = ? AND transaction_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,date,type,transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDateAndReqID(String cusID,String date,String type) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE cust_id = ? AND Date = ? AND Req_ID = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,date,type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataByDateAndReqIDOutsideCus(String date,String type) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Date = ? AND Req_ID = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{date,type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getAllDateData(String cusID) {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT DISTINCT DATE FROM tb_New_Request_Table WHERE cust_id = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();

                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CustomerRequestDataModel> getCusRequestDataNotUpload() {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + UPLOAD_STATUS + " = ?" + " AND "  +STATUS + " != ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","C"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel list = new CustomerRequestDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                list.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                //innerjoin    list.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setReqTransID(cursor.getString(cursor.getColumnIndex(REQ_TRANS_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerRequestDataModel> getClosedCusRequestDataNotUpload() {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + UPLOAD_STATUS + " = ?" + " AND "  +STATUS + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","C"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel list = new CustomerRequestDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                list.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                //innerjoin    list.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int updateCusRequestDetailUploadStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS, "Y");
        // updating row
        status = db.update(
                TABLE_NEW_REQUEST,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }


    public static ArrayList<CustomerRequestDataModel> getSingleUserData(String reqId) {

        ArrayList<CustomerRequestDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE "
                + REQ_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();

                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                data.setResponse_Remark(cursor.getString(cursor.getColumnIndex(RES_REMARK)));
                data.setRequest_Response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
//innerjoin                data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<CaptureImageMerchandizingDataModel> getAllReqCode(String cusID) {
        ArrayList<CaptureImageMerchandizingDataModel> model = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();

                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static void saveDoneResponse(String[] strings, SQLiteDatabase db) {
        if (strings[8] != null) {
            if (strings[8].length() > 0) {
                List<String> img = Arrays.asList(strings[8].split("\\s*,\\s*"));
                db.delete("tb_Image_New_Request","Req_Code = ? AND flag = 'RES'", new String[]{strings[0]});
                for (int i = 0; i < img.size() ; i++) {

                    ContentValues imageValues = new ContentValues();
                    imageValues.put("Req_Code",strings[0]);
                    imageValues.put("image_url",img.get(i));
                    imageValues.put("is_image_upload_status", "Y");
                    imageValues.put("flag","RES");
                    db.insert("tb_Image_New_Request", null, imageValues);

                }
            }
        }
        if (strings[4] != null) {
            if (strings[4].length() > 0) {
                List<String> img = Arrays.asList(strings[4].split("\\s*,\\s*"));
                db.delete("tb_Image_New_Request","Req_Code = ? AND flag = 'REQ'", new String[]{strings[0]});
                for (int i = 0; i < img.size() ; i++) {
                    ContentValues imageValues = new ContentValues();
                    imageValues.put("Req_Code",strings[0]);
                    imageValues.put("image_url",img.get(i));
                    imageValues.put("is_image_upload_status", "Y");
                    imageValues.put("flag","REQ");
                    db.insert("tb_Image_New_Request", null, imageValues);

                }
            }
        }
    }

    public static long IsIdExits( String reqCode,  SQLiteDatabase db) {

        long isIdExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST  + " WHERE " + REQ_CODE + " = ? " ;
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isIdExits;
    }

    public static void updateStatus(String status,String pkey){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,status);
        db.update(TABLE_NEW_REQUEST,values,REQ_CODE +" = ?",new String[]{pkey});
        db.close();
    }
    public static void updateUploadStatus(String status,String pkey){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS,status);
        db.update(TABLE_NEW_REQUEST,values,REQ_CODE +" = ?",new String[]{pkey});
        db.close();
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_NEW_REQUEST);
    }
    public static float getCusRequestCount(String transId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_REQUEST + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transId});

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

    public static float getCusRequestCountClosed() {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_REQUEST + " WHERE " + UPLOAD_STATUS + " = ?" + " AND "  +STATUS + " = ?" ;


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{"N","C"});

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


    public static boolean CheckIsDataAlreadyInDBorNot(String transId) {

        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + TRANSACTION_ID +
                " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataForAhHome() {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static int getcusRequestCount(){
        int count = 0;

        String sumQuery = "select count(id) TOTAL from  tb_New_Request_Table WHERE Status In ('Open','Responded')";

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

    public static int getCountCustomer(String date,String cus) {
        int count = 0;
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT count(id) TOTAL  FROM tb_New_Request_Table WHERE Date = ? AND CUST_ID = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{date,cus});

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
    public static int getCount(String date) {
        int count = 0;
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT count(id) TOTAL  FROM tb_New_Request_Table WHERE Date = ? AND Status In ('Open','Responded') order by CreatedDateTime desc";
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{date});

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
    public static ArrayList<CustomerRequestDataModel> getAllCustomerRequestHeaderDataKPI() {
        ArrayList<CustomerRequestDataModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        String selectQuery =   " SELECT * FROM tb_New_Request_Table WHERE Status In ('Open','Responded') order by CreatedDateTime desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerRequestDataModel data = new CustomerRequestDataModel();
                data.setReq_ID(cursor.getString(cursor.getColumnIndex(TYPE_ID)));
                //innerjoin tables      data.setReq_Name(cursor.getString(cursor.getColumnIndex(REQ_NAME)));
                data.setReq_code(cursor.getString(cursor.getColumnIndex(REQ_CODE)));
                data.setStaus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setReq_response(cursor.getString(cursor.getColumnIndex(REQ_RESPONSE_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static boolean IsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + TRANSACTION_ID +
                " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }


}
