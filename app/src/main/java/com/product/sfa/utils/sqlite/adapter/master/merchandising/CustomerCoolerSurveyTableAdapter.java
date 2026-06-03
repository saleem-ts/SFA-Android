package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDataModel;

import java.util.ArrayList;

public class CustomerCoolerSurveyTableAdapter {
    private static final String TAG = "DBCustomerCoolerSurveyAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_COOLER_SURVEY = "tb_customer_cooler_survey";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String CLT_ID = "clt_ID";
    private static final String QID = "QID";
    private static final String QUESTION = "Question";
    private static final String COMMENTS = "Comments";
    private static final String QORDER = "QOrder";
    private static final String QTYPE = "QType";
    private static final String ISMANDATORY = "IsMandatory";
    private static final String ANSWER = "Answer";
    private static final String AORDER = "AOrder";
    private static final String ISANSWER = "IsAnswer";
    private static final String AID = "aID";
    private static final String CQM_ARABIC_QUESTION = "cqm_ArabicQuestion";
    private static final String CQD_ARABIC_ANSWER = "cqd_ArabicAnswer";


    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_COOLER_SURVEY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + CLT_ID + " TEXT,"
            + QID + " TEXT,"
            + QUESTION + " TEXT,"
            + COMMENTS + " TEXT,"
            + QORDER + " TEXT,"
            + QTYPE + " TEXT,"
            + ISMANDATORY + " TEXT,"
            + ANSWER + " TEXT,"
            + AORDER + " TEXT,"
            + ISANSWER + " TEXT,"
            + AID + " TEXT,"
            + CQM_ARABIC_QUESTION + " TEXT,"
            + CQD_ARABIC_ANSWER + " TEXT"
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
        db.execSQL(CREATE_CUSTOMER_SURVEY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_COOLER_SURVEY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_COOLER_SURVEY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCustomerCoolerSurvey(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_COOLER_SURVEY, null, null);
            //  db.execSQL("DELETE FROM "+ TABLE_CUSTOMER);
            for (String[] strings : response) {

                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(CLT_ID, strings[1]);
                values.put(QID, strings[2]);
                values.put(QUESTION, strings[3]);
                values.put(COMMENTS, strings[4]);
                values.put(QORDER, strings[5]);
                values.put(QTYPE, strings[6]);
                values.put(ISMANDATORY, strings[7]);
                values.put(ANSWER, strings[8]);
                values.put(AORDER, strings[9]);
                values.put(ISANSWER, strings[10]);
                values.put(AID, strings[11]);
                values.put(CQM_ARABIC_QUESTION, strings[12]);
                values.put(CQD_ARABIC_ANSWER, strings[13]);
                db.insert(TABLE_CUSTOMER_COOLER_SURVEY, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerCoolerSurveyDataModel> getSurveyQuestions(String customerId, String cltID) {
        ArrayList<CustomerCoolerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
       // String selectQuery1 = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + CUS_ID + " = ? AND " + CLT_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QID + "," + QUESTION + "," + CQM_ARABIC_QUESTION + "," + COMMENTS + "," +
                CUS_ID + "," + CLT_ID + "," + QORDER + "," + QTYPE + "," + ISMANDATORY + " FROM "
                + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + CUS_ID + " = ? AND " + CLT_ID + " = ?   order by cast(" +QID+ " as INTEGER) Asc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId, cltID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDataModel list = new CustomerCoolerSurveyDataModel();
                list.setQID(cursor.getString(cursor.getColumnIndex(QID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setClt_ID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQOrder(cursor.getString(cursor.getColumnIndex(QORDER)));
                list.setQType(cursor.getString(cursor.getColumnIndex(QTYPE)));
                list.setIsMandatory(cursor.getString(cursor.getColumnIndex(ISMANDATORY)));
                list.setQuestionArabic(cursor.getString(cursor.getColumnIndex(CQM_ARABIC_QUESTION)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


//    public static ArrayList<CustomerCoolerSurveyDataModel> getSurveyAnswer(String Qid,String customerId,String cltID) {
//        ArrayList<CustomerCoolerSurveyDataModel> model = new ArrayList<>();
//
//        // Select All Query
//         String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + QID + " = ? AND " + CUS_ID + " = ? AND " + CLT_ID + " = ? " + "order by cast(" + AORDER + " as INTEGER) Asc";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,customerId,cltID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerCoolerSurveyDataModel list = new CustomerCoolerSurveyDataModel();
//                list.setQID(cursor.getString(cursor.getColumnIndex(QID)));
//                list.setId(cursor.getString(cursor.getColumnIndex(ID)));
//                list.setAnswer(cursor.getString(cursor.getColumnIndex(ANSWER)));
//                list.setAOrder(cursor.getString(cursor.getColumnIndex(AORDER)));
//                list.setIsAnswer(cursor.getString(cursor.getColumnIndex(ISANSWER)));
//                list.setaID(cursor.getString(cursor.getColumnIndex(AID)));
//                list.setAnswerArabic(cursor.getString(cursor.getColumnIndex(CQD_ARABIC_ANSWER)));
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
public static ArrayList<CustomerCoolerSurveyDataModel> getSurveyAnswer(String Qid,String customerId,String cltID) {
    ArrayList<CustomerCoolerSurveyDataModel> model = new ArrayList<>();
    // Select All Query
    String selectQuery = "SELECT DISTINCT " + ANSWER + ", " + CQD_ARABIC_ANSWER + ", " + AID +" FROM " + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + QID + " = ? AND " + CUS_ID + " = ? AND " + CLT_ID + " = ? " + "order by cast(" + AORDER + " as INTEGER) Asc";
    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,customerId,cltID});
    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            CustomerCoolerSurveyDataModel list = new CustomerCoolerSurveyDataModel();
            list.setAnswer(cursor.getString(0));
            list.setAnswerArabic(cursor.getString(1));
            list.setaID(cursor.getString(2));
            model.add(list);
            cursor.moveToNext();
        }
        cursor.close();
    }
    db.close();
    return model;
}


    /*
    public static void deleteOneRecord(String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_SURVEY, TRANSACTION_ID + " = ? ",
                new String[]{transId});

        db.close();

    }


    public static ArrayList<SurveyDataModel> getSurveyValue(String transactionId) {
        ArrayList<SurveyDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurveyDataModel list = new SurveyDataModel();
                list.setVisibility_change(cursor.getString(cursor.getColumnIndex(VISIBILITY_CHANGE)));
                list.setVisibility_change_comment(cursor.getString(cursor.getColumnIndex(VISIBILITY_CHANGE_COMMENT)));
                list.setAr_collection(cursor.getString(cursor.getColumnIndex(AR_COLLECTION)));
                list.setExpiry(cursor.getString(cursor.getColumnIndex(EXPIRY)));
                list.setDamage(cursor.getString(cursor.getColumnIndex(DAMAGE)));
                list.setOther_value(cursor.getString(cursor.getColumnIndex(OTHER_VALUES)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SurveyDataModel> getSurveyValueNotUpload() {
        ArrayList<SurveyDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + IS_UPLOAD + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurveyDataModel list = new SurveyDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setVisibility_change(cursor.getString(cursor.getColumnIndex(VISIBILITY_CHANGE)));
                list.setVisibility_change_comment(cursor.getString(cursor.getColumnIndex(VISIBILITY_CHANGE_COMMENT)));
                list.setAr_collection(cursor.getString(cursor.getColumnIndex(AR_COLLECTION)));
                list.setExpiry(cursor.getString(cursor.getColumnIndex(EXPIRY)));
                list.setDamage(cursor.getString(cursor.getColumnIndex(DAMAGE)));
                list.setOther_value(cursor.getString(cursor.getColumnIndex(OTHER_VALUES)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setDphID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                list.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int updateSurveyUploadStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD,"Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUserId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_SURVEY,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

     */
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

    public static ArrayList<CustomerCoolerSurveyDataModel> getSurveyQuestionsForAhHome( String cltID) {
        ArrayList<CustomerCoolerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        // String selectQuery1 = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + CUS_ID + " = ? AND " + CLT_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QID + "," + QUESTION + "," + CQM_ARABIC_QUESTION + "," + COMMENTS + "," + CLT_ID + "," + QORDER + "," + QTYPE + "," + ISMANDATORY + " FROM "
                + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + CLT_ID + " = ?   order by cast(" +QID+ " as INTEGER) Asc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ cltID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDataModel list = new CustomerCoolerSurveyDataModel();
                list.setQID(cursor.getString(cursor.getColumnIndex(QID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setClt_ID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQOrder(cursor.getString(cursor.getColumnIndex(QORDER)));
                list.setQType(cursor.getString(cursor.getColumnIndex(QTYPE)));
                list.setIsMandatory(cursor.getString(cursor.getColumnIndex(ISMANDATORY)));
                list.setQuestionArabic(cursor.getString(cursor.getColumnIndex(CQM_ARABIC_QUESTION)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerCoolerSurveyDataModel> getSurveyAnswerForAhHome(String Qid,String cltID) {
        ArrayList<CustomerCoolerSurveyDataModel> model = new ArrayList<>();
         // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLER_SURVEY + " WHERE " + QID + " = ?  AND " + CLT_ID + " = ? "  + " group by cus_ID " +   "order by cast(" + AORDER + " as INTEGER) Asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,cltID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolerSurveyDataModel list = new CustomerCoolerSurveyDataModel();
                list.setQID(cursor.getString(cursor.getColumnIndex(QID)));
                list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setAnswer(cursor.getString(cursor.getColumnIndex(ANSWER)));
                list.setAOrder(cursor.getString(cursor.getColumnIndex(AORDER)));
                list.setIsAnswer(cursor.getString(cursor.getColumnIndex(ISANSWER)));
                list.setaID(cursor.getString(cursor.getColumnIndex(AID)));
                list.setAnswerArabic(cursor.getString(cursor.getColumnIndex(CQD_ARABIC_ANSWER)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
