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

public class CusMapDetailTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_DETAIL = "tb_cus_map_detail";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String CPM_PMG_ID = "cpm_pmg_id";
    private static final String PMD_VAT_PERC = "pmd_VATPerc";
    private static final String CUS_ITM_CODE = "cus_itm_code";
    private static final String IS_MUST_SELL_ITEM = "IsMustSellItem";


    //Create table query
    private static final String CREATE_CUS_MAP_DETAIL= "CREATE TABLE " + TABLE_CUS_MAP_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + CPM_PMG_ID + " TEXT,"
            + PMD_VAT_PERC + " TEXT,"
            + CUS_ITM_CODE + " TEX,"
            + IS_MUST_SELL_ITEM + " TEXT"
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
        db.execSQL(CREATE_CUS_MAP_DETAIL);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUS_MAP_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUS_MAP_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUS_MAP_DETAIL);
    }

    public static void deleteCusMapHeader(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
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
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CPM_PMG_ID, object.get("cpm_pmg_ID") == null || object.get("cpm_pmg_ID").isJsonNull() ? "" : object.get("cpm_pmg_ID").getAsString());
                    values.put(PRD_ID, object.get("pmd_prd_ID") == null || object.get("pmd_prd_ID").isJsonNull() ? "" : object.get("pmd_prd_ID").getAsString());
                    values.put(PMD_VAT_PERC, object.get("pmd_VATPerc") == null || object.get("pmd_VATPerc").isJsonNull() ? "" : object.get("pmd_VATPerc").getAsString());
                    values.put(CUS_ITM_CODE, object.get("CusItmCode") == null || object.get("CusItmCode").isJsonNull() ? "" : object.get("CusItmCode").getAsString());
                    values.put(IS_MUST_SELL_ITEM, object.get("IsMustSellItem") == null || object.get("IsMustSellItem").isJsonNull() ? "" : object.get("IsMustSellItem").getAsString());


                    db.insert(TABLE_CUS_MAP_DETAIL, null, values);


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

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    String cpmPmgId = object.get("cpm_pmg_ID") == null || object.get("cpm_pmg_ID").isJsonNull() ? "" : object.get("cpm_pmg_ID").getAsString();
                    String prdId = object.get("pmd_prd_ID") == null || object.get("pmd_prd_ID").isJsonNull() ? "" : object.get("pmd_prd_ID").getAsString();

                    if (!cpmPmgId.isEmpty() && !prdId.isEmpty()) {
                        Cursor cursor = db.query(
                                TABLE_CUS_MAP_DETAIL,
                                new String[]{CPM_PMG_ID},
                                CPM_PMG_ID + " = ? AND " + PRD_ID + " = ?",
                                new String[]{cpmPmgId, prdId},
                                null, null, null
                        );

                        if (cursor != null && cursor.moveToFirst()) {
                            db.delete(TABLE_CUS_MAP_DETAIL,
                                    CPM_PMG_ID + " = ? AND " + PRD_ID + " = ?",
                                    new String[]{cpmPmgId, prdId});
                        }

                        if (cursor != null) {
                            cursor.close();
                        }
                    }

                    values.put(CPM_PMG_ID, cpmPmgId);
                    values.put(PRD_ID, prdId);
                    values.put(PMD_VAT_PERC, object.get("pmd_VATPerc") == null || object.get("pmd_VATPerc").isJsonNull() ? "" : object.get("pmd_VATPerc").getAsString());
                    values.put(CUS_ITM_CODE, object.get("CusItmCode") == null || object.get("CusItmCode").isJsonNull() ? "" : object.get("CusItmCode").getAsString());
                    values.put(IS_MUST_SELL_ITEM, object.get("IsMustSellItem") == null || object.get("IsMustSellItem").isJsonNull() ? "" : object.get("IsMustSellItem").getAsString());

                    db.insert(TABLE_CUS_MAP_DETAIL, null, values);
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

    public static void insertAllCusMapDetail(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(PRD_ID, strings[1]);
                values.put(CPM_PMG_ID, strings[0]);
                values.put(PMD_VAT_PERC, strings[2]);
                values.put(CUS_ITM_CODE, strings[3]);
                values.put(IS_MUST_SELL_ITEM, strings[4]);
                db.insert(TABLE_CUS_MAP_DETAIL, null, values);


            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}
