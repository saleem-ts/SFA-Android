package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;

import java.util.ArrayList;


public class LoadDetailsTableAdapter {

    private static final String TAG = "DBLoadDetailsAdapters";

    //Table Name
    private static final String TABLE_LOAD_DETAILS = "tb_Load_Details";

    //Columns
    private static final String ID = "id";
    private static final String LOAD_HEADER_ID = "load_header_id";
    private static final String LOAD_ID = "lih_ID";
    private static final String ITM_ID = "itm_id";
    private static final String SYS_HI_QTY = "sys_hi_qty";
    private static final String SYS_LO_QTY = "sys_lo_qty";
    private static final String SYS_HI_UOM = "sys_hi_uom";
    private static final String SYS_LO_UOM = "sys_lo_uom";
    private static final String ADJ_HI_QTY = "adj_hi_qty";
    private static final String ADJ_LO_QTY = "adj_lo_qty";
    private static final String ADJ_HI_UOM = "adj_hi_uom";
    private static final String ADJ_LO_UOM = "adj_lo_uom";
    private static final String LOADIN_HI_QTY = "loadin_hi_qty";
    private static final String LOADIN_LO_QTY = "loadin_lo_qty";
    private static final String LOADIN_HI_UOM = "loadin_hi_uom";
    private static final String LOADIN_LO_UOM = "loadin_lo_uom";
    private static final String LOADIN_TOTAL_QTY = "loadin_total_qty";
    private static final String OPEN_HI_QTY = "open_hi_qty";
    private static final String OPEN_LO_QTY = "open_lo_qty";
    private static final String OPEN_HI_UOM = "open_hi_uom";
    private static final String OPEN_LO_UOM = "open_lo_uom";
    private static final String OPEN_QTY = "open_qty";
    private static final String FRESH_HI_QTY = "fresh_hi_qty";
    private static final String FRESH_LO_QTY = "fresh_li_qty";
    private static final String FRESH_HI_UOM = "fresh_hi_uom";
    private static final String FRESH_LO_UOM = "fresh_li_uom";
    private static final String FRESH_QTY = "fresh_qty";
    private static final String UPC = "upc";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String SPEC = "spec";
    private static final String DISC_PERCENTAGE = "disc_percent";
    private static final String TRANS_TYPE = "trans_type";
    private static final String PROMOFLAG = "PromoFlag";
    //Create table query
    private static final String CREATE_STOCK_ITEMS_TABLE = "CREATE TABLE " + TABLE_LOAD_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LOAD_HEADER_ID + " TEXT,"
            + LOAD_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + SYS_HI_QTY + " TEXT,"
            + SYS_LO_QTY + " TEXT,"
            + SYS_HI_UOM + " TEXT,"
            + SYS_LO_UOM + " TEXT,"
            + ADJ_HI_QTY + " TEXT,"
            + ADJ_LO_QTY + " TEXT,"
            + ADJ_HI_UOM + " TEXT,"
            + ADJ_LO_UOM+ " TEXT,"
            + LOADIN_HI_QTY + " TEXT,"
            + LOADIN_LO_QTY + " TEXT,"
            + LOADIN_HI_UOM + " TEXT,"
            + LOADIN_LO_UOM + " TEXT,"
            + LOADIN_TOTAL_QTY + " TEXT,"
            + OPEN_HI_QTY + " TEXT,"
            + OPEN_LO_QTY + " TEXT,"
            + OPEN_HI_UOM + " TEXT,"
            + OPEN_LO_UOM + " TEXT,"
            + OPEN_QTY + " TEXT,"
            + FRESH_HI_QTY + " TEXT,"
            + FRESH_LO_QTY + " TEXT,"
            + FRESH_HI_UOM + " TEXT,"
            + FRESH_LO_UOM + " TEXT,"
            + FRESH_QTY + " TEXT,"
           // + UPC + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + DISC_PERCENTAGE + " TEXT,"
            + PROMOFLAG + " TEXT,"
            + TRANS_TYPE + " TEXT"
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
        db.execSQL(CREATE_STOCK_ITEMS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOAD_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertAllLoadItemDetails(ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOAD_HEADER_ID, model.get(i).getLoad_header_id());
                values.put(LOAD_ID, model.get(i).getLoad_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(SYS_HI_QTY, model.get(i).getSys_hi_qty());
                values.put(SYS_LO_QTY, model.get(i).getSys_lo_qty());
                values.put(SYS_HI_UOM, model.get(i).getSys_hi_uom());
                values.put(SYS_LO_UOM, model.get(i).getSys_lo_uom());
                values.put(ADJ_HI_QTY, model.get(i).getAdj_hi_qty());
                values.put(ADJ_LO_QTY, model.get(i).getAdj_lo_qty());
                values.put(ADJ_HI_UOM, model.get(i).getAdj_hi_uom());
                values.put(ADJ_LO_UOM, model.get(i).getAdj_lo_uom());
                values.put(LOADIN_HI_QTY, model.get(i).getLoadin_hi_qty());
                values.put(LOADIN_LO_QTY, model.get(i).getLoadin_lo_qty());
                values.put(LOADIN_HI_UOM, model.get(i).getLoadin_hi_uom());
                values.put(LOADIN_LO_UOM, model.get(i).getLoadin_lo_uom());
                values.put(LOADIN_TOTAL_QTY, model.get(i).getLoadin_total_qty());
                values.put(OPEN_HI_QTY, model.get(i).getOpen_hi_qty());
                values.put(OPEN_LO_QTY, model.get(i).getOpen_lo_qty());
                values.put(OPEN_HI_UOM, model.get(i).getOpen_hi_uom());
                values.put(OPEN_LO_UOM, model.get(i).getOpen_lo_uom());
                values.put(OPEN_QTY, model.get(i).getOpen_qty());
                values.put(FRESH_HI_QTY, model.get(i).getFresh_hi_qty());
                values.put(FRESH_LO_QTY, model.get(i).getFresh_lo_qty());
                values.put(FRESH_HI_UOM, model.get(i).getFresh_hi_uom());
                values.put(FRESH_LO_UOM, model.get(i).getFresh_lo_uom());
                values.put(FRESH_QTY, model.get(i).getFresh_qty());
                values.put(DISC_PERCENTAGE, model.get(i).getDiscPercent());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(PROMOFLAG, model.get(i).getPromoFlag());
                //values.put(UPC, model.get(i).getUpc());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_DETAILS, null, values);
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
    public static int insertAllLoadItemDetails(SQLiteDatabase db,ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOAD_HEADER_ID, model.get(i).getLoad_header_id());
                values.put(LOAD_ID, model.get(i).getLoad_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(SYS_HI_QTY, model.get(i).getSys_hi_qty());
                values.put(SYS_LO_QTY, model.get(i).getSys_lo_qty());
                values.put(SYS_HI_UOM, model.get(i).getSys_hi_uom());
                values.put(SYS_LO_UOM, model.get(i).getSys_lo_uom());
                values.put(ADJ_HI_QTY, model.get(i).getAdj_hi_qty());
                values.put(ADJ_LO_QTY, model.get(i).getAdj_lo_qty());
                values.put(ADJ_HI_UOM, model.get(i).getAdj_hi_uom());
                values.put(ADJ_LO_UOM, model.get(i).getAdj_lo_uom());
                values.put(LOADIN_HI_QTY, model.get(i).getLoadin_hi_qty());
                values.put(LOADIN_LO_QTY, model.get(i).getLoadin_lo_qty());
                values.put(LOADIN_HI_UOM, model.get(i).getLoadin_hi_uom());
                values.put(LOADIN_LO_UOM, model.get(i).getLoadin_lo_uom());
                values.put(LOADIN_TOTAL_QTY, model.get(i).getLoadin_total_qty());
                values.put(OPEN_HI_QTY, model.get(i).getOpen_hi_qty());
                values.put(OPEN_LO_QTY, model.get(i).getOpen_lo_qty());
                values.put(OPEN_HI_UOM, model.get(i).getOpen_hi_uom());
                values.put(OPEN_LO_UOM, model.get(i).getOpen_lo_uom());
                values.put(OPEN_QTY, model.get(i).getOpen_qty());
                values.put(FRESH_HI_QTY, model.get(i).getFresh_hi_qty());
                values.put(FRESH_LO_QTY, model.get(i).getFresh_lo_qty());
                values.put(FRESH_HI_UOM, model.get(i).getFresh_hi_uom());
                values.put(FRESH_LO_UOM, model.get(i).getFresh_lo_uom());
                values.put(FRESH_QTY, model.get(i).getFresh_qty());
                values.put(DISC_PERCENTAGE, model.get(i).getDiscPercent());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                //values.put(UPC, model.get(i).getUpc());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_DETAILS, null, values);
            }
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
        return insertNo;
    }

    public static int insertAllLoadItemDetailsLD(ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOAD_HEADER_ID, model.get(i).getLoad_header_id());
                values.put(LOAD_ID, model.get(i).getLoad_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(SYS_HI_QTY, model.get(i).getSys_hi_qty());
                values.put(SYS_LO_QTY, model.get(i).getSys_lo_qty());
                values.put(SYS_HI_UOM, model.get(i).getSys_hi_uom());
                values.put(SYS_LO_UOM, model.get(i).getSys_lo_uom());
                values.put(ADJ_HI_QTY, model.get(i).getAdj_hi_qty());
                values.put(ADJ_LO_QTY, model.get(i).getAdj_lo_qty());
                values.put(ADJ_HI_UOM, model.get(i).getAdj_hi_uom());
                values.put(ADJ_LO_UOM, model.get(i).getAdj_lo_uom());
                values.put(LOADIN_HI_QTY, model.get(i).getLoadin_hi_qty());
                values.put(LOADIN_LO_QTY, model.get(i).getLoadin_lo_qty());
                values.put(LOADIN_HI_UOM, model.get(i).getLoadin_hi_uom());
                values.put(LOADIN_LO_UOM, model.get(i).getLoadin_lo_uom());
                values.put(LOADIN_TOTAL_QTY, model.get(i).getLoadin_total_qty());
                values.put(OPEN_HI_QTY, model.get(i).getOpen_hi_qty());
                values.put(OPEN_LO_QTY, model.get(i).getOpen_lo_qty());
                values.put(OPEN_HI_UOM, model.get(i).getOpen_hi_uom());
                values.put(OPEN_LO_UOM, model.get(i).getOpen_lo_uom());
                values.put(OPEN_QTY, model.get(i).getOpen_qty());
                values.put(FRESH_HI_QTY, model.get(i).getFresh_hi_qty());
                values.put(FRESH_LO_QTY, model.get(i).getFresh_lo_qty());
                values.put(FRESH_HI_UOM, model.get(i).getFresh_hi_uom());
                values.put(FRESH_LO_UOM, model.get(i).getFresh_lo_uom());
                values.put(FRESH_QTY, model.get(i).getFresh_qty());
                //values.put(UPC, model.get(i).getUpc());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_DETAILS, null, values);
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
            String selectQuery = "SELECT sum(LOADIN_TOTAL_QTY) as LOADIN_TOTAL_QTY  FROM " + TABLE_LOAD_DETAILS + " WHERE  " + ITM_ID + " = ?";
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


    public static ArrayList<LoadInDetailsArrayList> getAllLoadDetails(String headerID) {
        ArrayList<LoadInDetailsArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Load_Details a inner join tb_Route_Items b  on b.prd_id=a.itm_id WHERE " + LOAD_HEADER_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadInDetailsArrayList data = new LoadInDetailsArrayList();
                data.setLid_header_ID(cursor.getString(cursor.getColumnIndex("load_header_id")));
                data.setLid_prd_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_NameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setFinal_H_UOM(cursor.getString(cursor.getColumnIndex(SYS_HI_UOM)));
                data.setFinal_H_Qty(cursor.getString(cursor.getColumnIndex(SYS_HI_QTY)));
                data.setFinal_L_UOM(cursor.getString(cursor.getColumnIndex(SYS_LO_UOM)));
                data.setFinal_L_Qty(cursor.getString(cursor.getColumnIndex(SYS_LO_QTY)));
                data.setAdj_H_UOM(cursor.getString(cursor.getColumnIndex(ADJ_HI_UOM)));
                data.setAdj_L_UOM(cursor.getString(cursor.getColumnIndex(ADJ_LO_UOM)));
                data.setLid_AdjHigherQty(cursor.getString(cursor.getColumnIndex(ADJ_HI_QTY)));
                data.setLid_AdjLowerQty(cursor.getString(cursor.getColumnIndex(ADJ_LO_QTY)));
                data.setLI_H_UOM(cursor.getString(cursor.getColumnIndex(LOADIN_HI_UOM)));
                data.setLI_H_Qty(cursor.getString(cursor.getColumnIndex(LOADIN_HI_QTY)));
                data.setLI_L_UOM(cursor.getString(cursor.getColumnIndex(LOADIN_LO_UOM)));
                data.setLI_L_Qty(cursor.getString(cursor.getColumnIndex(LOADIN_LO_QTY)));
                data.setFresh_H_UOM(cursor.getString(cursor.getColumnIndex(FRESH_HI_UOM)));
                data.setFresh_HigherQty(cursor.getString(cursor.getColumnIndex(FRESH_HI_QTY)));
                data.setFresh_L_UOM(cursor.getString(cursor.getColumnIndex(FRESH_LO_UOM)));
                data.setFresh_LowerQty(cursor.getString(cursor.getColumnIndex(FRESH_LO_QTY)));
                data.setEndStock_H_UOM(cursor.getString(cursor.getColumnIndex(OPEN_HI_UOM)));
                data.setLod_EndStock_H_Qty(cursor.getString(cursor.getColumnIndex(OPEN_HI_QTY)));
                data.setEndStock_L_UOM(cursor.getString(cursor.getColumnIndex(OPEN_LO_UOM)));
                data.setLod_EndStock_L_Qty(cursor.getString(cursor.getColumnIndex(OPEN_LO_QTY)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LOAD_ID)));


                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));

