package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandisingothers.survey.SurveyHeaderArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;

import java.util.ArrayList;

public class CustomerSurveyTableAdapter {
    private static final String TAG = "DBCustomerSurveyAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_SURVEY = "tb_customer_survey";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String SRM_ID = "srm_ID";
    private static final String QSM_ID = "qsm_ID";
    private static final String QUESTION = "Question";
    private static final String QUESTION_ARABIC= "qsm_ArabicQuestion";
    private static final String COMMENTS = "Comments";
    private static final String ANSWER = "Answer";
    private static final String ANSWER_ARABIC = "qsq_ArabicAnswer";
    private static final String ANSWERORDER = "AnswerOrder";
    private static final String TYPEID = "TypeID";
    private static final String MANDQUESTION = "MandQuestion";
    private static final String QUESTIONORDER = "QuestionOrder";
    private static final String ISANSWER = "IsAnswer";
    private static final String AID = "aID";
    private static final String SRM_NAME = "srm_Name";
    private static final String SRM_NAME_ARABIC = "srm_ArabicName";
    private static final String CRS_MAND_COLUMNS = "crs_MandColumns";
    private static final String COMMAND_QUESTION = "cmdQstn";
    private static final String SRM_NUMBER = "srm_Number";


    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_SURVEY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + SRM_ID + " TEXT,"
            + SRM_NAME + " TEXT,"
            + SRM_NAME_ARABIC + " TEXT,"
            + QSM_ID + " TEXT,"
            + QUESTION + " TEXT,"
            + QUESTION_ARABIC + " TEXT,"
            + COMMENTS + " TEXT,"
            + ANSWER + " TEXT,"
            + ANSWER_ARABIC + " TEXT,"
            + ANSWERORDER + " TEXT,"
            + TYPEID + " TEXT,"
            + MANDQUESTION + " TEXT,"
            + CRS_MAND_COLUMNS + " TEXT,"
            + QUESTIONORDER + " TEXT,"
            + ISANSWER + " TEXT,"
            + AID + " TEXT,"
            + COMMAND_QUESTION + " TEXT,"
            + SRM_NUMBER + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_SURVEY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_SURVEY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCustomerSurvey(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_SURVEY,null,null);
            //  db.execSQL("DELETE FROM "+ TABLE_CUSTOMER);
            for (String[] strings : response) {

                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(SRM_ID, strings[1]);
                values.put(QSM_ID, strings[2]);
                values.put(QUESTION, strings[3]);
                values.put(QUESTION_ARABIC, strings[4]);
                values.put(COMMENTS, strings[5]);
                values.put(ANSWER, strings[6]);
                values.put(ANSWER_ARABIC, strings[7]);
                values.put(ANSWERORDER, strings[8]);
                values.put(TYPEID, strings[9]);
                values.put(MANDQUESTION, strings[10]);
                values.put(QUESTIONORDER, strings[11]);
                values.put(ISANSWER, strings[12]);
                values.put(AID, strings[13]);
                values.put(SRM_NAME, strings[14]);
                values.put(SRM_NAME_ARABIC, strings[15]);
                values.put(CRS_MAND_COLUMNS, strings[16]);
                values.put(COMMAND_QUESTION, strings[17]);
                values.put(SRM_NUMBER, strings[18]);

                db.insert(TABLE_CUSTOMER_SURVEY, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerSurveyDataModel> getSurveyQuestions(String customerId,String srm_id) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        //String selectQuery = "SELECT distinct QSM_ID,QUESTION  FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QSM_ID + "," + QUESTION +  " ,"+QUESTION_ARABIC+"," + COMMENTS + "," +
                CUS_ID + "," + SRM_ID  + "," + QUESTIONORDER + "," + TYPEID + "," + MANDQUESTION + " ,"+COMMAND_QUESTION+" FROM "
                + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ? AND " + SRM_ID + "= ? order by cast(" +QUESTIONORDER+ " as INTEGER) Asc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,srm_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QSM_ID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setQuestion_Arabic(cursor.getString(cursor.getColumnIndex(QUESTION_ARABIC)));
                //list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQuestionOrder(cursor.getString(cursor.getColumnIndex(QUESTIONORDER)));
                list.setTypeID(cursor.getString(cursor.getColumnIndex(TYPEID)));
                list.setMandQuestion(cursor.getString(cursor.getColumnIndex(MANDQUESTION)));
                list.setCmdQstn(cursor.getString(cursor.getColumnIndex(COMMAND_QUESTION)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerSurveyDataModel> getSurveyQuestions(String customerId) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        //String selectQuery = "SELECT distinct QSM_ID,QUESTION  FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QSM_ID + "," + QUESTION + ","+QUESTION_ARABIC+"," + COMMENTS + "," +
                CUS_ID + "," + SRM_ID  + "," + QUESTIONORDER + "," + TYPEID + "," + MANDQUESTION + " FROM "
                + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ? order by cast(" +QUESTIONORDER+ " as INTEGER) Asc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QSM_ID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setQuestion_Arabic(cursor.getString(cursor.getColumnIndex(QUESTION_ARABIC)));
                //list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQuestionOrder(cursor.getString(cursor.getColumnIndex(QUESTIONORDER)));
                list.setTypeID(cursor.getString(cursor.getColumnIndex(TYPEID)));
                list.setMandQuestion(cursor.getString(cursor.getColumnIndex(MANDQUESTION)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerSurveyDataModel> getSurveyAnswer(String Qid,String srmID,String customerID) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + QSM_ID + " = ? AND " + SRM_ID  +  " = ? AND " +
                CUS_ID + " = ? order by cast( " + ANSWERORDER + " as INTEGER) Asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,srmID,customerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QSM_ID)));
                list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setAnswer(cursor.getString(cursor.getColumnIndex(ANSWER)));
                list.setAnswer_Arabic(cursor.getString(cursor.getColumnIndex(ANSWER_ARABIC)));
                list.setAnswerOrder(cursor.getString(cursor.getColumnIndex(ANSWERORDER)));
                list.setIsAnswer(cursor.getString(cursor.getColumnIndex(ISANSWER)));
                list.setaID(cursor.getString(cursor.getColumnIndex(AID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public  static boolean IsCustomerSurveyData(String custID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{custID});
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


    public static ArrayList<CustomerSurveyDataModel> getSurveyheaderDetails(String customerId) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
//        String selectQuery = "SELECT DISTINCT " + SRM_ID + "," + SRM_NAME +  " FROM "
//                + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";

        String selectQuery = "SELECT DISTINCT srm_id,srm_Name,srm_ArabicName,crs_MandColumns FROM tb_customer_survey WHERE cus_ID = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex(SRM_NAME)));
                list.setCrs_MandColumns(cursor.getString(cursor.getColumnIndex(CRS_MAND_COLUMNS)));
                list.setSrm_Name_arabic(cursor.getString(cursor.getColumnIndex(SRM_NAME_ARABIC)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyDataModel> getMandSurveyheaderDetails(String customerId) {

        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT srm_id FROM tb_customer_survey WHERE cus_ID = ? AND crs_MandColumns = ?"  ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerSurveyDataModel> getSurveyHeaderId(String customerId) {

        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT srm_id FROM tb_customer_survey WHERE cus_ID = ? "  ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerSurveyDataModel> getSurveyheaderHistoryDetails(String transactionId) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
//        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_ID,S.srm_ID,S.srm_Name,H.created_date FROM tb_customer_survey S inner join tb_Customer_survey_header H " +
//                "ON S.srm_ID = H.srm_id Where H.transaction_id = ? ";
        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_ID,S.srm_ID,S.srm_Name,H.created_date FROM  tb_Customer_survey_header H " +
                "inner join tb_customer_survey S  ON S.srm_ID = H.srm_id and s.cus_id=H.cust_id " +
                "inner join tb_customer c on c.customer_id=S.cus_ID" +
                " Where H.transaction_id = ?   ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex(SRM_NAME)));
                list.setCreateDate(cursor.getString(cursor.getColumnIndex("created_date")));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));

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
    public static String getSingleSrmId(String customerId) {

        String SrmID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SrmID = cursor.getString(cursor.getColumnIndex(SRM_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SrmID;
    }


    public static String getSingleSurveyName(String srmID) {
        String SurvyName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + SRM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurvyName = cursor.getString(cursor.getColumnIndex(SRM_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SurvyName;
    }
    public static String getSingleSurveyNameArabic(String srmID) {
        String SurvyName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + SRM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurvyName = cursor.getString(cursor.getColumnIndex(SRM_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SurvyName;
    }

    public static ArrayList<CustomerSurveyDataModel> getSurveyheaderHistoryDetailsForAhHome() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
//        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_id,S.srm_ID,S.srm_Name,H.created_date FROM  tb_Customer_survey_header H inner join tb_customer_survey S  ON S.srm_ID = H.srm_id and s.cus_id=H.cust_id " +
//                               "inner join tb_customer c on c.customer_id=S.cus_id  ";
        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_ID,S.srm_ID,S.srm_Name,H.created_date FROM  tb_Customer_survey_header H inner join tb_customer_survey S  ON S.srm_ID = H.srm_id and s.cus_id=H.cust_id " +
                "inner join tb_customer c on c.customer_id=S.cus_ID  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex(SRM_NAME)));
                list.setCreateDate(cursor.getString(cursor.getColumnIndex("created_date")));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyDataModel> getSurveyheaderActionHistoryDetailsForAhHome() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
//        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_id,S.srm_ID,S.srm_Name,H.created_date FROM  tb_Customer_survey_header H inner join tb_customer_survey S  ON S.srm_ID = H.srm_id and s.cus_id=H.cust_id " +
//                               "inner join tb_customer c on c.customer_id=S.cus_id  ";
        String selectQuery = "SELECT DISTINCT H.transaction_id, S.cus_ID,S.srm_ID,S.srm_Name,H.created_date FROM  tb_Customer_survey_header H inner join tb_customer_survey S  ON S.srm_ID = H.srm_id and s.cus_id=H.cust_id " +
                "inner join tb_customer c on c.customer_id=S.cus_ID  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex(SRM_NAME)));
                list.setCreateDate(cursor.getString(cursor.getColumnIndex("created_date")));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex("transaction_id")));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyDataModel> getSurveyQuestionsForAhHome(String srm_id) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        //String selectQuery = "SELECT distinct QSM_ID,QUESTION  FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QSM_ID + "," + QUESTION +  " ,"+QUESTION_ARABIC+"," + COMMENTS + ","  + SRM_ID  + "," + QUESTIONORDER + "," + TYPEID + "," + MANDQUESTION + " FROM "
                + TABLE_CUSTOMER_SURVEY + " WHERE "  + SRM_ID + "= ? order by cast(" +QUESTIONORDER+ " as INTEGER) Asc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srm_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QSM_ID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                list.setQuestion_Arabic(cursor.getString(cursor.getColumnIndex(QUESTION_ARABIC)));
                //list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQuestionOrder(cursor.getString(cursor.getColumnIndex(QUESTIONORDER)));
                list.setTypeID(cursor.getString(cursor.getColumnIndex(TYPEID)));
                list.setMandQuestion(cursor.getString(cursor.getColumnIndex(MANDQUESTION)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerSurveyDataModel> getSurveyAnswerForAhHome(String Qid,String srmID) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + QSM_ID + " = ? AND " + SRM_ID  +  " = ?   order by cast( " + ANSWERORDER + " as INTEGER) Asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,srmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QSM_ID)));
                list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setAnswer(cursor.getString(cursor.getColumnIndex(ANSWER)));
                list.setAnswer_Arabic(cursor.getString(cursor.getColumnIndex(ANSWER_ARABIC)));
                list.setAnswerOrder(cursor.getString(cursor.getColumnIndex(ANSWERORDER)));
                list.setIsAnswer(cursor.getString(cursor.getColumnIndex(ISANSWER)));
                list.setaID(cursor.getString(cursor.getColumnIndex(AID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerSurveyDataModel> getSurveyheaderDetailsForAhHome() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();

        // Select All Query
//        String selectQuery = "SELECT DISTINCT " + SRM_ID + "," + SRM_NAME +  " FROM "
//                + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";

        String selectQuery = "SELECT DISTINCT srm_id,srm_Name,srm_ArabicName,crs_MandColumns FROM tb_customer_survey ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex(SRM_NAME)));
                list.setCrs_MandColumns(cursor.getString(cursor.getColumnIndex(CRS_MAND_COLUMNS)));
                list.setSrm_Name_arabic(cursor.getString(cursor.getColumnIndex(SRM_NAME_ARABIC)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SurveyHeaderArrayList> getAllSurvey() {

        ArrayList<SurveyHeaderArrayList> surveyDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT srm_ID,srm_Name,srm_ArabicName from tb_customer_survey ";
        //  String selectQuery = "SELECT DISTINCT a.id,a.brd_ID,a.brd_Name,a.brand_img from tb_Brand a inner join tb_competitorBrand b on  b.com_brd_ID = a.brd_ID ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurveyHeaderArrayList data = new SurveyHeaderArrayList();
                data.setSrmID(cursor.getString(cursor.getColumnIndex("srm_ID")));
                data.setSrm_name(cursor.getString(cursor.getColumnIndex("srm_Name")));
                data.setSrm_name_arabic(cursor.getString(cursor.getColumnIndex("srm_ArabicName")));
                surveyDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return surveyDataModels;
    }
    public static String GetMandValue(String cusID) {
        String val = "0";
        // Select All Query
        String selectQuery = "SELECT DISTINCT crs_MandColumns FROM " + TABLE_CUSTOMER_SURVEY +  " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val = cursor.getString(cursor.getColumnIndex("crs_MandColumns"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return val;
    }
    @SuppressLint("Range")
    public static int GetTotalSurveyCount() {
        int count = 0;

        // Select All Query
//        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_CUSTOMER_SURVEY;
        String selectQuery =
                "SELECT COUNT(*) AS count1 FROM (" +
                        " SELECT cus_ID, srm_ID FROM " + TABLE_CUSTOMER_SURVEY +
                        " GROUP BY cus_ID, srm_ID" +
                        ")";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }
    public static ArrayList<CustomerSurveyDataModel> getUniqueSrmHeaders() {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT srm_ID, srm_Name,cus_ID FROM tb_customer_survey  ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex("srm_ID")));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex("srm_Name")));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerSurveyDataModel> getUniqueSrmHeaders(String customerId) {
        ArrayList<CustomerSurveyDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT srm_ID, srm_Name,cus_ID,srm_Number FROM tb_customer_survey WHERE cus_ID = "+customerId+" ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDataModel list = new CustomerSurveyDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex("srm_ID")));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));
                list.setSrm_Name(cursor.getString(cursor.getColumnIndex("srm_Name")));
                list.setSurveynumber(cursor.getString(cursor.getColumnIndex("srm_Number")));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
