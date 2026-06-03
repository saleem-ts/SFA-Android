package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class ReturnItemsTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_RETURN_ITEMS = "tb_Return_Items";

    //Columns
    private static final String ID = "id";
    private static final String SAL_NUMBER = "sal_number";
    private static final String SAL_ID = "sal_id";
    private static final String SLD_ITM_ID = "sld_itm_id";
    private static final String SLD_HQTY = "sld_HQty";
    private static final String SLD_LQTY = "sld_LQty";
    private static final String SLD_HIGHERUOM = "sld_HigherUOM";
    private static final String SLD_LOWERUOM = "sld_LowerUOM";
    private static final String SAL_CUS_ID = "sal_cus_id";
    //private static final String OTY_ID = "oty_id";
    private static final String TOTAL_CASE_RETURNS = "total_case_returns";
    private static final String TOTAL_PIECE_RETURNS = "total_piece_returns";
    private static final String RTD_DLN_ID = "rtd_dln_ID";
    private static final String RTD_ITM_ID = "rtd_itm_ID";
    private static final String MODE = "mode";
    private static final String ORD_ID = "ord_id";
    private static final String INV_INVOICEID = "inv_InvoiceID";
    private static final String TOTALQTY = "TotalQty";
    private static final String SLD_HIGHERPRICE = "sld_HigherPrice";
    private static final String SLD_LOWERPRICE = "sld_LowerPrice";
    private static final String IND_DISCOUNT = "ind_Discount";
    private static final String IND_PIECEDISCOUNT = "ind_PieceDiscount";
    private static final String BALANCEAMOUNT = "BalanceAmount";
    private static final String SLQ_PRM_ID = "slq_prm_ID";
    private static final String PRT_VALUE = "prt_Value";
    private static final String INV_DATE = "inv_date";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";



    //Create table query
    private static final String CREATE_RETURN_ITEMS_TABLE = "CREATE TABLE " + TABLE_RETURN_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SAL_NUMBER + " TEXT,"
            + SAL_ID + " TEXT,"
            + SLD_ITM_ID + " TEXT,"
            + SLD_HQTY + " TEXT,"
            + SLD_LQTY + " TEXT,"
            + SLD_HIGHERUOM + " TEXT,"
            + SLD_LOWERUOM + " TEXT,"
            + SAL_CUS_ID + " TEXT,"
            + TOTAL_CASE_RETURNS + " TEXT,"
            + TOTAL_PIECE_RETURNS + " TEXT,"
            + RTD_DLN_ID + " TEXT,"
            + RTD_ITM_ID + " TEXT,"
            + MODE + " TEXT,"
            + ORD_ID + " TEXT,"
            + INV_INVOICEID + " TEXT,"
            + TOTALQTY + " TEXT,"
            + SLD_HIGHERPRICE + " TEXT,"
            + SLD_LOWERPRICE + " TEXT,"
            + IND_DISCOUNT + " TEXT,"
            + IND_PIECEDISCOUNT + " TEXT,"
            + BALANCEAMOUNT + " TEXT,"
            + SLQ_PRM_ID + " TEXT,"
            + PRT_VALUE + " TEXT,"
            + INV_DATE + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + SPEC + " TEXT"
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
        db.execSQL(CREATE_RETURN_ITEMS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_ITEMS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RETURN_ITEMS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_ITEMS);
    }
    public static void deleteReturnItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RETURN_ITEMS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertTempReturnItemData(ReturnItemsDataModel model,String CustID,String SalNo) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();

            values.put(SAL_ID, "0");
            values.put(SAL_NUMBER, SalNo);
            values.put(ORD_ID, "0");
            values.put(SLD_ITM_ID, model.getDld_itm_ID());
            values.put(SLD_HQTY, model.getDld_FInalCaseQty());
            values.put(SLD_LQTY, model.getDld_FInalPieceQty());
            values.put(SAL_CUS_ID, CustID);
            values.put(TOTAL_CASE_RETURNS, "0");
            values.put(TOTAL_PIECE_RETURNS, "0");
            values.put(RTD_DLN_ID, "");
            values.put(RTD_ITM_ID, "");
            values.put(MODE, "offline");

            pKey = (int) db.insert(TABLE_RETURN_ITEMS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertTempReturnItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

//    public static void insertData(String json ) {
//
//        int counter = 0;
//        Gson gson = new Gson();
//        JsonReader reader = new JsonReader(new StringReader(json));
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            reader.beginArray();
//            db.delete("tb_restricted_return_batch_serial",null,null);
//            while (reader.hasNext()) {
//                JsonToken token = reader.peek();
//                if (token == JsonToken.BEGIN_OBJECT) {
//                    JsonObject object = gson.fromJson(reader, JsonObject.class);
//                    ContentValues values = new ContentValues();
//
//                    values.put(SAL_NUMBER, object.get("sal_number") == null || object.get("sal_number").isJsonNull() ? "" : object.get("sal_number").getAsString());
//                    values.put(SAL_ID, object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
//                    values.put(SLD_ITM_ID, object.get("sld_itm_ID") == null || object.get("sld_itm_ID").isJsonNull() ? "" : object.get("sld_itm_ID").getAsString());
//                    values.put(SLD_HQTY, object.get("sld_HQty") == null || object.get("sld_HQty").isJsonNull() ? "" : object.get("sld_HQty").getAsString());
//                    values.put(SLD_LQTY, object.get("sld_PieceQty") == null || object.get("sld_PieceQty").isJsonNull() ? "" : object.get("sld_PieceQty").getAsString());
//                    values.put(SAL_CUS_ID, object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
//                    values.put(MODE, "online");
//                    values.put(INV_INVOICEID, object.get("inv_InvoiceID") == null || object.get("inv_InvoiceID").isJsonNull() ? "" : object.get("inv_InvoiceID").getAsString());
//                    values.put(TOTALQTY, object.get("TotalQty") == null || object.get("TotalQty").isJsonNull() ? "" : object.get("TotalQty").getAsString());
//                    values.put(SLD_HIGHERUOM, object.get("sld_HigherUOM") == null || object.get("sld_HigherUOM").isJsonNull() ? "" : object.get("sld_HigherUOM").getAsString());
//                    values.put(SLD_LOWERUOM, object.get("sld_LowerUOM") == null || object.get("sld_LowerUOM").isJsonNull() ? "" : object.get("sld_LowerUOM").getAsString());
//                    values.put(SLD_HIGHERPRICE, object.get("sld_HUOMRtnAmount") == null || object.get("sld_HUOMRtnAmount").isJsonNull() ? "" : object.get("sld_HUOMRtnAmount").getAsString());
//                    values.put(SLD_LOWERPRICE, object.get("sld_LUOMRtnAmount") == null || object.get("sld_LUOMRtnAmount").isJsonNull() ? "" : object.get("sld_LUOMRtnAmount").getAsString());
//                    values.put(IND_DISCOUNT, object.get("ind_Discount") == null || object.get("ind_Discount").isJsonNull() ? "" : object.get("ind_Discount").getAsString());
//                    values.put(IND_PIECEDISCOUNT, object.get("ind_PieceDiscount") == null || object.get("ind_PieceDiscount").isJsonNull() ? "" : object.get("ind_PieceDiscount").getAsString());
//                    values.put(BALANCEAMOUNT, object.get("BalanceAmount") == null || object.get("BalanceAmount").isJsonNull() ? "" : object.get("BalanceAmount").getAsString());
//                    values.put(SLQ_PRM_ID, object.get("slq_prm_ID") == null || object.get("slq_prm_ID").isJsonNull() ? "" : object.get("slq_prm_ID").getAsString());
//                    values.put(PRT_VALUE, object.get("prt_Value") == null || object.get("prt_Value").isJsonNull() ? "" : object.get("prt_Value").getAsString());
//                    values.put(INV_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
//                    values.put(SPEC, object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
//
//                    int updatedCount = db.update(TABLE_RETURN_ITEMS, values, "sld_itm_id = " + object.get("sld_itm_ID") + " and sal_cus_id = " + object.get("sal_cus_ID") + " and sal_number = " + object.get("sal_number") +"", null);
//
//                    if(updatedCount <= 0){
//                        db.insert(TABLE_RETURN_ITEMS, null, values);
//                    }
//                    if (object.get("BatchSerial") != null && !object.get("BatchSerial").isJsonNull()) {
//                        JsonArray batchSerialJsonDetail = object.get("BatchSerial").getAsJsonArray();
//                        JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
//                        readerBSDetail.beginArray();
//                        while (readerBSDetail.hasNext()) {
//                            JsonToken tokenBSDetail = readerBSDetail.peek();
//                            if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
//                                JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
//                                ContentValues contentValuesNew = new ContentValues();
//                                contentValuesNew.put("slb_sal_ID", objectBSDetail.get("slb_sal_ID") == null || objectBSDetail.get("slb_sal_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sal_ID").getAsString());
//                                contentValuesNew.put("slb_sld_ID", objectBSDetail.get("slb_sld_ID") == null || objectBSDetail.get("slb_sld_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sld_ID").getAsString());
//                                contentValuesNew.put("number", objectBSDetail.get("slb_Number") == null || objectBSDetail.get("slb_Number").isJsonNull() ? "" : objectBSDetail.get("slb_Number").getAsString());
//                                contentValuesNew.put("inv_id", objectBSDetail.get("inv_InvoiceID") == null || objectBSDetail.get("inv_InvoiceID").isJsonNull() ? "" : objectBSDetail.get("inv_InvoiceID").getAsString());
//                                contentValuesNew.put("exp_date", objectBSDetail.get("slb_ExpiryDate") == null || objectBSDetail.get("slb_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("slb_ExpiryDate").getAsString());
//                                contentValuesNew.put("ret_uom", objectBSDetail.get("slb_BaseUOM") == null || objectBSDetail.get("slb_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("slb_BaseUOM").getAsString());
//                                contentValuesNew.put("req_qty", objectBSDetail.get("slb_OrderedQty") == null || objectBSDetail.get("slb_OrderedQty").isJsonNull() ? "" : objectBSDetail.get("slb_OrderedQty").getAsString());
//                                contentValuesNew.put("spec", object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
//                                contentValuesNew.put("invoice_date", object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
//                                contentValuesNew.put("cus_id", object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
//                                contentValuesNew.put("item_id", objectBSDetail.get("sld_itm_ID") == null || objectBSDetail.get("sld_itm_ID").isJsonNull() ? "" : objectBSDetail.get("sld_itm_ID").getAsString());
//                                contentValuesNew.put("sal_ID", objectBSDetail.get("slb_id") == null || objectBSDetail.get("slb_id").isJsonNull() ? "" : objectBSDetail.get("slb_id").getAsString());
//                                contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                                contentValuesNew.put("cld_clr_id", "");
//                                contentValuesNew.put("ret_qty", "0");
//                                contentValuesNew.put("is_checked", "N");
//                                contentValuesNew.put("upload_status", "N");
//                                db.insert("tb_restricted_return_batch_serial", null, contentValuesNew);
//                            }
//                            else {
//                                readerBSDetail.skipValue();
//                            }
//
//                        }
//                        readerBSDetail.endArray();
//                    }
//
//
//                } else {
//                    reader.skipValue();
//                }
//
//                if (counter++ % 1000 == 0) {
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
public static void insertData(String json ) {

    int counter = 0;
    Gson gson = new Gson();
    JsonReader reader = new JsonReader(new StringReader(json));
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        reader.beginArray();
        db.delete("tb_Return_Items",null,null);
        db.delete("tb_restricted_return_batch_serial",null,null);
        while (reader.hasNext()) {
            JsonToken token = reader.peek();
            if (token == JsonToken.BEGIN_OBJECT) {
                JsonObject object = gson.fromJson(reader, JsonObject.class);
                ContentValues values = new ContentValues();

                values.put(SAL_NUMBER, object.get("sal_number") == null || object.get("sal_number").isJsonNull() ? "" : object.get("sal_number").getAsString());
                values.put(SAL_ID, object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
                values.put(SLD_ITM_ID, object.get("sld_itm_ID") == null || object.get("sld_itm_ID").isJsonNull() ? "" : object.get("sld_itm_ID").getAsString());
                values.put(SLD_HQTY, object.get("sld_HQty") == null || object.get("sld_HQty").isJsonNull() ? "" : object.get("sld_HQty").getAsString());
                values.put(SLD_LQTY, object.get("sld_PieceQty") == null || object.get("sld_PieceQty").isJsonNull() ? "" : object.get("sld_PieceQty").getAsString());
                values.put(SAL_CUS_ID, object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
                values.put(MODE, "online");
                values.put(INV_INVOICEID, object.get("inv_InvoiceID") == null || object.get("inv_InvoiceID").isJsonNull() ? "" : object.get("inv_InvoiceID").getAsString());
               // values.put(TOTALQTY, object.get("TotalQty") == null || object.get("TotalQty").isJsonNull() ? "" : object.get("TotalQty").getAsString());
                values.put(SLD_HIGHERUOM, object.get("sld_HigherUOM") == null || object.get("sld_HigherUOM").isJsonNull() ? "" : object.get("sld_HigherUOM").getAsString());
                values.put(SLD_LOWERUOM, object.get("sld_LowerUOM") == null || object.get("sld_LowerUOM").isJsonNull() ? "" : object.get("sld_LowerUOM").getAsString());
                values.put(SLD_HIGHERPRICE, object.get("sld_HUOMRtnAmount") == null || object.get("sld_HUOMRtnAmount").isJsonNull() ? "" : object.get("sld_HUOMRtnAmount").getAsString());
                values.put(SLD_LOWERPRICE, object.get("sld_LUOMRtnAmount") == null || object.get("sld_LUOMRtnAmount").isJsonNull() ? "" : object.get("sld_LUOMRtnAmount").getAsString());
                values.put(IND_DISCOUNT, object.get("ind_Discount") == null || object.get("ind_Discount").isJsonNull() ? "" : object.get("ind_Discount").getAsString());
                values.put(IND_PIECEDISCOUNT, object.get("ind_PieceDiscount") == null || object.get("ind_PieceDiscount").isJsonNull() ? "" : object.get("ind_PieceDiscount").getAsString());
                values.put(BALANCEAMOUNT, object.get("BalanceAmount") == null || object.get("BalanceAmount").isJsonNull() ? "" : object.get("BalanceAmount").getAsString());
                values.put(SLQ_PRM_ID, object.get("slq_prm_ID") == null || object.get("slq_prm_ID").isJsonNull() ? "" : object.get("slq_prm_ID").getAsString());
                values.put(PRT_VALUE, object.get("prt_Value") == null || object.get("prt_Value").isJsonNull() ? "" : object.get("prt_Value").getAsString());
                values.put(INV_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
                values.put(SPEC, object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                values.put(WEIGHING_ITEM, object.get("prd_WeighingItem") == null || object.get("prd_WeighingItem").isJsonNull() ? "" : object.get("prd_WeighingItem").getAsString());

//                    int updatedCount = db.update(TABLE_RETURN_ITEMS, values, "sld_itm_id = " + object.get("sld_itm_ID") + " and sal_cus_id = " + object.get("sal_cus_ID") + " and sal_number = " + object.get("sal_number") +"", null);
//
//                    if(updatedCount <= 0){
//                        db.insert(TABLE_RETURN_ITEMS, null, values);
//                    }
                String itmId = object.get("sld_itm_ID") == null || object.get("sld_itm_ID").isJsonNull() ? "" : object.get("sld_itm_ID").getAsString();
                String cusId = object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString();
                String salNumber = object.get("sal_number") == null || object.get("sal_number").isJsonNull() ? "" : object.get("sal_number").getAsString();

                String whereClause = "sld_itm_id = ? AND sal_cus_id = ? AND sal_number = ?";
                String[] whereArgs = new String[]{itmId, cusId, salNumber};

                int updatedCount = db.update(TABLE_RETURN_ITEMS, values, whereClause, whereArgs);

                // Log to check if update or insert happens
                Log.d("DB_INSERT", "Updated Count: " + updatedCount);

                if (updatedCount <= 0) {
                    long insertResult = db.insert(TABLE_RETURN_ITEMS, null, values);
                    Log.d("DB_INSERT", "Inserted row ID: " + insertResult);
                }
                if (object.get("BatchSerial") != null && !object.get("BatchSerial").isJsonNull()) {
                    JsonArray batchSerialJsonDetail = object.get("BatchSerial").getAsJsonArray();
                    JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
                    readerBSDetail.beginArray();
                    while (readerBSDetail.hasNext()) {
                        JsonToken tokenBSDetail = readerBSDetail.peek();
                        if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                            JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                            ContentValues contentValuesNew = new ContentValues();
                            contentValuesNew.put("slb_sal_ID", objectBSDetail.get("slb_sal_ID") == null || objectBSDetail.get("slb_sal_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sal_ID").getAsString());
                            contentValuesNew.put("slb_sld_ID", objectBSDetail.get("slb_sld_ID") == null || objectBSDetail.get("slb_sld_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sld_ID").getAsString());
                            contentValuesNew.put("number", objectBSDetail.get("slb_Number") == null || objectBSDetail.get("slb_Number").isJsonNull() ? "" : objectBSDetail.get("slb_Number").getAsString());
                            contentValuesNew.put("inv_id", objectBSDetail.get("inv_InvoiceID") == null || objectBSDetail.get("inv_InvoiceID").isJsonNull() ? "" : objectBSDetail.get("inv_InvoiceID").getAsString());
                            contentValuesNew.put("exp_date", objectBSDetail.get("slb_ExpiryDate") == null || objectBSDetail.get("slb_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("slb_ExpiryDate").getAsString());
                            contentValuesNew.put("ret_uom", objectBSDetail.get("slb_BaseUOM") == null || objectBSDetail.get("slb_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("slb_BaseUOM").getAsString());
                            contentValuesNew.put("req_qty", objectBSDetail.get("slb_OrderedQty") == null || objectBSDetail.get("slb_OrderedQty").isJsonNull() ? "" : objectBSDetail.get("slb_OrderedQty").getAsString());
                            contentValuesNew.put("spec", object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                            contentValuesNew.put("invoice_date", object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
                            contentValuesNew.put("cus_id", object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
                            contentValuesNew.put("item_id", objectBSDetail.get("sld_itm_ID") == null || objectBSDetail.get("sld_itm_ID").isJsonNull() ? "" : objectBSDetail.get("sld_itm_ID").getAsString());
                            contentValuesNew.put("sal_ID", objectBSDetail.get("slb_id") == null || objectBSDetail.get("slb_id").isJsonNull() ? "" : objectBSDetail.get("slb_id").getAsString());
                            contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                            contentValuesNew.put("cld_clr_id", "");
                            contentValuesNew.put("reason_id", "0");
                            contentValuesNew.put("approval_status", "");
                            contentValuesNew.put("ret_qty", "0");
                            contentValuesNew.put("is_checked", "N");
                            contentValuesNew.put("upload_status", "N");
                            contentValuesNew.put("add_batch", "N");
                            db.insert("tb_restricted_return_batch_serial", null, contentValuesNew);
                        }
                        else {
                            readerBSDetail.skipValue();
                        }

                    }
                    readerBSDetail.endArray();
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


    public static void insertAllReturnItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int itemId = IsReturnItemExits(strings[2], strings[5],strings[0], db);
                if (itemId == 0) {
                    values.put(SAL_NUMBER, strings[0]);
                    values.put(SAL_ID, strings[1]);
                    values.put(SLD_ITM_ID, strings[2]);
                    values.put(SLD_HQTY, strings[3]);
                    values.put(SLD_LQTY, strings[4]);
                    values.put(SAL_CUS_ID, strings[5]);
                    values.put(MODE, "online");
                    //values.put(ORD_ID, strings[6]);
                    values.put(INV_INVOICEID, strings[6]);
                    values.put(TOTALQTY, strings[7]);
                    values.put(SLD_HIGHERUOM, strings[8]);
                    values.put(SLD_LOWERUOM, strings[9]);
                    values.put(SLD_HIGHERPRICE, strings[10]);
                    values.put(SLD_LOWERPRICE, strings[11]);
                    values.put(IND_DISCOUNT, strings[12]);
                    values.put(IND_PIECEDISCOUNT, strings[13]);
                    values.put(BALANCEAMOUNT, strings[14]);
                    values.put(SLQ_PRM_ID, strings[15]);
                    values.put(PRT_VALUE, strings[16]);
                    values.put(INV_DATE, strings[18]);
                }
                else {
                    values.put(SAL_ID, strings[1]);
                    values.put(SLD_HQTY, strings[3]);
                    values.put(SLD_LQTY, strings[4]);
                    values.put(TOTALQTY, strings[7]);
                    values.put(SLD_HIGHERUOM, strings[8]);
                    values.put(SLD_LOWERUOM, strings[9]);
                    values.put(SLD_HIGHERPRICE, strings[10]);
                    values.put(SLD_LOWERPRICE, strings[11]);
                    values.put(IND_DISCOUNT, strings[12]);
                    values.put(IND_PIECEDISCOUNT, strings[13]);
                    values.put(BALANCEAMOUNT, strings[14]);
                    values.put(SLQ_PRM_ID, strings[15]);
                    values.put(PRT_VALUE, strings[16]);
                    values.put(INV_DATE, strings[18]);
                }

                if (itemId == 0) {
                    db.insert(TABLE_RETURN_ITEMS, null, values);
                }else{
                    db.update(TABLE_RETURN_ITEMS,values,SLD_ITM_ID + " = ? AND "+ SAL_CUS_ID + " = ?"+" AND " + SAL_NUMBER +" = ?"
                            ,new String[]{strings[2],strings[5],strings[1]});
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int IsReturnItemExits(String itmId,String cusID,String delNumber, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS + " WHERE " + SLD_ITM_ID + " = ?" +
                " AND " + SAL_CUS_ID + " = ? AND " + SAL_NUMBER + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,cusID,delNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static String getSalID(String salnumber) {
        String dlnName = "";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salnumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(SAL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }

    public static ArrayList<ReturnItemsDataModel> getAllReturnItems(String cusID) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT rt.* FROM " + TABLE_RETURN_ITEMS  +  " rt inner join tb_Route_Items  im on rt.sld_itm_id=im.prd_id WHERE  im.EnableReturnHold='N' and " + SAL_CUS_ID + " = ?" +
                "  AND  ( " + SLD_HQTY + " != 0" + " or " + SLD_LQTY + " != 0" +")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnItemsDataModel data = new ReturnItemsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setSal_ID(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSal_Number(cursor.getString(cursor.getColumnIndex(SAL_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));
                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(SLD_HQTY)));
                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(SLD_LQTY)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(SAL_CUS_ID)));
                data.setTotalCaseReturns(cursor.getString(cursor.getColumnIndex(TOTAL_CASE_RETURNS)));
                data.setTotalPieceReturns(cursor.getString(cursor.getColumnIndex(TOTAL_PIECE_RETURNS)));
                data.setRtd_dln_ID(cursor.getString(cursor.getColumnIndex(RTD_DLN_ID)));
                data.setRtd_itm_ID(cursor.getString(cursor.getColumnIndex(RTD_ITM_ID)));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }



    public static ArrayList<ReturnItemsDataModel> getAllReturnItemsNew(String cusID) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT rt.*,im.prd_cat_id,im.prd_sct_id,im.prd_name,im.prd_NameArabic,im.prd_code FROM " + TABLE_RETURN_ITEMS  +  " rt inner join tb_Route_Items  im on rt.sld_itm_id=im.prd_id WHERE  im.EnableReturnHold='N' and " + SAL_CUS_ID + " = ?" +
                "  AND  ( " + SLD_HQTY + " != 0" + " or " + SLD_LQTY + " != 0" +")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnItemsDataModel data = new ReturnItemsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setSal_ID(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSal_Number(cursor.getString(cursor.getColumnIndex(SAL_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));
                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(SLD_HQTY)));
                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(SLD_LQTY)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(SAL_CUS_ID)));
                data.setTotalCaseReturns(cursor.getString(cursor.getColumnIndex(TOTAL_CASE_RETURNS)));
                data.setTotalPieceReturns(cursor.getString(cursor.getColumnIndex(TOTAL_PIECE_RETURNS)));
                data.setRtd_dln_ID(cursor.getString(cursor.getColumnIndex(RTD_DLN_ID)));
                data.setRtd_itm_ID(cursor.getString(cursor.getColumnIndex(RTD_ITM_ID)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItm_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static ArrayList<ReturnItemsDataModel> getAllReturnItems2(String cusID,String query) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT rt.*,im.prd_cat_id,im.prd_sct_id,im.prd_name,im.prd_NameArabic,im.prd_code FROM " + TABLE_RETURN_ITEMS  +  " rt inner join tb_Route_Items  im on rt.sld_itm_id=im.prd_id WHERE  im.EnableReturnHold='N' and " + SAL_CUS_ID + " = ?" +
                "  AND  ( " + SLD_HQTY + " != 0" + " or " + SLD_LQTY + " != 0" +")"+query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnItemsDataModel data = new ReturnItemsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setSal_ID(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSal_Number(cursor.getString(cursor.getColumnIndex(SAL_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));
                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(SLD_HQTY)));
                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(SLD_LQTY)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(SAL_CUS_ID)));
                data.setTotalCaseReturns(cursor.getString(cursor.getColumnIndex(TOTAL_CASE_RETURNS)));
                data.setTotalPieceReturns(cursor.getString(cursor.getColumnIndex(TOTAL_PIECE_RETURNS)));
                data.setRtd_dln_ID(cursor.getString(cursor.getColumnIndex(RTD_DLN_ID)));
                data.setRtd_itm_ID(cursor.getString(cursor.getColumnIndex(RTD_ITM_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItm_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }


    public static ArrayList<SpinnerDataModel> getDeliveryNumber(String cusID, String itmID) {
        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_CUS_ID + " = ?" +
                " AND " + SLD_ITM_ID + " = ?" +
        "  AND  ( " + SLD_HQTY + " != 0" + " or " + SLD_LQTY + " != 0" +")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(SAL_NUMBER)));
                data.setInv_date(cursor.getString(cursor.getColumnIndex(INV_DATE)));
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

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +
               " AND " + SLD_ITM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnId,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(SAL_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }



    public static String getHUomPrice(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT sld_HigherPrice FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_HigherUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("sld_HigherPrice"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getLUomPrice(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT sld_LowerPrice FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_HigherUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("sld_LowerPrice"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getHUom(String sal_id,String itmID) {
        String qty = " ";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT uom_name FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_HigherUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_name"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getLUom(String sal_id,String itmID) {
        String qty = " ";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT uom_name FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_LowerUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_name"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getHUomID(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT uom_id FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_HigherUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_id"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getLUomID(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT uom_id FROM " + TABLE_RETURN_ITEMS +  " ret inner join tb_ItemUOM uom on uom.uom_id=ret.sld_LowerUOM WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_id"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getHUomUPC(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT pru_upc FROM " + TABLE_RETURN_ITEMS +  " ret " +
                " inner join tb_Route_Items_Sel_UOM rtuom on rtuom.rop_prd_id=ret.sld_itm_id  and rtuom.pru_uom_id=ret.sld_HigherUOM  WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("pru_upc"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getLUomUPC(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT pru_upc FROM " + TABLE_RETURN_ITEMS +  " ret " +
                " inner join tb_Route_Items_Sel_UOM rtuom on rtuom.rop_prd_id=ret.sld_itm_id  and rtuom.pru_uom_id=ret.sld_LowerUOM  WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("pru_upc"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getHUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_HQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getHUomQty(SQLiteDatabase db,String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_HQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

       // db.close();
        return qty;
    }

    public static String getLUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_LQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getLUomQty(SQLiteDatabase db,String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_LQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return qty;
    }

    public static String getFinalQty(SQLiteDatabase db,String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_LQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return qty;
    }


    public static String getRetHUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_HQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getRetLUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_LQTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getPieceDisc(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(IND_PIECEDISCOUNT));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static int getprm_id(String sal_id,String itmID) {
        int qty = 0;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT ifnull(slq_prm_ID,0) as slq_prm_ID  FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getInt(cursor.getColumnIndex("slq_prm_ID"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getFinalPieceQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" +" AND " + SLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(SLD_LQTY));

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
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" + " AND " + SLD_ITM_ID + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_NUMBER + " = ?" + " AND " + SLD_ITM_ID + " = ?";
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
        contentValues.put(SLD_HQTY, caseqty);
        contentValues.put(SLD_LQTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,SLD_ITM_ID + " = ?" + " AND " + SAL_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        db.close();

    }
    public static void updateQty(SQLiteDatabase db, String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write


        ContentValues contentValues = new ContentValues();
        contentValues.put(SLD_HQTY, caseqty);
        contentValues.put(SLD_LQTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,SLD_ITM_ID + " = ?" + " AND " + SAL_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        // db.close();

    }

    public static void updateQtyAdd(String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(SLD_HQTY, caseqty);
        contentValues.put(SLD_LQTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,SLD_ITM_ID + " = ?" + " AND " + SAL_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        db.close();

    }
    public static void updateQtyAdd(SQLiteDatabase db,String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write
        //final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(SLD_HQTY, caseqty);
        contentValues.put(SLD_LQTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,SLD_ITM_ID + " = ?" + " AND " + SAL_NUMBER + " = ?",
                new String[]{itmId,dlnId});
       // db.close();

    }
    public static ArrayList<SpinnerDataModel> getInvoiceNumber(String cusID, String itmID) {
        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + SAL_CUS_ID + " = ?" +
                " AND " + SLD_ITM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(SAL_NUMBER)));
                data.setInv_date(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }


}
