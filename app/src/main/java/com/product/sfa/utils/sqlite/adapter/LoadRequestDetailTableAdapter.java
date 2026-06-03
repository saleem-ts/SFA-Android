package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew.OffTakeSalesDetailDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadRequestDetailTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOADREQUEST_DETAIL = "tb_LoadRequest_Detail";

    //Columns
    private static final String ID = "id";
    private static final String HEADER_ID = "header_ID";
    private static final String ITEM_NAME = "item_name";
    private static final String ITEM_ID = "item_ID";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String TOTAL_QTY = "total_qty";
    private static final String HIGHER_UOM_ID = "higher_uom_id";
    private static final String LOWER_UOM_ID = "lower_uom_id";
    private static final String LOWER_UOM_UPC = "lower_uom_upc";
    private static final String HIGHER_UOM_UPC = "higher_uom_upc";
    private static final String HIGHER_UOM_NAME = "higher_uom_name";
    private static final String LOWER_UOM_NAME = "lower_uom_name";
    private static final String UPC = "upc";
    private static final String ARABIC_ITEM_NAME = "arabic_item_name";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String WEIGHING_ITEM = "weighing_item";

    //Create table query
    private static final String CREATE_LOADREQUEST_DETAIL_TABLE = "CREATE TABLE " + TABLE_LOADREQUEST_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADER_ID + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + ITEM_ID + " TEXT,"
            + CASE_QTY + " TEXT,"
            + PIECE_QTY + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + UPC + " TEXT,"
            + HIGHER_UOM_ID + " TEXT,"
            + LOWER_UOM_ID + " TEXT,"
            + HIGHER_UOM_UPC + " TEXT,"
            + LOWER_UOM_UPC + " TEXT,"
            + HIGHER_UOM_NAME + " TEXT,"
            + LOWER_UOM_NAME + " TEXT,"
            + ARABIC_ITEM_NAME + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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
        db.execSQL(CREATE_LOADREQUEST_DETAIL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADREQUEST_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOADREQUEST_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_LOADREQUEST_DETAIL);
    }

    public static void deleteStockItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOADREQUEST_DETAIL, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllLoadRequestDetail(LoadRequestDetailDataModel model, String headerId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(HEADER_ID, headerId);
            values.put(ITEM_NAME, model.getItemName());
            values.put(ITEM_ID, model.getItemId());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            if(model.getCaseQty().equals("")){
                values.put(CASE_QTY, "0");
            }
            else {
                values.put(CASE_QTY, model.getCaseQty());
            }
            if(model.getPieceQty().equals("")){
                values.put(PIECE_QTY, "0");
            }
            else {
                values.put(PIECE_QTY, model.getPieceQty());
            }
            values.put(HIGHER_UOM_ID, model.getSelectedHigherUom());
            values.put(LOWER_UOM_ID, model.getSelectedLowerUom());
            values.put(LOWER_UOM_UPC, model.getLowerUpc());
            values.put(HIGHER_UOM_UPC, model.getHigherUpc());
            values.put(HIGHER_UOM_NAME, model.gethUomName());
            values.put(LOWER_UOM_NAME, model.getlUomName());
//            int totalQty = (Integer.parseInt(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Integer.parseInt(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc()));
            double totalQty = ((Double.parseDouble(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Double.parseDouble(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                    + ((Double.parseDouble(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Double.parseDouble(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
            values.put(TOTAL_QTY, String.valueOf(totalQty));
            values.put(ARABIC_ITEM_NAME, model.getArabicItemName());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADREQUEST_DETAIL, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadRequestItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllLoadRequestDetail(SQLiteDatabase db, LoadRequestDetailDataModel model, String headerId) {
        int insertNo = 0;

            ContentValues values = new ContentValues();
            values.put(HEADER_ID, headerId);
            values.put(ITEM_NAME, model.getItemName());
            values.put(ITEM_ID, model.getItemId());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            if(model.getCaseQty().equals("")){
                values.put(CASE_QTY, "0");
            }
            else {
                values.put(CASE_QTY, model.getCaseQty());
            }
            if(model.getPieceQty().equals("")){
                values.put(PIECE_QTY, "0");
            }
            else {
                values.put(PIECE_QTY, model.getPieceQty());
            }
            values.put(HIGHER_UOM_ID, model.getSelectedHigherUom());
            values.put(LOWER_UOM_ID, model.getSelectedLowerUom());
            values.put(LOWER_UOM_UPC, model.getLowerUpc());
            values.put(HIGHER_UOM_UPC, model.getHigherUpc());
            values.put(HIGHER_UOM_NAME, model.gethUomName());
            values.put(LOWER_UOM_NAME, model.getlUomName());
            double totalQty = ((Double.parseDouble(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Double.parseDouble(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                    + ((Double.parseDouble(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Double.parseDouble(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
            values.put(TOTAL_QTY, String.valueOf(totalQty));
            values.put(ARABIC_ITEM_NAME, model.getArabicItemName());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADREQUEST_DETAIL, null, values);

        return insertNo;
    }

    public static int insertAllLoadRequestDetailNew(OffTakeSalesDetailDataModel model, String headerId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(HEADER_ID, headerId);
            values.put(ITEM_NAME, model.getItemName());
            values.put(ITEM_ID, model.getItemId());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            if(model.getCaseQty().equals("")){
                values.put(CASE_QTY, "0");
            }
            else {
                values.put(CASE_QTY, model.getCaseQty());
            }
            if(model.getPieceQty().equals("")){
                values.put(PIECE_QTY, "0");
            }
            else {
                values.put(PIECE_QTY, model.getPieceQty());
            }
            values.put(HIGHER_UOM_ID, model.getSelectedHigherUom());
            values.put(LOWER_UOM_ID, model.getSelectedLowerUom());
            values.put(LOWER_UOM_UPC, model.getLowerUpc());
            values.put(HIGHER_UOM_UPC, model.getHigherUpc());
            values.put(HIGHER_UOM_NAME, model.gethUomName());
            values.put(LOWER_UOM_NAME, model.getlUomName());
//            int totalQty = (Integer.parseInt(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Integer.parseInt(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc()));
            double totalQty = ((Double.parseDouble(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Double.parseDouble(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                    + ((Double.parseDouble(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Double.parseDouble(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
            values.put(TOTAL_QTY, String.valueOf(totalQty));
            values.put(ARABIC_ITEM_NAME, model.getArabicItemName());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_LOADREQUEST_DETAIL, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadRequestItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    @SuppressLint("Range")
    public static ArrayList<LoadRequestDetailDataModel> getNewItemDetails(String pkey) {

        ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_DETAIL + " WHERE " + HEADER_ID + " = ?";
        //      String selectQuery = "SELECT header_ID,item_name,item_ID,case_qty,piece_qty,upc,total_qty  FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex(ARABIC_ITEM_NAME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex(LOWER_UOM_NAME)));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_NAME)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OffTakeSalesDetailDataModel> getNewItemDetailsNew(String pkey) {

        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_DETAIL + " WHERE " + HEADER_ID + " = ?";
        //      String selectQuery = "SELECT header_ID,item_name,item_ID,case_qty,piece_qty,upc,total_qty  FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex(ARABIC_ITEM_NAME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex(LOWER_UOM_NAME)));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_NAME)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<LoadRequestDetailDataModel> getConfirmedItemDetails(String pkey) {

        ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_LoadRequest_Detail WHERE " + HEADER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OffTakeSalesDetailDataModel> getConfirmedItemDetailsNew(String pkey) {

        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_LoadRequest_Detail WHERE " + HEADER_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<LoadRequestDetailDataModel> getNewItemDetailsNew(String pkey,int count,String query)
         {
            ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_DETAIL + " WHERE " + HEADER_ID + " = ?";
        //      String selectQuery = "SELECT header_ID,item_name,item_ID,case_qty,piece_qty,upc,total_qty  FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?";
        //String selectQuery = "SELECT * FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write


//
//    String selectQuery = " select A.* from(SELECT a.header_ID,a.item_name AS item_name,a.item_ID as item_ID," +
//            "a.case_qty,a.piece_qty,a.upc,a.total_qty,b.prd_cat_id,b.prd_sct_id," +
//            "a.arabic_item_name,a.higher_uom_upc,a.lower_uom_upc,a.lower_uom_id,a.higher_uom_id" +
//            ",a.lower_uom_name,a.higher_uom_name,-1 as sort_id  FROM tb_LoadRequest_Detail a INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?  " + query2 +
//            " union " +
//            " select '0' as header_ID,a.prd_Name as item_name,a.prd_id as item_ID,'0' case_qty,'0' as piece_qty,'0' as upc" +
//            ",'0' as total_qty, a.prd_cat_id,a.prd_sct_id, " +
//            " a.prd_NameArabic as arabic_item_name,'0' as higher_uom_upc,'0' as lower_uom_upc,'0' as lower_uom_id," +
//            "'0' as higher_uom_id" +
//            ",'0' as lower_uom_name,'0' as higher_uom_name,a.sort_id FROM tb_Route_Items a where a.prd_id  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query1+")A " +
//            " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";
    String selectQuery = "  select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as case_qty," +
            " ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id," +
            " ifnull(ot.lower_uom_upc,a.lower_uom_upc) as lower_uom_upc,ifnull(ot.higher_uom_upc,a.higher_uom_upc) as higher_uom_upc,ifnull(ot.higher_uom_name,a.higher_uom_name) as higher_uom_name," +
            " ifnull(ot.lower_uom_name,a.lower_uom_name) as lower_uom_name,a.upc,a.total_qty, 0 as weighing_item,b.prd_cat_id," +
            " b.prd_sct_id,b.prd_brd_id,a.arabic_item_name," +
            " -1 as sort_id FROM tb_LoadRequest_Detail a " +
            " INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id " +
            " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID " +
            " WHERE a.header_ID = ? " + query +
            " union " +
            " select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
            " ifnull(ot.higher_uom_id,( "+
            " SELECT pru_uom_id " +
            " FROM tb_Route_Items_Sel_UOM " +
            " WHERE rop_prd_id = b.prd_id " +
            " ORDER BY pru_upc DESC "  +
            " LIMIT 1 " +
            " )) as higher_uom_id,ifnull(ot.lower_uom_id,( " +
            "  SELECT pru_uom_id " +
            " FROM tb_Route_Items_Sel_UOM " +
            " WHERE rop_prd_id = b.prd_id " +
            " AND pru_uom_id NOT IN " +
            " (SELECT pru_uom_id " +
            " FROM tb_Route_Items_Sel_UOM " +
            " WHERE rop_prd_id = b.prd_id " +
            " ORDER BY pru_upc DESC "+
            " LIMIT 1) " +
            " ORDER BY pru_upc ASC " +
            " LIMIT 1 " +
            " )) as lower_uom_id," +
            " ifnull(ot.lower_uom_upc,0) as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(ot.higher_uom_name,0) as higher_uom_name," +
            " ifnull(ot.lower_uom_name,0) as lower_uom_name,'0' as upc,'0' as total_qty, " +
            " b.weighing_item,b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as arabic_item_name,b.sort_id FROM tb_Route_Items b " +
            " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  " +
            " not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A  order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OffTakeSalesDetailDataModel> getNewItemDetailsNewofftake(String pkey,int count,String query)
    {
        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_DETAIL + " WHERE " + HEADER_ID + " = ?";
        //      String selectQuery = "SELECT header_ID,item_name,item_ID,case_qty,piece_qty,upc,total_qty  FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?";
        //String selectQuery = "SELECT * FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write


//
//    String selectQuery = " select A.* from(SELECT a.header_ID,a.item_name AS item_name,a.item_ID as item_ID," +
//            "a.case_qty,a.piece_qty,a.upc,a.total_qty,b.prd_cat_id,b.prd_sct_id," +
//            "a.arabic_item_name,a.higher_uom_upc,a.lower_uom_upc,a.lower_uom_id,a.higher_uom_id" +
//            ",a.lower_uom_name,a.higher_uom_name,-1 as sort_id  FROM tb_LoadRequest_Detail a INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?  " + query2 +
//            " union " +
//            " select '0' as header_ID,a.prd_Name as item_name,a.prd_id as item_ID,'0' case_qty,'0' as piece_qty,'0' as upc" +
//            ",'0' as total_qty, a.prd_cat_id,a.prd_sct_id, " +
//            " a.prd_NameArabic as arabic_item_name,'0' as higher_uom_upc,'0' as lower_uom_upc,'0' as lower_uom_id," +
//            "'0' as higher_uom_id" +
//            ",'0' as lower_uom_name,'0' as higher_uom_name,a.sort_id FROM tb_Route_Items a where a.prd_id  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query1+")A " +
//            " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";
        String selectQuery = "  select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as case_qty," +
                " ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id," +
                " ifnull(ot.lower_uom_upc,a.lower_uom_upc) as lower_uom_upc,ifnull(ot.higher_uom_upc,a.higher_uom_upc) as higher_uom_upc,ifnull(ot.higher_uom_name,a.higher_uom_name) as higher_uom_name," +
                " ifnull(ot.lower_uom_name,a.lower_uom_name) as lower_uom_name,a.upc,a.total_qty, 0 as weighing_item,b.prd_cat_id," +
                " b.prd_sct_id,b.prd_brd_id,a.arabic_item_name," +
                " -1 as sort_id FROM tb_LoadRequest_Detail a " +
                " INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id " +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID " +
                " WHERE a.header_ID = ? " + query +
                " union " +
                " select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
                " ifnull(ot.higher_uom_id,( "+
                " SELECT pru_uom_id " +
                " FROM tb_Route_Items_Sel_UOM " +
                " WHERE rop_prd_id = b.prd_id " +
                " ORDER BY pru_upc DESC "  +
                " LIMIT 1 " +
                " )) as higher_uom_id,ifnull(ot.lower_uom_id,( " +
                "  SELECT pru_uom_id " +
                " FROM tb_Route_Items_Sel_UOM " +
                " WHERE rop_prd_id = b.prd_id " +
                " AND pru_uom_id NOT IN " +
                " (SELECT pru_uom_id " +
                " FROM tb_Route_Items_Sel_UOM " +
                " WHERE rop_prd_id = b.prd_id " +
                " ORDER BY pru_upc DESC "+
                " LIMIT 1) " +
                " ORDER BY pru_upc ASC " +
                " LIMIT 1 " +
                " )) as lower_uom_id," +
                " ifnull(ot.lower_uom_upc,0) as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(ot.higher_uom_name,0) as higher_uom_name," +
                " ifnull(ot.lower_uom_name,0) as lower_uom_name,'0' as upc,'0' as total_qty, " +
                " b.weighing_item,b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as arabic_item_name,b.sort_id FROM tb_Route_Items b " +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  " +
                " not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A  order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteByID(String pkey) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_LOADREQUEST_DETAIL, HEADER_ID + " = ?", new String[]{pkey});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteByID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteByID(SQLiteDatabase db, String pkey) {
            db.delete(TABLE_LOADREQUEST_DETAIL, HEADER_ID + " = ?", new String[]{pkey});
    }
    public static ArrayList<LoadRequestDetailDataModel> getNewItemDetailsLoadReq(String pkey,int count,String query)
    {
        ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();

        String selectQuery = " SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock from(select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as \n" +
                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,\n" +
                "  a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as \n" +
                "  higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.weighing_item,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name, -1 as sort_id,ifnull(e.quantity,0) as quantity \n" +
                "  FROM tb_LoadRequest_Detail a  \n" +
                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID \n" +
                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                "  WHERE a.header_ID =  ? " + query +
                "  union \n" +
                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
                " RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,b.weighing_item,  b.prd_cat_id,\n" +
                "  b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A   order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OffTakeSalesDetailDataModel> getNewItemDetailsLoadReqNew(String pkey,int count,String query)
    {
        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();

        String selectQuery = " SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock from(select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as \n" +
                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,\n" +
                "  a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as \n" +
                "  higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.weighing_item,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name, -1 as sort_id,ifnull(e.quantity,0) as quantity \n" +
                "  FROM tb_LoadRequest_Detail a  \n" +
                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID \n" +
                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                "  WHERE a.header_ID =  ? " + query +
                "  union \n" +
                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
                " RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,b.weighing_item,  b.prd_cat_id,\n" +
                "  b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A   order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<LoadRequestDetailDataModel> getNewLoadRequestDraftData(String pkey, int count, String query)
    {
        ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock,total_qty/higher_uom_upc as h_total,total_qty%higher_uom_upc as l_total from (select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as\n" +
//                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,\n" +
//                "  ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,\n" +
//                "  RT1.h_pru_upc as higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
//                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name,\n" +
//                "  -1 as sort_id,ifnull(e.quantity,0) as quantity  FROM tb_LoadRequest_Detail a  \n" +
//                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id  \n" +
//                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID  \n" +
//                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
//                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= b.prd_id\n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
//                "  WHERE a.header_ID =? " + query +
//                "  union\n" +
//                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
//                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
//                "  RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
//                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,  b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as\n" +
//                "  arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b  \n" +
//                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
//                "  left outer join (  select max(cast(pru_upc as INTEGER)) as 'h_pru_upc', IU.id   as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= b.prd_id\n" +
//                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc',  IU.id as lid ,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
//                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
//                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

        String selectQuery = "SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock,total_qty/higher_uom_upc as h_total,total_qty%higher_uom_upc as l_total from (select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as\n" +
                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,\n" +
                "  ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,\n" +
                "  RT1.h_pru_upc as higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.weighing_item,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name,\n" +
                "  -1 as sort_id,ifnull(e.quantity,0) as quantity  FROM tb_LoadRequest_Detail a  \n" +
                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id  \n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID  \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price, " +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on " +
                " RT1.rop_prd_id= b.prd_id " +
                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as " +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id " +
                "  WHERE a.header_ID =? " + query +
                "  union\n" +
                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
                "  RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,b.weighing_item,  b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as\n" +
                "  arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b  \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price, " +
        " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on " +
        " RT1.rop_prd_id= b.prd_id " +
        " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as " +
        " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
        " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id " +
        "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";


        Log.d("select query",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setH_total_qty(cursor.getString(cursor.getColumnIndex("h_total")));
                data.setL_total_qty(cursor.getString(cursor.getColumnIndex("l_total")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<OffTakeSalesDetailDataModel> getNewLoadRequestDraftDataNew(String pkey, int count, String query)
    {
        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock,total_qty/higher_uom_upc as h_total,total_qty%higher_uom_upc as l_total from (select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as\n" +
//                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,\n" +
//                "  ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,\n" +
//                "  RT1.h_pru_upc as higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
//                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name,\n" +
//                "  -1 as sort_id,ifnull(e.quantity,0) as quantity  FROM tb_LoadRequest_Detail a  \n" +
//                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id  \n" +
//                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID  \n" +
//                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
//                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= b.prd_id\n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
//                "  WHERE a.header_ID =? " + query +
//                "  union\n" +
//                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
//                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
//                "  RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
//                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,  b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as\n" +
//                "  arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b  \n" +
//                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
//                "  left outer join (  select max(cast(pru_upc as INTEGER)) as 'h_pru_upc', IU.id   as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= b.prd_id\n" +
//                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc',  IU.id as lid ,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
//                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
//                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

        String selectQuery = "SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock,total_qty/higher_uom_upc as h_total,total_qty%higher_uom_upc as l_total from (select A.* from(SELECT a.header_ID,b.prd_code,b.prd_NameArabic,a.item_name AS item_name,a.item_ID as item_ID,ifnull(ot.case_qty,a.case_qty) as\n" +
                "  case_qty, ifnull(ot.piece_qty,a.piece_qty) as piece_qty,ifnull(ot.higher_uom_id,a.higher_uom_id) as higher_uom_id,\n" +
                "  ifnull(ot.lower_uom_id,a.lower_uom_id) as lower_uom_id, RT2.l_pru_upc as lower_uom_upc,\n" +
                "  RT1.h_pru_upc as higher_uom_upc,RT1.h_uom_name as higher_uom_name, \n" +
                "  RT2.l_uom_name as lower_uom_name,a.total_qty,b.weighing_item,b.prd_cat_id, b.prd_sct_id,b.prd_brd_id,a.arabic_item_name,\n" +
                "  -1 as sort_id,ifnull(e.quantity,0) as quantity  FROM tb_LoadRequest_Detail a  \n" +
                "  INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id  \n" +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.item_ID  \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price, " +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on " +
                " RT1.rop_prd_id= b.prd_id " +
                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as " +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id " +
                "  WHERE a.header_ID =? " + query +
                "  union\n" +
                "  select '0' as header_ID,b.prd_code,b.prd_NameArabic,b.prd_Name as item_name,b.prd_id as item_ID,\n" +
                "  ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty, \n" +
                "  RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,'0' as total_qty,b.weighing_item,  b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as\n" +
                "  arabic_item_name,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b  \n" +
                "  left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price, " +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on " +
                " RT1.rop_prd_id= b.prd_id " +
                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as " +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id " +
                "  LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = b.prd_id where b.prd_id  \n" +
                "  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query+")A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";


        Log.d("select query",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setArabicItemName(cursor.getString(cursor.getColumnIndex("arabic_item_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setCurrentLuom(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCurrentHuom(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setH_total_qty(cursor.getString(cursor.getColumnIndex("h_total")));
                data.setL_total_qty(cursor.getString(cursor.getColumnIndex("l_total")));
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

