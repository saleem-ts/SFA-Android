package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class CouponSecurityDetailTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_TRANSACTION_MASTER = "tb_CouponSecurityDetail";

    //Columns
    private static final String PRD_ID = "prdId";
    private static final String PRD_CODE = "prdCode";
    private static final String PRD_NAME = "prdName";
    private static final String DEPOSIT_VALUE = "DepositValue";
    private static final String QUANTITY = "Quantity";
    private static final String LINETOTAL = "LineTotal";
    private static final String CUS_ID = "cusID";
    private static final String CES_INV_ID = "ces_Inv_ID";
    private static final String INV_INVOICE_ID = "inv_InvoiceID";





    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_TRANSACTION_MASTER
            + "("

            + PRD_ID + " TEXT NOT NULL ,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + DEPOSIT_VALUE + " TEXT,"
            + QUANTITY + " TEXT,"
            + LINETOTAL + " TEXT,"
            + CUS_ID+ " TEXT,"
            + CES_INV_ID+ " TEXT,"
            + INV_INVOICE_ID+ " TEXT"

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
            db.delete(TABLE_CUSTOMER_TRANSACTION_MASTER,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(PRD_ID , object.get("prdId") == null || object.get("prdId").isJsonNull() ? "" : object.get("prdId").getAsString());
                    values.put(PRD_CODE, object.get("prdCode") == null || object.get("prdCode").isJsonNull() ? "" : object.get("prdCode").getAsString());
                    values.put(PRD_NAME , object.get("prdName") == null || object.get("prdName").isJsonNull() ? "" : object.get("prdName").getAsString());
                    values.put(DEPOSIT_VALUE  , object.get("DepositValue") == null || object.get("DepositValue").isJsonNull() ? "" : object.get("DepositValue").getAsString());
                    values.put(QUANTITY , object.get("Quantity") == null || object.get("Quantity").isJsonNull() ? "" : object.get("Quantity").getAsString());
                    values.put(LINETOTAL , object.get("LineTotal") == null || object.get("LineTotal").isJsonNull() ? "" : object.get("LineTotal").getAsString());
                    values.put(CUS_ID , object.get("cusID") == null || object.get("cusID").isJsonNull() ? "" : object.get("cusID").getAsString());
                    values.put(INV_INVOICE_ID , object.get("inv_InvoiceID") == null || object.get("inv_InvoiceID").isJsonNull() ? "" : object.get("inv_InvoiceID").getAsString());
                    values.put( CES_INV_ID, object.get("ces_Inv_ID") == null || object.get("ces_Inv_ID").isJsonNull() ? "" : object.get("ces_Inv_ID").getAsString());


//                        values.put(TRANSACTION_COUNT, "0");
                        db.insert(TABLE_CUSTOMER_TRANSACTION_MASTER, null, values);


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





}
