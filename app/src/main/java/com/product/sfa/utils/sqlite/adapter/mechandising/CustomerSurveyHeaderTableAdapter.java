package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;

import java.util.ArrayList;


public class CustomerSurveyHeaderTableAdapter {
    private static final String TAG = "DBCustomerSurveyHeaderAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_SURVEY_HEADER = "tb_Customer_survey_header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String SRM_ID = "srm_id";
    private static final String IS_UPLOAD = "is_upload";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String SURVEY_NUMBER = "SurveyNumber";



    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_HEADER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_SURVEY_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT ,"
            + DPH_ID + " TEXT ,"
            + CUST_ID + " TEXT NOT NULL,"
            + SRM_ID + " TEXT NOT NULL,"
            + IS_UPLOAD + " TEXT,"
            + SURVEY_NUMBER + " TEXT,"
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
        db.execSQL(CREATE_CUSTOMER_SURVEY_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_SURVEY_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_SURVEY_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertAllSurveyHeader(CustomerSurveyHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey=0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(CUST_ID, model.getCusId());
            values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(SRM_ID, model.getSrm_ID());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(IS_UPLOAD, "N");
            values.put(SURVEY_NUMBER, model.getSurveyNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            //db.insert(TABLE_CUSTOMER_SURVEY_HEADER, null, values);
            pKey = (int) db.insert(TABLE_CUSTOMER_SURVEY_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static void deleteOneRecord(String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_SURVEY_HEADER, TRANSACTION_ID + " = ? ",
                new String[]{transId});

        db.close();

    }
    public static int getSurveyCount(){
        int count = 0;

        String sumQuery = "select count(id) TOTAL from  tb_Customer_survey_header ";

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

    public static float getSurveyCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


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


    public static boolean IsSurvey(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk = false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk = true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }

    public static int getSurveyHeaderID(String transactionId,String srmId) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT ID FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ? and " + SRM_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,srmId});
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

    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyHeaderNotUpload() {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + IS_UPLOAD + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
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
                TABLE_CUSTOMER_SURVEY_HEADER,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyHeaderIsDone(String transactionId,String srm_id) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT id,created_date,SurveyNumber FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " +
                SRM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,srm_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                list.setSurveyNumber(cursor.getString(cursor.getColumnIndex(SURVEY_NUMBER)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyHeaderIsDone_anyone(String transactionId) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT id,created_date FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyHeaderIsMand(String transactionId) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT srm_id FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                list.setSrm_ID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public  static boolean IsSurveyData(String transactionID,String cusID,String srmId) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?  AND " + CUST_ID + " = ? AND "+ SRM_ID +" = ?";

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
    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyDetailsData(String transactionID,String qid) {

        ArrayList<CustomerSurveyHeaderDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,qid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel data = new CustomerSurveyHeaderDataModel();


                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void deleteOneRecord(String transId,String custID,String id) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_SURVEY_HEADER,TRANSACTION_ID + " = ? " + "AND " + CUST_ID + " = ? " + "AND " + ID + " = ? ",
                new String[]{transId, custID,id});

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

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }






    public static ArrayList<CustomerSurveyHeaderDataModel> getSurveyHeaderIsDoneForAhHome(String srm_id) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT id,created_date FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE "  +
                SRM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srm_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerSurveyHeaderDataModel list = new CustomerSurveyHeaderDataModel();
                list.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAh() {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_HEADER ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static ArrayList<SurveyHeaderArrayList> getSurveyHeaderKpi() {

        ArrayList<SurveyHeaderArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SurveyHeaderArrayList data = new SurveyHeaderArrayList();
                data.setSrmID(cursor.getString(cursor.getColumnIndex(SRM_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCustomer_id(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public  static boolean IsSurveyDataForAhHome(String srmId) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE "  + SRM_ID +" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmId});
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
    public static int getSurveyHeaderIDForAhHome(String srmId,String transactionId) {
        ArrayList<CustomerSurveyHeaderDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT ID FROM " + TABLE_CUSTOMER_SURVEY_HEADER + " WHERE " + SRM_ID + " = ? AND " + TRANSACTION_ID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{srmId,transactionId});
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

    public static String GetTransaction(String tranID) {
        String val = "";
        // Select All Query
        String selectQuery = "SELECT DISTINCT transaction_id FROM " + TABLE_CUSTOMER_SURVEY_HEADER +  " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val = cursor.getString(cursor.getColumnIndex("transaction_id"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return val;
    }
    @SuppressLint("Range")
    public static int GetCompletedSurveyCount() {
        int count = 0;

        // Select All Query
//        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_CUSTOMER_SURVEY_HEADER;
        String selectQuery =
                "SELECT COUNT(*) AS count1 FROM " + TABLE_CUSTOMER_SURVEY_HEADER +
                        " WHERE EXISTS (" +
                        " SELECT 1 FROM tb_customer_survey" +
                        " WHERE tb_customer_survey.cus_ID = " +
                        TABLE_CUSTOMER_SURVEY_HEADER + ".cust_id" +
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
}
