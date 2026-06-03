package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class CusActivityDetailTableAdapter {
    private static final String TAG = "DBCustomerActivityAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_ACTIVITY_DETAIL = "tb_cusActivity_detail";

    //Columns
    private static final String ID = "id";
    private static final String HEADER_ID = "header_ID";
    private static final String CAD_ID = "cad_ID";
    private static final String REMARKS = "remarks";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CUS_ID = "cus_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    //Create table query
    private static final String CREATE_CUSTOMER_ACTIVITY_DETAIL = "CREATE TABLE " + TABLE_CUSTOMER_ACTIVITY_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADER_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + CAD_ID + " TEXT,"
            + REMARKS + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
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
        Loggable.d(TAG, "cuActivityDetailTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_ACTIVITY_DETAIL);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_ACTIVITY_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_ACTIVITY_DETAIL);
    }

    public static int insertAllCustomerActivityDetailData(CustomerTaskDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(HEADER_ID, model.getTaskId());
            values.put(CAD_ID, model.getTaskDetailId());
            values.put(REMARKS, model.getRemark());
            values.put(UPLOAD_STATUS, "N");
            values.put(CUS_ID, model.getCusId());
            values.put(TRANSACTION_ID, model.getTransactionId());
            String date_time_string = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY);
            String date = "";
            String[] dateTimeParts = date_time_string.split("\\|");
            date = dateTimeParts[0].trim();
            values.put(MODIFIED_DATE, date);
            insertNo = (int) db.insert(TABLE_CUSTOMER_ACTIVITY_DETAIL, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int getcusActivtyCount(String date){
        int count = 0;

        String sumQuery = "select count(Distinct modified_date) TOTAL from  tb_cusActivity_detail WHERE MODIFIED_DATE = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery,  new String[]{date});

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

    public static String getNote(String taskId,String tskDetailId,String cusId) {

        String note = "";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + FLAG + " = ? " + " AND " + HEADER_ID + " = ? " + " AND " + CAD_ID + " = ? ";

        String selectQuery = "SELECT remarks FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ? AND "+ CUS_ID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{taskId,tskDetailId,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex("remarks"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }
    public static ArrayList<CustomerTaskDataModel> getCusActivityDataNotUpload() {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setTaskDetailId(cursor.getString(cursor.getColumnIndex(CAD_ID)));
                list.setRemark(cursor.getString(cursor.getColumnIndex(REMARKS)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerTaskDataModel> getCusActivityDetailValueNotUpload(String headeid) {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headeid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setTaskDetailId(cursor.getString(cursor.getColumnIndex(CAD_ID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int updateCusActivityDetailUploadStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS,"Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_ACTIVITY_DETAIL,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

    public static float getCusActivityCount(String transId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + TRANSACTION_ID + " = ?";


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
    public static ArrayList<CustomerTaskDataModel> getSingleData(String headerId,String taskDetailId,String cusId) {

        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT id,remarks FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ?  AND " + CUS_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,taskDetailId,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel data = new CustomerTaskDataModel();
                data.setPkey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remarks")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public  static boolean IsData(String headerId,String taskDetailId,String cusId) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ? AND "+ CUS_ID +" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,taskDetailId,cusId});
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

    public static int getTotalCount(String taskId,String cusId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? AND "+ CUS_ID +" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId,cusId});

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

    public static int getTotalSubTaskCount(String taskId,String subTaskId,String cusId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? AND "+ CAD_ID +" = ? AND "+ CUS_ID +" = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId,subTaskId,cusId});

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

    public static boolean CheckIsDataAlreadyInDBorNot(String transId) {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + TRANSACTION_ID +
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
    public static int getTotalCountKPI(String taskId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId});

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

    public static int getTotalSubTaskCountForAhHome(String taskId,String subTaskId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? AND "+ CAD_ID +" = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId,subTaskId});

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

    public static String getNoteForAhHome(String taskId,String tskDetailId) {

        String note = "";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + FLAG + " = ? " + " AND " + HEADER_ID + " = ? " + " AND " + CAD_ID + " = ? ";

        String selectQuery = "SELECT remarks FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{taskId,tskDetailId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex("remarks"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + TRANSACTION_ID + " IS NOT NULL" ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CustomerTaskDataModel> getSingleDataForAhHome(String headerId,String taskDetailId) {

        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT id,remarks FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ?  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,taskDetailId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel data = new CustomerTaskDataModel();
                data.setPkey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remarks")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public  static boolean IsDataForAhHome(String headerId,String taskDetailId) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ?  AND " + CAD_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,taskDetailId});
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

    public static int getTotalCountForAhHome(String taskId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId});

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
    public static int getIsCusActivity(String taskId,String transactionId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + HEADER_ID + " = ? AND "+ TRANSACTION_ID +" = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{taskId,transactionId});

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

    public static int getIsCusActivityDone(String transactionId) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_CUSTOMER_ACTIVITY_DETAIL + " WHERE " + TRANSACTION_ID +" = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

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

}
