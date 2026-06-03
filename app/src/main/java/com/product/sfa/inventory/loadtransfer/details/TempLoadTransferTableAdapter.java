package com.product.sfa.inventory.loadtransfer.details;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutDetailsDataModel;

import java.util.ArrayList;

public class TempLoadTransferTableAdapter {

    private static final String TAG = "DBLoadDetailsAdapters";

    //Table Name
    private static final String TABLE_TEMP_TRANSFER_DETAILS = "tb_temp_transfer_Details";

    //Columns
    private static final String ID = "id";
    private static final String LOAD_OUT_HEADER_ID = "load_out_header_id";
    private static final String ITM_ID = "itm_id";
    private static final String CURR_STK_CASE_QTY = "curr_stk_case_qty";
    private static final String CURR_STK_CASE_UOM = "curr_stk_case_uom";
    private static final String CURR_STK_PIECE_QTY = "curr_stk_piece_qty";
    private static final String CURR_STK_PIECE_UOM = "curr_stk_piece_uom";
    private static final String ADJ_CASE_QTY = "adj_case_qty";
    private static final String ADJ_CASE_UOM = "adj_case_uom";
    private static final String ADJ_PIECE_QTY = "adj_piece_qty";
    private static final String ADJ_PIECE_UOM = "adj_piece_uom";
    private static final String OFFLOAD_CASE_QTY = "offload_case_qty";
    private static final String OFFLOAD_CASE_UOM = "offload_case_uom";
    private static final String OFFLOAD_PIECE_QTY = "offload_piece_qty";
    private static final String OFFLOAD_PIECE_UOM = "offload_piece_uom";
    private static final String END_STK_CASE_QTY = "end_stk_case_qty";
    private static final String END_STK_CASE_UOM = "end_stk_case_uom";
    private static final String END_STK_PIECE_QTY = "end_stk_piece_qty";
    private static final String END_STK_PIECE_UOM = "end_stk_piece_UOM";
    private static final String BAL_CASE_QTY = "bal_case_qty";
    private static final String BAL_CASE_UOM = "bal_case_uom";
    private static final String BAL_PIECE_QTY = "bal_piece_qty";
    private static final String BAL_PIECE_UOM = "bal_piece_uom";
    private static final String UPC = "upc";
    private static final String EXCESS_QTY = "excess_Qty";
    private static final String STATUS = "status";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_OUT_DETAILS_TABLE = "CREATE TABLE " + TABLE_TEMP_TRANSFER_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LOAD_OUT_HEADER_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + CURR_STK_CASE_QTY + " TEXT,"
            + CURR_STK_CASE_UOM + " TEXT,"
            + CURR_STK_PIECE_QTY + " TEXT,"
            + CURR_STK_PIECE_UOM + " TEXT,"
            + ADJ_CASE_QTY + " TEXT,"
            + ADJ_CASE_UOM + " TEXT,"
            + ADJ_PIECE_QTY + " TEXT,"
            + ADJ_PIECE_UOM + " TEXT,"
            + OFFLOAD_CASE_QTY + " TEXT,"
            + OFFLOAD_CASE_UOM + " TEXT,"
            + OFFLOAD_PIECE_QTY + " TEXT,"
            + OFFLOAD_PIECE_UOM + " TEXT,"
            + END_STK_CASE_QTY + " TEXT,"
            + END_STK_CASE_UOM + " TEXT,"
            + END_STK_PIECE_QTY + " TEXT,"
            + END_STK_PIECE_UOM + " TEXT,"
            + BAL_CASE_QTY + " TEXT,"
            + BAL_CASE_UOM + " TEXT,"
            + BAL_PIECE_QTY + " TEXT,"
            + BAL_PIECE_UOM + " TEXT,"
            + UPC + " TEXT,"
            + EXCESS_QTY + " TEXT,"
            + STATUS + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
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
        db.execSQL(CREATE_LOAD_OUT_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_TRANSFER_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_TRANSFER_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_TRANSFER_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_TRANSFER_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int IsItemExistsInDbSales(String prdID) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TRANSFER_DETAILS + " WHERE " + ITM_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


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


    public static int insertAllLoadOutItemDetails(ArrayList<LoadOutDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOAD_OUT_HEADER_ID, model.get(i).getLoad_out_header_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(CURR_STK_CASE_QTY, model.get(i).getCurr_stk_case_qty());
                values.put(CURR_STK_CASE_UOM, model.get(i).getCurr_stk_case_uom());
                values.put(CURR_STK_PIECE_QTY, model.get(i).getCurr_stk_piece_qty());
                values.put(CURR_STK_PIECE_UOM, model.get(i).getCurr_stk_piece_uom());
                values.put(ADJ_CASE_QTY, model.get(i).getAdj_case_qty());
                values.put(ADJ_CASE_UOM, model.get(i).getAdj_case_uom());
                values.put(ADJ_PIECE_QTY, model.get(i).getAdj_piece_qty());
                values.put(ADJ_PIECE_UOM, model.get(i).getAdj_piece_uom());
                values.put(OFFLOAD_CASE_QTY, model.get(i).getOffload_case_qty());
                values.put(OFFLOAD_CASE_UOM, model.get(i).getOffload_case_uom());
                values.put(OFFLOAD_PIECE_QTY, model.get(i).getOffload_piece_qty());
                values.put(OFFLOAD_PIECE_UOM, model.get(i).getOffload_piece_uom());
                values.put(END_STK_CASE_QTY, model.get(i).getEnd_Stk_case_qty());
                values.put(END_STK_CASE_UOM, model.get(i).getEnd_Stk_case_uom());
                values.put(END_STK_PIECE_QTY, model.get(i).getEnd_Stk_piece_qty());
                values.put(END_STK_PIECE_UOM, model.get(i).getEnd_Stk_piece_uom());
                values.put(BAL_CASE_QTY, model.get(i).getBal_stk_case_qty());
                values.put(BAL_CASE_UOM, model.get(i).getBal_stk_case_uom());
                values.put(BAL_PIECE_QTY, model.get(i).getBal_stk_piece_qty());
                values.put(BAL_PIECE_UOM, model.get(i).getBal_stk_piece_uom());
                values.put(EXCESS_QTY, model.get(i).getExcessQty());
                values.put(STATUS, "");
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMP_TRANSFER_DETAILS, null, values);
                Log.d("insertNo" , String.valueOf(insertNo));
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

    public static int insertAllLoadOutBadItemDetails(ArrayList<LoadOutBadDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOAD_OUT_HEADER_ID, model.get(i).getLoad_out_header_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(CURR_STK_CASE_QTY, model.get(i).getCurr_stk_case_qty());
                values.put(CURR_STK_CASE_UOM, model.get(i).getCurr_stk_case_uom());
                values.put(CURR_STK_PIECE_QTY, model.get(i).getCurr_stk_piece_qty());
                values.put(CURR_STK_PIECE_UOM, model.get(i).getCurr_stk_piece_uom());
                values.put(ADJ_CASE_QTY, model.get(i).getAdj_case_qty());
                values.put(ADJ_CASE_UOM, model.get(i).getAdj_case_uom());
                values.put(ADJ_PIECE_QTY, model.get(i).getAdj_piece_qty());
                values.put(ADJ_PIECE_UOM, model.get(i).getAdj_piece_uom());
                values.put(OFFLOAD_CASE_QTY, model.get(i).getOffload_case_qty());
                values.put(OFFLOAD_CASE_UOM, model.get(i).getOffload_case_uom());
                values.put(OFFLOAD_PIECE_QTY, model.get(i).getOffload_piece_qty());
                values.put(OFFLOAD_PIECE_UOM, model.get(i).getOffload_piece_uom());
                values.put(BAL_CASE_QTY, model.get(i).getBal_stk_case_qty());
                values.put(BAL_CASE_UOM, model.get(i).getBal_stk_case_uom());
                values.put(BAL_PIECE_QTY, model.get(i).getBal_stk_piece_qty());
                values.put(BAL_PIECE_UOM, model.get(i).getBal_stk_piece_uom());
                values.put(EXCESS_QTY, model.get(i).getExcessQty());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMP_TRANSFER_DETAILS, null, values);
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

    public static String getFinalQty(String itmID) {
        String qty = "0";
        // Select All Query
        try {
            //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
            String selectQuery = "SELECT sum(LOADIN_TOTAL_QTY) as LOADIN_TOTAL_QTY  FROM " + TABLE_TEMP_TRANSFER_DETAILS + " WHERE  " + ITM_ID + " = ?";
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
        }
        catch (Exception e)
        {

        }
        return qty;
    }

    public static int IsItemExits(String itm_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        int isExits = 0;
        try {



            String selectQuery = "SELECT * FROM " + TABLE_TEMP_TRANSFER_DETAILS + " WHERE " + ITM_ID + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{itm_id});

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

    public static ArrayList<LoadOutDetailsDataModel> getAllLoadOutGdStkDataForAction(String pkey) {

        ArrayList<LoadOutDetailsDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Load_Out_Details a inner join tb_Route_Items b  on b.prd_id=a.itm_id WHERE " + LOAD_OUT_HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";//+ " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutDetailsDataModel data = new LoadOutDetailsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCurr_stk_case_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_QTY)));
                data.setCurr_stk_case_uom(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_UOM)));
                data.setCurr_stk_piece_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_QTY)));
                data.setCurr_stk_piece_uom(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_UOM)));
                data.setEnd_Stk_case_qty(cursor.getString(cursor.getColumnIndex(END_STK_CASE_QTY)));
                data.setEnd_Stk_case_uom(cursor.getString(cursor.getColumnIndex(END_STK_CASE_UOM)));
                data.setEnd_Stk_piece_qty(cursor.getString(cursor.getColumnIndex(END_STK_PIECE_QTY)));
                data.setEnd_Stk_piece_uom(cursor.getString(cursor.getColumnIndex(END_STK_PIECE_UOM)));
                data.setOffload_case_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_QTY)));
                data.setOffload_case_uom(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_UOM)));
                data.setOffload_piece_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_QTY)));
                data.setOffload_piece_uom(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_UOM)));
                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_case_uom(cursor.getString(cursor.getColumnIndex(ADJ_CASE_UOM)));
                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdj_piece_uom(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_UOM)));
                data.setBal_stk_case_qty(cursor.getString(cursor.getColumnIndex(BAL_CASE_QTY)));
                data.setBal_stk_piece_qty(cursor.getString(cursor.getColumnIndex(BAL_PIECE_QTY)));
                data.setExcessQty(cursor.getString(cursor.getColumnIndex(EXCESS_QTY)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<LoadOutDetailsDataModel> getAllLoadOutGdStkDataForActionFiltered(String Query) {

        ArrayList<LoadOutDetailsDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Load_Out_Details a INNER JOIN tb_Route_Items b ON a.itm_id = b.prd_id WHERE " + Query;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutDetailsDataModel data = new LoadOutDetailsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setCurr_stk_case_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_QTY)));
                data.setCurr_stk_piece_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_QTY)));
                data.setEnd_Stk_case_qty(cursor.getString(cursor.getColumnIndex(END_STK_CASE_QTY)));
                data.setEnd_Stk_piece_qty(cursor.getString(cursor.getColumnIndex(END_STK_PIECE_QTY)));
                data.setOffload_case_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_QTY)));
                data.setOffload_piece_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_QTY)));
                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setBal_stk_case_qty(cursor.getString(cursor.getColumnIndex(BAL_CASE_QTY)));
                data.setBal_stk_piece_qty(cursor.getString(cursor.getColumnIndex(BAL_PIECE_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
/*
    public static int IsStockItemExits(String itmId,String loadID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK_ITEMS + " WHERE " + ITM_ID + " = ?" +
                " AND " + LOAD_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,loadID});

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



    public static ArrayList<ReturnItemsDataModel> getAllReturnItems(String cusID) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
                "  AND  ( " + DLD_FINAL_CASE_QTY + " != ?" + " or " + DLD_FINAL_PIECE_QTY + " != ?" +")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,"0","0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnItemsDataModel data = new ReturnItemsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDln_ID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDln_DeliveryNumber(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(DLD_ITM_ID)));
                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY)));
                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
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


    public static ArrayList<LoadOutDetailsDataModel> getPDFAllLoadOutGdStkData(String pkey) {

        ArrayList<LoadOutDetailsDataModel> model = new ArrayList<>();
        String selectQuery = "select * from tb_Load_Out_Details a " +
                "inner join tb_Route_Items b on a.itm_id = b.prd_id " +
                "where load_out_header_id = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutDetailsDataModel data = new LoadOutDetailsDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCurr_stk_case_uom(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_UOM)));
                data.setCurr_stk_piece_uom(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_UOM)));
                data.setCurr_stk_case_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_QTY)));
                data.setCurr_stk_piece_qty(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_QTY)));

                data.setEnd_Stk_case_uom(cursor.getString(cursor.getColumnIndex(END_STK_CASE_UOM)));
                data.setEnd_Stk_piece_uom(cursor.getString(cursor.getColumnIndex(END_STK_PIECE_UOM)));
                data.setEnd_Stk_case_qty(cursor.getString(cursor.getColumnIndex(END_STK_CASE_QTY)));
                data.setEnd_Stk_piece_qty(cursor.getString(cursor.getColumnIndex(END_STK_PIECE_QTY)));

                data.setOffload_case_uom(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_UOM)));
                data.setOffload_piece_uom(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_UOM)));
                data.setOffload_case_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_QTY)));
                data.setOffload_piece_qty(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_QTY)));

                data.setAdj_case_uom(cursor.getString(cursor.getColumnIndex(ADJ_CASE_UOM)));
                data.setAdj_piece_uom(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_UOM)));
                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));


                data.setBal_stk_case_uom(cursor.getString(cursor.getColumnIndex(BAL_CASE_UOM)));
                data.setBal_stk_piece_uom(cursor.getString(cursor.getColumnIndex(BAL_PIECE_UOM)));
                data.setBal_stk_case_qty(cursor.getString(cursor.getColumnIndex(BAL_CASE_QTY)));
                data.setBal_stk_piece_qty(cursor.getString(cursor.getColumnIndex(BAL_PIECE_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int loadOutGoodStockOffloadCount() {
        int count = 0;

        String sumQuery = "Select (SUM(offload_case_qty) + SUM(offload_piece_qty))  TOTAL from "+ TABLE_TEMP_TRANSFER_DETAILS+" d inner join tb_Load_Out_Header h " +
                " on h.id=load_out_header_id where load_type='LO' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int loadOutGoodStockAdjCount() {
        int count = 0;

        String sumQuery = "Select (SUM(adj_case_qty) + SUM(adj_piece_qty))  TOTAL from "+ TABLE_TEMP_TRANSFER_DETAILS +"  d inner join tb_Load_Out_Header h " +
                " on h.id=load_out_header_id where load_type='LO' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int loadOutGoodStockEndStockCount() {
        int count = 0;

        String sumQuery = "Select (SUM(end_stk_case_qty) + SUM(end_stk_piece_qty))  TOTAL from "+ TABLE_TEMP_TRANSFER_DETAILS +"  d inner join tb_Load_Out_Header h " +
                " on h.id=load_out_header_id where load_type='LO' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static ArrayList<VanGoodStockArrayList> getConfirmData(String pkey) {

        ArrayList<VanGoodStockArrayList> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM "+ TABLE_TEMP_TRANSFER_DETAILS +" WHERE " + LOAD_OUT_HEADER_ID + " = ? order by ITM_ID ";
        String selectQuery = "SELECT a.*, b.weighing_item " +
                "FROM " + TABLE_TEMP_TRANSFER_DETAILS + " a " +
                "INNER JOIN tb_Route_Items b ON a.itm_id = b.prd_id " +
                "WHERE " + LOAD_OUT_HEADER_ID + " = ? " +
                "ORDER BY a.itm_id";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                VanGoodStockArrayList data = new VanGoodStockArrayList();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));


                data.setCurntStkUomH(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_UOM)));
                data.setCurntStkQtyH(cursor.getString(cursor.getColumnIndex(CURR_STK_CASE_QTY)));
                data.setBalVanUomH(cursor.getString(cursor.getColumnIndex(BAL_CASE_UOM)));
                data.setBalVanHQty(cursor.getString(cursor.getColumnIndex(BAL_CASE_QTY)));

                data.setCurntStkUomL(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_UOM)));
                data.setCurntStkQtyL(cursor.getString(cursor.getColumnIndex(CURR_STK_PIECE_QTY)));
                data.setBalVanUomL(cursor.getString(cursor.getColumnIndex(BAL_PIECE_UOM)));
                data.setBalVanLQty(cursor.getString(cursor.getColumnIndex(BAL_PIECE_QTY)));

                data.setOffloadUomH(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_UOM)));
                data.setOffloadUomL(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_UOM)));
                data.setOffloadHQty(cursor.getString(cursor.getColumnIndex(OFFLOAD_CASE_QTY)));
                data.setOffloadLQty(cursor.getString(cursor.getColumnIndex(OFFLOAD_PIECE_QTY)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}

