package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class FrequentlyBoughtOrderItemsTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";

    //Table Name
    private static final String TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER = "tb_Frequently_Bought_Items_Order";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String PRD_ID = "prd_ID";
    private static final String PRD_CODE = "prd_Code";
    private static final String PRD_NAME = "prd_Name";
    private static final String PRD_SPEC = "prd_Spec";
    private static final String FREQUENCY = "Frequency";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_FREQUENTLY_BOUGHT_ITEMS_ORDER_TABLE = "CREATE TABLE " + TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_SPEC + " TEXT,"
            + FREQUENCY + " TEXT,"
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

        db.execSQL(CREATE_FREQUENTLY_BOUGHT_ITEMS_ORDER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER);
    }

    public static void deleteData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(PRD_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());
                    values.put(PRD_CODE, object.get("prd_Code") == null || object.get("prd_Code").isJsonNull() ? "" : object.get("prd_Code").getAsString());
                    values.put(PRD_NAME, object.get("prd_Name") == null || object.get("prd_Name").isJsonNull() ? "" : object.get("prd_Name").getAsString());
                    values.put(PRD_SPEC, object.get("prd_Spec") == null || object.get("prd_Spec").isJsonNull() ? "" : object.get("prd_Spec").getAsString());
                    values.put(FREQUENCY, object.get("Frequency") == null || object.get("Frequency").isJsonNull() ? "" : object.get("Frequency").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());



                    db.insert(TABLE_FREQUENTLY_BOUGHT_ITEMS_ORDER, null, values);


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
