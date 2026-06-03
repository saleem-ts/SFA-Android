package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;

import java.util.ArrayList;

public class OutOfStockTableAdapter {


    private static final String TAG = "logValue";

    private static final String TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES = "tb_Customer_OutOfStock_Messages";

    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String USR_ID = "usr_ID";
    private static final String DPH_ID = "dph_ID";
    private static final String HEAD_ID = "head_ID";
    private static final String PRD_ID = "prd_ID";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_NAME = "prd_Name";
    private static final String SCT_CODE = "sct_code";
    private static final String BRD_NAME = "brd_name";
    private static final String CAT_NAME = "cat_name";
    private static final String SCT_NAME = "sct_name";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";

    private static final String CREATE_OUTOFSTOCK_MESSAGES_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + DPH_ID + " TEXT,"
            + HEAD_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + SCT_CODE + " TEXT,"
            + BRD_NAME + " TEXT,"
            + CAT_NAME + " TEXT,"
            + SCT_NAME + " TEXT,"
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
        Log.d(TAG, "onCreate: ");
        db.execSQL(CREATE_OUTOFSTOCK_MESSAGES_TABLE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertSingleOutOftStockMsg(OutOfStockDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CUS_ID, data.getCus_ID());
        values.put(USR_ID, LoginSharedPref.getUsrId());
        values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
        values.put(HEAD_ID, data.getHead_ID());
        values.put(PRD_ID, data.getPrd_ID());
        values.put(PRD_CODE, data.getPrd_code());
        values.put(PRD_NAME, data.getPrd_Name());
        values.put(SCT_CODE, data.getSct_code());
        values.put(SCT_NAME, data.getSct_Name());
        values.put(BRD_NAME, data.getBrd_Name());
        values.put(CAT_NAME, data.getCat_Name());
        values.put(STATUS, Variables.DATA_IN_DB_STATUS);
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());

        long insertID = db.insert(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES, null, values);
        db.close();
        return insertID;
    }




    public static void insertMultipleOutofStockMsg(ArrayList<OutOfStockDBModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(CUS_ID, list.get(i).getCus_ID());
                values.put(USR_ID, list.get(i).getUsr_ID());
                values.put(DPH_ID, list.get(i).getDph_ID());
                values.put(HEAD_ID, list.get(i).getHead_ID());
                values.put(PRD_ID,list.get(i).getPrd_ID());
                values.put(PRD_NAME, list.get(i).getPrd_Name());
                values.put(STATUS, Variables.DATA_IN_DB_STATUS);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleGeneralComp: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<OutOfStockDBModel> getAllUserData(String customerId) {

        ArrayList<OutOfStockDBModel> outOfStockDBModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES + " WHERE " + STATUS + " = '0' AND " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsr_ID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setHead_ID(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setMsgStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                outOfStockDBModels.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return outOfStockDBModels;
    }

    public static ArrayList<OutOfStockDBModel> getAllUserDataWithHeadID(String headID) {

        ArrayList<OutOfStockDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES + " WHERE "  + HEAD_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex(SCT_CODE)));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex(SCT_NAME)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex(BRD_NAME)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex(CAT_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }


    public static ArrayList<OutOfStockDBModel> getAllOutOfStockMsg(String customerId) {

        ArrayList<OutOfStockDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES + " WHERE " + HEAD_ID + " = '' AND " + STATUS + " = ? AND " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{
                Variables.DATA_IN_DB_STATUS,
                String.valueOf(customerId)
        });

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsr_ID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setMsgStatus(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static int updateOutOfStockMsgStatus(OutOfStockDBModel data) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, data.getMsgStatus());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES,
                values,
                HEAD_ID + " = ? ",
                new String[]{String.valueOf(data.getID())}
        );
        db.close();
        return status;
    }

    public static int updMsgToOutOfStockRows(String msg, String id){
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
        return status;
    }

    public static int updMsgToOutOfStockHeadId(OutOfStockDBModel data){
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(HEAD_ID, data.getHead_ID());
        values.put(STATUS, data.getMsgStatus());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(data.getID())
                }
        );
        db.close();
        return status;
    }


    public static int getUserDataCount() {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }

    public static void deleteOneRecord(String headId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES,HEAD_ID + " = ?",
                new String[]{headId});

        db.close();

    }

    public static int getScheduledCustomerProductiveCount(){
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct A.cus_id from tb_Customer_OutOfStock_Messages A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id ) A";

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

    public static int getUnScheduledCustomerProductiveCount(){
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct A.cus_id from tb_Customer_OutOfStock_Messages A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_Customer_visit_status D on A.cus_id = D.cus_id) A";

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

    public static int getOutOfStockItemCount(){
        int count = 0;

        String sumQuery = "select count(A. prd_ID) TOTAL from (Select Distinct prd_ID from tb_Customer_OutOfStock_Messages) A  ";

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
}
