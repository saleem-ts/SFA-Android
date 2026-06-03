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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.io.IOException;
import java.io.StringReader;

public class GetWebserviceTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_GET_WEBSERVICE = "tb_GetWebservice";

    //Columns
    private static final String AWS_ID = "aws_ID";
    private static final String ASW_CODE = "asw_Code";
    private static final String ASW_NAME = "asw_Name";
    private static final String TRN_APPINDEX = "trn_AppIndex";
    private static final String STATUS = "Status";
    private static final String AWS_TAG = "aws_Tag";



    //Create table query
    private static final String CREATE_CUSTOMER_TABLE = "CREATE TABLE " + TABLE_GET_WEBSERVICE
            + "("

            + AWS_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASW_CODE + " TEXT NOT NULL UNIQUE,"
            + ASW_NAME + " TEXT,"
            + TRN_APPINDEX + " TEXT,"
            + STATUS + " TEXT,"
            + AWS_TAG + " TEXT"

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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_GET_WEBSERVICE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_GET_WEBSERVICE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_GET_WEBSERVICE);
    }

    public static void deleteCustomerData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_GET_WEBSERVICE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete Customer data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertData(String json) {

        int counter = 0;
        int k=0;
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

                    values.put(AWS_ID , object.get("aws_ID") == null || object.get("aws_ID").isJsonNull() ? "" : object.get("aws_ID").getAsString());
                    values.put(ASW_CODE, object.get("asw_Code") == null || object.get("asw_Code").isJsonNull() ? "" : object.get("asw_Code").getAsString());
                    values.put(ASW_NAME , object.get("asw_Name") == null || object.get("asw_Name").isJsonNull() ? "" : object.get("asw_Name").getAsString());
                    values.put(TRN_APPINDEX , object.get("trn_AppIndex") == null || object.get("trn_AppIndex").isJsonNull() ? "" : object.get("trn_AppIndex").getAsString());
                    values.put(STATUS, object.get("Status") == null || object.get("Status").isJsonNull() ? "" : object.get("Status").getAsString());
                    values.put(AWS_TAG, object.get("aws_Tag") == null || object.get("aws_Tag").isJsonNull() ? "" : object.get("aws_Tag").getAsString());

                    int updatedCount = db.update(TABLE_GET_WEBSERVICE, values, "aws_ID = " + object.get("aws_ID")  + "", null);

                    if(updatedCount <= 0){
//                        values.put(TRANSACTION_COUNT, "0");
                  int count = (int) db.insert(TABLE_GET_WEBSERVICE, null, values);
                  if (count>0){
                      k++;
                  }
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
        return k;
    }
    public static int insertDatanew(String json) {

        int counter = 0;
        int k = 0;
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

                    String awsId = object.get("aws_ID") == null || object.get("aws_ID").isJsonNull()
                            ? ""
                            : object.get("aws_ID").getAsString();

                    values.put(AWS_ID, awsId);
                    values.put(ASW_CODE, object.get("asw_Code") == null || object.get("asw_Code").isJsonNull() ? "" : object.get("asw_Code").getAsString());
                    values.put(ASW_NAME, object.get("asw_Name") == null || object.get("asw_Name").isJsonNull() ? "" : object.get("asw_Name").getAsString());
                    values.put(TRN_APPINDEX, object.get("trn_AppIndex") == null || object.get("trn_AppIndex").isJsonNull() ? "" : object.get("trn_AppIndex").getAsString());
                    values.put(STATUS, object.get("Status") == null || object.get("Status").isJsonNull() ? "" : object.get("Status").getAsString());
                    values.put(AWS_TAG, object.get("aws_Tag") == null || object.get("aws_Tag").isJsonNull() ? "" : object.get("aws_Tag").getAsString());

                    // ✅ Use parameterized query for safety
                    int updatedCount = db.update(
                            TABLE_GET_WEBSERVICE,
                            values,
                            "aws_ID = ?",
                            new String[]{awsId}
                    );

                    if (updatedCount > 0) {
                        // Row updated → count it
                        k += updatedCount;
                    } else {
                        // Insert since no row exists
                        long count = db.insert(TABLE_GET_WEBSERVICE, null, values);
                        if (count > 0) {
                            k++;
                        }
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
        return k;
    }


}
