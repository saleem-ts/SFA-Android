package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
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

public class ARCollectionTableMasterAdapter implements Comparable<Date> {

    private static final String TAG = "ARMasterDBAdapter";

    //Table Name
    private static final String TABLE_AR_COLLECTION = "tb_AR_Collection_Master";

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

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_AR_COLLECTION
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

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR_COLLECTION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AR_COLLECTION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AR_COLLECTION);
    }

    public static void deleteARData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AR_COLLECTION,null,null);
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
            db.delete(TABLE_AR_COLLECTION,"inv_InvoiceID='"+salnumber +"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void DeleteArCollectionDataByTransaction(SQLiteDatabase db,String salnumber){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.delete(TABLE_AR_COLLECTION,"inv_InvoiceID='"+salnumber +"'",null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void DeleteARCollectionDataByCusID(String cusID) {
        final SQLiteDatabase db = open();
        db.delete(TABLE_AR_COLLECTION, CUS_ID + " = " + cusID, null);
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
            row = db.insert(TABLE_AR_COLLECTION, null, values);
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
    public static long insertArCollectionDataByTransaction(SQLiteDatabase db, ArCollectionMasterModel data) {


        long row = 0;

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
            row = db.insert(TABLE_AR_COLLECTION, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }


        // db.close();
        return row;
    }


    public static long insertArCollectionDataByCustomer(ArCollectionMasterModel data,int i) {
        int counter = i;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(INVOICE_ID, data.getInvId());
            String invId = data.getInvId().toString();
            if (invId.equals("0")) {
                // If inv_ID is 0, use ID as INVOICE_ID
                String CusId =data.getCusID().toString();
                values.put(INVOICE_ID, String.valueOf(counter)+CusId); // Assuming your primary key is a counter
            } else {
                // Otherwise, use inv_ID
                values.put(INVOICE_ID, invId);
            }
            values.put(INVOICE_ID_NEW, data.getInvIdNew());
            values.put(INVOICE_BALANCE, data.getInvBalance());
            values.put(INVOICE_TOTAL_AMT, data.getInvTotalAmt());
            values.put(INVOICE_NUMBER, data.getInvNumber());
            values.put(PDC_AMOUNT, Double.parseDouble(data.getPdcAmount()));
            values.put(DATE, data.getDate());
            values.put(STATUS, "0");
           // values.put(MODE_STATUS, "N");
            values.put(DATE_SORT_COLUMN, data.getSortdate());
            values.put(MODE_STATUS, "E");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            row = db.insert(TABLE_AR_COLLECTION, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }
            db.setTransactionSuccessful();

         //   counter++;
//            if (counter++ % 1000 == 0) {
//                db.setTransactionSuccessful();
//            }
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }

    public static  String getSingleUomName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(INVOICE_ID_NEW));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }


    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_AR_COLLECTION,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    String invId = object.get("inv_ID") == null || object.get("inv_ID").isJsonNull() ? "" : object.get("inv_ID").getAsString();
                    if (invId.equals("0")) {
                        // If inv_ID is 0, use ID as INVOICE_ID
                        String CusId =object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString();
                        values.put(INVOICE_ID, String.valueOf(counter)+CusId); // Assuming your primary key is a counter
                    } else {
                        // Otherwise, use inv_ID
                        values.put(INVOICE_ID, invId);
                    }
                    //values.put(INVOICE_ID, object.get("inv_ID") == null || object.get("inv_ID").isJsonNull() ? "" : object.get("inv_ID").getAsString());
                    values.put(INVOICE_ID_NEW, object.get("inv_ID") == null || object.get("inv_ID").isJsonNull() ? "" : object.get("inv_ID").getAsString());
                    values.put(INVOICE_NUMBER, object.get("inv_InvoiceID") == null || object.get("inv_InvoiceID").isJsonNull() ? "" : object.get("inv_InvoiceID").getAsString());
                    values.put(DATE, object.get("Date") == null || object.get("Date").isJsonNull() ? "" : object.get("Date").getAsString());
                    values.put(INVOICE_TOTAL_AMT, object.get("inv_GrandTotal") == null || object.get("inv_GrandTotal").isJsonNull() ? "" : object.get("inv_GrandTotal").getAsString());
                    values.put(INVOICE_BALANCE, object.get("InvBal") == null || object.get("InvBal").isJsonNull() ? "" : object.get("InvBal").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(PDC_AMOUNT, object.get("ard_PDC_Amount") == null || object.get("ard_PDC_Amount").isJsonNull() ? "" : object.get("ard_PDC_Amount").getAsString());
                    values.put(DATE_SORT_COLUMN, object.get("DateSortColumn") == null || object.get("DateSortColumn").isJsonNull() ? "" : object.get("DateSortColumn").getAsString());
                    values.put(OID_INVOICEDUEDATE, object.get("oid_InvoiceDueDate") == null || object.get("oid_InvoiceDueDate").isJsonNull() ? "" : object.get("oid_InvoiceDueDate").getAsString());

                    values.put(STATUS, Variables.STATUS_DB_INSERTED);
                    values.put(MODE_STATUS, "E");
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());

                    db.insert(TABLE_AR_COLLECTION, null, values);


                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertArCollectionData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_AR_COLLECTION,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(INVOICE_ID, strings[0]);
                values.put(INVOICE_NUMBER, strings[1]);
                values.put(DATE, strings[2]);
                values.put(INVOICE_TOTAL_AMT, strings[3]);
                values.put(INVOICE_BALANCE, strings[4]);
                values.put(PDC_AMOUNT, strings[6]);
                values.put(CUS_ID, strings[5]);
                values.put(STATUS, Variables.STATUS_DB_INSERTED);
                values.put(MODE_STATUS, "E");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_AR_COLLECTION, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static double GetCurrentOutstanding(String cusid) {


        double amt = 0.00;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE  cus_id ="+cusid+" and status=0 ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt = amt+ Double.parseDouble(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amt;

    }



    public static ArrayList<ArCollectionMasterModel> getARMasterData(String cusID) {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = 0 order by CAST(date as date) Desc";

//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION +
//                " WHERE " + CUS_ID + " = ? AND " + STATUS + " = 0" +
//                " ORDER BY DATE(SUBSTR(date, 7, 4) || '-' || SUBSTR(date, 4, 2) || '-' || SUBSTR(date, 1, 2)) DESC";

        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION +
                " WHERE " + CUS_ID + " = ? AND " + STATUS + " = 0 AND CAST(InvBal AS REAL)>0.00  " +
                " ORDER BY " + DATE_SORT_COLUMN + " ASC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ArCollectionMasterModel data = new ArCollectionMasterModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex(INVOICE_TOTAL_AMT)));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                data.setPdcAmount(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setOid_InvoiceDueDate(cursor.getString(cursor.getColumnIndex(OID_INVOICEDUEDATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<ArCollectionMasterModel> getARMasterDataWithAllStatus(String cusID) {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + CUS_ID + " = ?" + "  order by CAST(date as date) Asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ArCollectionMasterModel data = new ArCollectionMasterModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex(INVOICE_TOTAL_AMT)));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                data.setPdcAmount(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setOid_InvoiceDueDate(cursor.getString(cursor.getColumnIndex(OID_INVOICEDUEDATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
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
                TABLE_AR_COLLECTION,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }
    public static long updateARCollectionAllocatedAmountStatus(SQLiteDatabase db,long id, String status,String enteredamt) {

        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        //values.put(INVOICE_BALANCE, String.format("%3f", 0.00));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );


        return rowId;
    }


    public static ArrayList<ArCollectionMasterModel> getARMasterDataNew(String cusID) {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = 0 order by CAST(date as date) Desc";

//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION +
//                " WHERE " + CUS_ID + " = ? AND " + STATUS + " = 0" +
//                " ORDER BY DATE(SUBSTR(date, 7, 4) || '-' || SUBSTR(date, 4, 2) || '-' || SUBSTR(date, 1, 2)) DESC";

//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION +
//                " WHERE " + CUS_ID + " = ? AND " + STATUS + " = 0" +
//                " ORDER BY " + DATE_SORT_COLUMN + " ASC";

        String selectQuery = "select A.* from(" +
                "SELECT * FROM " + TABLE_AR_COLLECTION +
                " WHERE " + CUS_ID + " = '"+cusID+"' AND " + STATUS + " = '0' UNION  "  +
                " SELECT * FROM " + TABLE_AR_COLLECTION +
                " WHERE " + CUS_ID + " = '"+cusID+"' AND " + STATUS + " = '1' AND CAST(pdc_amount AS REAL) != 0.00 ) A  "  +
                " ORDER BY " + DATE_SORT_COLUMN + " ASC";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ArCollectionMasterModel data = new ArCollectionMasterModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex(INVOICE_TOTAL_AMT)));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                data.setPdcAmount(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static long updateARCollectionAllocatedAmountStatusManual(String id, String status,String enteredamt) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        //values.put(INVOICE_BALANCE, String.format("%3f", 0.00));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " = ? ",
                INVOICE_NUMBER + " = '"+id+"' ",
//                new String[]{
//                        String.valueOf(id)
//                }
                null
        );
        db.close();

        return rowId;
    }

    public static long updateARCollectionAllocatedAmountStatusManual(SQLiteDatabase db,String id, String status,String enteredamt) {

        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        //values.put(INVOICE_BALANCE, String.format("%3f", 0.00));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " = ? ",
                INVOICE_NUMBER + " = '"+id+"' ",
//                new String[]{
//                        String.valueOf(id)
//                }
                null
        );

        return rowId;
    }

    public static long updateARCollectionBalanceAmountStatus(long id, String balAmt, String enteredamt) {

        final SQLiteDatabase db = open();

        ContentValues values = new ContentValues();
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(balAmt)));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                ID + " = ?",
                new String[]{
                        String.valueOf(id)
                }
        );

        db.close();
        return rowId;
    }

    public static long updateARCollectionBalanceAmountStatus(SQLiteDatabase db,long id, String balAmt, String enteredamt) {



        ContentValues values = new ContentValues();
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(balAmt)));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                ID + " = ?",
                new String[]{
                        String.valueOf(id)
                }
        );


        return rowId;
    }
    public static long updateARCollectionBalanceAmountStatusManual(String id, String balAmt, String enteredamt) {

        final SQLiteDatabase db = open();

        ContentValues values = new ContentValues();
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(balAmt)));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " =  ?",
                INVOICE_NUMBER + " ='"+id+"'",
