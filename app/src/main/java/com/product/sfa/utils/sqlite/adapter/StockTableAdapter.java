package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class StockTableAdapter {

    private static final String TAG = "DBStockAdapters";

    //Table Name
    private static final String TABLE_STOCK = "tb_Stock";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String QUANTITY = "quantity";
    private static final String OFFLOADQTY = "offloadqty";
    private static final String ADJQTY = "adjqty";
    private static final String ENDSTK = "endstk";
    private static final String UPC = "upc";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_STOCK_TABLE = "CREATE TABLE " + TABLE_STOCK
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
//            + CASE_QTY + " INTEGER,"
//            + PIECE_QTY + " INTEGER,"
//            + QUANTITY + " INTEGER,"
//            + OFFLOADQTY + " INTEGER,"
//            + ADJQTY + " INTEGER,"
//            + ENDSTK + " INTEGER,"
            + CASE_QTY + " DOUBLE,"
            + PIECE_QTY + " DOUBLE,"
            + QUANTITY + " DOUBLE,"
            + OFFLOADQTY + " DOUBLE,"
            + ADJQTY + " DOUBLE,"
            + ENDSTK + " DOUBLE,"
            + UPC + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + "UNIQUE("+ITM_ID+")"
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
        db.execSQL(CREATE_STOCK_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STOCK);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_STOCK + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_STOCK);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_STOCK,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteStockItemsData(SQLiteDatabase db){
        db.delete(TABLE_STOCK,null,null);
    }




    public static void InsertAllGRBR(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();

                values.put(ITM_ID, strings[3]);
                values.put(QUANTITY, strings[4]);
                values.put(OFFLOADQTY, 0);
                values.put(ADJQTY, 0);

                //values.put(UPC, model.get(i).getUpc());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());


                if(strings[5].equals("GR")) {
                    values.put(ENDSTK, 0);
                    db.insert(TABLE_STOCK, null, values);
                }
                else {

                    db.insert("tb_Bad_Stock", null, values);
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static void InsertAllGRBR(String json) {
//        int counter = 0;
//        int i =0;
//        Gson gson = new Gson();
//        JsonReader reader = new JsonReader(new StringReader(json));
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            reader.beginArray();
//            while (reader.hasNext()) {
//                JsonToken token = reader.peek();
//                if (token == JsonToken.BEGIN_OBJECT) {
//                    JsonObject object = gson.fromJson(reader, JsonObject.class);
//                    ContentValues values = new ContentValues();
//                    values.put(ITM_ID, object.get("vsn_prd_ID") == null || object.get("vsn_prd_ID").isJsonNull() ? "" : object.get("vsn_prd_ID").getAsString());
//
//                    values.put(QUANTITY, object.get("vsn_Qty") == null || object.get("vsn_Qty").isJsonNull() ? "" : object.get("vsn_Qty").getAsString());
//                    values.put(SPEC, object.get("prd_IsBatchItem") == null || object.get("vsn_Qty").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
//                    values.put(WEIGHING_ITEM, object.get("prd_WeighingItem") == null || object.get("prd_WeighingItem").isJsonNull() ? "" : object.get("prd_WeighingItem").getAsString());
//                    values.put(OFFLOADQTY, 0);
//                    values.put(ADJQTY, 0);
//
//                    //values.put(UPC, model.get(i).getUpc());
//                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//
//
//                    if ((object.get("vsn_Type") == null || object.get("vsn_Type").isJsonNull() ? "" : object.get("vsn_Type").getAsString()).equals("GR") ) {
//                        values.put(ENDSTK, 0);
//                        db.insert(TABLE_STOCK, null, values);
//                    }
//                    else {
//
//                        db.insert("tb_Bad_Stock", null, values);
//                    }
//
//
//                    if ((object.get("vsn_Type") == null || object.get("vsn_Type").isJsonNull() ? "" : object.get("vsn_Type").getAsString()).equals("GR") ) {
//
//
//                        if (object.get("VanstockBatch") != null && !object.get("VanstockBatch").isJsonNull()) {
//
//                            JsonArray batchSerialJson = object.get("VanstockBatch").getAsJsonArray();
//                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
//                            readerBS.beginArray();
//                            while (readerBS.hasNext()) {
//                                JsonToken tokenBS = readerBS.peek();
//                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
//                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
//                                    ContentValues contentValues = new ContentValues();
//                                    contentValues.put("batch_no", objectBS.get("vsb_Code") == null || objectBS.get("vsb_Code").isJsonNull() ? "" : objectBS.get("vsb_Code").getAsString());
//                                    contentValues.put("batch_date", objectBS.get("vsb_Date") == null || objectBS.get("vsb_Date").isJsonNull() ? "" : objectBS.get("vsb_Date").getAsString());
//                                    contentValues.put("batchQty", objectBS.get("vsb_Qty") == null || objectBS.get("vsb_Qty").isJsonNull() ? "" : objectBS.get("vsb_Qty").getAsString());
//                                    contentValues.put("item_id", objectBS.get("vsb_prd_ID") == null || objectBS.get("vsb_prd_ID").isJsonNull() ? "" : objectBS.get("vsb_prd_ID").getAsString());
//                                    contentValues.put("batch_uom", objectBS.get("BaseUOM") == null || objectBS.get("BaseUOM").isJsonNull() ? "" : objectBS.get("BaseUOM").getAsString());
//                                    contentValues.put("dsp_serial_id", objectBS.get("vsb_ID") == null || objectBS.get("vsb_ID").isJsonNull() ? "" : objectBS.get("vsb_ID").getAsString());
//                                    contentValues.put("spec", object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
//                                    if(object.get("prd_IsBatchItem").getAsString().equals("S")){
//                                        if(objectBS.get("vsb_Qty").getAsString().equals("1")){
//                                            contentValues.put("is_checked", "Y");
//                                        }
//                                        else {
//                                            contentValues.put("is_checked", "N");
//                                        }
//                                    }
//                                    else {
//                                        contentValues.put("is_checked", "N");
//                                    }
//                                    db.insert("tb_Stock_batch", null, contentValues);
//
//
//                                } else {
//                                    readerBS.skipValue();
//                                }
//                            }
//                            readerBS.endArray();
//                        }
//                    }else {
//                        if (object.get("VanstockBatch") != null && !object.get("VanstockBatch").isJsonNull()) {
//
//                            JsonArray batchSerialJson = object.get("VanstockBatch").getAsJsonArray();
//                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
//                            readerBS.beginArray();
//                            while (readerBS.hasNext()) {
//                                JsonToken tokenBS = readerBS.peek();
//                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
//                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
//                                    ContentValues contentValues = new ContentValues();
//                                    contentValues.put("batch_no", objectBS.get("vsb_Code") == null || objectBS.get("vsb_Code").isJsonNull() ? "" : objectBS.get("vsb_Code").getAsString());
//                                    contentValues.put("batch_date", objectBS.get("vsb_Date") == null || objectBS.get("vsb_Date").isJsonNull() ? "" : objectBS.get("vsb_Date").getAsString());
//                                    contentValues.put("batchQty", objectBS.get("vsb_Qty") == null || objectBS.get("vsb_Qty").isJsonNull() ? "" : objectBS.get("vsb_Qty").getAsString());
//                                    contentValues.put("item_id", objectBS.get("vsb_prd_ID") == null || objectBS.get("vsb_prd_ID").isJsonNull() ? "" : objectBS.get("vsb_prd_ID").getAsString());
//                                    contentValues.put("batch_uom", objectBS.get("BaseUOM") == null || objectBS.get("BaseUOM").isJsonNull() ? "" : objectBS.get("BaseUOM").getAsString());
//                                    db.insert("tb_Bad_Stock_batch", null, contentValues);
//
//
//                                } else {
//                                    readerBS.skipValue();
//                                }
//                            }
//                            readerBS.endArray();
//                        }
//                    }
//
//
//
//                } else {
//                    reader.skipValue();
//                }
//
//                if (counter++ % 100 == 0) {
//                    db.setTransactionSuccessful();
//                    db.endTransaction();
//                    db.beginTransaction();
//                }
//            }
//            reader.endArray();
//            db.setTransactionSuccessful();
//        } catch (IOException e) {
//            e.printStackTrace();
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static void InsertAllGRBR(String json) {
        int counter = 0;
        int i =0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete("tb_Stock_batch",null,null);
            db.delete("tb_Bad_Stock_batch",null,null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    values.put(ITM_ID, object.get("vsn_prd_ID") == null || object.get("vsn_prd_ID").isJsonNull() ? "" : object.get("vsn_prd_ID").getAsString());

                    values.put(QUANTITY, object.get("vsn_Qty") == null || object.get("vsn_Qty").isJsonNull() ? "" : object.get("vsn_Qty").getAsString());
                    values.put(SPEC, object.get("prd_IsBatchItem") == null || object.get("vsn_Qty").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                    values.put(WEIGHING_ITEM, object.get("prd_WeighingItem") == null || object.get("prd_WeighingItem").isJsonNull() ? "" : object.get("prd_WeighingItem").getAsString());
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);

                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());


                    if ((object.get("vsn_Type") == null || object.get("vsn_Type").isJsonNull() ? "" : object.get("vsn_Type").getAsString()).equals("GR") ) {
                        values.put(ENDSTK, 0);
                        // FIXED: Use INSERT OR REPLACE to handle existing itm_id
                        db.insertWithOnConflict(TABLE_STOCK, null, values, SQLiteDatabase.CONFLICT_REPLACE);
                    }
                    else {

                        db.insert("tb_Bad_Stock", null, values);
                    }


                    if ((object.get("vsn_Type") == null || object.get("vsn_Type").isJsonNull() ? "" : object.get("vsn_Type").getAsString()).equals("GR") ) {


                        if (object.get("VanstockBatch") != null && !object.get("VanstockBatch").isJsonNull()) {

                            JsonArray batchSerialJson = object.get("VanstockBatch").getAsJsonArray();
                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                            readerBS.beginArray();
                            while (readerBS.hasNext()) {
                                JsonToken tokenBS = readerBS.peek();
                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("batch_no", objectBS.get("vsb_Code") == null || objectBS.get("vsb_Code").isJsonNull() ? "" : objectBS.get("vsb_Code").getAsString());
                                    contentValues.put("batch_date", objectBS.get("vsb_Date") == null || objectBS.get("vsb_Date").isJsonNull() ? "" : objectBS.get("vsb_Date").getAsString());
                                    contentValues.put("batchQty", objectBS.get("vsb_Qty") == null || objectBS.get("vsb_Qty").isJsonNull() ? "" : objectBS.get("vsb_Qty").getAsString());
                                    contentValues.put("item_id", objectBS.get("vsb_prd_ID") == null || objectBS.get("vsb_prd_ID").isJsonNull() ? "" : objectBS.get("vsb_prd_ID").getAsString());
                                    contentValues.put("batch_uom", objectBS.get("BaseUOM") == null || objectBS.get("BaseUOM").isJsonNull() ? "" : objectBS.get("BaseUOM").getAsString());
                                    contentValues.put("dsp_serial_id", objectBS.get("vsb_ID") == null || objectBS.get("vsb_ID").isJsonNull() ? "" : objectBS.get("vsb_ID").getAsString());
                                    contentValues.put("spec", object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                                    if(object.get("prd_IsBatchItem").getAsString().equals("S")){
                                        if(objectBS.get("vsb_Qty").getAsString().equals("1")){
                                            contentValues.put("is_checked", "Y");
                                        }
                                        else {
                                            contentValues.put("is_checked", "N");
                                        }
                                    }
                                    else {
                                        contentValues.put("is_checked", "N");
                                    }
                                    db.insert("tb_Stock_batch", null, contentValues);


                                } else {
                                    readerBS.skipValue();
                                }
                            }
                            readerBS.endArray();
                        }
                    }else {
                        if (object.get("VanstockBatch") != null && !object.get("VanstockBatch").isJsonNull()) {

                            JsonArray batchSerialJson = object.get("VanstockBatch").getAsJsonArray();
                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                            readerBS.beginArray();
                            while (readerBS.hasNext()) {
                                JsonToken tokenBS = readerBS.peek();
                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("batch_no", objectBS.get("vsb_Code") == null || objectBS.get("vsb_Code").isJsonNull() ? "" : objectBS.get("vsb_Code").getAsString());
                                    contentValues.put("batch_date", objectBS.get("vsb_Date") == null || objectBS.get("vsb_Date").isJsonNull() ? "" : objectBS.get("vsb_Date").getAsString());
                                    contentValues.put("batchQty", objectBS.get("vsb_Qty") == null || objectBS.get("vsb_Qty").isJsonNull() ? "" : objectBS.get("vsb_Qty").getAsString());
                                    contentValues.put("item_id", objectBS.get("vsb_prd_ID") == null || objectBS.get("vsb_prd_ID").isJsonNull() ? "" : objectBS.get("vsb_prd_ID").getAsString());
                                    contentValues.put("batch_uom", objectBS.get("BaseUOM") == null || objectBS.get("BaseUOM").isJsonNull() ? "" : objectBS.get("BaseUOM").getAsString());
                                    db.insert("tb_Bad_Stock_batch", null, contentValues);


                                } else {
                                    readerBS.skipValue();
                                }
                            }
                            readerBS.endArray();
                        }
                    }



                } else {
                    reader.skipValue();
                }

                if (counter++ % 100 == 0) {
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

    public static void AfterRevertInsertAllGRBR(String json) {
        int counter = 0;
        int i =0;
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
                    int higherupc = 0;
                    int lowerupc = 0;
                    double hQty = 0;
                    double lQty = 0;

                    String itemId = object.get("itemID") != null && !object.get("itemID").isJsonNull() ? object.get("itemID").getAsString() : "";
                    String huom = object.get("CurrentStockHUOM") != null && !object.get("CurrentStockHUOM").isJsonNull() ? object.get("CurrentStockHUOM").getAsString() : "";
                    String luom = object.get("CurrentStockLUOM") != null && !object.get("CurrentStockLUOM").isJsonNull() ? object.get("CurrentStockLUOM").getAsString() : "";

                    String hQtyStr = object.get("CurrentStockHQty") != null && !object.get("CurrentStockHQty").isJsonNull() ? object.get("CurrentStockHQty").getAsString() : "0";
                    String lQtyStr = object.get("CurrentStockLQty") != null && !object.get("CurrentStockLQty").isJsonNull() ? object.get("CurrentStockLQty").getAsString() : "0";

                    try {
                        higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcDb(db,itemId, huom));
                    } catch (Exception e) {
                        higherupc = 0; // fallback if conversion fails
                    }

                    try {
                        lowerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcDb(db,itemId, luom));
                    } catch (Exception e) {
                        lowerupc = 0; // fallback if conversion fails
                    }

                    try {
                        hQty = Double.parseDouble(hQtyStr);
                        lQty = Double.parseDouble(lQtyStr);
                    } catch (Exception e) {
                        hQty = 0;
                        lQty = 0;
                    }

                    double qty = (hQty * higherupc) + (lQty * lowerupc);
                    values.put(ITM_ID, object.get("itemID") == null || object.get("itemID").isJsonNull() ? "" : object.get("itemID").getAsString());
                    values.put(QUANTITY, String.valueOf(qty));
                    values.put(SPEC, object.get("Prd_Spec") == null || object.get("Prd_Spec").isJsonNull() ? "" : object.get("Prd_Spec").getAsString());
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);

                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());


                    if ((object.get("Type") == null || object.get("Type").isJsonNull() ? "" : object.get("Type").getAsString()).equals("GR") ) {
                        values.put(ENDSTK, 0);
                        db.insert(TABLE_STOCK, null, values);
                    }
                    else {
                        values.put(ENDSTK, 0);
                        db.insert("tb_Bad_Stock", null, values);
                    }


                    if ((object.get("Type") == null || object.get("Type").isJsonNull() ? "" : object.get("Type").getAsString()).equals("GR") ) {


                        if (object.get("BatchSerial") != null && !object.get("BatchSerial").isJsonNull()) {

                            JsonArray batchSerialJson = object.get("BatchSerial").getAsJsonArray();
                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                            readerBS.beginArray();
                            while (readerBS.hasNext()) {
                                JsonToken tokenBS = readerBS.peek();
                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("batch_no", objectBS.get("batchCode") == null || objectBS.get("batchCode").isJsonNull() ? "" : objectBS.get("batchCode").getAsString());
                                    contentValues.put("batch_date", objectBS.get("batchDate") == null || objectBS.get("batchDate").isJsonNull() ? "" : objectBS.get("batchDate").getAsString());
                                    contentValues.put("batchQty", objectBS.get("batchQty") == null || objectBS.get("batchQty").isJsonNull() ? "" : objectBS.get("batchQty").getAsString());
                                    contentValues.put("item_id", objectBS.get("productID") == null || objectBS.get("productID").isJsonNull() ? "" : objectBS.get("productID").getAsString());
                                    contentValues.put("batch_uom", objectBS.get("BatchUOM") == null || objectBS.get("BatchUOM").isJsonNull() ? "" : objectBS.get("BatchUOM").getAsString());
                                    contentValues.put("dsp_serial_id", objectBS.get("BatchID") == null || objectBS.get("BatchID").isJsonNull() ? "" : objectBS.get("BatchID").getAsString());
                                    contentValues.put("spec", object.get("Prd_Spec") == null || object.get("Prd_Spec").isJsonNull() ? "" : object.get("Prd_Spec").getAsString());
                                    if(object.get("Prd_Spec").getAsString().equals("S")){
                                        if(objectBS.get("batchQty").getAsString().equals("1")){
                                            contentValues.put("is_checked", "Y");
                                        }
                                        else {
                                            contentValues.put("is_checked", "N");
                                        }
                                    }
                                    else {
                                        contentValues.put("is_checked", "N");
                                    }
                                    db.insert("tb_Stock_batch", null, contentValues);


                                } else {
                                    readerBS.skipValue();
                                }
                            }
                            readerBS.endArray();
                        }
                    }else {
                        if (object.get("BatchSerial") != null && !object.get("BatchSerial").isJsonNull()) {

                            JsonArray batchSerialJson = object.get("BatchSerial").getAsJsonArray();
                            JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                            readerBS.beginArray();
                            while (readerBS.hasNext()) {
                                JsonToken tokenBS = readerBS.peek();
                                if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                    JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("batch_no", objectBS.get("batchCode") == null || objectBS.get("batchCode").isJsonNull() ? "" : objectBS.get("batchCode").getAsString());
                                    contentValues.put("batch_date", objectBS.get("batchDate") == null || objectBS.get("batchDate").isJsonNull() ? "" : objectBS.get("batchDate").getAsString());
                                    contentValues.put("batchQty", objectBS.get("batchQty") == null || objectBS.get("batchQty").isJsonNull() ? "" : objectBS.get("batchQty").getAsString());
                                    contentValues.put("item_id", objectBS.get("productID") == null || objectBS.get("productID").isJsonNull() ? "" : objectBS.get("productID").getAsString());
                                    contentValues.put("batch_uom", objectBS.get("BatchUOM") == null || objectBS.get("BatchUOM").isJsonNull() ? "" : objectBS.get("BatchUOM").getAsString());
                                    db.insert("tb_Bad_Stock_batch", null, contentValues);


                                } else {
                                    readerBS.skipValue();
                                }
                            }
                            readerBS.endArray();
                        }
                    }



                } else {
                    reader.skipValue();
                }

                if (counter++ % 100 == 0) {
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

    public static int insertAllStockDetailsNew(ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_STOCK, null, values);
                } else {
                    db.update(TABLE_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    //int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    //int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllStockDetailsNew(SQLiteDatabase db,ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_STOCK, null, values);
                } else {
                    db.update(TABLE_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    //int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    //int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }

        return insertNo;
    }

    public static int insertAllStockDetails(ArrayList<StockDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_STOCK, null, values);
                } else {
                    db.update(TABLE_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    //int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    //int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllStockDetails(SQLiteDatabase db, ArrayList<StockDataModel> model) {
        int insertNo = 0;



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_STOCK, null, values);
                } else {
                    db.update(TABLE_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    //int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    //int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }


        // db.close();
        return insertNo;
    }



    public static int insertAllStockDetailsNew1(ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    //values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_STOCK, null, values);
                } else {
                    db.update(TABLE_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    //int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    //int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    //db.execSQL("UPDATE "+TABLE_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


    public static int IsStockItemExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static boolean StockExits(){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        boolean isExits = false;
        try {



            String selectQuery = "select  itm_id,quantity,'GR' as ItemType from tb_Stock " +
                    "union " +
                    " select itm_id,quantity,'BR' as ItemType from tb_Bad_Stock";


            Cursor cursor = db.rawQuery(selectQuery, null);

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits =true;

                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return isExits;
    }

    public static int IsItemExits(int itm_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        int isExits = 0;
        try {



            String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(itm_id)});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return isExits;
    }
    public static int IsItemExits(SQLiteDatabase db, int itm_id){



        int isExits = 0;




            String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(itm_id)});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                    cursor.moveToNext();
                }
                cursor.close();
            }




        // db.close();
        return isExits;
    }









    public static ArrayList<StockDataModel> getAllItems() {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;


//        String selectQuery = "select rt.EnableOrderHold,rt.EnableSalesHold,rt.EnableReturnHold,s.itm_id,s.quantity as stockqty,s.upc,ifnull(l.loadin_total_qty,0) as loadin_total_qty," +
//                "ifnull(sl.total_qty_sl,0)total_qty_sl,ifnull(gr.total_qty_gr,0) as total_qty_gr,ifnull(total_qty_transfer_in,0) as total_qty_transfer_in,ifnull(total_qty_transfer_out,0) as total_qty_transfer_out,rt.prd_name,rt.prd_code,rt.prd_NameArabic,s.offloadqty,s.adjqty,s.endstk,rt.prd_cat_id,rt.prd_sct_id from tb_Stock s" +
//                " left join (select itm_id,sum(loadin_total_qty) as loadin_total_qty from tb_Load_Details group by itm_id)l " +
//                "on l.itm_id=s.itm_id left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_sl from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
//                " where id.trans_type in('SL','FC','FG')  and ih.void_flag='0' group by cld_itm_id) sl on s.itm_id=sl.cld_itm_id left join " +
//                "(select id.cld_itm_id,sum(id.total_qty) as total_qty_gr from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id where id.trans_type in('GR','BBFGR') and ih.void_flag='0'   " +
//                " group by cld_itm_id) gr on s.itm_id=gr.cld_itm_id " +
//                "left join " +
//                "(select id.item_code,sum(id.tot_qty) as total_qty_transfer_in from tb_TransferIn_detail id inner join tb_TransferIn_Header ih on ih.transaction_id=id.transaction_id " +
//                "where  ih.status='RM' " +
//                "group by item_code) trin on s.itm_id=trin.item_code" +
//                " left join (select id.itm_ID,sum(id.tot_qty) as total_qty_transfer_out from tb_TransferOut_details id inner join tb_TransferOut_Header ih on ih.id=id.trnout_header_id " +
//                "where  ih.status='RM'" +
//                "group by itm_ID) trout on s.itm_id=trout.itm_id inner join tb_Route_Items rt on rt.prd_id=s.itm_id where s.quantity<>0 order by CAST(ifnull(rt.sort_id,0) as INT)";
        String selectQuery = "SELECT\n" +
                "    rt.EnableOrderHold,\n" +
                "    rt.EnableSalesHold,\n" +
                "    rt.EnableReturnHold,rt.weighing_item,\n" +
                "    s.itm_id,\n" +
                "    s.quantity as stockqty,\n" +
                "    s.upc,\n" +
                "    ifnull(l.loadin_total_qty, 0) as loadin_total_qty,\n" +
                "    ifnull(sl.total_qty_sl, 0) as total_qty_sl,\n" +
                "    ifnull(gr.total_qty_gr, 0) as total_qty_gr,\n" +
                "    ifnull(total_qty_transfer_in, 0) as total_qty_transfer_in,\n" +
                "    ifnull(total_qty_transfer_out, 0) as total_qty_transfer_out,\n" +
                "    rt.prd_name,\n" +
                "    rt.prd_code,\n" +
                "    rt.prd_NameArabic,\n" +
                "    s.offloadqty,\n" +
                "    s.adjqty,\n" +
                "    s.endstk,\n" +
                "    rt.prd_cat_id,\n" +
                "    rt.prd_brd_id,\n" +
                "    rt.prd_sct_id,\n" +
                "    ifnull(ir_excess.total_exc_shr, 0) as total_exc_shr_excess,\n" +
                "    ifnull(ir_shortage.total_exc_shr, 0) as total_exc_shr_shortage\n" +
                "FROM\n" +
                "    tb_Stock s\n" +
                "LEFT JOIN\n" +
                "    (SELECT itm_id, SUM(loadin_total_qty) as loadin_total_qty FROM tb_Load_Details GROUP BY itm_id) l\n" +
                "    ON l.itm_id = s.itm_id\n" +
                "LEFT JOIN\n" +
                "    (SELECT cld_itm_id, SUM(total_qty) as total_qty_sl\n" +
                "     FROM tb_InvoiceDetail id\n" +
                "     INNER JOIN tb_InvoiceHeader ih ON ih.id = id.cld_clr_id\n" +
                "     WHERE id.trans_type IN ('SL', 'FC', 'FG') AND ih.void_flag = '0'\n" +
                "     GROUP BY cld_itm_id) sl\n" +
                "    ON s.itm_id = sl.cld_itm_id\n" +
                "LEFT JOIN\n" +
                "    (SELECT cld_itm_id, SUM(total_qty) as total_qty_gr\n" +
                "     FROM tb_InvoiceDetail id\n" +
                "     INNER JOIN tb_InvoiceHeader ih ON ih.id = id.cld_clr_id\n" +
                "     WHERE id.trans_type IN ('GR', 'BBFGR') AND ih.void_flag = '0'\n" +
                "     GROUP BY cld_itm_id) gr\n" +
                "    ON s.itm_id = gr.cld_itm_id\n" +
                "LEFT JOIN\n" +
                "    (SELECT item_code, SUM(tot_qty) as total_qty_transfer_in\n" +
                "     FROM tb_TransferIn_detail id\n" +
                "     INNER JOIN tb_TransferIn_Header ih ON ih.transaction_id = id.transaction_id\n" +
                "     WHERE ih.status = 'RM'\n" +
                "     GROUP BY item_code) trin\n" +
                "    ON s.itm_id = trin.item_code\n" +
                "LEFT JOIN\n" +
                "    (SELECT itm_ID, SUM(tot_qty) as total_qty_transfer_out\n" +
                "     FROM tb_TransferOut_details id\n" +
                "     INNER JOIN tb_TransferOut_Header ih ON ih.id = id.trnout_header_id\n" +
                "     WHERE ih.status = 'RM'\n" +
                "     GROUP BY itm_ID) trout\n" +
                "    ON s.itm_id = trout.itm_id\n" +
                "LEFT JOIN\n" +
                "    (SELECT itm_ID, SUM(total_exc_shr) as total_exc_shr\n" +
                "     FROM tb_InvReconfirmation_Details\n" +
                "     WHERE excessOrShortage = 'E'\n" +
                "     GROUP BY itm_ID) ir_excess\n" +
                "    ON s.itm_id = ir_excess.itm_ID\n" +
                "LEFT JOIN\n" +
                "    (SELECT itm_ID, SUM(total_exc_shr) as total_exc_shr\n" +
                "     FROM tb_InvReconfirmation_Details\n" +
                "     WHERE excessOrShortage = 'S'\n" +
                "     GROUP BY itm_ID) ir_shortage\n" +
                "    ON s.itm_id = ir_shortage.itm_ID\n" +
                "INNER JOIN\n" +
                "    tb_Route_Items rt\n" +
                "    ON rt.prd_id = s.itm_id\n" +
                "WHERE\n" +
                "    s.quantity <> 0\n" +
                "ORDER BY\n" +
                "    CAST(IFNULL(rt.sort_id, 0) AS INT);\n";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("stockqty")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLoadinqty(cursor.getString(cursor.getColumnIndex("loadin_total_qty")));
                data.setOffloadqty(cursor.getString(cursor.getColumnIndex("offloadqty")));
                data.setEnstk(cursor.getString(cursor.getColumnIndex("endstk")));
                data.setAdjqty(cursor.getString(cursor.getColumnIndex("adjqty")));
                data.setSlqty(cursor.getString(cursor.getColumnIndex("total_qty_sl")));
                data.setGrqty(cursor.getString(cursor.getColumnIndex("total_qty_gr")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setBrandID(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setEnableorderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setTr_in_qty(cursor.getString(cursor.getColumnIndex("total_qty_transfer_in")));
                data.setTr_out_qty(cursor.getString(cursor.getColumnIndex("total_qty_transfer_out")));
                data.setInvExcess(cursor.getString(cursor.getColumnIndex("total_exc_shr_excess")));
                data.setInvShort(cursor.getString(cursor.getColumnIndex("total_exc_shr_shortage")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }


    public static ArrayList<StockDataModel> getAllItemstock() {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;


        String selectQuery = "select  itm_id,quantity,'GR' as ItemType from tb_Stock where quantity>0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItemType(cursor.getString(cursor.getColumnIndex("ItemType")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static ArrayList<StockDataModel> getAllItemstock(SQLiteDatabase db) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;


        String selectQuery = "select  itm_id,quantity,'GR' as ItemType from tb_Stock where quantity>0";

        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItemType(cursor.getString(cursor.getColumnIndex("ItemType")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return list;
    }

    public static ArrayList<StockDataModel> getAllItemsGRBR() {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;


        String selectQuery = "select  itm_id,quantity,'GR' as ItemType from tb_Stock " +
                "union " +
                " select itm_id,quantity,'BR' as ItemType from tb_Bad_Stock";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItemType(cursor.getString(cursor.getColumnIndex("ItemType")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<StockDataModel> getAllItemsGRBR(SQLiteDatabase db) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;


        String selectQuery = "select  itm_id,quantity,'GR' as ItemType from tb_Stock " +
                "union " +
                " select itm_id,quantity,'BR' as ItemType from tb_Bad_Stock";

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItemType(cursor.getString(cursor.getColumnIndex("ItemType")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        return list;
    }

    public static ArrayList<StockDataModel> getAllItemsFiltered(String Query) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "select s.itm_id,s.quantity as stockqty,s.upc,ifnull(l.loadin_total_qty,0) as loadin_total_qty," +
                "ifnull(sl.total_qty_sl,0)total_qty_sl,ifnull(gr.total_qty_gr,0) as total_qty_gr,rt.prd_name,s.offloadqty,s.adjqty,s.endstk   from tb_Stock s" +
                " left join (select itm_id,sum(loadin_total_qty) as loadin_total_qty from tb_Load_Details group by itm_id)l " +
                "on l.itm_id=s.itm_id left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_sl from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('SL','FC')  and ih.void_flag='0' group by cld_itm_id) sl on s.itm_id=sl.cld_itm_id left join " +
                "(select id.cld_itm_id,sum(id.total_qty) as total_qty_gr from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id where id.trans_type in('GR') and ih.void_flag='0'   " +
                " group by cld_itm_id) gr on s.itm_id=gr.cld_itm_id inner join tb_Route_Items rt on rt.prd_id=s.itm_id  and " + Query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("stockqty")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLoadinqty(cursor.getString(cursor.getColumnIndex("loadin_total_qty")));
                data.setOffloadqty(cursor.getString(cursor.getColumnIndex("offloadqty")));
                data.setEnstk(cursor.getString(cursor.getColumnIndex("endstk")));
                data.setAdjqty(cursor.getString(cursor.getColumnIndex("adjqty")));
                data.setSlqty(cursor.getString(cursor.getColumnIndex("total_qty_sl")));
                data.setGrqty(cursor.getString(cursor.getColumnIndex("total_qty_gr")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static String getFinalQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT  QUANTITY  FROM " + TABLE_STOCK +  " WHERE  " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(0);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static void updateStockQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQty(SQLiteDatabase db, int itm_id,int qty){





            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");


        // db.close();
    }

    public static void updateStockQtyWeighing(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQtyWeighing(SQLiteDatabase db, int itm_id,double qty){





            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");


        // db.close();
    }

    public static void updateStockQty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateStockQtySales(int itm_id,String qty,String weighing_item){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if(weighing_item.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"'");

            }
            else {
                int qtyInt =Integer.parseInt(qty);
                db.execSQL("UPDATE " + TABLE_STOCK + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "'");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQtySales(SQLiteDatabase db, int itm_id,String qty,String weighing_item){





            if(weighing_item.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"'");

            }
            else {
                int qtyInt =Integer.parseInt(qty);
                db.execSQL("UPDATE " + TABLE_STOCK + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "'");
            }


        // db.close();
    }

    public static void updateoffloadqty(int itm_id,String qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateoffloadqty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateoffloadqty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateadjqty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateadjqty(SQLiteDatabase db,int itm_id,int qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateadjqty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateadjqty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateEndStk(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateEndStk(SQLiteDatabase db,int itm_id,int qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
 public static void updateEndStk(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateEndStk(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }

    public static void updateInvReconfirmStockQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateInvReconfirmStockQty(SQLiteDatabase db,int itm_id,int qty){


            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
    }
    public static void updateInvReconfirmStockQtyDb(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateInvReconfirmStockQtyDb(SQLiteDatabase db,int itm_id,double qty){



            db.execSQL("UPDATE "+TABLE_STOCK+" SET QUANTITY =  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");

    }
/*

    public static ArrayList<SpinnerDataModel> getDeliveryNumber(String cusID, String itmID) {
        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getSingleDeliveryNumber(String dlnId, String itmID) {
        String dlnName = "";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnId,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }

    public static String getFinalQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getFinalPieceQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getOrderID(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(ORD_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static String getModeType(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(MODE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static void updateQty(String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DLD_FINAL_CASE_QTY, caseqty);
        contentValues.put(DLD_FINAL_PIECE_QTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_DELIVERY_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        db.close();

    }

     */


//    public static ArrayList<StockDataModel> getPDFAllItems() {
//        ArrayList<StockDataModel> list = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                StockDataModel data = new StockDataModel();
//                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
//                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
//                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
//                data.setPiece_qty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
//                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
//                data.setOffloadqty(cursor.getString(cursor.getColumnIndex(OFFLOADQTY)));
//                data.setAdjqty(cursor.getString(cursor.getColumnIndex(ADJQTY)));
//                data.setEnstk(cursor.getString(cursor.getColumnIndex(ENDSTK)));
//
//                list.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return list;
//    }





    public static ArrayList<StockDataModel> getPDFAllItems() {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "select s.itm_id,s.quantity as stockqty,s.upc,ifnull(l.loadin_total_qty,0) as loadin_total_qty," +
                "ifnull(sl.total_qty_sl,0)total_qty_sl,ifnull(free.total_qty_free,0)total_qty_free,ifnull(gr.total_qty_gr,0) as total_qty_gr,rt.prd_name,rt.prd_code,s.offloadqty,s.adjqty,s.endstk   from tb_Stock s" +
                " left join (select itm_id,sum(loadin_total_qty) as loadin_total_qty from tb_Load_Details group by itm_id)l " +
                "on l.itm_id=s.itm_id left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_sl from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('SL')  and ih.void_flag='0' group by cld_itm_id) sl on s.itm_id=sl.cld_itm_id " +
                "left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_free from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('FG')  and ih.void_flag='0' group by cld_itm_id) free on s.itm_id=free.cld_itm_id left join " +
                "(select id.cld_itm_id,sum(id.total_qty) as total_qty_gr from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('GR') and ih.void_flag='0'   " +
                " group by cld_itm_id) gr on s.itm_id=gr.cld_itm_id  left join  " +
                " (select id.item_code,sum(id.tot_qty) as total_qty_transfer_in from tb_TransferIn_detail id inner join tb_TransferIn_Header ih on ih.transaction_id=id.transaction_id " +
                " where  ih.status='RM' "+
                " group by item_code) trin on s.itm_id=trin.item_code " +
                " left join (select id.itm_ID,sum(id.tot_qty) as total_qty_transfer_out from tb_TransferOut_details id inner join tb_TransferOut_Header ih on ih.id=id.trnout_header_id " +
                " where  ih.status='RM'  "+
                " group by itm_ID) trout on s.itm_id=trout.itm_id inner join tb_Route_Items rt on rt.prd_id=s.itm_id";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("stockqty")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLoadinqty(cursor.getString(cursor.getColumnIndex("loadin_total_qty")));
                data.setOffloadqty(cursor.getString(cursor.getColumnIndex("offloadqty")));
                data.setEnstk(cursor.getString(cursor.getColumnIndex("endstk")));
                data.setAdjqty(cursor.getString(cursor.getColumnIndex("adjqty")));
                data.setSlqty(cursor.getString(cursor.getColumnIndex("total_qty_sl")));
                data.setFreeqty(cursor.getString(cursor.getColumnIndex("total_qty_free")));
                data.setGrqty(cursor.getString(cursor.getColumnIndex("total_qty_gr")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemCode( cursor.getString(cursor.getColumnIndex("prd_code")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static ArrayList<StockDataModel> getStockData() {

        ArrayList<StockDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

    public static ArrayList<StockDataModel> getStockDataChecking() {

        ArrayList<StockDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK + " where quantity>0  ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

    public static int IsItemExits(String itmId) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int IsItemExits(SQLiteDatabase db,String itmId) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static void InsertTransferInDb(String id, double qty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);
        db.setTransactionSuccessful();
        db.endTransaction();
        db.close();
    }
    public static void InsertTransferInDb(SQLiteDatabase db,String id, double qty) {

        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);

    }
    public static void InsertTransferInVan(String id, String qty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);
        db.setTransactionSuccessful();
        db.endTransaction();
        db.close();
    }
    public static void InsertTransferIn(String id, int qty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);
        db.setTransactionSuccessful();
        db.endTransaction();
        db.close();
    }


    public static void InsertTransferIn(SQLiteDatabase db,String id, int qty) {

        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);

    }


    public static void updateStockQtyVanComplete(String id,double QTY) {
        String selectQuery = "SELECT * FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ? ";
        double val=0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val=cursor.getInt(cursor.getColumnIndex(QUANTITY));
                ContentValues values = new ContentValues();
                values.put(QUANTITY, val +QTY );
                // updating row
        /*status = db.update(
                TABLE_TRANSFER_IN_DETAIL,
                values,
                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
                new String[]{id});*/
                db.update(TABLE_STOCK, values,   ITM_ID + " = ?  " , new String[]{id});

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        //return status;
    }
    public static ArrayList<StockDataModel> getItemsForTransferOut() {
        ArrayList<StockDataModel> list = new ArrayList<>();

        String selectQuery = "select rt.Spec,rt.EnableOrderHold,rt.EnableSalesHold,rt.EnableReturnHold,rt.weighing_item,s.itm_id,s.quantity as stockqty,s.upc,ifnull(l.loadin_total_qty,0) as loadin_total_qty," +
                "ifnull(sl.total_qty_sl,0)total_qty_sl,ifnull(gr.total_qty_gr,0) as total_qty_gr,rt.prd_name,rt.prd_code,rt.prd_NameArabic,s.offloadqty,s.adjqty,s.endstk,rt.prd_cat_id,rt.prd_sct_id from tb_Stock s" +
                " left join (select itm_id,sum(loadin_total_qty) as loadin_total_qty from tb_Load_Details group by itm_id)l " +
                "on l.itm_id=s.itm_id left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_sl from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('SL','FC','FG')  and ih.void_flag='0' group by cld_itm_id) sl on s.itm_id=sl.cld_itm_id left join " +
                "(select id.cld_itm_id,sum(id.total_qty) as total_qty_gr from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id where id.trans_type in('GR','BBFGR') and ih.void_flag='0'   " +
                " group by cld_itm_id) gr on s.itm_id=gr.cld_itm_id inner join tb_Route_Items rt on rt.prd_id=s.itm_id where s.quantity<>0 order by CAST(ifnull(rt.sort_id,0) as INT)";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("stockqty")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static ArrayList<StockDataModel> getItemsForInvReconfirmation() {
        ArrayList<StockDataModel> list = new ArrayList<>();

        String selectQuery = "select rt.EnableOrderHold,rt.EnableSalesHold,rt.EnableReturnHold,s.weighing_item,s.itm_id,s.quantity as stockqty,s.upc,ifnull(l.loadin_total_qty,0) as loadin_total_qty," +
                "ifnull(sl.total_qty_sl,0)total_qty_sl,ifnull(gr.total_qty_gr,0) as total_qty_gr,rt.prd_name,rt.prd_code,rt.prd_NameArabic,s.offloadqty,s.adjqty,s.endstk,rt.prd_cat_id,rt.prd_sct_id from tb_Stock s" +
                " left join (select itm_id,sum(loadin_total_qty) as loadin_total_qty from tb_Load_Details group by itm_id)l " +
                "on l.itm_id=s.itm_id left join (select id.cld_itm_id,sum(id.total_qty) as total_qty_sl from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id" +
                " where id.trans_type in('SL','FC','FG')  and ih.void_flag='0' group by cld_itm_id) sl on s.itm_id=sl.cld_itm_id left join " +
                "(select id.cld_itm_id,sum(id.total_qty) as total_qty_gr from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id where id.trans_type in('GR','BBFGR') and ih.void_flag='0'   " +
                " group by cld_itm_id) gr on s.itm_id=gr.cld_itm_id inner join tb_Route_Items rt on rt.prd_id=s.itm_id where s.quantity<>0 order by CAST(ifnull(rt.sort_id,0) as INT)";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("stockqty")));
                data.setExcessOrShortage("C");
                data.setNewlyAdded("Y");
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }


    public static void InsertInvReConfirmation(String id, int qty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        ContentValues values = new ContentValues();

        values.put(ITM_ID, id);
        values.put(QUANTITY, qty);
        values.put(OFFLOADQTY, 0);
        values.put(ADJQTY, 0);
        values.put(ENDSTK, 0);

        //values.put(UPC, model.get(i).getUpc());
        values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK, null, values);
        db.setTransactionSuccessful();
        db.endTransaction();
        db.close();
    }


    public static String getStock(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ QUANTITY +" FROM " + TABLE_STOCK + " WHERE " + ITM_ID + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(QUANTITY)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }
//    public static void deleteZeroStock() {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.delete(TABLE_STOCK, "quantity=0 ", null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//    }
}
