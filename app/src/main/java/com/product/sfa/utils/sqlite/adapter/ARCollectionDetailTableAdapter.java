package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;

import java.util.ArrayList;

public class ARCollectionDetailTableAdapter {

    private static final String TAG = "ARCollectionDetailDBAdapter";

    //Table Name
    private static final String TABLE_AR_COLLECTION_DETAIL = "tb_AR_Collection_Detail";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String INV_ID = "inv_id";
    private static final String INV_AMT = "inv_amt";
    private static final String INV_DATE = "inv_date";
    private static final String INV_NUMBER = "inv_number";
    private static final String ALLOCATED_AMT = "allocated_amt";
    private static final String BALANCE_AMT = "balance_amt";
    private static final String HEADER_ID = "header_id";
    private static final String STATUS = "status";
    private static final String MODE_STATUS = "mode_status";
    private static final String IMAGE_1 = "image1";
    private static final String IMAGE1_URL = "image1_url";
    private static final String IMAGE1_STATUS = "image1_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_AR_COLLECTION_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + ALLOCATED_AMT + " TEXT,"
            + INV_ID + " TEXT,"
            + INV_NUMBER + " TEXT,"
            + INV_DATE + " TEXT,"
            + INV_AMT + " TEXT,"
            + BALANCE_AMT + " TEXT,"
            + HEADER_ID + " INTEGER,"
            + STATUS + " TEXT,"
            + MODE_STATUS + " TEXT,"
            + IMAGE_1 + " BLOB,"
            + IMAGE1_URL + " TEXT,"
            + IMAGE1_STATUS + " TEXT,"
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

        db.execSQL(CREATE_AR_COLLECTION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR_COLLECTION_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AR_COLLECTION_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }


    public static long insertArCollectionData(ARCollectionDetailDataModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(HEADER_ID, data.getHeaderID());
            values.put(INV_ID, data.getInvId());
            values.put(INV_DATE, data.getInvDate());
            values.put(INV_AMT, data.getInvAmt());
            values.put(INV_NUMBER, data.getInvNumber());
            values.put(ALLOCATED_AMT, data.getAllocatedAmt());
            values.put(BALANCE_AMT, data.getBalanceAmt());
            values.put(STATUS, Variables.STATUS_DB_INSERTED);
            values.put(MODE_STATUS,data.getMode_status());
//            byte[] decodedByte1 = Base64.decode(data.getImage1(), 0);
//            //Bitmap bitmap = BitmapFactory.decodeByteArray(decodedByte1, 0, decodedByte1.length);
//            values.put(IMAGE_1, decodedByte1);
//            values.put(IMAGE1_STATUS, Variables.STATUS_DB_INSERTED);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            row = db.insert(TABLE_AR_COLLECTION_DETAIL, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }

    public static long insertArCollectionData(SQLiteDatabase db,ARCollectionDetailDataModel data) {

        long row = 0;
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(HEADER_ID, data.getHeaderID());
            values.put(INV_ID, data.getInvId());
            values.put(INV_DATE, data.getInvDate());
            values.put(INV_AMT, data.getInvAmt());
            values.put(INV_NUMBER, data.getInvNumber());
            values.put(ALLOCATED_AMT, data.getAllocatedAmt());
            values.put(BALANCE_AMT, data.getBalanceAmt());
            values.put(STATUS, Variables.STATUS_DB_INSERTED);
            values.put(MODE_STATUS,data.getMode_status());
//            byte[] decodedByte1 = Base64.decode(data.getImage1(), 0);
//            //Bitmap bitmap = BitmapFactory.decodeByteArray(decodedByte1, 0, decodedByte1.length);
//            values.put(IMAGE_1, decodedByte1);
//            values.put(IMAGE1_STATUS, Variables.STATUS_DB_INSERTED);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            row = db.insert(TABLE_AR_COLLECTION_DETAIL, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }

        return row;
    }

    public static ArrayList<ARCollectionDetailDataModel> fetchArCollectionDetailData(String headerID, String status) {
        ArrayList<ARCollectionDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_DETAIL + " WHERE " + HEADER_ID + " = ?" + " AND " + STATUS + " = ? "+ "AND ROUND(CAST(ALLOCATED_AMT AS DECIMAL),3) != 0";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID, status});

        if (cursor != null) {
            cursor.moveToFirst();

            while (!cursor.isAfterLast()) {
                ARCollectionDetailDataModel data = new ARCollectionDetailDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setHeaderID(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setAllocatedAmt(cursor.getString(cursor.getColumnIndex(ALLOCATED_AMT)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setInvAmt(cursor.getString(cursor.getColumnIndex(INV_AMT)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static long updateArCollectionDetailStatus(String headerID, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION_DETAIL,
                values,
                HEADER_ID + " = ? ",
                new String[]{
                        String.valueOf(headerID)
                }
        );
        db.close();
        return rowId;
    }
    public static ArrayList<ARCollectionDetailDataModel> getAllArCollectionDetailData(String headerID) {
        ArrayList<ARCollectionDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_DETAIL + " WHERE " + HEADER_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionDetailDataModel data = new ARCollectionDetailDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setHeaderID(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setAllocatedAmt(cursor.getString(cursor.getColumnIndex(ALLOCATED_AMT)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setInvAmt(cursor.getString(cursor.getColumnIndex(INV_AMT)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setBalanceAmt(cursor.getString(cursor.getColumnIndex(BALANCE_AMT)));
//                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
//                data.setImage1(img1Base64);
//                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
//                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void deleteArCollectionDetailWithHeaderID(String headerID) {
        final SQLiteDatabase db = open();
        db.delete(TABLE_AR_COLLECTION_DETAIL, HEADER_ID + " = " + headerID, null);
        db.close();
    }

    public static ArrayList<ARCollectionDetailDataModel> getPDFAllArCollectionDetailData(String headerID) {
        ArrayList<ARCollectionDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_DETAIL + " WHERE header_id="+headerID+" and cast(allocated_amt as double)!=0";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionDetailDataModel data = new ARCollectionDetailDataModel();
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                data.setInvAmt(cursor.getString(cursor.getColumnIndex(INV_AMT)));
                data.setBalanceAmt(cursor.getString(cursor.getColumnIndex(BALANCE_AMT)));
                data.setAllocatedAmt(cursor.getString(cursor.getColumnIndex(ALLOCATED_AMT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
