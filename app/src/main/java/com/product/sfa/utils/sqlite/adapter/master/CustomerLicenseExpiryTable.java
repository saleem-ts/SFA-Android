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
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class CustomerLicenseExpiryTable {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_LICENCE_EXPIRY = "tb_CustomerLicenceExpiry";

    //Columns
    private static final String ID = "id";
    private static final String CUSTOMER_ID = "cusID";
    private static final String EXPIRY_DATE = "ExpiryDate";

    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_LICENCE_EXPIRY
            + "("

            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUSTOMER_ID + " TEXT NOT NULL UNIQUE,"
            + EXPIRY_DATE + " TEXT" + ")";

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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_LICENCE_EXPIRY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_LICENCE_EXPIRY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER_LICENCE_EXPIRY);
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

                    values.put(CUSTOMER_ID, object.get("cusID") == null || object.get("cusID").isJsonNull() ? "" : object.get("cusID").getAsString());

                    values.put(EXPIRY_DATE, object.get("ExpiryDate") == null || object.get("ExpiryDate").isJsonNull() ? "" : object.get("ExpiryDate").getAsString());

                    int updatedCount = db.update(TABLE_CUSTOMER_LICENCE_EXPIRY, values, "cusID = " + object.get("cusID")  + "", null);

                    if(updatedCount <= 0){
                        db.insert(TABLE_CUSTOMER_LICENCE_EXPIRY, null, values);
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


    public static int IsExist(String cus_ID) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_LICENCE_EXPIRY + " WHERE " + CUSTOMER_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{cus_ID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String getExpDate(String cus_ID) {

        String isExits = "";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_LICENCE_EXPIRY + " WHERE " + CUSTOMER_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{cus_ID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = (cursor.getString(cursor.getColumnIndex(EXPIRY_DATE)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static CustomerDataModel getData(String cusID) {

        CustomerDataModel model = new CustomerDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_LICENCE_EXPIRY + " WHERE " + CUSTOMER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setRcs_IsRemarkAR(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
                model.setRcs_IsSignatureAR(cursor.getString(cursor.getColumnIndex(EXPIRY_DATE)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
