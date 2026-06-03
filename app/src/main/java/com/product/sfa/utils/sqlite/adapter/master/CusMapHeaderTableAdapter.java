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
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class CusMapHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_HEADER = "tb_cus_map_header";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String TOTAL_AMT = "total_Amt";
    private static final String CPM_PMG_ID = "cpm_pmg_id";


    //Create table query
    private static final String CREATE_CUS_MAP_HEADER = "CREATE TABLE " + TABLE_CUS_MAP_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + CPM_PMG_ID + " TEXT"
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
    public static int deleteCusMapHeaderId(String customerId) {

        final SQLiteDatabase db = open();
        int rows = 0;
        db.beginTransaction();
        try {
            rows = db.delete(TABLE_CUS_MAP_HEADER, CUS_ID + " = ?", new String[]{customerId});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteCusMapHeader exception : " + e.getMessage());

        } finally {
            db.endTransaction();
            db.close();
        }
        return rows;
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

                    String cusId = object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString();
                    String cpmPmgId = object.get("cpm_pmg_ID") == null || object.get("cpm_pmg_ID").isJsonNull() ? "" : object.get("cpm_pmg_ID").getAsString();

                    if (!cusId.isEmpty()) {
                        Cursor cursor = db.query(
                                TABLE_CUS_MAP_HEADER,
                                new String[]{CUS_ID},
                                CUS_ID + " = ?",
                                new String[]{cusId},
                                null, null, null
                        );

                        if (cursor != null && cursor.moveToFirst()) {
                            db.delete(TABLE_CUS_MAP_HEADER, CUS_ID + " = ?", new String[]{cusId});
                        }

                        if (cursor != null) {
                            cursor.close();
                        }
                    }

                    values.put(CUS_ID, cusId);
                    values.put(CPM_PMG_ID, cpmPmgId);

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

        public static void insertDataManual(String json) {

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

                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(CPM_PMG_ID, object.get("cpm_pmg_ID") == null || object.get("cpm_pmg_ID").isJsonNull() ? "" : object.get("cpm_pmg_ID").getAsString());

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
    public static void insertAllCusMapHeader(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(CPM_PMG_ID, strings[1]);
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

    public static int IsItemExits(String itmId) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_CUS_MAP_HEADER + " WHERE " + CUS_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CUS_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;

    }

    public static int IsMustsellItemExits(String cusid) {

        int isExits = 0;


        String selectQuery = "select 1 as data  from tb_cus_map_detail b  " +
        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id where c.cus_id="+cusid+" ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex("data")));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;

    }
}
