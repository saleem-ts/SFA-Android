package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;

import java.util.ArrayList;

public class CustomerGenComplaintsTableAdapter {

    private static final String TAG = "logValue";

    private static final String TABLE_CUSTOMER_GENERAL_COMPLAINTS = "tb_Customer_General_Complaints";



    // Column names for General Complaints
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String G_COMP_CUS_ID = "gComp_Cus_ID";
    private static final String G_COMP_CUS_NAME = "gComp_Cus_Name";
    private static final String G_COMP_CUS_MOB = "gComp_Cus_Mob";
    private static final String G_COMP_USR_ID = "gComp_Usr_ID";
    private static final String G_COMP_DPH_ID = "gComp_Dph_ID";
    private static final String G_COMP_COMP_ID = "gComp_Comp_ID";
    private static final String G_COMP_COMP_NAME = "gComp_Comp_Name";
    private static final String G_COMP_DESC = "gComp_Desc";
    private static final String G_COMP_TIME = "gComp_Time";
    private static final String G_COMP_DATE = "gComp_Date";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";




    public static boolean IsCustComplaints(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + TRANSACTION_ID + " = ?";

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


    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + TRANSACTION_ID + " = ?";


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

    // Create Table query
    private static final String CREATE_GENERAL_COMPLAINTS_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_GENERAL_COMPLAINTS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT ,"
            + G_COMP_CUS_ID + " TEXT ,"
            + G_COMP_CUS_NAME + " TEXT ,"
            + G_COMP_CUS_MOB + " TEXT ,"
            + G_COMP_USR_ID + " TEXT ,"
            + G_COMP_DPH_ID + " TEXT ,"
            + G_COMP_COMP_ID + " TEXT ,"
            + G_COMP_COMP_NAME + " TEXT ,"
            + G_COMP_DESC + " TEXT ,"
            + G_COMP_TIME + " TEXT ,"
            + G_COMP_DATE + " TEXT ,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT"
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

        db.execSQL(CREATE_GENERAL_COMPLAINTS_TABLE);

    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {


        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_GENERAL_COMPLAINTS);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long updSingleGeneralComplaintWithID(CustomerGeneralComplaintDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(G_COMP_CUS_ID, data.getGenComp_Cus_ID());
        values.put(TRANSACTION_ID, data.getTransactionID());
        values.put(G_COMP_CUS_NAME, data.getGenComp_Cus_Name());
        values.put(G_COMP_CUS_MOB, data.getGenComp_Cus_Mob());
        values.put(G_COMP_USR_ID, data.getGenComp_Usr_ID());
        values.put(G_COMP_DPH_ID, data.getGenComp_Dph_ID());
        values.put(G_COMP_COMP_ID, data.getGetComp_Comp_ID());
        values.put(G_COMP_COMP_NAME, data.getGenComp_Comp_Name());
        values.put(G_COMP_DESC, data.getGenComp_Desc());
        values.put(G_COMP_DATE,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
        values.put(G_COMP_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
        values.put(STATUS, data.getStatusGenComp());
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        long updID = db.update(TABLE_CUSTOMER_GENERAL_COMPLAINTS, values, ID + " = ? ", new String[]{String.valueOf(data.getID())}
        );

        db.close();
        return updID;
    }

    public static long insertSingleGeneralComplaint(CustomerGeneralComplaintDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(G_COMP_CUS_ID, data.getGenComp_Cus_ID());
        values.put(G_COMP_CUS_NAME, data.getGenComp_Cus_Name());
        values.put(G_COMP_CUS_MOB, data.getGenComp_Cus_Mob());
        values.put(G_COMP_USR_ID, data.getGenComp_Usr_ID());
        values.put(G_COMP_DPH_ID, data.getGenComp_Dph_ID());
        values.put(G_COMP_COMP_ID, data.getGetComp_Comp_ID());
        values.put(G_COMP_COMP_NAME, data.getGenComp_Comp_Name());
        values.put(G_COMP_DESC, data.getGenComp_Desc());
        values.put(STATUS, data.getStatusGenComp());
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());

         long insertID = db.insert(TABLE_CUSTOMER_GENERAL_COMPLAINTS, null, values);


        db.close();
        return insertID;
    }

    public static void insertMultipleGeneralComplaints(ArrayList<CustomerGeneralComplaintDBModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(G_COMP_CUS_ID, list.get(i).getGenComp_Cus_ID());
                values.put(G_COMP_CUS_NAME, list.get(i).getGenComp_Cus_Name());
                values.put(G_COMP_CUS_MOB, list.get(i).getGenComp_Cus_Mob());
                values.put(G_COMP_USR_ID, list.get(i).getGenComp_Usr_ID());
                values.put(G_COMP_DPH_ID, list.get(i).getGenComp_Dph_ID());
                values.put(G_COMP_COMP_ID, list.get(i).getGetComp_Comp_ID());
                values.put(G_COMP_COMP_NAME, list.get(i).getGenComp_Comp_Name());
                values.put(G_COMP_DESC, list.get(i).getGenComp_Desc());
                values.put(STATUS, list.get(i).getStatusGenComp());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_CUSTOMER_GENERAL_COMPLAINTS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleGeneralComp: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerGeneralComplaintDBModel> getAllUserData(String transactionID) {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + TRANSACTION_ID + " = ?  ORDER BY " + CREATED_DATE + " DESC";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_ID)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_NAME)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_MOB)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(G_COMP_USR_ID)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(G_COMP_DPH_ID)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_ID)));
                data.setGenComp_Comp_Name(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_NAME)));
                data.setGenComp_Desc(cursor.getString(cursor.getColumnIndex(G_COMP_DESC)));
                data.setGenComp_Time(cursor.getString(cursor.getColumnIndex(G_COMP_TIME)));
                data.setGenComp_Date(cursor.getString(cursor.getColumnIndex(G_COMP_DATE)));
                data.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setStatusGenComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }
    public static ArrayList<CustomerGeneralComplaintDBModel> getSingleUserData(String Pkey,String transactionId) {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + ID + " = ? AND "
                + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pkey,transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_ID)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_NAME)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_MOB)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(G_COMP_USR_ID)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(G_COMP_DPH_ID)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_ID)));
                data.setGenComp_Comp_Name(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_NAME)));
                data.setGenComp_Desc(cursor.getString(cursor.getColumnIndex(G_COMP_DESC)));
                data.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setStatusGenComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static int updateGeneralComplaintsStatus(String newStatus, String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, newStatus);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_GENERAL_COMPLAINTS,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
        return status;
    }


    public static int getUserDataCount() {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }

    public static int deleteBlankRows(String pkey) {

        int status = -1;
        final SQLiteDatabase db = open();
//        db.execSQL("DELETE FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + STATUS + "=''");
        String whereClause = ID + " = ?";
        String[] whereArgs = new String[] { pkey };
       status = db.delete(TABLE_CUSTOMER_GENERAL_COMPLAINTS,whereClause,whereArgs);
        db.close();
        return status;
    }

    public static ArrayList<CustomerGeneralComplaintDBModel> getAllNullRow() {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + G_COMP_CUS_ID + " IS " + " NULL ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static void deleteOneRecord(String pkey, String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_GENERAL_COMPLAINTS,ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{pkey, transId});

        db.close();

    }

    public static ArrayList<CustomerGeneralComplaintDBModel> getAllGenComplaintNotUploaded() {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_ID)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_NAME)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_MOB)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(G_COMP_USR_ID)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(G_COMP_DPH_ID)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_ID)));
                data.setGenComp_Comp_Name(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_NAME)));
                data.setGenComp_Desc(cursor.getString(cursor.getColumnIndex(G_COMP_DESC)));
                data.setGenComp_Time(cursor.getString(cursor.getColumnIndex(G_COMP_TIME)));
                data.setGenComp_Date(cursor.getString(cursor.getColumnIndex(G_COMP_DATE)));
                data.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setStatusGenComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static ArrayList<CustomerGeneralComplaintDBModel> getAllUserDataForAhHome() {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " ORDER BY " + CREATED_DATE + " DESC";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_ID)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_NAME)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_MOB)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(G_COMP_USR_ID)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(G_COMP_DPH_ID)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_ID)));
                data.setGenComp_Comp_Name(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_NAME)));
                data.setGenComp_Desc(cursor.getString(cursor.getColumnIndex(G_COMP_DESC)));
                data.setGenComp_Time(cursor.getString(cursor.getColumnIndex(G_COMP_TIME)));
                data.setGenComp_Date(cursor.getString(cursor.getColumnIndex(G_COMP_DATE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setStatusGenComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<CustomerGeneralComplaintDBModel> getSingleUserDataForAhHome(String Pkey) {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + ID + " = ?  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_ID)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_NAME)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(G_COMP_CUS_MOB)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(G_COMP_USR_ID)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(G_COMP_DPH_ID)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_ID)));
                data.setGenComp_Comp_Name(cursor.getString(cursor.getColumnIndex(G_COMP_COMP_NAME)));
                data.setGenComp_Desc(cursor.getString(cursor.getColumnIndex(G_COMP_DESC)));
                data.setCreated_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setStatusGenComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
}
