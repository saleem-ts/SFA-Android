package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDetailsDataModel;

import java.util.ArrayList;


public class CustomerCoolerSurveyDetailsTableAdapter {
    private static final String TAG = "DBCustomerCoolerSurveyDetailsAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_COOLER_SURVEY_DETAILS = "tb_Customer_cooler_survey_details";

    //Columns

    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CLM_ID = "clm_id";
    private static final String CLT_ID = "clt_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String QUESTIONID = "question_ID";
    private static final String QUESTION = "question";
    private static final String QTYPE = "qtype";
    private static final String QORDER = "qorder";
    private static final String ANSWERID = "answer_ID";
    private static final String ANSWER = "answer";
    private static final String AORDER = "aorder";
    private static final String ANSWERVALUE = "answervalue";
    private static final String REMARK = "remark";
    private static final String IS_UPLOAD = "is_upload";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_CUSTOMER_COOLER_SURVEY_DETAILS_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS

            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CLM_ID + " TEXT NOT NULL,"
            + CLT_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT,"
            + DPH_ID + " TEXT,"
            + CUST_ID + " TEXT NOT NULL,"
            + QUESTIONID + " TEXT ,"
            + QUESTION + " TEXT ,"
            + QTYPE + " TEXT ,"
            + QORDER + " TEXT ,"
            + ANSWERID + " TEXT,"
            + ANSWER + " TEXT,"
            + AORDER + " TEXT,"
            + ANSWERVALUE + " TEXT ,"
            + REMARK + " TEXT,"
            + IS_UPLOAD + " TEXT,"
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
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_COOLER_SURVEY_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSurvey(CustomerCoolerSurveyDetailsDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(CUST_ID, model.getCusId());
            values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(CLM_ID, model.getClmID());
            values.put(CLT_ID, model.getCltID());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(QUESTIONID, model.getQuestion_ID());
            values.put(QUESTION, model.getQuestion());
            values.put(QTYPE, model.getQtype());
            values.put(ANSWERID, model.getAnswer_ID());
            values.put(ANSWERVALUE, model.getAnswervalue());
            values.put(REMARK, model.getRemark());
            values.put(IS_UPLOAD, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
           long d =  db.insert(TABLE_CUSTOMER_COOLER_SURVEY_DETAILS, null, values);
            Log.d("Insert Survey", "Row ID: " + d);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllSurvey exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static void deleteOneRecord(String transId,String clmID) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_CUSTOMER_COOLER_SURVEY_DETAILS, TRANSACTION_ID + " = ? AND " + CLM_ID + " = ?",
//                new String[]{transId,clmID});
//
//        db.close();
//
//    }

    public static void deleteOneRecord(String transId,String custID,String clmID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_COOLER_SURVEY_DETAILS,TRANSACTION_ID + " = ? " + "AND " + CUST_ID + " = ? AND " + CLM_ID + " = ?",
                new String[]{transId, custID,clmID});

        db.close();

    }
    public  static boolean IsSurveyData(String transactionID,String clmID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ? AND " + CLM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,clmID});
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

    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getSurveyDetailsData(String transactionID,String qid,String clmID) {

        ArrayList<CustomerCoolerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID
                + " = ? AND " + QUESTIONID +" = ? AND " + CLM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,qid,clmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDetailsDataModel data = new CustomerCoolerSurveyDetailsDataModel();
                data.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                data.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));

                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getCoolerSurveyDetailValue(String transactionId) {
        ArrayList<CustomerCoolerSurveyDetailsDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDetailsDataModel list = new CustomerCoolerSurveyDetailsDataModel();
                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                list.setQtype(cursor.getString(cursor.getColumnIndex(QTYPE)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getCoolerSurveyDetailValueNotUpload() {
        ArrayList<CustomerCoolerSurveyDetailsDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + IS_UPLOAD + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDetailsDataModel list = new CustomerCoolerSurveyDetailsDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
                list.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                list.setQtype(cursor.getString(cursor.getColumnIndex(QTYPE)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


//    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getCoolerSurveyDetailValue(String transactionId) {
//        ArrayList<CustomerCoolerSurveyDetailsDataModel> model = new ArrayList<>();
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerCoolerSurveyDetailsDataModel list = new CustomerCoolerSurveyDetailsDataModel();
//                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
//                list.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
//                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
//                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
//                model.add(list);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//
//    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getCoolerSurveyDetailValueNotUpload() {
//        ArrayList<CustomerCoolerSurveyDetailsDataModel> model = new ArrayList<>();
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + IS_UPLOAD + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerCoolerSurveyDetailsDataModel list = new CustomerCoolerSurveyDetailsDataModel();
//                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
//                list.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
//                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
//                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
//                list.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                list.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
//
//                model.add(list);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//
//    public static int updateCoolerSurveyDetailUploadStatus(String id) {
//        int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(IS_UPLOAD,"Y");
//        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//        values.put(MODIFIED_BY, LoginSharedPref.getUserId());
//        // updating row
//        status = db.update(
//                TABLE_CUSTOMER_COOLER_SURVEY_DETAILS,
//                values,
//                ID + " = ? ",
//                new String[]{id});
//        db.close();
//        return status;
//    }
//    public static ArrayList<CaptureImageCompetitorDataModel> getAllImgDataNotUploaded() {
//
//        ArrayList<CaptureImageCompetitorDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE_COMPETITOR + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageCompetitorDataModel data = new CaptureImageCompetitorDataModel();
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//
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
//    public static void updateUploadStatus(String uploadStatus,String url,int id){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
//            values.put(IMAGE_URL,url);
//            db.update(TABLE_CAPTUREIMAGE_COMPETITOR,values,ID + " = "+ id,null);
//            db.setTransactionSuccessful();
//
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
//
//
//    public static ArrayList<CaptureImageCompetitorDataModel> getImgUrl(String id) {
//
//        ArrayList<CaptureImageCompetitorDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE_COMPETITOR + " WHERE " + COMPETITOR_ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageCompetitorDataModel data = new CaptureImageCompetitorDataModel();
//                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
//                imageCaptureList.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }


    public static ArrayList<CustomerCoolerSurveyDetailsDataModel> getSurveyDetailsDataForAhHome(String qid,String clmID) {

        ArrayList<CustomerCoolerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE "  + QUESTIONID +" = ? AND " + CLM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{qid,clmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDetailsDataModel data = new CustomerCoolerSurveyDetailsDataModel();
                data.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                data.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));

                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static float getAssetCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_COOLER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";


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
