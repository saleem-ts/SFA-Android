package com.product.sfa.utils.sqlite.adapter;

import android.app.TaskStackBuilder;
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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class NewCollectionHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_COLLECTION_HEADER = "tb_New_Collection_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String CUS_ID = "cus_id";
    private static final String OTY_ID = "oty_id";
    private static final String CLR_ID = "clr_id";
    private static final String ORD_ROOM_NO = "ord_room_no";
    private static final String ORD_COLL_REMARKS = "ord_coll_remarks";
    private static final String ROT_ID = "rot_id";
    private static final String USR_ID = "usr_id";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String COLLECTION_DATE = "collection_date";
    private static final String COLLECTION_TIME = "collection_time";
    private static final String GEO_CODE = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String SUBTOTAL = "sub_total";
    private static final String VAT = "vat";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String EXPECTED_DATE = "expected_date";
    private static final String TOTAL_AMOUNT = "total_amount";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String KEY1 = "Genkey";
    private static final String PASS = "pass";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";
    private static final String VOIDKEY1 = "voidGenkey";
    private static final String VOIDPASS = "voidpass";
    private static final String TYPE = "type";
    private static final String DRAFT_PHP = "draft_php";
    private static final String ORDER_UPDATE_STATUS = "order_update_status";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String LPO_NUMBER = "lpo_number";
    private static final String MUSt_SELL_ID = "msa_id";
    private static final String FREE_SAMPLE_APPR_ID = "free_sample_appr_id";
    private static final String OOA_ID = "ooa_id";
    private static final String PCH_ID = "pch_ID";
    private static final String MSA_ID = "apprv_msa_id";



    //Create table query
    private static final String CREATE_NEW_COLLECTION_HEADER_TABLE = "CREATE TABLE " + TABLE_NEW_COLLECTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CLR_COLLECTION_NUMBER + " TEXT NOT NULL UNIQUE,"
            + CUS_ID + " TEXT NOT NULL,"
            + OTY_ID + " TEXT,"
            + CLR_ID + " TEXT,"
            + ORD_ROOM_NO + " TEXT,"
            + ORD_COLL_REMARKS + " TEXT NOT NULL,"
            + VAT + " TEXT NOT NULL,"
            + PAYMENT_TYPE + " TEXT NOT NULL,"
            + EXPECTED_DATE + " TEXT NOT NULL,"
            + VOID_FLAG + " TEXT NOT NULL,"
            + VOID_DATE + " TEXT,"
            + SUBTOTAL + " TEXT NOT NULL,"
            + TOTAL_AMOUNT + " TEXT NOT NULL,"
            + ROT_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + COLLECTION_DATE + " TEXT,"
            + COLLECTION_TIME + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + MODE + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT NOT NULL,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + VOIDKEY1 + " TEXT,"
            + VOIDPASS + " TEXT,"
            + TYPE + " TEXT,"
            + DRAFT_PHP + " TEXT,"
            + ORDER_UPDATE_STATUS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + LPO_NUMBER + " TEXT,"
            + MUSt_SELL_ID + " TEXT,"
            + FREE_SAMPLE_APPR_ID + " TEXT,"
            + OOA_ID + " TEXT,"
            + MSA_ID + " TEXT,"
            + PCH_ID + " TEXT"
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

        db.execSQL(CREATE_NEW_COLLECTION_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_COLLECTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_COLLECTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertData(String json) {

        int counter = 0;
        int insertNo = 0;
        int insertNoDelivery = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_NEW_COLLECTION_HEADER,DRAFT_PHP + " ='N' and type='D'  " ,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(TRANSACTION_ID, "Draft");
                    values.put(CLR_COLLECTION_NUMBER, object.get("OrderID") == null || object.get("OrderID").isJsonNull() ? "" : object.get("OrderID").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(VAT, object.get("VAT") == null || object.get("VAT").isJsonNull() ? "" : object.get("VAT").getAsString());
                    values.put(PAYMENT_TYPE, object.get("PayMode") == null || object.get("PayMode").isJsonNull() ? "" : object.get("PayMode").getAsString());
                    values.put(EXPECTED_DATE, object.get("ExpectedDelDate") == null || object.get("ExpectedDelDate").isJsonNull() ? "" : object.get("ExpectedDelDate").getAsString());
                    values.put(COLLECTION_DATE, object.get("date") == null || object.get("date").isJsonNull() ? "" : object.get("date").getAsString());
                    values.put(COLLECTION_TIME, object.get("Time") == null || object.get("Time").isJsonNull() ? "" : object.get("Time").getAsString());
                    values.put(VOID_FLAG, "0");
                    values.put(ORD_COLL_REMARKS," ");
                    values.put(SUBTOTAL, object.get("SubTotal") == null || object.get("SubTotal").isJsonNull() ? "" : object.get("SubTotal").getAsString());
                    values.put(TOTAL_AMOUNT, object.get("GrandTotal") == null || object.get("GrandTotal").isJsonNull() ? "" : object.get("GrandTotal").getAsString());
                    values.put(ROT_ID, LoginSharedPref.getRouteId());
                    values.put(USR_ID, LoginSharedPref.getUsrId());
                    values.put(CREATED_DATE_TIME,DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, object.get("date") == null || object.get("date").isJsonNull() ? "" : object.get("date").getAsString());
                    values.put(GEO_CODE, "");
                    values.put(GEO_NAME, "");
                    values.put(MODE, "Online");
                    values.put(UPLOAD_STATUS, "Y");
                    values.put(STATUS, "Y");
                     values.put(TYPE, "D");
                    values.put(KEY1, "");
                    values.put(PASS, "");
                    values.put(CREDITLIMITKEY1, "");
                    values.put(CREDITLIMITPASS, "");
                    values.put(VOIDKEY1, "");
                    values.put(VOIDPASS, "");
                    values.put(OVERRIDETYPE, "");
                    values.put(SIGNATURE_IMG, "");
                    values.put(LPO_NUMBER, "");

                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(DRAFT_PHP,"Y");
                    values.put(ORDER_UPDATE_STATUS,"N");
                    insertNo = (int)db.insert(TABLE_NEW_COLLECTION_HEADER, null, values);



                    if (object.get("OrderDetail") != null && !object.get("OrderDetail").isJsonNull()) {

                        JsonArray batchSerialJson = object.get("OrderDetail").getAsJsonArray();
                        JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                        readerBS.beginArray();
                        while (readerBS.hasNext()) {
                            JsonToken tokenBS = readerBS.peek();
                            if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("cld_clr_id",String.valueOf(insertNo));
                                contentValues.put("cld_itm_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                contentValues.put("case_qty", objectBS.get("HQty") == null || objectBS.get("HQty").isJsonNull() ? "" : objectBS.get("HQty").getAsString());
                                contentValues.put("piece_qty", objectBS.get("LQty") == null || objectBS.get("LQty").isJsonNull() ? "" : objectBS.get("LQty").getAsString());
                                contentValues.put("h_uom_id", objectBS.get("HUOM") == null || objectBS.get("HUOM").isJsonNull() ? "" : objectBS.get("HUOM").getAsString());
                                contentValues.put("l_uom_id", objectBS.get("LUOM") == null || objectBS.get("LUOM").isJsonNull() ? "" : objectBS.get("LUOM").getAsString());
                                contentValues.put("case_price", objectBS.get("HigherPrice") == null || objectBS.get("HigherPrice").isJsonNull() ? "" : objectBS.get("HigherPrice").getAsString());
                                contentValues.put("piece_price", objectBS.get("LowerPrice") == null || objectBS.get("LowerPrice").isJsonNull() ? "" : objectBS.get("LowerPrice").getAsString());
                                contentValues.put("l_uom_upc", objectBS.get("LowerUPC") == null || objectBS.get("LowerUPC").isJsonNull() ? "" : objectBS.get("LowerUPC").getAsString());
                                contentValues.put("h_uom_upc", objectBS.get("HigherUPC") == null || objectBS.get("HigherUPC").isJsonNull() ? "" : objectBS.get("HigherUPC").getAsString());
                                contentValues.put("std_piece_price", objectBS.get("StdHighPrice") == null || objectBS.get("StdHighPrice").isJsonNull() ? "" : objectBS.get("StdHighPrice").getAsString());
                                contentValues.put("std_case_price", objectBS.get("LowerPrice") == null || objectBS.get("StdLowPrice").isJsonNull() ? "" : objectBS.get("StdLowPrice").getAsString());
                                contentValues.put("selling_case_price", objectBS.get("SellingHighPrice") == null || objectBS.get("SellingHighPrice").isJsonNull() ? "" : objectBS.get("SellingHighPrice").getAsString());
                                contentValues.put("selling_piece_price", objectBS.get("SellingLowPrice") == null || objectBS.get("SellingLowPrice").isJsonNull() ? "" : objectBS.get("SellingLowPrice").getAsString());
                                contentValues.put("total_qty", objectBS.get("TotalQty") == null || objectBS.get("TotalQty").isJsonNull() ? "" : objectBS.get("TotalQty").getAsString());
                                contentValues.put("vat_percent", objectBS.get("VatPercent") == null || objectBS.get("VatPercent").isJsonNull() ? "" : objectBS.get("VatPercent").getAsString());
                                 contentValues.put("status", "Y ");
                                contentValues.put("type", objectBS.get("TransType") == null || objectBS.get("TransType").isJsonNull() ? "" : objectBS.get("TransType").getAsString());
                                contentValues.put("discount", objectBS.get("Discount") == null || objectBS.get("Discount").isJsonNull() ? "" : objectBS.get("Discount").getAsString());
                                contentValues.put("line_total", objectBS.get("Price") == null || objectBS.get("Price").isJsonNull() ? "" : objectBS.get("Price").getAsString());

                                db.insert("tb_New_Collection_Req_Details", null, contentValues);




//                            db.insert("tb_Items", null, contentValuesItems);


                            } else {
                                readerBS.skipValue();
                            }
                        }
                        readerBS.endArray();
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

    public static int insertNewCollectionHeader(CollectionHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(CLR_COLLECTION_NUMBER, model.getClr_collection_number());
            values.put(CUS_ID, model.getCus_id());
            values.put(OTY_ID, model.getOty_id());
            values.put(ORD_ROOM_NO, model.getOrd_room_no());
            values.put(ORD_COLL_REMARKS, model.getOrd_coll_remarks());
            values.put(CLR_ID, model.getClr_id());
            values.put(ROT_ID, LoginSharedPref.getRouteId());
            values.put(USR_ID, LoginSharedPref.getUsrId());
            values.put(MODE, model.getMode());
            values.put(VOID_FLAG, "0");
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoName());
            values.put(VAT, model.getVat());
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(EXPECTED_DATE, model.getExpectedDate());
            values.put(SUBTOTAL, model.getSubTotal());
            values.put(TOTAL_AMOUNT, model.getTotalAmount());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(TYPE, model.getType());
            values.put(DRAFT_PHP,"N");
            values.put(ORDER_UPDATE_STATUS,model.getOrder_update_status());
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(LPO_NUMBER, model.getLpoNumber());
            values.put(MUSt_SELL_ID, model.getMustSellId());
            values.put(OOA_ID, model.getOoa_id());
            pKey = (int) db.insert(TABLE_NEW_COLLECTION_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

public static int insertNewCollectionHeader(SQLiteDatabase dbOuter, CollectionHeaderDataModel model) {
        final SQLiteDatabase db = dbOuter;
        int pKey = 0;

            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(CLR_COLLECTION_NUMBER, model.getClr_collection_number());
            values.put(CUS_ID, model.getCus_id());
            values.put(OTY_ID, model.getOty_id());
            values.put(ORD_ROOM_NO, model.getOrd_room_no());
            values.put(ORD_COLL_REMARKS, model.getOrd_coll_remarks());
            values.put(CLR_ID, model.getClr_id());
            values.put(ROT_ID, LoginSharedPref.getRouteId());
            values.put(USR_ID, LoginSharedPref.getUsrId());
            values.put(MODE, model.getMode());
            values.put(VOID_FLAG, "0");
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoName());
            values.put(VAT, model.getVat());
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(EXPECTED_DATE, model.getExpectedDate());
            values.put(SUBTOTAL, model.getSubTotal());
            values.put(TOTAL_AMOUNT, model.getTotalAmount());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(TYPE, model.getType());
            values.put(DRAFT_PHP,"N");
            values.put(ORDER_UPDATE_STATUS,model.getOrder_update_status());
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(LPO_NUMBER, model.getLpoNumber());
            values.put(MUSt_SELL_ID, model.getMustSellId());
            values.put(FREE_SAMPLE_APPR_ID, model.getHeaderID());
            values.put(MSA_ID, model.getMsa_id());
            values.put(PCH_ID, model.getPch_ID());
            values.put(OOA_ID, model.getOoa_id());
            pKey = (int) db.insert(TABLE_NEW_COLLECTION_HEADER, null, values);

        
        return pKey;
    }
    public static boolean IsOrderHeader(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk = false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk = true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }

    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderData(String transactionId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?  ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderDataNew(String transactionId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE draft_php='N' and " + TRANSACTION_ID + " = ?  ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderDataSales(String transactionId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND TYPE = 'O' ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderDataDraft(String transactionId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE upload_status='N' and " + CUS_ID + " = ? AND TYPE ='D'  ORDER BY " + CREATED_DATE_TIME + " DESC";
        //String selectQuery = "SELECT DISTINCT A.* FROM (SELECT h1.* FROM tb_New_Collection_Header h1 WHERE h1.upload_status='N' and h1.cus_id="+transactionId+" AND h1.type ='D'" +
          //      " union SELECT h2.* FROM tb_New_Collection_Header h2 WHERE h2.upload_status='Y' and h2.draft_php='Y' and h2.cus_id="+transactionId+" AND h2.type ='D')A  ORDER BY A.created_date_time DESC";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE void_flag=0 and " + CUS_ID + " = '"+transactionId+"' AND TYPE ='D'  ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        //Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setDraft_php(cursor.getString(cursor.getColumnIndex(DRAFT_PHP)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CollectionHeaderDataModel> getNotUploadDatainsert() {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE order_update_status='N' and  " + UPLOAD_STATUS + " = ?" +  "";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setMustSellId(cursor.getString(cursor.getColumnIndex(MUSt_SELL_ID)));
                data.setHeaderID(cursor.getString(cursor.getColumnIndex(FREE_SAMPLE_APPR_ID)));
                data.setMsa_id(cursor.getString(cursor.getColumnIndex(MSA_ID)));
                data.setPch_ID(cursor.getString(cursor.getColumnIndex(PCH_ID)));
                data.setOoa_id(cursor.getString(cursor.getColumnIndex(OOA_ID)));
                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CollectionHeaderDataModel> getNotUploadDataupload() {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + "  WHERE order_update_status='Y' and  " + UPLOAD_STATUS + " = ?" +  "";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setMustSellId(cursor.getString(cursor.getColumnIndex(MUSt_SELL_ID)));
                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int updateUploadStatus(int pkey) {
        int noOfRowUpdate = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            noOfRowUpdate = db.update(TABLE_NEW_COLLECTION_HEADER, values,  ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return noOfRowUpdate;
    }

    public static void updateCollectionNumber(long pkey, String collectionNumber) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, collectionNumber);
            db.update(TABLE_NEW_COLLECTION_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateDrafttoorder(String status,String collectionNumber,String transid,String remark,String date,String image) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, collectionNumber);
            values.put(TRANSACTION_ID, transid);
            values.put(UPLOAD_STATUS, "N");
            values.put(TYPE, "O");
            values.put(DRAFT_PHP, "N");
            values.put(ORDER_UPDATE_STATUS, status);
            values.put(ORD_COLL_REMARKS, remark);
            values.put(EXPECTED_DATE, date);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(SIGNATURE_IMG, image);
            db.update(TABLE_NEW_COLLECTION_HEADER, values, CLR_COLLECTION_NUMBER + " = '" + collectionNumber+"'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CollectionHeaderDataModel> getPendingCollectionHeaderData(String transactionId, String uploadStatus) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId, uploadStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteCollection(int pKey) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_COLLECTION_HEADER, ID + " = " + pKey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void deleteCollection(SQLiteDatabase dbOuter, int pKey) {
        final SQLiteDatabase db = dbOuter;
            db.delete(TABLE_NEW_COLLECTION_HEADER, ID + " = " + pKey, null);

    }

    public static boolean Dataexist(int id) {
        boolean ret = false;

        String sumQuery = "SELECT id FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE upload_status='Y' AND id="+id+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ret=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return ret;



    }
    public static boolean DataexistDb(SQLiteDatabase dbOuter,int id) {
        boolean ret = false;

        String sumQuery = "SELECT id FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE upload_status='Y' AND id="+id+"";


        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ret=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        return ret;



    }


    public static boolean DataexistCollectionnumber(String id) {
        boolean ret = false;

        String sumQuery = "SELECT id FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE upload_status='Y' AND clr_collection_number='"+id+"'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ret=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return ret;



    }

    public static void updatevoidflag(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void updatevoidflagDb(SQLiteDatabase dbOuter, int pkey) {

        final SQLiteDatabase db = dbOuter;
        

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER, values, ID + " = " + pkey, null);
            
        } catch (Exception e) {  } 
        
    }

    public static CollectionHeaderDataModel getPDFSingleCollectionHeaderData(String pID) {

        CollectionHeaderDataModel data = new CollectionHeaderDataModel();
        String selectQuery = "SELECT clr_collection_number,created_date_time,mode FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A);
                data.setCreate_date_time(DateTimeUtils.parseTwoDateFormats(model));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

    public static void updatevoidflagAH(int pkey,String Genkey,String pass) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updatedraftvoidflagAH(String id,String Genkey,String pass) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER, values, CLR_COLLECTION_NUMBER + " = '" + id +"'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatedraftvoidflagAHDb(SQLiteDatabase dbOuter,String id,String Genkey,String pass) {

        final SQLiteDatabase db = dbOuter;

            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER, values, CLR_COLLECTION_NUMBER + " = '" + id +"'", null);

    }



    public static String getCollectionNumber(int key) {
        String amount = "";

        String sumQuery = "SELECT clr_collection_number " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("clr_collection_number"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static String getCollectionNumberDb(SQLiteDatabase dbOuter,int key) {
        String amount = "";

        String sumQuery = "SELECT clr_collection_number " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("clr_collection_number"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return amount;


    }
    public static String IsOnline(int key) {
        String online = "0";

        String sumQuery = "SELECT clr_collection_number " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE draft_php='Y' and id="+key+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                online ="1";
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return online;


    }

public static String IsOnlineDb(SQLiteDatabase dbOuter, int key) {
        String online = "0";

        String sumQuery = "SELECT clr_collection_number " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE draft_php='Y' and id="+key+"";


        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                online ="1";
                cursor.moveToNext();
            }
            cursor.close();
        }
        
        return online;


    }


    public static String getCollectionQuotationamt(int key) {
        String amount = "0.00";

        String sumQuery = "SELECT total_amount " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("total_amount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

public static String getCollectionQuotationamtDb(SQLiteDatabase dbOuter, int key) {
        String amount = "0.00";

        String sumQuery = "SELECT total_amount " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("total_amount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        
        return amount;


    }


    public static String getCollectionamt(String key) {
        String amount = "0.00";

        String sumQuery = "SELECT total_amount " + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE CLR_COLLECTION_NUMBER='"+key+"'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("total_amount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }


    public static double getCollectionTotalAmount(int key) {
        double amount = 0;

        String sumQuery = "SELECT total_amount as  TOTAL" + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getDouble(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

public static double getCollectionTotalAmountDb(SQLiteDatabase dbOuter, int key) {
        double amount = 0;

        String sumQuery = "SELECT total_amount as  TOTAL" + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE id="+key+"";


        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getDouble(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        
        return amount;


    }
    public static int getCountForType(String type) {
        int count = 0;

        String countQuery = "SELECT COUNT(type) AS COUNT_TYPE FROM tb_New_Collection_Header WHERE type = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, new String[]{type});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("COUNT_TYPE"));
            cursor.close();
        }

        db.close();
        return count;
    }

    public static String isdataexist() {
        String isdataexist = "0";

        String countQuery = "SELECT '1'  as 'data' FROM tb_New_Collection_Header where type='O' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static String getlastsequencenumber() {
        String isdataexist = "0";

        String countQuery = "SELECT cast(SUBSTR(clr_collection_number, -6) as integer)  as 'data' FROM tb_New_Collection_Header " +
                "WHERE id = (SELECT MAX(id) FROM tb_New_Collection_Header) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static int getCollectionCount() {


        int amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE " + VOID_FLAG + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{"0"});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static float getCollectionCountCusOptn(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE upload_status='N' and   " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;



    }
    public static ArrayList<CollectionHeaderDataModel> getPendingUploadData() {

        ArrayList<CollectionHeaderDataModel> list = new ArrayList<>();
        // Select All Query
//        String selectQuery = "select A.TransID,A.cus_id,C.customer_name,A.CreatedDate,A.CreatedTime,A.TransType,A.TranDate,A.TransTypeID from (" +
////                "select clr_collection_number as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Order' as TransType,1 as TransTypeID,created_date as TranDate " +
////                "from tb_New_Collection_Header where upload_status='N' " +
////                "union " +
////                "select sales_number as TransID,cus_id as cus_id,transaction_date as CreatedDate,transaction_time as CreatedTime,'Sales' as TransType,2 as TransTypeID,created_date as TranDate " +
////                "from tb_InvoiceHeader where upload_status='N' " +
////                "union " +
////                "select ar_collection_id as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Ar' as TransType,3 as TransTypeID,created_date as TranDate " +
////                " from tb_AR_Collection_Header where status='0' " +
////                " union " +
////                " select adv_payment_id as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Advance' as TransType,4 as TransTypeID ,created_date as TranDate " +
////                "  from tb_Adv_payment_Header where status='0' " +
////                "union select cv.transaction_id as TransID,cv.cus_id as cus_id,cv.created_start_date as CreatedDate,cv.created_start_time as CreatedTime,\n" +
////                "'Merchandising' as TransType,5 as TransTypeID ,created_date as TranDate\n" +
////                " from tb_Customer_visit_status cv  where cv.transaction_id in(\n" +
////                "select transaction_id from tb_Image where is_image_upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_CaptureImage where upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_item_availability where is_upload='N'\n" +
////                "union \n" +
////                "select transaction_id from tb_CaptureImage_Competitor where is_image_upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_CaptureImage_Survey where is_image_upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_Customer_survey_header where is_upload='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_Competitor_Activities where status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_CaptureImage_CoolerSurvey where is_image_upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_coolerUpdate where is_update='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_Customer_Completed_Task where is_upload='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_OOS_header where upload_status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_Customer_General_Complaints where status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_Customer_Product_Complaints where status='N'\n" +
////                "union\n" +
////                "select transaction_id from tb_ITEM_PRICING where status='N'\n" +
////                "  ))A " +
////                "  inner join tb_Customer C on C.customer_id=A.cus_id " +
////                "  order by A.TransType,A.TranDate" ;
        String selectQuery = "select A.TransID,A.cus_id,C.customer_name,A.CreatedDate,A.CreatedTime,A.TransType,A.TranDate,A.TransTypeID from (" +
                "select clr_collection_number as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Order' as TransType,1 as TransTypeID,created_date as TranDate " +
                "from tb_New_Collection_Header where upload_status='N' " +
                "union " +
                "select clr_collection_number as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Order image' as TransType,1 as TransTypeID,created_date as TranDate " +
                "from tb_New_Collection_Header ch where ch.clr_collection_number in(\n" +
                "select clr_collection_number from tb_OrderRequest_Image where upload_status='N'\n" +
                " ) " +
                "union " +
                "select sales_number as TransID,cus_id as cus_id,transaction_date as CreatedDate,transaction_time as CreatedTime,'Sales' as TransType,2 as TransTypeID,created_date as TranDate " +
                "from tb_InvoiceHeader where upload_status='N' " +
                "union " +
                "select ar_collection_id as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Ar' as TransType,3 as TransTypeID,created_date as TranDate " +
                " from tb_AR_Collection_Header where status='0' " +
                " union " +
                " select adv_payment_id as TransID,cus_id as cus_id,collection_date as CreatedDate,collection_time as CreatedTime,'Advance' as TransType,4 as TransTypeID ,created_date as TranDate " +
                "  from tb_Adv_payment_Header where status='0' " +
                "union select cv.transaction_id as TransID,cv.cus_id as cus_id,cv.created_start_date as CreatedDate,cv.created_start_time as CreatedTime,\n" +
                "'Merchandising' as TransType,5 as TransTypeID ,created_date as TranDate\n" +
                " from tb_Customer_visit_status cv  where cv.transaction_id in(\n" +
                "select transaction_id from tb_Image where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_CaptureImage where upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_item_availability where is_upload='N'\n" +
                "union \n" +
                "select transaction_id from tb_CaptureImage_Competitor where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_CaptureImage_Survey where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_CaptureAudio_Survey where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_CaptureVideo_Survey where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_Customer_survey_header where is_upload='N'\n" +
                "union\n" +
                "select transaction_id from tb_Competitor_Activities where status='N'\n" +
                "union\n" +
                "select transaction_id from tb_CaptureImage_CoolerSurvey where is_image_upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_coolerUpdate where is_update='N'\n" +
                "union\n" +
                "select transaction_id from tb_Customer_Completed_Task where is_upload='N'\n" +
                "union\n" +
                "select transaction_id from tb_OOS_header where upload_status='N'\n" +
                "union\n" +
                "select transaction_id from tb_Customer_General_Complaints where status='N'\n" +
                "union\n" +
                "select transaction_id from tb_Customer_Product_Complaints where status='N'\n" +
                "union\n" +
                "select transaction_id from tb_ITEM_PRICING where status='N'\n" +
                " ))A " +
                "  inner join tb_Customer C on C.customer_id=A.cus_id " +
                "  order by A.TransType,A.TranDate" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Log.d("selectQuery", selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex("TransID")));
                data.setCus_id(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setCustomer_name(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex("CreatedDate")));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex("CreatedTime")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("TransType")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();


        return list;
    }

    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderData() {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " where void_flag=0 ORDER BY " + CREATED_DATE_TIME +  " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderDataForAhHome() {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " ORDER BY " + CREATED_DATE + " DESC";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderDataForAhHomeNew() {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " where draft_php='N'  ORDER BY " + CREATED_DATE + " DESC";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void Remove(String ord_id) {
//        final SQLiteDatabase db = open();
//        db.delete(TABLE_DELIVERY_HEADER, DSP_ID + " = " + ord_id, null);
//        db.close();
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_COLLECTION_HEADER, ID + " = " + ord_id, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();


    }

public static void RemoveDb(SQLiteDatabase dbOuter, String ord_id) {
//        final SQLiteDatabase db = dbOuter;
//        db.delete(TABLE_DELIVERY_HEADER, DSP_ID + " = " + ord_id, null);
//        
        final SQLiteDatabase db = dbOuter;

            db.delete(TABLE_NEW_COLLECTION_HEADER, ID + " = " + ord_id, null);

    }

    public static void UpdateDraftTransactionId(String status,String transID){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TRANSACTION_ID,transID);
        db.update(TABLE_NEW_COLLECTION_HEADER,values,CUS_ID +" = ?  AND " + TRANSACTION_ID +" = ?",new String[]{status,"Draft"});
        db.close();
    }
    public static ArrayList<CollectionHeaderDataModel> getOrderHeaderData(String type1) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " where void_flag=0 and type= ? ORDER BY " + CREATED_DATE_TIME +  " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type1});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateHeaderAmount(double vat,double subtotal,double total){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VAT,vat);
            values.put(SUBTOTAL,subtotal);
            values.put(TOTAL_AMOUNT,total);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean getOrderDataForCusListIcon(String transactionId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE draft_php='N' and " + TRANSACTION_ID + " = ?  ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }

        db.close();
        return true;
    }
    public static String getQuotationCount() {
        String count = "0";
        SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) AS quotation_count FROM " + TABLE_NEW_COLLECTION_HEADER +
                        " WHERE " + TYPE + "='D'",
                null
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getString(cursor.getColumnIndex("quotation_count"));
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static String getTotalAmountTypeD() {
        String total = "0";
        SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(
                "SELECT SUM(" + TOTAL_AMOUNT + ") AS total_d_amount FROM " + TABLE_NEW_COLLECTION_HEADER +
                        " WHERE " + TYPE + "='D'",
                null
        );

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                String value = cursor.getString(cursor.getColumnIndex("total_d_amount"));
                if (value != null) {
                    total = value;
                }
            }
            cursor.close();
        }

        db.close();
        return total;
    }
    public static int getDraftCount(String cusid) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_NEW_COLLECTION_HEADER +
                " WHERE void_flag = 0 AND " + CUS_ID + " = ?" +
                " AND (TYPE = 'O' OR TYPE = 'D')";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }

        db.close();
        return count;
    }

    public static int getorderCount(String cusid) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_NEW_COLLECTION_HEADER +
                " WHERE void_flag = 0 AND " + CUS_ID + " = ?" +
                " AND TYPE = 'O'";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static double getTotalAmountForOrders(String cusId) {
        double total = 0.0;

        String query = "SELECT SUM(" + TOTAL_AMOUNT + ") FROM " + TABLE_NEW_COLLECTION_HEADER +
                " WHERE TYPE = 'O' AND " + ORDER_UPDATE_STATUS + " = 'Y' AND " + CUS_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{cusId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                total = cursor.isNull(0) ? 0.0 : cursor.getDouble(0);
            }
            cursor.close();
        }

        db.close();
        return total;
    }

    public static void updateOOA_ID(String id) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(OOA_ID, id);
            db.update(TABLE_NEW_COLLECTION_HEADER, values, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}
