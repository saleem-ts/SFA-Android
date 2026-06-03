package com.product.sfa.utils.sqlite.adapter.master;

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
import com.product.sfa.ReturnDataModelNew;
import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;


import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class ScheduledReturnTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SCHEDULED_RETURN = "tb_scheduled_return";

    //Columns
    private static final String ID = "id";
    private static final String INVOICE_NUMBER = "InvoiceNumber";
    private static final String REQUEST_NUMBER = "RequestNumber";
    private static final String INV_DATE = "date";
    private static final String CUS_ID = "cus_ID";
    private static final String REQUEST_ID = "Request_ID";
    private static final String INVOICE_ID = "inv_ID";
    private static final String RETURN_STATUS = "return_status";
    private static final String RETURN_TYPE = "ReturnType";
    private static final String CONFIRMED_STATUS = "Confirmed_Status";
    private static final String SAL_ID = "sal_ID";




    //Create table query
    private static final String CREATE_SCHEDULED_RETURN_TABLE = "CREATE TABLE " + TABLE_SCHEDULED_RETURN
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + INVOICE_NUMBER+ " TEXT,"
            + REQUEST_NUMBER + " TEXT,"
            + INV_DATE+ " TEXT,"
            + CUS_ID+ " TEXT,"
            + REQUEST_ID + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + RETURN_STATUS+ " TEXT,"
            + RETURN_TYPE+ " TEXT,"
            + CONFIRMED_STATUS+ " TEXT,"
            + SAL_ID+ " TEXT"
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
        db.execSQL(CREATE_SCHEDULED_RETURN_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCHEDULED_RETURN);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SCHEDULED_RETURN + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SCHEDULED_RETURN);
    }





    public static void insertData(String json) {

        int counter = 0;
        int insertNo = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            reader.beginArray();
            db.delete(TABLE_SCHEDULED_RETURN,null,null);
            db.delete("tb_scheduled_return_detail",null,null);
            db.delete("tb_scheduled_return_batch_serial",null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    values.put(INVOICE_NUMBER, object.get("InvoiceNumber") == null || object.get("InvoiceNumber").isJsonNull() ? "" : object.get("InvoiceNumber").getAsString());
                    values.put(REQUEST_NUMBER, object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString());
                    values.put(INV_DATE, object.get("date") == null || object.get("date").isJsonNull() ? "" : object.get("date").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
//                    values.put(INV_DATE, object.get("date") == null || object.get("date").isJsonNull() ? "" : object.get("date").getAsString());
//                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(REQUEST_ID, object.get("Request_ID") == null || object.get("Request_ID").isJsonNull() ? "" : object.get("Request_ID").getAsString());
                    values.put(INVOICE_ID, object.get("inv_ID") == null || object.get("inv_ID").isJsonNull() ? "" : object.get("inv_ID").getAsString());
                    values.put(RETURN_TYPE, object.get("ReturnType") == null || object.get("ReturnType").isJsonNull() ? "" : object.get("ReturnType").getAsString());
                    values.put(RETURN_STATUS, "N");
                    values.put(CONFIRMED_STATUS, "N");
                    db.insert(TABLE_SCHEDULED_RETURN, null, values);
                    if (object.get("RequestDetail") != null && !object.get("RequestDetail").isJsonNull()) {

                        JsonArray batchSerialJson = object.get("RequestDetail").getAsJsonArray();
                        JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                        readerBS.beginArray();
                        while (readerBS.hasNext()) {
                            JsonToken tokenBS = readerBS.peek();
                            if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("prd_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                contentValues.put("h_uom", objectBS.get("HUOM") == null || objectBS.get("HUOM").isJsonNull() ? "" : objectBS.get("HUOM").getAsString());
                                contentValues.put("h_qty", objectBS.get("HQty") == null || objectBS.get("HQty").isJsonNull() ? "" : objectBS.get("HQty").getAsString());
                                contentValues.put("l_uom", objectBS.get("LUOM") == null || objectBS.get("LUOM").isJsonNull() ? "" : objectBS.get("LUOM").getAsString());
                                contentValues.put("l_qty", objectBS.get("LQty") == null || objectBS.get("LQty").isJsonNull() ? "" : objectBS.get("LQty").getAsString());
                                contentValues.put("item_name", objectBS.get("prd_Name") == null || objectBS.get("prd_Name").isJsonNull() ? "" : objectBS.get("prd_Name").getAsString());
                                contentValues.put("prd_code", objectBS.get("prd_code") == null || objectBS.get("prd_code").isJsonNull() ? "" : objectBS.get("prd_code").getAsString());
                                contentValues.put("item_desc", objectBS.get("prd_LongDesc") == null || objectBS.get("prd_LongDesc").isJsonNull() ? "" : objectBS.get("prd_LongDesc").getAsString());
                                contentValues.put("cat_id", objectBS.get("prd_cat_id") == null || objectBS.get("prd_cat_id").isJsonNull() ? "" : objectBS.get("prd_cat_id").getAsString());
                                contentValues.put("sub_cat_id", objectBS.get("prd_sub_ID") == null || objectBS.get("prd_sub_ID").isJsonNull() ? "" : objectBS.get("prd_sub_ID").getAsString());
                                contentValues.put("brd_id", objectBS.get("prd_brd_ID") == null || objectBS.get("prd_brd_ID").isJsonNull() ? "" : objectBS.get("prd_brd_ID").getAsString());
                                contentValues.put("prd_NameArabic", object.get("prd_NameArabic") == null || object.get("prd_NameArabic").isJsonNull() ? "" : object.get("prd_NameArabic").getAsString());
                                contentValues.put("prd_LongDescArabic", objectBS.get("prd_LongDescArabic") == null || objectBS.get("prd_LongDescArabic").isJsonNull() ? "" : objectBS.get("prd_LongDescArabic").getAsString());
                                contentValues.put("prd_Image", objectBS.get("prd_Image") == null || objectBS.get("prd_Image").isJsonNull() ? "" : objectBS.get("prd_Image").getAsString());
                                contentValues.put("InvoiceNumber", objectBS.get("InvoiceNumber") == null || objectBS.get("InvoiceNumber").isJsonNull() ? "" : objectBS.get("InvoiceNumber").getAsString());
                               // contentValues.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                contentValues.put("inv_ID", object.get("InvoiceNumber") == null || object.get("InvoiceNumber").isJsonNull() ? "" : object.get("InvoiceNumber").getAsString());
                                contentValues.put("cus_id", object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                                contentValues.put("RequestNumber", object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString());
                                contentValues.put("spec", objectBS.get("prd_IsBatchItem") == null || objectBS.get("prd_IsBatchItem").isJsonNull() ? "" : objectBS.get("prd_IsBatchItem").getAsString());
                                contentValues.put("rrd_ID", objectBS.get("rrd_ID") == null || objectBS.get("rrd_ID").isJsonNull() ? "" : objectBS.get("rrd_ID").getAsString());
                                contentValues.put("rrd_rrh_ID", objectBS.get("rrd_rrh_ID") == null || objectBS.get("rrd_rrh_ID").isJsonNull() ? "" : objectBS.get("rrd_rrh_ID").getAsString());
                                contentValues.put("sld_sal_ID", objectBS.get("sld_sal_ID") == null || objectBS.get("sld_sal_ID").isJsonNull() ? "" : objectBS.get("sld_sal_ID").getAsString());
                                contentValues.put("trans_type", objectBS.get("sld_TransType") == null || objectBS.get("sld_TransType").isJsonNull() ? "" : objectBS.get("sld_TransType").getAsString());
                                contentValues.put("weighing", objectBS.get("prd_WeighingItem") == null || objectBS.get("prd_WeighingItem").isJsonNull() ? "" : objectBS.get("prd_WeighingItem").getAsString());
                             insertNo = (int) db.insert("tb_scheduled_return_detail", null, contentValues);
//                            db.insert("tb_Items", null, contentValuesItems);

                                if (objectBS.get("RequestBatch") != null && !objectBS.get("RequestBatch").isJsonNull()) {
                                    JsonArray batchSerialJsonDetail = objectBS.get("RequestBatch").getAsJsonArray();
                                    JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
                                    readerBSDetail.beginArray();
                                    while (readerBSDetail.hasNext()) {
                                        JsonToken tokenBSDetail = readerBSDetail.peek();
                                        if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                            JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                            ContentValues contentValuesNew = new ContentValues();
                                            contentValuesNew.put("inv_id", object.get("InvoiceNumber") == null || object.get("InvoiceNumber").isJsonNull() ? "" : object.get("InvoiceNumber").getAsString());
                                            contentValuesNew.put("slb_sal_ID", objectBSDetail.get("slb_sal_ID") == null || objectBSDetail.get("slb_sal_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sal_ID").getAsString());
                                            contentValuesNew.put("number", objectBSDetail.get("rrb_Number") == null || objectBSDetail.get("rrb_Number").isJsonNull() ? "" : objectBSDetail.get("rrb_Number").getAsString());
                                            contentValuesNew.put("exp_date", objectBSDetail.get("rrb_ExpiryDate") == null || objectBSDetail.get("rrb_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("rrb_ExpiryDate").getAsString());
                                            contentValuesNew.put("ret_uom", objectBSDetail.get("rrb_BaseUOM") == null || objectBSDetail.get("rrb_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("rrb_BaseUOM").getAsString());
                                            contentValuesNew.put("slb_ID", objectBSDetail.get("slb_ID") == null || objectBSDetail.get("slb_ID").isJsonNull() ? "" : objectBSDetail.get("slb_ID").getAsString());
                                            contentValuesNew.put("req_qty", objectBSDetail.get("rrb_Qty") == null || objectBSDetail.get("rrb_Qty").isJsonNull() ? "" : objectBSDetail.get("rrb_Qty").getAsString());
                                            contentValuesNew.put("req_number", object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString());
                                            contentValuesNew.put("spec", objectBS.get("prd_IsBatchItem") == null || objectBS.get("prd_IsBatchItem").isJsonNull() ? "" : objectBS.get("prd_IsBatchItem").getAsString());
                                            contentValuesNew.put("item_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                            contentValuesNew.put("trans_type", objectBS.get("sld_TransType") == null || objectBS.get("sld_TransType").isJsonNull() ? "" : objectBS.get("sld_TransType").getAsString());
                                            contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                            contentValuesNew.put("cus_id", object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                                            contentValuesNew.put("cld_clr_id", "");
                                            contentValuesNew.put("ret_qty", "0");
                                            db.insert("tb_scheduled_return_batch_serial", null, contentValuesNew);
                                        }
                                        else {
                                            readerBSDetail.skipValue();
                                        }

                                    }
                                    readerBSDetail.endArray();
                                }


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



    public static ArrayList<ReturnDataModel> getAllReturnHeaderData(String cusId, String type) {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN + " WHERE "  + CUS_ID + " = ? and " +RETURN_TYPE + " =?  and Confirmed_Status='N' and " + RETURN_STATUS+ " IN ('Y','N')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{cusId, type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setReturnNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(RETURN_STATUS)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setRequestId(cursor.getString(cursor.getColumnIndex(REQUEST_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<ReturnDataModel> getAllReturnData(String cusId) {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN + " WHERE "  + CUS_ID + " = ? and " +RETURN_STATUS + " IN ('Y','N')  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setReturnNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setDate(cursor.getString(cursor.getColumnIndex(INV_DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(RETURN_STATUS)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INVOICE_NUMBER)));
                data.setRequestId(cursor.getString(cursor.getColumnIndex(REQUEST_ID)));
                data.setReturnType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int updateStatus(String newStatus) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RETURN_STATUS, newStatus); // Update with the newStatus parameter
        int rowsAffected = db.update(TABLE_SCHEDULED_RETURN, values,
                REQUEST_ID + " = ?",null);
        db.close();
        return rowsAffected; // Return the number of rows affected by the update
    }

    public static void update_status(String reqNumber,String status,String cusId) {
        //  int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RETURN_STATUS, status);
        db.update(TABLE_SCHEDULED_RETURN, values, REQUEST_NUMBER + " = ? and "+CUS_ID + " = ?", new String[]{reqNumber,cusId});
        db.close();
        //return status;
    }


    public static void updateStatus(String status,String pkey){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RETURN_STATUS,status);
        db.update(TABLE_SCHEDULED_RETURN,values,REQUEST_NUMBER +" = ?",new String[]{pkey});
        db.close();
    }

    public static void update_statusNew(String status){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RETURN_STATUS,"P");
        db.update(TABLE_SCHEDULED_RETURN,values,REQUEST_NUMBER +" = ?",new String[]{status});
        db.close();
    }


    public static ReturnDataModel getSingleType(String cusID) {

        ReturnDataModel model = new ReturnDataModel();
        // Select All Query
        String selectQuery = "SELECT ReturnType FROM " + TABLE_SCHEDULED_RETURN + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteOneRecordWithDlnid(String dlnid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SCHEDULED_RETURN,REQUEST_ID + " = ? ",
                new String[]{dlnid});

        db.close();

    }


    public static int updateRetStatus(String id,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(RETURN_STATUS, status);
        updated = db.update(TABLE_SCHEDULED_RETURN, contentValues, REQUEST_ID + " = " + id, null);
        db.close();
        return updated;
    }

    public static int updateRetStatusbyRequestno(String id,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(RETURN_STATUS, status);
        updated = db.update(TABLE_SCHEDULED_RETURN, contentValues, REQUEST_NUMBER + " = '" + id +"'" , null);
        db.close();
        return updated;
    }


//    public static void updateStatusForTransaction(String cusId) {
//        //  int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(CONFIRMED_STATUS, "Y");
//        db.update(TABLE_SCHEDULED_RETURN, values, CUS_ID + " = ? and ifnull(return_status,'N')='Y'", new String[]{cusId});
//        db.close();
//        //return status;
//    }

    public static void updateStatusForTransaction(String cusId) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_SCHEDULED_RETURN + " SET confirmed_status = 'Y'  WHERE  ifnull(return_status,'N')='Y' and cus_ID = " + cusId + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStatusForTransaction(SQLiteDatabase db, String cusId) {

            db.execSQL("UPDATE " + TABLE_SCHEDULED_RETURN + " SET confirmed_status = 'Y'  WHERE  ifnull(return_status,'N')='Y' and cus_ID = " + cusId + "");

    }


//    public static void update_status_for_sales(String cusId) {
//        //  int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(RETURN_STATUS, "N");
//        db.update(TABLE_SCHEDULED_RETURN, values, CUS_ID + " = ? and  ifnull(confirmed_status,'N')='Y'", new String[]{cusId});
//        db.close();
//        //return status;
//    }

    public static int isPending(String cusId) {
        int id = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_SCHEDULED_RETURN + " WHERE " + CUS_ID + " = ? and  return_status in('P','A','R')";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return id;
    }

    public static void update_status_for_sales(String cusId) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_SCHEDULED_RETURN + " SET return_status = 'N'  WHERE  ifnull(confirmed_status,'N')!='Y' and cus_ID = " + cusId + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    //LMD Changes
    public static int getReturnID(String returnNum) {
        int id=0;
        // Select All Query
        String selectQuery = "SELECT REQUEST_ID FROM " + TABLE_SCHEDULED_RETURN + " WHERE " + REQUEST_NUMBER + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{returnNum});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                id = cursor.getInt(cursor.getColumnIndex(REQUEST_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return id;
    }
    //lmd changes
    public static ArrayList<ReturnDataModelNew> getAllCusId() {

        ArrayList<ReturnDataModelNew> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT cus_ID FROM " + TABLE_SCHEDULED_RETURN;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModelNew data = new ReturnDataModelNew();
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void insertReturnData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            reader.beginArray();
            db.delete(TABLE_SCHEDULED_RETURN,null,null);
            db.delete("tb_scheduled_return_detail",null,null);
            db.delete("tb_scheduled_return_batch_serial",null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    values.put(INVOICE_NUMBER, object.get("InvoiceNumber") == null || object.get("InvoiceNumber").isJsonNull() ? "" : object.get("InvoiceNumber").getAsString());
                    values.put(REQUEST_NUMBER, object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString());
                    values.put(INV_DATE, object.get("date") == null || object.get("date").isJsonNull() ? "" : object.get("date").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(REQUEST_ID, object.get("Request_ID") == null || object.get("Request_ID").isJsonNull() ? "" : object.get("Request_ID").getAsString());
                    values.put(SAL_ID, object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
                    values.put(RETURN_TYPE, object.get("ReturnType") == null || object.get("ReturnType").isJsonNull() ? "" : object.get("ReturnType").getAsString());
                    values.put(RETURN_STATUS, "N");
                    values.put(CONFIRMED_STATUS, "N");
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(IS_HELPER, "N");
//                    values.put(HELPER,"N");
                    db.insert(TABLE_SCHEDULED_RETURN, null, values);
                    if (object.get("RequestDetail") != null && !object.get("RequestDetail").isJsonNull()) {

                        JsonArray batchSerialJson = object.get("RequestDetail").getAsJsonArray();
                        JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
                        readerBS.beginArray();
                        while (readerBS.hasNext()) {
                            JsonToken tokenBS = readerBS.peek();
                            if (tokenBS == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("prd_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                contentValues.put("h_uom", objectBS.get("HUOM") == null || objectBS.get("HUOM").isJsonNull() ? "" : objectBS.get("HUOM").getAsString());
                                contentValues.put("l_uom", objectBS.get("LUOM") == null || objectBS.get("LUOM").isJsonNull() ? "" : objectBS.get("LUOM").getAsString());
                                contentValues.put("h_qty", objectBS.get("HQty") == null || objectBS.get("HQty").isJsonNull() ? "" : objectBS.get("HQty").getAsString());
                                contentValues.put("l_qty", objectBS.get("LQty") == null || objectBS.get("LQty").isJsonNull() ? "" : objectBS.get("LQty").getAsString());
//                                contentValues.put("weighing_item", objectBS.get("Weighing") == null || objectBS.get("Weighing").isJsonNull() ? "" : objectBS.get("Weighing").getAsString());
                                contentValues.put("item_name", objectBS.get("prd_Name") == null || objectBS.get("prd_Name").isJsonNull() ? "" : objectBS.get("prd_Name").getAsString());
                                contentValues.put("item_desc", objectBS.get("prd_LongDesc") == null || objectBS.get("prd_LongDesc").isJsonNull() ? "" : objectBS.get("prd_LongDesc").getAsString());
                                contentValues.put("cat_id", objectBS.get("prd_cat_id") == null || objectBS.get("prd_cat_id").isJsonNull() ? "" : objectBS.get("prd_cat_id").getAsString());
                                contentValues.put("sub_cat_id", objectBS.get("prd_sub_ID") == null || objectBS.get("prd_sub_ID").isJsonNull() ? "" : objectBS.get("prd_sub_ID").getAsString());
                                contentValues.put("brd_id", object.get("prd_brd_ID") == null || object.get("prd_brd_ID").isJsonNull() ? "" : object.get("prd_brd_ID").getAsString());
                                contentValues.put("spec", objectBS.get("prd_IsBatchItem") == null || objectBS.get("prd_IsBatchItem").isJsonNull() ? "" : objectBS.get("prd_IsBatchItem").getAsString());
                                contentValues.put("prd_NameArabic", objectBS.get("prd_NameArabic") == null || objectBS.get("prd_NameArabic").isJsonNull() ? "" : objectBS.get("prd_NameArabic").getAsString());
                                contentValues.put("prd_LongDescArabic", objectBS.get("prd_LongDescArabic") == null || objectBS.get("prd_LongDescArabic").isJsonNull() ? "" : objectBS.get("prd_LongDescArabic").getAsString());
                                contentValues.put("prd_Image", objectBS.get("prd_Image") == null || objectBS.get("prd_Image").isJsonNull() ? "" : objectBS.get("prd_Image").getAsString());
                                contentValues.put("InvoiceNumber", objectBS.get("InvoiceNumber") == null || objectBS.get("InvoiceNumber").isJsonNull() ? "" : objectBS.get("InvoiceNumber").getAsString());
                                contentValues.put("inv_ID", objectBS.get("inv_ID") == null || objectBS.get("inv_ID").isJsonNull() ? "" : objectBS.get("inv_ID").getAsString());
                                contentValues.put("prd_code", objectBS.get("prd_code") == null || objectBS.get("prd_code").isJsonNull() ? "" : objectBS.get("prd_code").getAsString());
                                contentValues.put("rrd_ID", objectBS.get("rrd_ID") == null || objectBS.get("rrd_ID").isJsonNull() ? "" : objectBS.get("rrd_ID").getAsString());
                                contentValues.put("trans_type", objectBS.get("sld_TransType") == null || objectBS.get("sld_TransType").isJsonNull() ? "" : objectBS.get("sld_TransType").getAsString());
                                contentValues.put("weighing", objectBS.get("prd_WeighingItem") == null || objectBS.get("prd_WeighingItem").isJsonNull() ? "" : objectBS.get("prd_WeighingItem").getAsString());
                                contentValues.put("rrd_rrh_ID", objectBS.get("rrd_rrh_ID") == null || objectBS.get("rrd_rrh_ID").isJsonNull() ? "" : objectBS.get("rrd_rrh_ID").getAsString());
//                                contentValues.put("line_number", objectBS.get("LineNo") == null || objectBS.get("LineNo").isJsonNull() ? "" : objectBS.get("LineNo").getAsString());
                                String requestNumber = object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString();
                                contentValues.put("RequestNumber", requestNumber);
//                                contentValues.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                contentValues.put("cus_id", object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                                db.insert("tb_scheduled_return_detail", null, contentValues);
                                ContentValues contentValuesItems = new ContentValues();
                                contentValuesItems.put("prd_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                contentValuesItems.put("prd_name", objectBS.get("prd_Name") == null || objectBS.get("prd_Name").isJsonNull() ? "" : objectBS.get("prd_Name").getAsString());
                                contentValuesItems.put("prd_item_long_desc", objectBS.get("prd_LongDesc") == null || objectBS.get("prd_LongDesc").isJsonNull() ? "" : objectBS.get("prd_LongDesc").getAsString());
                                contentValuesItems.put("prd_code", objectBS.get("prd_code") == null || objectBS.get("prd_code").isJsonNull() ? "" : objectBS.get("prd_code").getAsString());
                                contentValuesItems.put("prd_cat_id", objectBS.get("prd_cat_id") == null || objectBS.get("prd_cat_id").isJsonNull() ? "" : objectBS.get("prd_cat_id").getAsString());
                                contentValuesItems.put("prd_sct_id", objectBS.get("prd_sub_ID") == null || objectBS.get("prd_sub_ID").isJsonNull() ? "" : objectBS.get("prd_sub_ID").getAsString());
                                contentValuesItems.put("prd_item_long_desc", objectBS.get("prd_LongDesc") == null || objectBS.get("prd_LongDesc").isJsonNull() ? "" : objectBS.get("prd_LongDesc").getAsString());
                                contentValuesItems.put("prd_brd_id", objectBS.get("prd_brd_ID") == null || objectBS.get("prd_brd_ID").isJsonNull() ? "" : objectBS.get("prd_brd_ID").getAsString());
//                                contentValuesItems.put("prd_vat_percent", objectBS.get("VATPercent") == null || objectBS.get("VATPercent").isJsonNull() ? "" : objectBS.get("VATPercent").getAsString());
                                contentValuesItems.put("prd_NameArabic", objectBS.get("prd_NameArabic") == null || objectBS.get("prd_NameArabic").isJsonNull() ? "" : objectBS.get("prd_NameArabic").getAsString());
                                contentValuesItems.put("prd_NameArabic_Long_Description", objectBS.get("prd_LongDescArabic") == null || objectBS.get("prd_LongDescArabic").isJsonNull() ? "" : objectBS.get("prd_LongDescArabic").getAsString());
                                contentValuesItems.put("prd_Image", objectBS.get("prd_Image") == null || objectBS.get("prd_Image").isJsonNull() ? "" : objectBS.get("prd_Image").getAsString());
                                contentValuesItems.put("weighing_item", objectBS.get("prd_WeighingItem") == null || objectBS.get("prd_WeighingItem").isJsonNull() ? "" : objectBS.get("prd_WeighingItem").getAsString());
                                contentValuesItems.put("Spec", objectBS.get("prd_IsBatchItem") == null || objectBS.get("prd_IsBatchItem").isJsonNull() ? "" : objectBS.get("prd_IsBatchItem").getAsString());
                                contentValuesItems.put("base_uom", objectBS.get("prd_BaseUOM") == null || objectBS.get("prd_BaseUOM").isJsonNull() ? "" : objectBS.get("prd_BaseUOM").getAsString());
                                contentValuesItems.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                int updatedCount = db.update("tb_Route_Items",contentValuesItems,"prd_id = "+objectBS.get("prd_ID"), null);
                                if(updatedCount <= 0){
                                    db.insert("tb_Route_Items", null, contentValuesItems);
                                }
//                            db.insert("tb_Items", null, contentValuesItems);
                                if (objectBS.get("RequestBatch") != null && !objectBS.get("RequestBatch").isJsonNull()) {
                                    JsonArray batchSerialJsonDetail = objectBS.get("RequestBatch").getAsJsonArray();
                                    JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
                                    readerBSDetail.beginArray();
                                    while (readerBSDetail.hasNext()) {
                                        JsonToken tokenBSDetail = readerBSDetail.peek();
                                        if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                            JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                            ContentValues contentValuesNew = new ContentValues();
                                            contentValuesNew.put("inv_id", objectBSDetail.get("ind_inv_ID") == null || objectBSDetail.get("ind_inv_ID").isJsonNull() ? "" : objectBSDetail.get("ind_inv_ID").getAsString());
                                            contentValuesNew.put("number", objectBSDetail.get("rrb_Number") == null || objectBSDetail.get("rrb_Number").isJsonNull() ? "" : objectBSDetail.get("rrb_Number").getAsString());
                                            contentValuesNew.put("exp_date", objectBSDetail.get("rrb_ExpiryDate") == null || objectBSDetail.get("rrb_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("rrb_ExpiryDate").getAsString());
                                            contentValuesNew.put("ret_uom", objectBSDetail.get("rrb_BaseUOM") == null || objectBSDetail.get("rrb_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("rrb_BaseUOM").getAsString());
                                            contentValuesNew.put("rrd_rrh_ID", objectBSDetail.get("rrb_rrh_ID") == null || objectBSDetail.get("rrb_rrh_ID").isJsonNull() ? "" : objectBSDetail.get("rrb_rrh_ID").getAsString());
                                            contentValuesNew.put("ret_qty", objectBSDetail.get("rrb_Qty") == null || objectBSDetail.get("rrb_Qty").isJsonNull() ? "" : objectBSDetail.get("rrb_Qty").getAsString());
                                            contentValuesNew.put("req_number", object.get("RequestNumber") == null || object.get("RequestNumber").isJsonNull() ? "" : object.get("RequestNumber").getAsString());
                                            contentValuesNew.put("spec", objectBS.get("spec") == null || objectBS.get("spec").isJsonNull() ? "" : objectBS.get("spec").getAsString());
                                            contentValuesNew.put("item_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
                                            contentValuesNew.put("trans_type", objectBS.get("sld_TransType") == null || objectBS.get("sld_TransType").isJsonNull() ? "" : objectBS.get("sld_TransType").getAsString());
                                            contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                            contentValuesNew.put("cus_id", object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                                            contentValuesNew.put("is_Checked", "Y");

                                            db.insert("tb_scheduled_return_batch_serial", null, contentValuesNew);
                                        }
                                        else {
                                            readerBSDetail.skipValue();
                                        }

                                    }
                                    readerBSDetail.endArray();
                                }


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
    public static int getScheduledReturnCount() {
        int count = 0;
        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_SCHEDULED_RETURN, null);
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            // db.close();  // do NOT close DB if using singleton / shared helper
        }

        return count;
    }
    public static int getReturnedStatusYCount() {
        int count = 0;
        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_SCHEDULED_RETURN +
                            " WHERE " + RETURN_STATUS + " = 'Y'",
                    null
            );
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } finally {
            if (cursor != null) cursor.close();
        }
        return count;
    }
    public static int getReturnedStatusYCount(String cusId) {
        int count = 0;
        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_SCHEDULED_RETURN +
                            " WHERE " + RETURN_STATUS + " = 'Y' AND CUS_ID = ?",
                    new String[]{cusId}
            );

            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } finally {
            if (cursor != null) cursor.close();
        }
        return count;
    }
    public static int getScheduledReturnTotalCount(String cusId) {
        int count = 0;
        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_SCHEDULED_RETURN +
                            " WHERE CUS_ID = ?",
                    new String[]{cusId}
            );

            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
        }

        return count;
    }
    public static int getpendingStatusYCount(String cusId) {
        int count = 0;
        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_SCHEDULED_RETURN +
                            " WHERE " + RETURN_STATUS + " = 'N' AND CUS_ID = ?",
                    new String[]{cusId}
            );

            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } finally {
            if (cursor != null) cursor.close();
        }
        return count;
    }

}
