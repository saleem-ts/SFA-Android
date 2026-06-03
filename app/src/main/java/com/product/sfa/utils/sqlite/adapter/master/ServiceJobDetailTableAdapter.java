package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;

import java.util.ArrayList;

public class ServiceJobDetailTableAdapter {

    private static final String TAG = "SalesJobDetailTableAdapter";

    //Table Name
    private static final String TABLE_SALES_JOB_DETAIL = "tb_SalesJobDetailTableAdapter";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String ASSET_ID = "AssetID";
    private static final String ASSET_NAME = "AssetName";
    private static final String QID = "QID";
    private static final String QUESTION = "Question";
    private static final String COMMENTS = "Comments";
    private static final String QORDER = "QOrder";
    private static final String QTYPE = "QType";
    private static final String ISMANDATORY = "IsMandatory";
    private static final String ANSWER = "Answer";
    private static final String AORDER = "AOrder";
    private static final String ISANSWER = "IsAnswer";
    private static final String AID = "AID";
    private static final String TRANSACTIONID = "transactionId";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_CATEGORY_TABLE = "CREATE TABLE " + TABLE_SALES_JOB_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + ASSET_ID + " TEXT,"
            + ASSET_NAME + " TEXT,"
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
            + TRANSACTIONID + " TEXT,"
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

        db.execSQL(CREATE_CATEGORY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_JOB_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_JOB_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SALES_JOB_DETAIL);
    }

    public static void deleteCategoryData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_JOB_DETAIL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertQuestions(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_SALES_JOB_DETAIL,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(ASSET_ID, strings[1]);
                values.put(ASSET_NAME, strings[2]);
                values.put(QID, strings[3]);
                values.put(QUESTION, strings[4]);
                values.put(COMMENTS, strings[5]);
                values.put(QORDER, strings[6]);
                values.put(QTYPE, strings[7]);
                values.put(ISMANDATORY, strings[8]);
                values.put(ANSWER, strings[9]);
                values.put(AORDER, strings[10]);
                values.put(ISANSWER, strings[11]);
                values.put(AID, strings[12]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_SALES_JOB_DETAIL, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<ServiceRequestDetailDataModel> getSurveyQuestions(String customerId, String srm_id) {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();

        // Select All Query
        //String selectQuery = "SELECT distinct QSM_ID,QUESTION  FROM " + TABLE_CUSTOMER_SURVEY + " WHERE " + CUS_ID + " = ?";
        String selectQuery = "SELECT DISTINCT " + QID + "," + QUESTION +  " ," + COMMENTS + "," +
                CUS_ID + "," + ASSET_ID  + "," + QORDER+ "," + QTYPE +  " FROM "
                + TABLE_SALES_JOB_DETAIL + " WHERE " + CUS_ID + " = ? AND " + ASSET_ID + "= ? order by cast(" +QORDER+ " as INTEGER) Asc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,srm_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QID)));
                list.setQuestion(cursor.getString(cursor.getColumnIndex(QUESTION)));
                //list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                list.setComments(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                list.setQuestionOrder(cursor.getString(cursor.getColumnIndex(QORDER)));
                list.setTypeID(cursor.getString(cursor.getColumnIndex(QTYPE)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerSurveyDetailsDataModel> getSurveyDetailsData(String transactionID,String qid,String srmID) {

        ArrayList<CustomerSurveyDetailsDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_SALES_JOB_DETAIL + " WHERE " + TRANSACTIONID + " = ? AND " + ASSET_ID + " = ? AND "+ QID +" = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_JOB_DETAIL + " WHERE "  + ASSET_ID + " = ? AND "+ QID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmID,qid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyDetailsDataModel data = new CustomerSurveyDetailsDataModel();
                data.setAnswervalue(cursor.getString(cursor.getColumnIndex(ANSWER)));
                data.setAnswer_ID(cursor.getString(cursor.getColumnIndex(AID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }



    public static ArrayList<ServiceRequestDetailDataModel> getSurveyAnswer(String Qid,String srmID,String customerID) {
        ArrayList<ServiceRequestDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_JOB_DETAIL + " WHERE " + QID + " = ? AND " + ASSET_ID  +  " = ? AND " +
                CUS_ID + " = ? order by cast( " + AORDER + " as INTEGER) Asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qid,srmID,customerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
                list.setQsm_ID(cursor.getString(cursor.getColumnIndex(QID)));
                list.setId(cursor.getString(cursor.getColumnIndex(ID)));
                list.setAnswer(cursor.getString(cursor.getColumnIndex(ANSWER)));
                list.setAnswerOrder(cursor.getString(cursor.getColumnIndex(AORDER)));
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



}
