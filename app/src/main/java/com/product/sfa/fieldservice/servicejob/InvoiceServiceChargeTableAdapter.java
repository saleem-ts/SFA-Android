package com.product.sfa.fieldservice.servicejob;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvoiceServiceChargeTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVOICE_SERVICE_CHARGE = "tb_invoice_service_charge";

    //Columns
    private static final String ID = "id";
    private static final String SERVICE_NAME = "service_name";
    private static final String SERVICE_ID = "service_id";
    private static final String CUS_ID = "cus_id";
    private static final String REQ_ID = "req_id";
    private static final String PRICE = "price";
    private static final String HEADER_ID = "head_id";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    //Create table query
    private static final String CREATE_INVOICE_SERVICE_CHARGE_TABLE = "CREATE TABLE " + TABLE_INVOICE_SERVICE_CHARGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SERVICE_NAME + " TEXT,"
            + SERVICE_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + REQ_ID + " TEXT,"
            + PRICE + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + HEADER_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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
        db.execSQL(CREATE_INVOICE_SERVICE_CHARGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_SERVICE_CHARGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_SERVICE_CHARGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_INVOICE_SERVICE_CHARGE);
    }

    public static void deleteCurrencyData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_SERVICE_CHARGE, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllServiceData(ArrayList<ServiceChargeArrayList> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                String[] whereArgs = {model.get(i).getServiceId()};
                db.delete(TABLE_INVOICE_SERVICE_CHARGE, SERVICE_ID + " = ?", whereArgs);
                ContentValues values = new ContentValues();
                values.put(SERVICE_NAME, model.get(i).getServiceName());
                values.put(SERVICE_ID, model.get(i).getServiceId());
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(REQ_ID, model.get(i).getReqId());
                values.put(PRICE, model.get(i).getPrice());
                values.put(HEADER_ID, model.get(i).getpKey());
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_INVOICE_SERVICE_CHARGE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ServiceChargeArrayList> getAllServiceData(String reqID) {


        ArrayList<ServiceChargeArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_SERVICE_CHARGE + " WHERE " + REQ_ID + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceChargeArrayList data = new ServiceChargeArrayList();
                data.setServiceId(cursor.getString(cursor.getColumnIndex(SERVICE_ID)));
                data.setServiceName(cursor.getString(cursor.getColumnIndex(SERVICE_NAME)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRICE)));
                data.setReqId(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return list;
    }
    public static ArrayList<ServiceChargeArrayList> getNotUploadData(String pKey) {


        ArrayList<ServiceChargeArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_SERVICE_CHARGE + " where "+HEADER_ID + " = ? and "+ UPLOAD_STATUS + " ='N'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceChargeArrayList data = new ServiceChargeArrayList();
                data.setServiceId(cursor.getString(cursor.getColumnIndex(SERVICE_ID)));
                data.setServiceName(cursor.getString(cursor.getColumnIndex(SERVICE_NAME)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRICE)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return list;
    }
    public static void updateUploadStatus(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_INVOICE_SERVICE_CHARGE, values, HEADER_ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}