//                new String[]{
//                        String.valueOf(id)
//    }
                null

        );

        db.close();
        return rowId;
    }

    public static long updateARCollectionBalanceAmountStatusManual(SQLiteDatabase db,String id, String balAmt, String enteredamt) {

        ContentValues values = new ContentValues();
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(balAmt)));
        values.put(PDC_AMOUNT, Double.parseDouble(String.format(Locale.US,"%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(enteredamt))));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " =  ?",
                INVOICE_NUMBER + " ='"+id+"'",
//                new String[]{
//                        String.valueOf(id)
//    }
                null

        );

        return rowId;
    }


    public static long updateARCollectionUpdateStatusByCusID(String cusID, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                CUS_ID + " = ? ",
                new String[]{
                        String.valueOf(cusID)
                }
        );
        db.close();

        return rowId;
    }

    public static long updateARCollectionAllocatedAmounts(String invId, String amount) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
               // INVOICE_ID + " = ? ",
                INVOICE_NUMBER + " = '"+invId+"' ",
//                new String[]{
//                        String.valueOf(invId)
//                }
                null
        );
        db.close();

        return rowId;
    }


    public static double GetPDCAMOUNTNew(String invID) {


        double amt = 0.00;
        // Select All Query
       // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + ID + " = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_NUMBER + " = '"+invID+"' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
       // Cursor cursor = db.rawQuery(selectQuery, new String[]{invID});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt =  Double.parseDouble(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amt;

    }
  public static double GetPDCAMOUNTNew(SQLiteDatabase db,String invID) {


        double amt = 0.00;
        // Select All Query
       // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + ID + " = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_NUMBER + " = '"+invID+"' ";
        // Open database for Read / Write
       // Cursor cursor = db.rawQuery(selectQuery, new String[]{invID});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt =  Double.parseDouble(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return amt;

    }





    public static double GetPDCAMOUNT(String invID, SQLiteDatabase db) {

        double pdcamt = 0.0;


        //String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_ID + " = ?" ;
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_NUMBER + " = '"+invID+"'" ;

       // Cursor cursor = db.rawQuery(selectQuery, new String[]{invID});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                pdcamt = Double.parseDouble(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return pdcamt;
    }

    public static long revertBalanceOfInvoices(String invID, String amt,Double pdcAmount,String paymode){
        final SQLiteDatabase db = open();

        double pdcamountold = GetPDCAMOUNT(invID, db);

        ContentValues values = new ContentValues();
        values.put(STATUS,0);
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(amt)));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        if(paymode.equals("CH"))
        {
            values.put(PDC_AMOUNT,pdcamountold-pdcAmount);
        }
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " = ?",
                INVOICE_NUMBER + " = '"+invID+"'",
