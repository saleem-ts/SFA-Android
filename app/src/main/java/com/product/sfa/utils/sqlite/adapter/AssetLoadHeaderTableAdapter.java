package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.inventory.Asset.AssetLoadInArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;


public class AssetLoadHeaderTableAdapter {

    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOAD_HEADER = "tb_AssetHeder";

    //Columns
    private static final String ID = "id";
    private static final String ADH_ID = "adh_ID";
    private static final String AAH_NAME = "aah_Name";
    private static final String ATM_CODE = "atm_Code";
    private static final String ATM_NAME = "atm_Name";
    private static final String AST_NAME = "ast_Name";
    private static final String AST_CODE = "ast_Code";
    private static final String ROT_CODE = "rot_Code";
    private static final String CUS_CODE = "cus_Code";
    private static final String ADH_DISPATCH_DATE = "adh_DispatchDate";
    private static final String DSP_IS_ROT_CHANGED = "dsp_IsRotChanged";
    private static final String ADH_DELIVERY_STATUS = "adh_DeliveryStatus";
    private static final String ADH_LO_STATUS = "adh_LOStatus";
    private static final String ADH_VOID_STATUS = "adh_VoidStatus";
    private static final String CREATED_BY = "CreatedBy";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String STATUS = "Status";
    private static final String ADH_DISPATCH_NO = "adh_DispatchNo";
    private static final String CUS_NAME = "cus_Name";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";




    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ADH_ID + " TEXT,"
            + AAH_NAME + " TEXT,"
            + ATM_CODE + " TEXT,"
            + ATM_NAME + " TEXT,"
            + AST_NAME + " TEXT,"
            + AST_CODE + " TEXT,"
            + ROT_CODE + " TEXT,"
            + CUS_CODE + " TEXT,"
            + ADH_DISPATCH_DATE + " TEXT,"
            + DSP_IS_ROT_CHANGED + " TEXT,"
            + ADH_DELIVERY_STATUS + " TEXT,"
            + ADH_LO_STATUS + " TEXT,"
            + ADH_VOID_STATUS + " TEXT,"
            + CREATED_BY + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + STATUS + " TEXT,"
            + ADH_DISPATCH_NO + " TEXT,"
            + CUS_NAME + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOAD_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllLoadHeaderDetails(AssetLoadInArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            long Id = IsDeliveryHeaderExits(model.getDsp_id(), db);
//            if(Id > 0){
//                db.delete(TABLE_LOAD_HEADER,ADH_DISPATCH_NO + " = ? " ,
//                        new String[]{model.getDsp_id()});
//            }
            ContentValues values = new ContentValues();
            values.put(ADH_ID, model.getAdh_ID());
            values.put(AAH_NAME, model.getAah_Name());
            values.put(ATM_CODE, model.getAtm_Code());
            values.put(ATM_NAME, model.getAtm_Name());
            values.put(AST_NAME, model.getAst_Name());
            values.put(AST_CODE, model.getAst_Code());
            values.put(ROT_CODE, model.getRot_Code());
            values.put(CUS_CODE, model.getCus_Code());
            values.put(ADH_DISPATCH_DATE, model.getAdh_DispatchDate());
            values.put(DSP_IS_ROT_CHANGED, model.getDsp_IsRotChanged());
            values.put(ADH_DELIVERY_STATUS, model.getAdh_DeliveryStatus());
            values.put(ADH_LO_STATUS, model.getAdh_LOStatus());
            values.put(ADH_VOID_STATUS, model.getVoidStatus());
            values.put(CREATED_BY, model.getCreatedBy());
            values.put(CREATED_DATE, model.getCreatedDate());
            values.put(STATUS,"NP");
            values.put(ADH_DISPATCH_NO, model.getAdh_DispatchNo());
            values.put(CUS_NAME, model.getCus_Name());
          insertNo = (int) db.insert(TABLE_LOAD_HEADER, null, values);
            Log.d("Hai",String.valueOf(insertNo));
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllDeliveryHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }

