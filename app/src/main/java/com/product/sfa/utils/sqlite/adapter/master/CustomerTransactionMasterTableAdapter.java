package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class CustomerTransactionMasterTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_TRANSACTION_MASTER = "tb_CustomerTransactionMaster";

    //Columns
    private static final String TRN_ID = "trn_ID";
    private static final String TRN_NAME = "trn_Name";
    private static final String TRN_ORDERSEQ = "trn_OrderSeq";
    private static final String TRN_ENABLE = "trn_Enable";
    private static final String TRN_APPINDEX = "trn_AppIndex";
    private static final String TRN_ARNAME = "trn_arname";



    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_TRANSACTION_MASTER
            + "("

            + TRN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRN_NAME + " TEXT NOT NULL UNIQUE,"
            + TRN_ORDERSEQ + " TEXT,"
            + TRN_ENABLE + " TEXT,"
            + TRN_APPINDEX + " TEXT,"
            + TRN_ARNAME + " TEXT"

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

                    values.put(TRN_ID , object.get("trn_ID") == null || object.get("trn_ID").isJsonNull() ? "" : object.get("trn_ID").getAsString());
                    values.put(TRN_NAME, object.get("trn_Name") == null || object.get("trn_Name").isJsonNull() ? "" : object.get("trn_Name").getAsString());
                    values.put(TRN_ORDERSEQ , object.get("trn_OrderSeq") == null || object.get("trn_OrderSeq").isJsonNull() ? "" : object.get("trn_OrderSeq").getAsString());
                    values.put(TRN_ENABLE  , object.get("trn_Enable") == null || object.get("trn_Enable").isJsonNull() ? "" : object.get("trn_Enable").getAsString());
                    values.put(TRN_APPINDEX , object.get("trn_AppIndex") == null || object.get("trn_AppIndex").isJsonNull() ? "" : object.get("trn_AppIndex").getAsString());
                    values.put(TRN_ARNAME , object.get("trn_ArName") == null || object.get("trn_ArName").isJsonNull() ? "" : object.get("trn_ArName").getAsString());
                    int updatedCount = db.update(TABLE_CUSTOMER_TRANSACTION_MASTER, values, "trn_ID = " + object.get("trn_ID")  + "", null);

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
    public static ArrayList<CustomerDataModel> getSingleCustomerType() {

        ArrayList<CustomerDataModel> customerList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER +" ORDER BY " + TRN_APPINDEX + " ASC";
        String selectQuery = "SELECT * FROM tb_CustomerTransactionMaster ORDER BY CAST(trn_AppIndex AS INTEGER) ASC";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerDataModel model = new CustomerDataModel();
//
                model.setTrn_ID(cursor.getString(cursor.getColumnIndex(TRN_ID)));
                model.setTrn_Name(cursor.getString(cursor.getColumnIndex(TRN_NAME)));
                model.setTrn_OrderSeq(cursor.getString(cursor.getColumnIndex(TRN_ORDERSEQ)));
                model.setTrn_AppIndex(cursor.getString(cursor.getColumnIndex(TRN_APPINDEX)));
                model.setTrn_Enable(cursor.getString(cursor.getColumnIndex(TRN_ENABLE)));
                model.setTrn_arName(cursor.getString(cursor.getColumnIndex(TRN_ARNAME)));

                customerList.add(model);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerList;
    }

    @SuppressLint("Range")
    public static String getEnableStatusFromId(String catID){
        String catName = "";
        // Select All Query
        String selectQuery = "SELECT "+ TRN_ENABLE +" FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + TRN_APPINDEX + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                catName = (cursor.getString(cursor.getColumnIndex(TRN_ENABLE)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return catName;
    }
    @SuppressLint("Range")
    public static String getTRN_NameFromId(String catID){
        String TrnName = "";
        // Select All Query
        String selectQuery = "SELECT "+ TRN_NAME +" FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + TRN_APPINDEX + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                TrnName = (cursor.getString(cursor.getColumnIndex(TRN_NAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return TrnName;
    }
    public static String getTRN_Arabic_NameFromId(String catID){
        String TrnName = "";
        // Select All Query
        String selectQuery = "SELECT "+ TRN_ARNAME +" FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + TRN_APPINDEX + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TrnName = (cursor.getString(cursor.getColumnIndex(TRN_ARNAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return TrnName;
    }
    @SuppressLint("Range")
    public static String getArabicTRN_NameFromId(String catID){
        String TrnName = "";
        // Select All Query
        String selectQuery = "SELECT "+ TRN_ARNAME +" FROM " + TABLE_CUSTOMER_TRANSACTION_MASTER + " WHERE " + TRN_APPINDEX + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                TrnName = (cursor.getString(cursor.getColumnIndex(TRN_ARNAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return TrnName;
    }

}