//                new String[]{
//                        String.valueOf(invID)
//                }
                null
        );

        db.close();
        return rowId;
    }

    public static Date getArMinDate(String cusID) {

        List<Date> list =  new ArrayList<Date>();
        SimpleDateFormat format = new SimpleDateFormat("dd MMM yy - hh:mm aaa",Locale.ENGLISH);
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                try {
                    Date date = format.parse(cursor.getString(cursor.getColumnIndex(DATE)));
                    list.add(date);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        Date minDate = Collections.min(list);
        return minDate;
    }

    public static long updateInvoiceBalance(String invID,String amt) {
        final SQLiteDatabase db = open();

        // double pdcamountold = GetPDCAMOUNT(invID, db);

        ContentValues values = new ContentValues();
        // values.put(STATUS,0);
        values.put(INVOICE_BALANCE, String.format(Locale.US, "%" + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(amt)));
//        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//        if(paymode.equals("CH"))
//        {
//            values.put(PDC_AMOUNT,pdcamountold-pdcAmount);
//        }
        long rowId = db.update(
                TABLE_AR_COLLECTION,
                values,
                //INVOICE_ID + " = ?",
                INVOICE_NUMBER + " = '"+invID+"'",
//                new String[]{
//                        String.valueOf(invID)
//                }
                null
        );

        db.close();
        return rowId;

    }

        @Override
    public int compareTo(Date o) {
        return 0;
    }


    public static String getSingleInvoiceAmt(String invID,String cusID) {

     String amt = "0.00";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_ID + " = ? AND " + CUS_ID +  " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invID,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt = cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amt;
    }


    public static void updateARCollectionBalanceAmount(String invId,String custID ,String balAmt) {

        final SQLiteDatabase db = open();

        ContentValues values = new ContentValues();
        values.put(INVOICE_BALANCE, String.format(Locale.US,"%"+StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(balAmt)));
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
         db.update(
                TABLE_AR_COLLECTION,
                values,
              //  INVOICE_ID + " = ? AND " + CUS_ID + " = ?",
                 INVOICE_NUMBER + " = '"+invId+"' AND " + CUS_ID + " = '"+custID+"'",
                //new String[]{invId,custID}
                 null
        );

        db.close();
    }

    public static void getUpdateInvoiceAmt(String headID) {


        // Select All Query
//        String selectQuery = "UPDATE tb_AR_Collection_Master SET InvBal = Z.InvBal + Z.allocated_amt FROM (SELECT AD.inv_id, AD.allocated_amt, AM.InvBal FROM " +
//                "tb_AR_Collection_Header AS AH INNER JOIN tb_AR_Collection_Detail AS AD ON AD.header_id = AH.id inner join  tb_AR_Collection_Master As AM on AM.inv_ID = AD.inv_id AND AD.header_id = ?) " +
//                "Z WHERE tb_AR_Collection_Master.inv_ID = Z.inv_id";



//        String selectQuery = "UPDATE tb_AR_Collection_Master SET InvBal = Z.InvBal + Z.allocated_amt FROM (SELECT AD.inv_id, AD.allocated_amt, AM.InvBal FROM " +
//                "tb_AR_Collection_Header AS AH INNER JOIN tb_AR_Collection_Detail AS AD ON AD.header_id = AH.id inner join  tb_AR_Collection_Master As AM on AM.inv_ID = AD.inv_id AND AD.header_id = ?) " +
//                "Z WHERE tb_AR_Collection_Master.inv_ID = Z.inv_id";

    //    String selectQuery = String.format("UPDATE tb_AR_Collection_Master SET InvBal = Z.InvBal + Z.allocated_amt FROM (SELECT AD.inv_id, AD.allocated_amt, AM.InvBal FROM tb_AR_Collection_Header AS AH INNER JOIN tb_AR_Collection_Detail AS AD ON AD.header_id = AH.id inner join  tb_AR_Collection_Master As AM on AM.inv_ID = AD.inv_id AND AD.header_id = ?) Z WHERE tb_AR_Collection_Master.inv_ID = Z.inv_id");



//        UPDATE table_name
//        SET column1 = value1, column2 = value2...., columnN = valueN
//        WHERE [condition];



//        String selectQuery = "UPDATE tb_AR_Collection_Master SET" +
//                " InvBal = InvBal +  (select allocated_amt from tb_AR_Collection_Detail A where A.header_id = " + headID +
//                " and A.inv_id = tb_AR_Collection_Master.inv_ID )" +
//                " WHERE EXISTS (select allocated_amt from tb_AR_Collection_Detail A where A.header_id = " + headID +
//                " and A.inv_id = tb_AR_Collection_Master.inv_ID " +
//                "and cast(A.allocated_amt as decimal(18,2)) > 0)" ;
        String selectQuery = "UPDATE tb_AR_Collection_Master SET" +
                " InvBal = InvBal +  (select allocated_amt from tb_AR_Collection_Detail A where A.header_id = " + headID +
                " and A.inv_number = tb_AR_Collection_Master.inv_InvoiceID )" +
                " WHERE EXISTS (select allocated_amt from tb_AR_Collection_Detail A where A.header_id = " + headID +
                " and A.inv_number = tb_AR_Collection_Master.inv_InvoiceID " +
                "and cast(A.allocated_amt as decimal(18,2)) > 0)" ;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
      //  Cursor cursor =
                db.rawQuery(selectQuery, null);
          //      db.execSQL(selectQuery);

//

//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                amt = cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
        db.close();

    }





    public static float getARSum() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + INVOICE_TOTAL_AMT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION;


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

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
    public static String getBalanceAmt(String customerID) {
        String name = "";
        //String selectQuery = "SELECT " + INVOICE_BALANCE + " FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_ID + " = ?";
        String selectQuery = "SELECT " + INVOICE_BALANCE + " FROM " + TABLE_AR_COLLECTION + " WHERE " + INVOICE_NUMBER + " = '"+customerID+"'";
        final SQLiteDatabase db = open();
        //Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE));
            cursor.close();
        }
        db.close();
        return name;
    }

    public static ArrayList<ArCollectionMasterModel> getARMasterData1() {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_TEMP + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = 0 order by CAST(date as date) Desc";

//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_TEMP +
//                " WHERE " + CUS_ID + " = ? " +
//                " ORDER BY DATE(SUBSTR(date, 7, 4) || '-' || SUBSTR(date, 4, 2) || '-' || SUBSTR(date, 1, 2)) DESC";

        String selectQuery ="SELECT a.inv_ID,a.InvBal, a.Date,a.inv_InvoiceID,a.inv_TotalAmount, c.rcs_CreditDays,c.customer_id from tb_AR_Collection_Master a \n" +
                "INNER JOIN tb_Customer c on c.customer_id = a.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ArCollectionMasterModel data = new ArCollectionMasterModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex("inv_TotalAmount")));
                data.setCustomer_credit_days(cursor.getString(cursor.getColumnIndex("rcs_CreditDays")));
                data.setCustomer_id(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex("InvBal")));
                // data.setPdcAmount(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
