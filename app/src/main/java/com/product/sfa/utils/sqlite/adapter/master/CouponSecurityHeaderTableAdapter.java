package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class CouponSecurityHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_TRANSACTION_MASTER = "tb_CouponSecurityHeader";

    //Columns
    private static final String CUS_ID = "CusID";
    private static final String CUS_CODE = "CusCode";
    private static final String CUS_NAME = "CusName";
    private static final String CURR_AVAILABLE_DEPOSIT = "CurrAvailableDeposit";
    private static final String CURR_RB_STOCK_VALUE = "CurrRBStockValue";
    private static final String CURR_RB_STOCK_COUNT = "TotCurrRBStockCount";


    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_TRANSACTION_MASTER
            + "("

            + CUS_ID + " TEXT NOT NULL UNIQUE,"
            + CUS_CODE + " TEXT,"
            + CUS_NAME + " TEXT,"
            + CURR_AVAILABLE_DEPOSIT + " TEXT,"
            + CURR_RB_STOCK_VALUE + " TEXT,"
            + CURR_RB_STOCK_COUNT+ " TEXT"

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
        db.execSQL(CREATE_CUSTOMER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_TRANSACTION_MASTER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_TRANSACTION_MASTER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER_TRANSACTION_MASTER);
    }

    public static void deleteCustomerData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUSTOMER_TRANSACTION_MASTER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete Customer data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CUS_ID , object.get("CusID") == null || object.get("CusID").isJsonNull() ? "" : object.get("CusID").getAsString());
                    values.put(CUS_CODE, object.get("CusCode") == null || object.get("CusCode").isJsonNull() ? "" : object.get("CusCode").getAsString());
                    values.put(CUS_NAME , object.get("CusName") == null || object.get("CusName").isJsonNull() ? "" : object.get("CusName").getAsString());
                    values.put(CURR_AVAILABLE_DEPOSIT  , object.get("CurrAvailableDeposit") == null || object.get("CurrAvailableDeposit").isJsonNull() ? "" : object.get("CurrAvailableDeposit").getAsString());
                    values.put(CURR_RB_STOCK_VALUE , object.get("CurrRBStockValue") == null || object.get("CurrRBStockValue").isJsonNull() ? "" : object.get("CurrRBStockValue").getAsString());
                    values.put(CURR_RB_STOCK_COUNT , object.get("TotCurrRBStockCount") == null || object.get("TotCurrRBStockCount").isJsonNull() ? "" : object.get("TotCurrRBStockCount").getAsString());

                    int updatedCount = db.update(TABLE_CUSTOMER_TRANSACTION_MASTER, values, "CusID = " + object.get("CusID")  + "", null);

                    if(updatedCount <= 0){
//                        values.put(TRANSACTION_COUNT, "0");
                        db.insert(TABLE_CUSTOMER_TRANSACTION_MASTER, null, values);
                    }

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

    @SuppressLint("Range")
    public static String getTotCurrRBStockCount(String customerID) {
        String name = "0";
        String selectQuery = "SELECT " + CURR_RB_STOCK_COUNT + " FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + CUS_ID + " = ?";
        final SQLiteDatabase db = open();
        Log.d("getTotCurrRBStockCount",selectQuery);
        Log.d("customerID",customerID);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                name = cursor.getString(cursor.getColumnIndex(CURR_RB_STOCK_COUNT));
                cursor.close();
            }
        }
        db.close();
        return name;
    }



    public static String getCurrAvailableDeposit(String subName) {

        String subId = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                subId = cursor.getString(cursor.getColumnIndex(CURR_AVAILABLE_DEPOSIT));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subId;
    }


    public static String getRBStockValue(String subName) {

        String subId = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                subId = cursor.getString(cursor.getColumnIndex(CURR_RB_STOCK_VALUE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subId;
    }




}
