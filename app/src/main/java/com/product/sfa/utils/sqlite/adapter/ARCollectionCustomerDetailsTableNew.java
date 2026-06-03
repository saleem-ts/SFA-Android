package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ARCollectionCustomerDetailsTableNew implements Comparable<Date> {

    private static final String TAG = "ARCUSDBAdapter";

    //Table Name
    private static final String TABLE_AR_CUSTOMERWISE = "tb_AR_Customer_wise";

    //Columns
    private static final String ID = "id";
    private static final String INVOICE_ID = "inv_ID";
    private static final String INVOICE_ID_NEW = "inv_ID_new";
    private static final String INVOICE_NUMBER = "inv_InvoiceID";
    private static final String DATE = "Date";
    private static final String INVOICE_TOTAL_AMT = "inv_TotalAmount";
    private static final String INVOICE_BALANCE = "InvBal";
    private static final String PDC_AMOUNT = "pdc_amount";
    private static final String CUS_ID = "cus_ID";
    private static final String MODE_STATUS = "mode_status";
    private static final String STATUS = "status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String DATE_SORT_COLUMN = "DateSortColumn";
    private static final String OID_INVOICEDUEDATE = "oid_InvoiceDueDate";
    private static final String DUE_STATUS = "due_status";
    private static final String DUE_DAYS = "due_days";

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_AR_CUSTOMERWISE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + INVOICE_ID_NEW + " TEXT,"
            + INVOICE_NUMBER + " TEXT,"
            + DATE + " TEXT,"
            + INVOICE_TOTAL_AMT + " TEXT,"
            + INVOICE_BALANCE + " TEXT,"
            + PDC_AMOUNT + " DOUBLE,"
            + STATUS + " TEXT,"
            + MODE_STATUS + " TEXT,"
            + DATE_SORT_COLUMN + " TEXT,"
            + OID_INVOICEDUEDATE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + DUE_STATUS + " TEXT,"
            + DUE_DAYS + " TEXT"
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

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR_CUSTOMERWISE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AR_CUSTOMERWISE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AR_CUSTOMERWISE);
    }

    public static void deleteARData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AR_CUSTOMERWISE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void DeleteArCollectionDataByTransaction(String salnumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AR_CUSTOMERWISE,"inv_InvoiceID='"+salnumber +"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void DeleteARCollectionDataByCusID(String cusID) {
        final SQLiteDatabase db = open();
        db.delete(TABLE_AR_CUSTOMERWISE, CUS_ID + " = " + cusID, null);
        db.close();
    }
    public static long insertArCollectionDataByTransaction(ArCollectionMasterModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(INVOICE_ID, data.getInvId());
            values.put(INVOICE_ID_NEW, data.getInvId());
            values.put(INVOICE_BALANCE, data.getInvBalance());
            values.put(INVOICE_TOTAL_AMT, data.getInvTotalAmt());
            values.put(INVOICE_NUMBER, data.getInvNumber());
            values.put(PDC_AMOUNT, Double.parseDouble(data.getPdcAmount()));
            values.put(DATE, data.getDate());
            values.put(STATUS, "0");
            values.put(MODE_STATUS, "N");
            values.put(DATE_SORT_COLUMN, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            row = db.insert(TABLE_AR_CUSTOMERWISE, null, values);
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



        @Override
    public int compareTo(Date o) {
        return 0;
    }

    public static void bulkInsertCustomerARDetails(List<ArCollectionArrayList> list) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            for (ArCollectionArrayList model : list) {

                ContentValues v = new ContentValues();
                v.put(CUS_ID, model.getCustomer_id());
                v.put(INVOICE_ID, model.getInvoiceID());
                v.put(INVOICE_NUMBER, model.getInvoiceNumber());
                v.put(DATE, model.getInvoiceDate());
                v.put(INVOICE_TOTAL_AMT, model.getInvoiceAmount());
                v.put(INVOICE_BALANCE, model.getBalanceAmount());
                v.put(DUE_STATUS, model.getDueOverDueStatus());
                v.put(DUE_DAYS, model.getDuedays());
                v.put(OID_INVOICEDUEDATE, model.getOid_InvoiceDueDate());
                v.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                v.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_AR_CUSTOMERWISE, null, v);
            }

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "Bulk Insert Error: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static long updateARCollectionAllocatedAmountStatus(long id, String status,String enteredamt) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        //values.put(INVOICE_BALANCE, String.format("%3f", 0.00));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_CUSTOMERWISE,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }
    public static double getTotalInvoiceBalance(String cusId) {
        double totalBalance = 0.0;

        String query = "SELECT SUM(CAST(" + INVOICE_BALANCE + " AS REAL)) AS total_balance " +
                "FROM " + TABLE_AR_CUSTOMERWISE + " WHERE " + CUS_ID + " = ?";

        SQLiteDatabase db = open(); // your method to get writable db
        Cursor cursor = db.rawQuery(query, new String[]{cusId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                totalBalance = cursor.isNull(0) ? 0.0 : cursor.getDouble(0);
            }
            cursor.close();
        }

        db.close();
        return totalBalance;
    }
    public static int getTotalOverdueInvoices(String cusId) {
        int count = 0;

        String query = "SELECT COUNT(*) FROM " + TABLE_AR_CUSTOMERWISE +
                " WHERE " + CUS_ID + " = ? AND " + DUE_STATUS + " = 'Overdue'";

        SQLiteDatabase db = open(); // your method to get writable db
        Cursor cursor = db.rawQuery(query, new String[]{cusId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static int getMaxOverdueDays(String cusId) {
        int maxDays = 0;

        String query = "SELECT MAX(CAST(" + DUE_DAYS + " AS INTEGER)) FROM " + TABLE_AR_CUSTOMERWISE +
                " WHERE " + CUS_ID + " = ? AND " + DUE_STATUS + " = 'Overdue'";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{cusId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                maxDays = cursor.isNull(0) ? 0 : cursor.getInt(0);
            }
            cursor.close();
        }

        db.close();
        return maxDays;
    }
}
