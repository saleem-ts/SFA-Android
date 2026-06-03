package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;

import androidx.annotation.RequiresApi;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.KPIs.SpecialPricing.KPISpecialPricingDataModel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class CusSpecialPriceHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_HEADER = "tb_cus_secial_price_header";

    //Columns
    private static final String ID = "id";
    private static final String RCS_CUS_ID = "rcs_cus_id";
    private static final String PRH_ID = "prh_id";
    private static final String PRH_PAYMODE = "prh_paymode";
    private static final String PRH_CODE = "prhCode";
    private static final String PRH_NAME = "prhName";
    private static final String START_DATE = "StartDate";
    private static final String START_DATE_NEW = "StartDate_new";
    private static final String END_DATE = "EndDate";
    private static final String S_DATE = "sDate";



    //Create table query
    private static final String CREATE_CUS_MAP_HEADER = "CREATE TABLE " + TABLE_CUS_MAP_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + RCS_CUS_ID + " TEXT,"
            + PRH_ID + " TEXT,"
            + PRH_PAYMODE + " TEXT,"
            + PRH_CODE + " TEXT,"
            + PRH_NAME + " TEXT,"
            + START_DATE + " TEXT,"
            + START_DATE_NEW + " TEXT,"
            + END_DATE + " TEXT,"
            + S_DATE + " TEXT"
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
        db.execSQL(CREATE_CUS_MAP_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUS_MAP_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUS_MAP_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteCustomerItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_HEADER, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int deleteCustomerItemsDataById(String customerId) {

        final SQLiteDatabase db = open();
        int rows = 0;
        db.beginTransaction();
        try {
            rows = db.delete(TABLE_CUS_MAP_HEADER, RCS_CUS_ID + " = ?", new String[]{customerId});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteCusMapHeader exception : " + e.getMessage());

        } finally {
            db.endTransaction();
            db.close();
        }
        return rows;
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUS_MAP_HEADER);
    }

    public static void deleteCusMapHeader(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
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
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(RCS_CUS_ID, object.get("rcs_cus_ID") == null || object.get("rcs_cus_ID").isJsonNull() ? "" : object.get("rcs_cus_ID").getAsString());
                    values.put(PRH_ID, object.get("prhID") == null || object.get("prhID").isJsonNull() ? "" : object.get("prhID").getAsString());
                    values.put(PRH_PAYMODE, object.get("prh_PayMode") == null || object.get("prh_PayMode").isJsonNull() ? "" : object.get("prh_PayMode").getAsString());
                    values.put(PRH_CODE, object.get("prhCode") == null || object.get("prhCode").isJsonNull() ? "" : object.get("prhCode").getAsString());
                    values.put(PRH_NAME, object.get("prhName") == null || object.get("prhName").isJsonNull() ? "" : object.get("prhName").getAsString());
                    values.put(START_DATE, object.get("StartDate") == null || object.get("StartDate").isJsonNull() ? "" : object.get("StartDate").getAsString());
                    values.put(END_DATE, object.get("EndDate") == null || object.get("EndDate").isJsonNull() ? "" : object.get("EndDate").getAsString());
                    values.put(S_DATE, object.get("SDate") == null || object.get("SDate").isJsonNull() ? "" : object.get("SDate").getAsString());

                    values.put(START_DATE_NEW, object.get("SDate") == null || object.get("SDate").isJsonNull() ? "" : object.get("SDate").getAsString());


//                    String dateStr = object.get("StartDate") == null || object.get("StartDate").isJsonNull() ? "" : object.get("StartDate").getAsString();
//
//
//                    // Parse the date string to a LocalDate object
//                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
//                    LocalDate dateObj = LocalDate.parse(dateStr, formatter);
//
//                    // Format the LocalDate object as desired
//                    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");
//
//                    String S=dateObj.format(outputFormatter);

//                    values.put(START_DATE_NEW,SDate );


                    db.insert(TABLE_CUS_MAP_HEADER, null, values);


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
    public static void insertDataCusProfile(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            // Optional: Remove this if you only want to delete specific records based on ID
            // db.delete(TABLE_CUS_MAP_HEADER, null, null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    String rcsCusId = object.get("rcs_cus_ID") == null || object.get("rcs_cus_ID").isJsonNull() ? "" : object.get("rcs_cus_ID").getAsString();

                    // Skip if ID is empty
                    if (!rcsCusId.isEmpty()) {
                        // Check if record exists
                        Cursor cursor = db.query(
                                TABLE_CUS_MAP_HEADER,
                                new String[]{RCS_CUS_ID},
                                RCS_CUS_ID + " = ?",
                                new String[]{rcsCusId},
                                null, null, null
                        );

                        if (cursor != null && cursor.moveToFirst()) {
                            // Delete existing record
                            db.delete(TABLE_CUS_MAP_HEADER, RCS_CUS_ID + " = ?", new String[]{rcsCusId});
                        }

                        if (cursor != null) {
                            cursor.close();
                        }
                    }

                    // Now put values and insert
                    values.put(RCS_CUS_ID, rcsCusId);
                    values.put(PRH_ID, object.get("prhID") == null || object.get("prhID").isJsonNull() ? "" : object.get("prhID").getAsString());
                    values.put(PRH_PAYMODE, object.get("prh_PayMode") == null || object.get("prh_PayMode").isJsonNull() ? "" : object.get("prh_PayMode").getAsString());
                    values.put(PRH_CODE, object.get("prhCode") == null || object.get("prhCode").isJsonNull() ? "" : object.get("prhCode").getAsString());
                    values.put(PRH_NAME, object.get("prhName") == null || object.get("prhName").isJsonNull() ? "" : object.get("prhName").getAsString());
                    values.put(START_DATE, object.get("StartDate") == null || object.get("StartDate").isJsonNull() ? "" : object.get("StartDate").getAsString());
                    values.put(END_DATE, object.get("EndDate") == null || object.get("EndDate").isJsonNull() ? "" : object.get("EndDate").getAsString());
                    values.put(S_DATE, object.get("SDate") == null || object.get("SDate").isJsonNull() ? "" : object.get("SDate").getAsString());
                    values.put(START_DATE_NEW, object.get("SDate") == null || object.get("SDate").isJsonNull() ? "" : object.get("SDate").getAsString());

                    db.insert(TABLE_CUS_MAP_HEADER, null, values);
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
            db.close();
        }
    }

    public static void insertAllCusMapHeader(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(RCS_CUS_ID, strings[0]);
                values.put(PRH_ID, strings[1]);
                values.put(PRH_PAYMODE, strings[2]);
                db.insert(TABLE_CUS_MAP_HEADER, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<KPISpecialPricingDataModel> GetAllSpecialPricing() {

        ArrayList<KPISpecialPricingDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT A.* FROM ( SELECT Distinct prhCode,prhName,prh_id From " + TABLE_CUS_MAP_HEADER +  ") A  order by A.prhName asc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);
//        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                KPISpecialPricingDataModel data = new KPISpecialPricingDataModel();
//            data.setKeyID(String.valueOf(key));

                data.setSpCode(cursor.getString(cursor.getColumnIndex("prhCode")));
                data.setSpName(cursor.getString(cursor.getColumnIndex("prhName")));
                data.setPrh_id(cursor.getString(cursor.getColumnIndex("prh_id")));

//                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
//            key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
