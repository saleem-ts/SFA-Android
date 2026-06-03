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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;

import java.util.ArrayList;


public class CustomerSurveyDetailsTableAdapter {
    private static final String TAG = "DBCustomerSurveyDetailsAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_SURVEY_DETAILS = "tb_Customer_survey_details";

    //Columns
    private static final String ID = "id";
    private static final String HEADERID = "headerid";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String SRM_ID = "srm_id";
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
    private static final String SURVEY_NUMBER = "SurveyNumber";

    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_DETAILS_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_SURVEY_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADERID + " INTEGER NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT,"
            + DPH_ID + " TEXT ,"
            + CUST_ID + " TEXT NOT NULL,"
            + SRM_ID + " TEXT NOT NULL,"
            + QUESTIONID + " TEXT ,"
            + QUESTION + " TEXT ,"
            + QTYPE + " TEXT ,"
            + QORDER + " TEXT ,"
            + ANSWERID + " TEXT ,"
            + ANSWER + " TEXT ,"
            + AORDER + " TEXT ,"
            + ANSWERVALUE + " TEXT ,"
            + REMARK + " TEXT,"
            + IS_UPLOAD + " TEXT,"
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
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_SURVEY_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_SURVEY_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_SURVEY_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSurvey(CustomerSurveyDetailsDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(HEADERID, model.getHeaderID());
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(CUST_ID, model.getCusId());
            values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(SRM_ID, model.getSrm_ID());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(QUESTIONID, model.getQuestion_ID());
            values.put(QUESTION, model.getQuestion());
            values.put(QTYPE, model.getQtype());
            values.put(QORDER, model.getQorder());
            values.put(ANSWERID, model.getAnswer_ID());
            values.put(ANSWER, model.getAnswer());
            //values.put(AORDER, model.getAorder());
            values.put(ANSWERVALUE, model.getAnswervalue());
            values.put(REMARK, model.getRemark());
            values.put(IS_UPLOAD, "N");
            values.put(SURVEY_NUMBER, model.getSurveyNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_CUSTOMER_SURVEY_DETAILS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteOneRecord(String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_SURVEY_DETAILS, TRANSACTION_ID + " = ? ",
                new String[]{transId});

        db.close();

    }


    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailValue(String transactionId) {
        ArrayList<CustomerSurveyDetailsDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel list = new CustomerSurveyDetailsDataModel();
                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
                list.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailValueNotUpload(String headeid) {
        ArrayList<CustomerSurveyDetailsDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE " + HEADERID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headeid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel list = new CustomerSurveyDetailsDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setQuestion_ID(cursor.getString(cursor.getColumnIndex(QUESTIONID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setQtype(cursor.getString(cursor.getColumnIndex(QTYPE)));
                list.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                list.setHeaderID(cursor.getInt(cursor.getColumnIndex(HEADERID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
                list.setSurveyNumber(cursor.getString(cursor.getColumnIndex(SURVEY_NUMBER)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int updateSurveyDetailUploadStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD,"Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_SURVEY_DETAILS,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

    public  static boolean IsSurveyData(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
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
    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailsData(String transactionID,String qid,String srmID) {

        ArrayList<CustomerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE " + TRANSACTION_ID + " = ? AND " + SRM_ID + " = ? AND "+ QUESTIONID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,srmID,qid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel data = new CustomerSurveyDetailsDataModel();
                data.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWERVALUE)));
                data.setAnswer_ID(cursor.getString(cursor.getColumnIndex(ANSWERID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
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

        db.delete(TABLE_CUSTOMER_SURVEY_DETAILS,TRANSACTION_ID + " = ? " + "AND " + CUST_ID + " = ? " + "AND " + HEADERID + " = ? ",
                new String[]{transId, custID,ID});

        db.close();

    }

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


    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailsDataForAhHome(String qid,String srmID) {

        ArrayList<CustomerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE "  + SRM_ID + " = ? AND "+ QUESTIONID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmID,qid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel data = new CustomerSurveyDetailsDataModel();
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
    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailForAhHome(String qid,String srmID,String headerId) {

        ArrayList<CustomerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_DETAILS + " WHERE "  + SRM_ID + " = ? AND "+ QUESTIONID +" = ? AND "+ HEADERID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmID,qid,headerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel data = new CustomerSurveyDetailsDataModel();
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

}