                data.setSpec(RouteItemsTableAdapter.getSpecUsingItemCode(cursor.getString(cursor.getColumnIndex(ITM_ID))));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    //Lmd changes by Roshni
    public static ArrayList<String> getAllItemId() {

        ArrayList<String> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT itm_id FROM " + TABLE_LOAD_DETAILS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnDataModel data = new ReturnDataModel();
                model.add(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static ArrayList<LoadDetailsDataModel> getPDFAllLoadInDetailsDetails(String pkey) {
//
//        ArrayList<LoadDetailsDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_DETAILS + " WHERE " + LOAD_HEADER_ID + " = ?";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                LoadDetailsDataModel data = new LoadDetailsDataModel();
//                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
//                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
//                data.setSys_case_qty(cursor.getString(cursor.getColumnIndex(SYS_CASE_QTY)));
//                data.setSys_piece_qty(cursor.getString(cursor.getColumnIndex(SYS_PIECE_QTY)));
//                data.setFresh_case_qty(cursor.getString(cursor.getColumnIndex(FRESH_CASE_QTY)));
//                data.setFresh_piece_qty(cursor.getString(cursor.getColumnIndex(FRESH_PIECE_QTY)));
//                data.setOpen_case_qty(cursor.getString(cursor.getColumnIndex(OPEN_CASE_QTY)));
//                data.setOpen_piece_qty(cursor.getString(cursor.getColumnIndex(OPEN_PIECE_QTY)));
//                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
//                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
//                data.setLoadin_case_qty(cursor.getString(cursor.getColumnIndex(LOADIN_CASE_QTY)));
//                data.setLoadin_piece_qty(cursor.getString(cursor.getColumnIndex(LOADIN_PIECE_QTY)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }

//    public static ArrayList<LoadDetailsDataModel> getPDFAllLoadDetails(String pkey) {
//
//        ArrayList<LoadDetailsDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_LOAD_DETAILS + " WHERE " + LOAD_HEADER_ID + " = ?";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                LoadDetailsDataModel data = new LoadDetailsDataModel();
//                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
//                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
//                data.setSys_case_qty(cursor.getString(cursor.getColumnIndex(SYS_CASE_QTY)));
//                data.setSys_piece_qty(cursor.getString(cursor.getColumnIndex(SYS_PIECE_QTY)));
//                data.setFresh_case_qty(cursor.getString(cursor.getColumnIndex(FRESH_CASE_QTY)));
//                data.setFresh_piece_qty(cursor.getString(cursor.getColumnIndex(FRESH_PIECE_QTY)));
//                data.setOpen_case_qty(cursor.getString(cursor.getColumnIndex(OPEN_CASE_QTY)));
//                data.setOpen_piece_qty(cursor.getString(cursor.getColumnIndex(OPEN_PIECE_QTY)));
//                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
//                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
//                data.setLoadin_case_qty(cursor.getString(cursor.getColumnIndex(LOADIN_CASE_QTY)));
//                data.setLoadin_piece_qty(cursor.getString(cursor.getColumnIndex(LOADIN_PIECE_QTY)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }

/*



    public static int IsItemExits(String itm_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        int isExits = 0;
        try {



            String selectQuery = "SELECT * FROM " + TABLE_LOAD_DETAILS + " WHERE " + ITM_ID + " = ?";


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


    public static ArrayList<LoadDetailsDataModel> getAllLoadDetailsFiltered(String Query) {

        ArrayList<LoadDetailsDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Load_Details a INNER JOIN tb_Route_Items b ON a.itm_id = b.prd_id WHERE " + Query;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadDetailsDataModel data = new LoadDetailsDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setSys_case_qty(cursor.getString(cursor.getColumnIndex(SYS_CASE_QTY)));
                data.setSys_piece_qty(cursor.getString(cursor.getColumnIndex(SYS_PIECE_QTY)));
                data.setFresh_case_qty(cursor.getString(cursor.getColumnIndex(FRESH_CASE_QTY)));
                data.setFresh_piece_qty(cursor.getString(cursor.getColumnIndex(FRESH_PIECE_QTY)));
                data.setOpen_case_qty(cursor.getString(cursor.getColumnIndex(OPEN_CASE_QTY)));
                data.setOpen_piece_qty(cursor.getString(cursor.getColumnIndex(OPEN_PIECE_QTY)));
                data.setAdj_case_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_piece_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setLoadin_case_qty(cursor.getString(cursor.getColumnIndex(LOADIN_CASE_QTY)));
                data.setLoadin_piece_qty(cursor.getString(cursor.getColumnIndex(LOADIN_PIECE_QTY)));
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
    /*
*/
}
