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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.MessagesBroadcastingDBModel;

import java.util.ArrayList;

public class MessageBroadcastingTableAdapter {

    private static final String TAG = "logValue";

    private static final String TABLE_CUSTOMER_MESSAGES_BROADCASTING = "tb_Customer_Messages_Broadcasting";


    // Column names for General Messages
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_ID";
    private static final String USR_ID = "usr_ID";
    private static final String DPH_ID = "dph_ID";
    private static final String MESSAGE = "message";
    private static final String FLAG = "flag";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    // Create Table query
    private static final String CREATE_GENERAL_MESSAGES_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_MESSAGES_BROADCASTING
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + DPH_ID + " TEXT,"
            + MESSAGE + " TEXT,"
            + FLAG + " TEXT,"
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
        db.execSQL(CREATE_GENERAL_MESSAGES_TABLE);

    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_MESSAGES_BROADCASTING);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_MESSAGES_BROADCASTING + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertSingleGeneralComplaint(MessagesBroadcastingDBModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CUS_ID, data.getCus_ID());
        values.put(FLAG, data.getFlag());
        values.put(TRANSACTION_ID, data.getTransaction_ID());
        values.put(USR_ID, LoginSharedPref.getUsrId());
        values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
        values.put(MESSAGE, data.getMessage());
        values.put(STATUS, "N");
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());

        long insertID = db.insert(TABLE_CUSTOMER_MESSAGES_BROADCASTING, null, values);
        db.close();
        return insertID;
    }

    public static void insertMultipleGeneralComplaints(ArrayList<MessagesBroadcastingDBModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(CUS_ID, list.get(i).getCus_ID());
                values.put(USR_ID, list.get(i).getUsr_ID());
                values.put(DPH_ID, list.get(i).getDph_ID());
                values.put(MESSAGE, list.get(i).getMessage());
                values.put(STATUS, Variables.DATA_IN_DB_STATUS);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_CUSTOMER_MESSAGES_BROADCASTING, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleGeneralComp: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<MessagesBroadcastingDBModel> getAllUserData(String transactionID) {

        ArrayList<MessagesBroadcastingDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_MESSAGES_BROADCASTING + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                MessagesBroadcastingDBModel data = new MessagesBroadcastingDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<MessagesBroadcastingDBModel> getSingleUserData(String pkey) {

        ArrayList<MessagesBroadcastingDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_MESSAGES_BROADCASTING + " WHERE " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                MessagesBroadcastingDBModel data = new MessagesBroadcastingDBModel();
                data.setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static int updateGeneralMsgStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, "Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(TABLE_CUSTOMER_MESSAGES_BROADCASTING, values, ID + " = ? ", new String[]{String.valueOf(id)});
        db.close();
        return status;
    }


    public static int getUserDataCount() {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_MESSAGES_BROADCASTING;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }

    public static void deleteOneRecord(String pkey, String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_MESSAGES_BROADCASTING,ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{pkey, transId});

        db.close();

    }

    public static ArrayList<MessagesBroadcastingDBModel> getAllNotUploaded(String flag) {

        ArrayList<MessagesBroadcastingDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_MESSAGES_BROADCASTING +
                " WHERE " + FLAG + " = ? AND " + STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                MessagesBroadcastingDBModel data = new MessagesBroadcastingDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setMessage(cursor.getString(cursor.getColumnIndex(MESSAGE)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsr_ID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }


    public static void updateGeneralMsgStatus(MessagesBroadcastingDBModel model,String id) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(MESSAGE, model.getMessage());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        db.update(TABLE_CUSTOMER_MESSAGES_BROADCASTING, values, ID + " = ? ", new String[]{String.valueOf(id)});
        db.close();

    }


    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_MESSAGES_BROADCASTING + " WHERE " + TRANSACTION_ID +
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
