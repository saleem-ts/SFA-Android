package com.product.sfa.utils.sqlite.adapter;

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

public class TransferInRouteItemsTableAdapter {
    private static final String TAG = "DBTransOutDAdapters";

    //Table Name
    private static final String TABLE_TRANSFERIN_ROUTEITEMS = "tb_TransferIn_RouteItems";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String CREATED_DATE = "created_date";


    //Create table query
    private static final String CREATE_TRANSFERIN_ROUTEITEMS_TABLE = "CREATE TABLE " + TABLE_TRANSFERIN_ROUTEITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + CREATED_DATE + " TEXT"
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
        db.execSQL(CREATE_TRANSFERIN_ROUTEITEMS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFERIN_ROUTEITEMS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TRANSFERIN_ROUTEITEMS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TRANSFERIN_ROUTEITEMS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TRANSFERIN_ROUTEITEMS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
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
            db.delete(TABLE_TRANSFERIN_ROUTEITEMS,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(ITM_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());

                    db.insert(TABLE_TRANSFERIN_ROUTEITEMS, null, values);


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

    public static int getItem(String itmId) {
        final SQLiteDatabase db = open();

        String query = "SELECT COUNT(DISTINCT itm_id) FROM " + TABLE_TRANSFERIN_ROUTEITEMS +
                " WHERE " + ITM_ID + " = ? ";

        Cursor cursor = db.rawQuery(query, new String[]{itmId});

        int itemCount = 0;

        if (cursor.moveToFirst()) {
            itemCount = cursor.getInt(0);
        }

        cursor.close();
        return itemCount;
    }


}