//                data.setStatus(cursor.getString(cursor.getColumnIndex(ALLOCATED_AMOUNT)));
//                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));
                //data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<ArCollectionMasterModel> getARMasterOutstandingDO() {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_TEMP + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = 0 order by CAST(date as date) Desc";

//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_TEMP +
//                " WHERE " + CUS_ID + " = ? " +
//                " ORDER BY DATE(SUBSTR(date, 7, 4) || '-' || SUBSTR(date, 4, 2) || '-' || SUBSTR(date, 1, 2)) DESC";

        String selectQuery ="SELECT a.inv_ID,a.InvBal, a.Date,a.inv_InvoiceID,a.inv_TotalAmount, c.customer_credit_days,c.customer_id from tb_AR_Collection_Master a \n" +
                "INNER JOIN tb_Customer c on c.customer_id = a.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ArCollectionMasterModel data = new ArCollectionMasterModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
//                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex(INVOICE_TOTAL_AMT)));
                data.setCustomer_credit_days(cursor.getString(cursor.getColumnIndex("customer_credit_days")));
                data.setCustomer_id(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<CustomerDataModel> getCustomerData() {

        ArrayList<CustomerDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery ="SELECT distinct c.customer_id,c.customer_name,c.customer_code,c.cus_NameArabic from tb_AR_Collection_Master a \n" +
                "INNER JOIN tb_Customer c on c.customer_id = a.cus_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel data = new CustomerDataModel();
                data.setCus_Name(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCus_Code(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<ArCollectionMasterModel> getOverdueDetailsForhome() {

        ArrayList<ArCollectionMasterModel> model = new ArrayList<>();

        String selectQuery =
                "SELECT a.*, c.isScheduled ,c.rcs_CreditDays,c.csh_DueDateSettings"+
                        " FROM " + TABLE_AR_COLLECTION + " a " +
                        " INNER JOIN   tb_Customer c ON a." + CUS_ID + " = c.customer_id " +
                        " WHERE a." + STATUS + " = 0 " +
                        " AND CAST(a." + INVOICE_BALANCE + " AS REAL) > 0.00 " +
                        " AND c.isScheduled = 'Y' " +
                        " ORDER BY a." + DATE_SORT_COLUMN + " ASC";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                ArCollectionMasterModel data = new ArCollectionMasterModel();

                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInvId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setInvNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setInvTotalAmt(cursor.getString(cursor.getColumnIndex(INVOICE_TOTAL_AMT)));
                data.setInvBalance(cursor.getString(cursor.getColumnIndex(INVOICE_BALANCE)));
                data.setPdcAmount(cursor.getString(cursor.getColumnIndex(PDC_AMOUNT)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setMode_status(cursor.getString(cursor.getColumnIndex(MODE_STATUS)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setOid_InvoiceDueDate(cursor.getString(cursor.getColumnIndex(OID_INVOICEDUEDATE)));
                data.setCustomer_credit_days(cursor.getString(cursor.getColumnIndex("rcs_CreditDays")));
                data.setCsh_DueDateSettings(cursor.getString(cursor.getColumnIndex("csh_DueDateSettings")));

                // If you want to store isScheduled in model (optional)
                // data.setIsScheduled(cursor.getString(cursor.getColumnIndex(IS_SCHEDULED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static double getTotalInvoiceBalance(String cusId) {
        double totalBalance = 0.0;

        String query = "SELECT SUM(CAST(" + INVOICE_BALANCE + " AS REAL)) AS total_balance " +
                "FROM " + TABLE_AR_COLLECTION + " WHERE " + CUS_ID + " = ?";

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

}