        db.close();
        return insertNo;
    }


    public static String getcountofnd(String cusid) {

        String name = "0";
        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS COUNT1   FROM " + TABLE_LOAD_HEADER + " WHERE Status ='NP'  and  " + CUS_CODE + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex("COUNT1"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }


    public static void updateNDStatusandReason(String dspid){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,"ND");
     //   values.put(ND_REASON,reasonid);
        db.update(TABLE_LOAD_HEADER,values,ADH_DISPATCH_NO +" = ?",new String[]{dspid});
        db.close();
    }
    public static void updateDeliveryStatusandReason(String dspid){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,"DR");
     //   values.put(ND_REASON,reasonid);
        db.update(TABLE_LOAD_HEADER,values,ADH_DISPATCH_NO +" = ?",new String[]{dspid});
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
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(ADH_ID, object.get("adh_ID") == null || object.get("adh_ID").isJsonNull() ? "" : object.get("adh_ID").getAsString());
                    values.put(AAH_NAME, object.get("aah_Name") == null || object.get("aah_Name").isJsonNull() ? "" : object.get("aah_Name").getAsString());
                    values.put(ATM_CODE, object.get("atm_Code") == null || object.get("atm_Code").isJsonNull() ? "" : object.get("atm_Code").getAsString());

                    values.put(ATM_NAME, object.get("atm_Name") == null || object.get("atm_Name").isJsonNull() ? "" : object.get("atm_Name").getAsString());
                    values.put(AST_NAME, object.get("ast_Name") == null || object.get("ast_Name").isJsonNull() ? "" : object.get("ast_Name").getAsString());
                    values.put(AST_CODE, object.get("ast_Code") == null || object.get("ast_Code").isJsonNull() ? "" : object.get("ast_Code").getAsString());

                    values.put(ROT_CODE, object.get("rot_Code") == null || object.get("rot_Code").isJsonNull() ? "" : object.get("rot_Code").getAsString());
                    values.put(CUS_CODE, object.get("cus_Code") == null || object.get("cus_Code").isJsonNull() ? "" : object.get("cus_Code").getAsString());

                    values.put(DSP_IS_ROT_CHANGED, object.get("dsp_IsRotChanged") == null || object.get("dsp_IsRotChanged").isJsonNull() ? "" : object.get("dsp_IsRotChanged").getAsString());
                    values.put(ADH_DELIVERY_STATUS, object.get("adh_DeliveryStatus") == null || object.get("adh_DeliveryStatus").isJsonNull() ? "" : object.get("adh_DeliveryStatus").getAsString());
                    values.put(ADH_LO_STATUS, object.get("adh_LOStatus") == null || object.get("adh_LOStatus").isJsonNull() ? "" : object.get("adh_LOStatus").getAsString());

                    values.put(ADH_VOID_STATUS, object.get("adh_VoidStatus") == null || object.get("adh_VoidStatus").isJsonNull() ? "" : object.get("adh_VoidStatus").getAsString());
                    values.put(CREATED_BY, object.get("CreatedBy") == null || object.get("CreatedBy").isJsonNull() ? "" : object.get("CreatedBy").getAsString());
                    values.put(CREATED_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());

                    values.put(STATUS, object.get("Status") == null || object.get("Status").isJsonNull() ? "" : object.get("Status").getAsString());
                    values.put(ADH_DISPATCH_NO, object.get("adh_DispatchNo") == null || object.get("adh_DispatchNo").isJsonNull() ? "" : object.get("adh_DispatchNo").getAsString());
                    values.put(CUS_NAME, object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());

                    int updatedCount = db.update(TABLE_LOAD_HEADER, values, "adh_DispatchNo = " + object.get("adh_DispatchNo")  + "", null);
                    if(updatedCount <= 0){
                        db.insert(TABLE_LOAD_HEADER, null, values);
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

//    public static ArrayList<LoadHeaderDataModel> getAllLoadHeaderData() {
//
//        ArrayList<LoadHeaderDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " ORDER BY " + CREATED_DATE + " DESC";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                LoadHeaderDataModel data = new LoadHeaderDataModel();
//                data.setLih_TransID(cursor.getString(cursor.getColumnIndex(LIH_TRANSID)));
//                data.setLih_ID(cursor.getString(cursor.getColumnIndex(ID)));
//                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
//                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//    public static int IsLoadAlreadyAdded(String lihID) {
//
//        int isLoadExits = 0;
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " WHERE " + LIH_ID + " = ? ";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{lihID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isLoadExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(LIH_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        //  db.close();
//        return isLoadExits;
//    }
//
//    public static int IsLoadExists(String lihID) {
//
//        int isLoadExits = 0;
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " WHERE " + LIH_ID + " = ? and " + STATUS + " = ?";
//        // Open database for Read / Write
//          final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{lihID,"LD"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isLoadExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(LIH_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        //  db.close();
//        return isLoadExits;
//    }
//
///*
//    public static int IsStockItemExits(String itmId,String loadID, SQLiteDatabase db) {
//
//        int isExits = 0;
//
//
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " WHERE " + ITM_ID + " = ?" +
//                " AND " + LOAD_ID + " = ?";
//
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,loadID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        return isExits;
//    }
//
//
//
//    public static ArrayList<ReturnItemsDataModel> getAllReturnItems(String cusID) {
//        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
//                "  AND  ( " + DLD_FINAL_CASE_QTY + " != ?" + " or " + DLD_FINAL_PIECE_QTY + " != ?" +")";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,"0","0"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ReturnItemsDataModel data = new ReturnItemsDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setDln_ID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
//                data.setDln_DeliveryNumber(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
//                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
//                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(DLD_ITM_ID)));
//                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY)));
//                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY)));
//                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setTotalCaseReturns(cursor.getString(cursor.getColumnIndex(TOTAL_CASE_RETURNS)));
//                data.setTotalPieceReturns(cursor.getString(cursor.getColumnIndex(TOTAL_PIECE_RETURNS)));
//                data.setRtd_dln_ID(cursor.getString(cursor.getColumnIndex(RTD_DLN_ID)));
//                data.setRtd_itm_ID(cursor.getString(cursor.getColumnIndex(RTD_ITM_ID)));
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
//
//
//    public static ArrayList<SpinnerDataModel> getDeliveryNumber(String cusID, String itmID) {
//        ArrayList<SpinnerDataModel> list = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
//                " AND " + DLD_ITM_ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SpinnerDataModel data = new SpinnerDataModel();
//                data.setId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
//                data.setName(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
//                list.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return list;
//    }
//
//    public static String getSingleDeliveryNumber(String dlnId, String itmID) {
//        String dlnName = "";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
//        //        " AND " + DLD_ITM_ID + " = ?";
//
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +
//                " AND " + DLD_ITM_ID + " = ?";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnId,itmID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                dlnName = cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return dlnName;
//    }
//
//    public static String getFinalQty(String dln_id,String itmID) {
//        String qty = "0";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return qty;
//    }
//
//    public static String getFinalPieceQty(String dln_id,String itmID) {
//        String qty = "0";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return qty;
//    }
//
//    public static String getOrderID(String dln_id, String itmId) {
//        String ord_id = "0";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ord_id = cursor.getString(cursor.getColumnIndex(ORD_ID));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return ord_id;
//    }
//
//    public static String getModeType(String dln_id, String itmId) {
//        String ord_id = "0";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ord_id = cursor.getString(cursor.getColumnIndex(MODE));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return ord_id;
//    }
//
//    public static void updateQty(String caseqty,String pieceqty,String itmId,String dlnId) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        ContentValues contentValues = new ContentValues();
//        contentValues.put(DLD_FINAL_CASE_QTY, caseqty);
//        contentValues.put(DLD_FINAL_PIECE_QTY, pieceqty);
//        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
//        //        new String[]{itmId,dlnId});
//        db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_DELIVERY_NUMBER + " = ?",
//                new String[]{itmId,dlnId});
//        db.close();
//
//    }
//
//     */
//
//
//    public static LoadHeaderDataModel getPDFSingleLoadInData(String pkey) {
//        LoadHeaderDataModel data = new LoadHeaderDataModel();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER +  " WHERE " + ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                data.setLih_ID(cursor.getString(cursor.getColumnIndex(LIH_ID)));
//                data.setLih_TransID(cursor.getString(cursor.getColumnIndex(LIH_TRANSID)));
//                DateTimeModel model = new DateTimeModel();
//                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
//                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
//                data.setCreated_date_time(DateTimeUtils.parseTwoDateFormats(model));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return data;
//    }
//    //lmd changes
//    public static int IsLoadExistsPreOrder(String lihID) {
//
//        int isLoadExits = 0;
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " WHERE " + LIH_ID + " = ?  " ;
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{lihID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isLoadExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(LIH_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        //  db.close();
//        return isLoadExits;
//    }
//    //lmd changes
//    public static ArrayList<ReturnDataModelNew> getAllCusId() {
//
//        ArrayList<ReturnDataModelNew> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT cus_Id FROM " + TABLE_LOAD_HEADER;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ReturnDataModelNew data = new ReturnDataModelNew();
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//    public static void insertData(String json) {
//
//        int counter = 0;
//        int insertNo = 0;
//        int insertNoDelivery = 0;
//        Gson gson = new Gson();
//        JsonReader reader = new JsonReader(new StringReader(json));
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            reader.beginArray();
//            db.delete(TABLE_LOAD_HEADER,null,null);
//            db.delete("tb_Load_Details",null, null);
////            db.delete("tb_scheduled_return_detail",null,null);
////            db.delete("tb_scheduled_return_batch_serial",null,null);
//            while (reader.hasNext()) {
//                JsonToken token = reader.peek();
//                if (token == JsonToken.BEGIN_OBJECT) {
//                    JsonObject object = gson.fromJson(reader, JsonObject.class);
//                    ContentValues values = new ContentValues();
//                    values.put(LIH_TRANSID, object.get("ord_ID") == null || object.get("ord_ID").isJsonNull() ? "" : object.get("ord_ID").getAsString());
//                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
//                    values.put(CUS_NAME, object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());
//                    values.put(DATE, object.get("Date") == null || object.get("Date").isJsonNull() ? "" : object.get("Date").getAsString());
//                    values.put(TIME, object.get("Time") == null || object.get("Time").isJsonNull() ? "" : object.get("Time").getAsString());
//                    values.put(STATUS, object.get("status") == null || object.get("status").isJsonNull() ? "" : object.get("status").getAsString());
//                    values.put(LIH_ID, object.get("dispatchID") == null || object.get("dispatchID").isJsonNull() ? "" : object.get("dispatchID").getAsString());
//                    values.put(INVOICE_NO, object.get("invoiceNo") == null || object.get("invoiceNo").isJsonNull() ? "" : object.get("invoiceNo").getAsString());
//                    values.put(DSP_ORDER_ID, object.get("dsp_ord_ID") == null || object.get("dsp_ord_ID").isJsonNull() ? "" : object.get("dsp_ord_ID").getAsString());
//
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    insertNo = (int)db.insert(TABLE_LOAD_HEADER, null, values);
//
//
//                    ContentValues valuesDeliveryHeader = new ContentValues();
//                    db.delete("tb_Delivery_Header","dsp_id = "+object.get("dispatchID").getAsString(),null);
//                    valuesDeliveryHeader.put("dsp_dispatch_id", object.get("dispatchNo") == null || object.get("dispatchNo").isJsonNull() ? "" : object.get("dispatchNo").getAsString());
//                    valuesDeliveryHeader.put("cus_name", object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_Name").getAsString());
//                    valuesDeliveryHeader.put("order_id", object.get("ord_ID") == null || object.get("ord_ID").isJsonNull() ? "" : object.get("ord_ID").getAsString());
//                    //valuesDeliveryHeader.put("cus_short_name", object.get("cus_Name") == null || object.get("cus_Name").isJsonNull() ? "" : object.get("cus_ShortName").getAsString());
//                    valuesDeliveryHeader.put("dsp_id", object.get("dispatchID") == null || object.get("dispatchID").isJsonNull() ? "" : object.get("dispatchID").getAsString());
//                    valuesDeliveryHeader.put("cus_id", object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
//                    valuesDeliveryHeader.put("invoice_no", object.get("invoiceNo") == null || object.get("invoiceNo").isJsonNull() ? "" : object.get("invoiceNo").getAsString());
//                    if(object.get("status").getAsString().equals("D"))
//                    {
//                        valuesDeliveryHeader.put("qtychanged","1");
//                    }
//                    else
//                    {
//                        valuesDeliveryHeader.put("qtychanged","0");
//                    }
//                    if(object.get("invoiceID").getAsString().equals(""))
//                    {
//                        valuesDeliveryHeader.put("invoice_id","0");
//
//                    }
//                    else
//                    {
//                        valuesDeliveryHeader.put("invoice_id", object.get("invoiceID") == null || object.get("invoiceID").isJsonNull() ? "" : object.get("invoiceID").getAsString());
//
//                    }
//                    valuesDeliveryHeader.put("date", object.get("Date") == null || object.get("Date").isJsonNull() ? "" : object.get("Date").getAsString());
//                    valuesDeliveryHeader.put("time", object.get("Time") == null || object.get("Time").isJsonNull() ? "" : object.get("Time").getAsString());
//                    valuesDeliveryHeader.put("dsp_delivery_type","NR");
//                    valuesDeliveryHeader.put("delivey_type","Normal");
//                    // valuesDeliveryHeader.put("is_transfer_to_helper",object.get("IsHelper") == null || object.get("IsHelper").isJsonNull() ? "" : object.get("IsHelper").getAsString());
//                    // valuesDeliveryHeader.put("payment_type",object.get("ord_PayMode") == null || object.get("ord_PayMode").isJsonNull() ? "" : object.get("ord_PayMode").getAsString());
//                    if(object.get("status").getAsString().equals("LD"))
//                    {
//                        valuesDeliveryHeader.put("delivery_status","NP");
//                    }
//                    else
//                    {
//                        valuesDeliveryHeader.put("delivery_status",object.get("status") == null || object.get("status").isJsonNull() ? "" : object.get("status").getAsString());
//                    }
//                    valuesDeliveryHeader.put("status","Y");
//                    valuesDeliveryHeader.put("is_update","N");
//                    valuesDeliveryHeader.put("is_loadout","N");
//                    if(object.get("status").getAsString().equals("ND")) {
//                        valuesDeliveryHeader.put("loadout_status_uploaded", "Y");
//                    }
//                    else{
//                        valuesDeliveryHeader.put("loadout_status_uploaded", "N");
//                    }
//                    valuesDeliveryHeader.put("void_flag","0");
//                    // valuesDeliveryHeader.put("lpo_number",object.get("ord_LPONumber") == null || object.get("ord_LPONumber").isJsonNull() ? "" : object.get("ord_LPONumber").getAsString());
//                    // valuesDeliveryHeader.put("TotalAmount",object.get("TotalAmount") == null || object.get("TotalAmount").isJsonNull() ? "" : object.get("TotalAmount").getAsString());
//                    //  valuesDeliveryHeader.put("PickLocation",object.get("PickLocationID") == null || object.get("PickLocationID").isJsonNull() ? "" : object.get("PickLocationID").getAsString());
//                    // valuesDeliveryHeader.put("is_pickup_order",object.get("IsPickupOrder") == null || object.get("IsPickupOrder").isJsonNull() ? "" : object.get("IsPickupOrder").getAsString());
//                    //valuesDeliveryHeader.put("is_cash_paid",object.get("ord_CashPaidStatus") == null || object.get("ord_CashPaidStatus").isJsonNull() ? "" : object.get("ord_CashPaidStatus").getAsString());
//                    // valuesDeliveryHeader.put("departmentId",object.get("ord_dep_ID") == null || object.get("ord_dep_ID").isJsonNull() ? "" : object.get("ord_dep_ID").getAsString());
//                    // valuesDeliveryHeader.put("is_cash_paid_status",object.get("ord_CashPaidStatus") == null || object.get("ord_CashPaidStatus").isJsonNull() ? "" : object.get("ord_CashPaidStatus").getAsString());
//                    valuesDeliveryHeader.put("Delivery_Number",object.get("salesNo") == null || object.get("salesNo").isJsonNull() ? "" : object.get("salesNo").getAsString());
//                    valuesDeliveryHeader.put("dln_ID",object.get("salesID") == null || object.get("salesID").isJsonNull() ? "" : object.get("salesID").getAsString());
//                    valuesDeliveryHeader.put("type",object.get("invoiceType") == null || object.get("invoiceType").isJsonNull() ? "" : object.get("invoiceType").getAsString());
//                    valuesDeliveryHeader.put("payment_type",object.get("PayType") == null || object.get("PayType").isJsonNull() ? "" : object.get("PayType").getAsString());
//                    valuesDeliveryHeader.put("dsp_order_id",object.get("dsp_ord_ID") == null || object.get("dsp_ord_ID").isJsonNull() ? "" : object.get("dsp_ord_ID").getAsString());
//                    valuesDeliveryHeader.put("sales_id",object.get("salesID") == null || object.get("salesID").isJsonNull() ? "" : object.get("salesID").getAsString());
//                    valuesDeliveryHeader.put("created_date",DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    valuesDeliveryHeader.put("created_date_time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
//                    valuesDeliveryHeader.put("helper_route","0");
//                    valuesDeliveryHeader.put("nd_status","N");
//                    valuesDeliveryHeader.put("nd_reason","0");
//                    // if((object.get("IsHelper").getAsString().equals("N"))) {
//                    insertNoDelivery = (int) db.insert("tb_Delivery_Header", null, valuesDeliveryHeader);
//                    //  }
//
//                    if (object.get("DispatchDetail") != null && !object.get("DispatchDetail").isJsonNull()) {
//
//                        JsonArray batchSerialJson = object.get("DispatchDetail").getAsJsonArray();
//                        JsonReader readerBS = new JsonReader(new StringReader(String.valueOf(batchSerialJson)));
//                        readerBS.beginArray();
//                        while (readerBS.hasNext()) {
//                            JsonToken tokenBS = readerBS.peek();
//                            if (tokenBS == JsonToken.BEGIN_OBJECT) {
//                                JsonObject objectBS = gson.fromJson(readerBS, JsonObject.class);
//                                ContentValues contentValues = new ContentValues();
//                                contentValues.put("load_header_id",String.valueOf(insertNo));
//                                contentValues.put("itm_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
//                                contentValues.put("sys_hi_qty", objectBS.get("HQty") == null || objectBS.get("HQty").isJsonNull() ? "" : objectBS.get("HQty").getAsString());
//                                contentValues.put("sys_lo_qty", objectBS.get("LQty") == null || objectBS.get("LQty").isJsonNull() ? "" : objectBS.get("LQty").getAsString());
//                                contentValues.put("sys_hi_uom", objectBS.get("HUOM") == null || objectBS.get("HUOM").isJsonNull() ? "" : objectBS.get("HUOM").getAsString());
//                                contentValues.put("sys_lo_uom", objectBS.get("LUOM") == null || objectBS.get("LUOM").isJsonNull() ? "" : objectBS.get("LUOM").getAsString());
//                                contentValues.put("adj_hi_qty", objectBS.get("AdjHQty") == null || objectBS.get("AdjHQty").isJsonNull() ? "" : objectBS.get("AdjHQty").getAsString());
//                                contentValues.put("adj_lo_qty", objectBS.get("AdjLQty") == null || objectBS.get("AdjLQty").isJsonNull() ? "" : objectBS.get("AdjLQty").getAsString());
//                                contentValues.put("adj_hi_uom", objectBS.get("AdjHUOM") == null || objectBS.get("AdjHUOM").isJsonNull() ? "" : objectBS.get("AdjHUOM").getAsString());
//                                contentValues.put("adj_lo_uom", objectBS.get("AdjLUOM") == null || objectBS.get("AdjLUOM").isJsonNull() ? "" : objectBS.get("AdjLUOM").getAsString());
//                                contentValues.put("loadin_hi_qty", objectBS.get("finalHQty") == null || objectBS.get("finalHQty").isJsonNull() ? "" : objectBS.get("finalHQty").getAsString());
//                                contentValues.put("loadin_lo_qty", objectBS.get("finalLQty") == null || objectBS.get("finalLQty").isJsonNull() ? "" : objectBS.get("finalLQty").getAsString());
//                                contentValues.put("loadin_hi_uom", objectBS.get("finalHUOM") == null || objectBS.get("finalHUOM").isJsonNull() ? "" : objectBS.get("finalHUOM").getAsString());
//                                contentValues.put("loadin_lo_uom", objectBS.get("finalLUOM") == null || objectBS.get("finalLUOM").isJsonNull() ? "" : objectBS.get("finalLUOM").getAsString());
//                                //  contentValues.put("trans_type", objectBS.get("PromoType") == null || objectBS.get("PromoType").isJsonNull() ? "" : objectBS.get("PromoType").getAsString());
//                                //contentValues.put("cat_Id", objectBS.get("catid") == null || objectBS.get("catid").isJsonNull() ? "" : objectBS.get("catid").getAsString());
//                                //  contentValues.put("subcat_Id", objectBS.get("subcatid") == null || objectBS.get("subcatid").isJsonNull() ? "" : objectBS.get("subcatid").getAsString());
//                                // contentValues.put("location_id", objectBS.get("LocationId") == null || objectBS.get("LocationId").isJsonNull() ? "" : objectBS.get("LocationId").getAsString());
//                                // contentValues.put("location_name", objectBS.get("LocationName") == null || objectBS.get("LocationName").isJsonNull() ? "" : objectBS.get("LocationName").getAsString());
//                                contentValues.put("spec", objectBS.get("prd_Spec") == null || objectBS.get("prd_Spec").isJsonNull() ? "" : objectBS.get("prd_Spec").getAsString());
//                                contentValues.put("disc_percent", objectBS.get("dsd_DiscountPercentage") == null || objectBS.get("dsd_DiscountPercentage").isJsonNull() ? "" : objectBS.get("dsd_DiscountPercentage").getAsString());
//                                contentValues.put("trans_type", objectBS.get("TransType") == null || objectBS.get("TransType").isJsonNull() ? "" : objectBS.get("TransType").getAsString());
//                                //contentValues.put("line_number", objectBS.get("LineNo") == null || objectBS.get("LineNo").isJsonNull() ? "" : objectBS.get("LineNo").getAsString());
//                                //contentValues.put("item_price", objectBS.get("Price") == null || objectBS.get("Price").isJsonNull() ? "" : objectBS.get("Price").getAsString());
//                                // contentValues.put("disc_amt", objectBS.get("Discount") == null || objectBS.get("Discount").isJsonNull() ? "" : objectBS.get("Discount").getAsString());
//                                // contentValues.put("disc_percentage", objectBS.get("DiscountPercentage") == null || objectBS.get("DiscountPercentage").isJsonNull() ? "" : objectBS.get("DiscountPercentage").getAsString());
//                                contentValues.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                                db.insert("tb_Load_Details", null, contentValues);
//
////                                db.delete("tb_cus_map_detail", "prd_id" + " = " + objectBS.get("Id").getAsString(), null);
////                                ContentValues valuesItemId = new ContentValues();
////                                valuesItemId.put("prd_id", objectBS.get("Id") == null || objectBS.get("Id").isJsonNull() ? "" : objectBS.get("Id").getAsString());
////                                valuesItemId.put("pmd_VATPerc", objectBS.get("VATPercent") == null || objectBS.get("VATPercent").isJsonNull() ? "" : objectBS.get("VATPercent").getAsString());
////                                valuesItemId.put("cpm_pmg_id","1");
////                                db.insert("tb_cus_map_detail", null, valuesItemId);
//
//
//                                if(insertNoDelivery > 0) {
//
//                                    ContentValues contentValuesDelDetail = new ContentValues();
//                                    contentValuesDelDetail.put("dsp_id", object.get("dispatchID") == null || object.get("dispatchID").isJsonNull() ? "" : object.get("dispatchID").getAsString());
//                                    contentValuesDelDetail.put("itm_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
//                                    contentValuesDelDetail.put("dsd_final_h_qty", objectBS.get("finalHQty") == null || objectBS.get("finalHQty").isJsonNull() ? "" : objectBS.get("finalHQty").getAsString());
//                                    contentValuesDelDetail.put("dsd_final_h_uom", objectBS.get("finalHUOM") == null || objectBS.get("finalHUOM").isJsonNull() ? "" : objectBS.get("finalHUOM").getAsString());
//                                    contentValuesDelDetail.put("dsd_final_l_qty", objectBS.get("finalLQty") == null || objectBS.get("finalLQty").isJsonNull() ? "" : objectBS.get("finalLQty").getAsString());
//                                    contentValuesDelDetail.put("dsd_final_l_uom", objectBS.get("finalLUOM") == null || objectBS.get("finalLUOM").isJsonNull() ? "" : objectBS.get("finalLUOM").getAsString());
//                                    contentValuesDelDetail.put("HigherPrice", objectBS.get("odd_HigherPrice") == null || objectBS.get("odd_HigherPrice").isJsonNull() ? "" : objectBS.get("odd_HigherPrice").getAsString());
//                                    contentValuesDelDetail.put("LowerPrice", objectBS.get("odd_LowerPrice") == null || objectBS.get("odd_LowerPrice").isJsonNull() ? "" : objectBS.get("odd_LowerPrice").getAsString());
//                                    //  contentValuesDelDetail.put("dsd_trans_type", objectBS.get("PromoType") == null || objectBS.get("PromoType").isJsonNull() ? "" : objectBS.get("PromoType").getAsString());
//                                    contentValuesDelDetail.put("dsp_status", "LD");
//                                    contentValuesDelDetail.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                                    contentValuesDelDetail.put("created_by", LoginSharedPref.getUsrId());
//                                    contentValuesDelDetail.put("status", "Y");
//                                    contentValuesDelDetail.put("spec", objectBS.get("prd_Spec") == null || objectBS.get("prd_Spec").isJsonNull() ? "" : objectBS.get("prd_Spec").getAsString());
//                                    contentValuesDelDetail.put("disc_percentage", objectBS.get("dsd_DiscountPercentage") == null || objectBS.get("dsd_DiscountPercentage").isJsonNull() ? "" : objectBS.get("dsd_DiscountPercentage").getAsString());
//                                    contentValuesDelDetail.put("dsd_trans_type", objectBS.get("TransType") == null || objectBS.get("TransType").isJsonNull() ? "" : objectBS.get("TransType").getAsString());
//                                    // contentValuesDelDetail.put("weighing_item", objectBS.get("WeighingItem") == null || objectBS.get("WeighingItem").isJsonNull() ? "" : objectBS.get("WeighingItem").getAsString());
//                                    // contentValuesDelDetail.put("line_number", objectBS.get("LineNo") == null || objectBS.get("LineNo").isJsonNull() ? "" : objectBS.get("LineNo").getAsString());
//                                    //  contentValuesDelDetail.put("item_price", objectBS.get("Price") == null || objectBS.get("Price").isJsonNull() ? "" : objectBS.get("Price").getAsString());
//                                    //  contentValuesDelDetail.put("disc_amt", objectBS.get("Discount") == null || objectBS.get("Discount").isJsonNull() ? "" : objectBS.get("Discount").getAsString());
//                                    //  contentValuesDelDetail.put("disc_percentage", objectBS.get("DiscountPercentage") == null || objectBS.get("DiscountPercentage").isJsonNull() ? "" : objectBS.get("DiscountPercentage").getAsString());
//                                    contentValuesDelDetail.put("vat_percentage", objectBS.get("vatpercent") == null || objectBS.get("vatpercent").isJsonNull() ? "" : objectBS.get("vatpercent").getAsString());
//                                    db.delete("tb_Delivery_Details", "dsp_id" + " = " + object.get("dispatchID").getAsString() + " AND itm_id  = " + objectBS.get("prd_ID").getAsString()+" AND dsd_trans_type = '"+objectBS.get("TransType").getAsString()+"'", null);
//                                    db.insert("tb_Delivery_Details", null, contentValuesDelDetail);
//                                }
//
//
//
//
//                                ContentValues contentValuesItems = new ContentValues();
//                                contentValuesItems.put("prd_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
//                                contentValuesItems.put("prd_name", objectBS.get("prd_Name") == null || objectBS.get("prd_Name").isJsonNull() ? "" : objectBS.get("prd_Name").getAsString());
//                                // contentValuesItems.put("prd_desc", objectBS.get("prd_Desc") == null || objectBS.get("prd_Desc").isJsonNull() ? "" : objectBS.get("prd_Desc").getAsString());
//                                contentValuesItems.put("prd_cat_id", objectBS.get("catid") == null || objectBS.get("catid").isJsonNull() ? "" : objectBS.get("catid").getAsString());
//                                contentValuesItems.put("prd_sct_id", objectBS.get("subcatid") == null || objectBS.get("subcatid").isJsonNull() ? "" : objectBS.get("subcatid").getAsString());
//                                // contentValuesItems.put("prd_item_long_desc", objectBS.get("prd_LongDesc") == null || objectBS.get("prd_LongDesc").isJsonNull() ? "" : objectBS.get("prd_LongDesc").getAsString());
//                                // contentValuesItems.put("itm_brd_ID", objectBS.get("prd_brd_ID") == null || objectBS.get("prd_brd_ID").isJsonNull() ? "" : objectBS.get("prd_brd_ID").getAsString());
//                                //  contentValuesItems.put("prd_vat_percent", objectBS.get("vatpercent") == null || objectBS.get("vatpercent").isJsonNull() ? "" : objectBS.get("vatpercent").getAsString());
//                                //contentValuesItems.put("itm_NameArabic", objectBS.get("prd_DescArabic") == null || objectBS.get("prd_DescArabic").isJsonNull() ? "" : objectBS.get("prd_DescArabic").getAsString());
//                                // contentValuesItems.put("itm_Image", objectBS.get("prd_Image") == null || objectBS.get("prd_Image").isJsonNull() ? "" : objectBS.get("prd_Image").getAsString());
//                                //  contentValuesItems.put("weighing_item", objectBS.get("WeighingItem") == null || objectBS.get("WeighingItem").isJsonNull() ? "" : objectBS.get("WeighingItem").getAsString());
//                                contentValuesItems.put("prd_code", objectBS.get("prd_Code") == null || objectBS.get("prd_Code").isJsonNull() ? "" : objectBS.get("prd_Code").getAsString());
//                                contentValuesItems.put("Spec", objectBS.get("prd_Spec") == null || objectBS.get("prd_Spec").isJsonNull() ? "" : objectBS.get("prd_Spec").getAsString());
//                                contentValuesItems.put("base_uom", objectBS.get("prd_BaseUOM") == null || objectBS.get("prd_BaseUOM").isJsonNull() ? "" : objectBS.get("prd_BaseUOM").getAsString());
//                                contentValuesItems.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                                int updatedCount = db.update("tb_Route_Items",contentValuesItems,"prd_id = "+objectBS.get("prd_ID"), null);
//                                if(updatedCount <= 0){
//                                    db.insert("tb_Route_Items", null, contentValuesItems);
//                                }
//
////                            db.insert("tb_Items", null, contentValuesItems);
//                                if (objectBS.get("DispatchBatch") != null && !objectBS.get("DispatchBatch").isJsonNull()) {
//                                    JsonArray batchSerialJsonDetail = objectBS.get("DispatchBatch").getAsJsonArray();
//                                    JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
//                                    readerBSDetail.beginArray();
//                                    while (readerBSDetail.hasNext()) {
//                                        JsonToken tokenBSDetail = readerBSDetail.peek();
//                                        if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
//                                            JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
//                                            ContentValues contentValuesNew = new ContentValues();
////                                            if(objectBS.get("prd_Spec").getAsString().equals("Y")) {
//                                            // db.execSQL("delete from tb_LoadIn_batch where dsp_detail_id = "+objectBSDetail.get("DisDetailId").getAsString()+" and dsp_id = "  +  object.get("dsp_ID").getAsString());
//                                            contentValuesNew.put("item_id", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
//                                            contentValuesNew.put("batch_no", objectBSDetail.get("dbs_Number") == null || objectBSDetail.get("dbs_Number").isJsonNull() ? "" : objectBSDetail.get("dbs_Number").getAsString());
//                                            contentValuesNew.put("batch_date", objectBSDetail.get("dbs_ExpiryDate") == null || objectBSDetail.get("dbs_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("dbs_ExpiryDate").getAsString());
//                                            contentValuesNew.put("batch_uom", objectBSDetail.get("dbs_BaseUOM") == null || objectBSDetail.get("dbs_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("dbs_BaseUOM").getAsString());
//                                            contentValuesNew.put("sys_qty", objectBSDetail.get("dbs_OrderedQty") == null || objectBSDetail.get("dbs_OrderedQty").isJsonNull() ? "" : objectBSDetail.get("dbs_OrderedQty").getAsString());
//                                            contentValuesNew.put("adj_qty", objectBSDetail.get("dbs_AdjustedQty") == null || objectBSDetail.get("dbs_AdjustedQty").isJsonNull() ? "" : objectBSDetail.get("dbs_AdjustedQty").getAsString());
//                                            contentValuesNew.put("li_qty", objectBSDetail.get("dbs_LoadInQty") == null || objectBSDetail.get("dbs_LoadInQty").isJsonNull() ? "" : objectBSDetail.get("dbs_LoadInQty").getAsString());
//                                            contentValuesNew.put("lih_id", object.get("dispatchID") == null || object.get("dispatchID").isJsonNull() ? "" : object.get("dispatchID").getAsString());
//                                            contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                                            contentValuesNew.put("dsp_detail_id", objectBSDetail.get("dbs_dsd_ID") == null || objectBSDetail.get("dbs_dsd_ID").isJsonNull() ? "" : objectBSDetail.get("dbs_dsd_ID").getAsString());
//                                            contentValuesNew.put("dsp_serial_id", objectBSDetail.get("dbs_ID") == null || objectBSDetail.get("dbs_ID").isJsonNull() ? "" : objectBSDetail.get("dbs_ID").getAsString());
//                                            contentValuesNew.put("spec", objectBS.get("prd_Spec") == null || objectBS.get("prd_Spec").isJsonNull() ? "" : objectBS.get("prd_Spec").getAsString());
//                                            contentValuesNew.put("trans_type", objectBS.get("TransType") == null || objectBS.get("TransType").isJsonNull() ? "" : objectBS.get("TransType").getAsString());
//                                            //   contentValuesNew.put("line_number", objectBSDetail.get("LineNo") == null || objectBSDetail.get("LineNo").isJsonNull() ? "" : objectBSDetail.get("LineNo").getAsString());
//
//
//                                            int updatedCountBatch = db.update("tb_LoadIn_batch", contentValuesNew, "dsp_serial_id = " + objectBSDetail.get("dbs_ID").getAsString() + " and lih_id = " + object.get("dispatchID").getAsString(), null);
//                                            if (updatedCountBatch <= 0) {
//                                                db.insert("tb_LoadIn_batch", null, contentValuesNew);
//                                            }
////                                            }
////                                            else if(objectBS.get("prd_Spec").getAsString().equals("S")) {
////
////                                                contentValuesNew.put("item_ID", objectBS.get("prd_ID") == null || objectBS.get("prd_ID").isJsonNull() ? "" : objectBS.get("prd_ID").getAsString());
////                                                contentValuesNew.put("serial_number", objectBSDetail.get("dbs_Number") == null || objectBSDetail.get("dbs_Number").isJsonNull() ? "" : objectBSDetail.get("dbs_Number").getAsString());
////                                                contentValuesNew.put("exp_date", objectBSDetail.get("dbs_ExpiryDate") == null || objectBSDetail.get("dbs_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("dbs_ExpiryDate").getAsString());
////                                             //   contentValuesNew.put("sys_qty", objectBSDetail.get("dbs_OrderedQty") == null || objectBSDetail.get("dbs_OrderedQty").isJsonNull() ? "" : objectBSDetail.get("dbs_OrderedQty").getAsString());
////                                                contentValuesNew.put("adj_qty", objectBSDetail.get("dbs_AdjustedQty") == null || objectBSDetail.get("dbs_AdjustedQty").isJsonNull() ? "" : objectBSDetail.get("dbs_AdjustedQty").getAsString());
////                                                contentValuesNew.put("load_in_qty", objectBSDetail.get("dbs_LoadInQty") == null || objectBSDetail.get("dbs_LoadInQty").isJsonNull() ? "" : objectBSDetail.get("dbs_LoadInQty").getAsString());
////                                                contentValuesNew.put("dsp_id", object.get("dispatchID") == null || object.get("dispatchID").isJsonNull() ? "" : object.get("dispatchID").getAsString());
////                                                contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
////                                                contentValuesNew.put("dsp_detail_id", objectBSDetail.get("dbs_dsd_ID") == null || objectBSDetail.get("dbs_dsd_ID").isJsonNull() ? "" : objectBSDetail.get("dbs_dsd_ID").getAsString());
////                                                contentValuesNew.put("dsp_serial_id", objectBSDetail.get("dbs_ID") == null || objectBSDetail.get("dbs_ID").isJsonNull() ? "" : objectBSDetail.get("dbs_ID").getAsString());
////                                                // contentValuesNew.put("batch_uom", objectBSDetail.get("BaseUOM") == null || objectBSDetail.get("BaseUOM").isJsonNull() ? "" : objectBSDetail.get("BaseUOM").getAsString());
////                                                //contentValuesNew.put("sys_qty", objectBSDetail.get("OrderedQty") == null || objectBSDetail.get("OrderedQty").isJsonNull() ? "" : objectBSDetail.get("OrderedQty").getAsString());
////                                                int updatedCountBatch = db.update("tb_LoadinSerial", contentValuesNew, "dsp_serial_id = " + objectBSDetail.get("dbs_ID").getAsString() + " and dsp_id = " + object.get("dispatchID").getAsString(), null);
////                                                if (updatedCountBatch <= 0) {
////                                                    db.insert("tb_LoadinSerial", null, contentValuesNew);
////                                                }
////                                            }
//
//                                        }
//                                        else {
//                                            readerBSDetail.skipValue();
//                                        }
//
//                                    }
//                                    readerBSDetail.endArray();
//                                }
//
//
//                            } else {
//                                readerBS.skipValue();
//                            }
//                        }
//                        readerBS.endArray();
//                    }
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

}
