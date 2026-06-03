package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew.OffTakeSalesDetailDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousLoadRequestDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class TempOffTakeSalesDetailTableAdapter {
        private static final String TAG = "DBLoadHeaderAdapters";

        //Table Name
        private static final String TABLE_TEMP_LOADREQUEST_DETAIL = "tb_temp_OffTakeSales_Detail";

        //Columns
        private static final String ID = "id";
        private static final String HEADER_ID = "header_ID";
        private static final String TRANSACTION_ID = "transaction_ID";
        private static final String UPLOAD_STATUS = "upload_status";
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
        private static final String CURRENT_HQTY = "current_h_qty";
        private static final String CURRENT_LQTY = "current_l_qty";
        private static final String CURRENT_HUPC = "current_h_upc";
        private static final String CURRENT_LUPC = "current_l_upc";
        private static final String ARABIC_ITEM_NAME = "arabic_item_name";
        private static final String CREATED_DATE_TIME = "created_date_time";
        private static final String CREATED_DATE = "created_date";
        private static final String CREATED_BY = "created_by";
        private static final String MODIFIED_DATE = "modified_date";
        private static final String MODIFIED_BY = "modified_by";
        private static final String WEIGHING_ITEM = "weighing_item";

        //Create table query
        private static final String CREATE_TEMP_LOADREQUEST_DETAIL_TABLE = "CREATE TABLE " + TABLE_TEMP_LOADREQUEST_DETAIL
                + "("
                + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + HEADER_ID + " TEXT,"
                + TRANSACTION_ID + " TEXT,"
                + UPLOAD_STATUS + " TEXT,"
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
                + CURRENT_HQTY + " TEXT,"
                + CURRENT_LQTY + " TEXT,"
                + CURRENT_HUPC+ " TEXT,"
                + CURRENT_LUPC+ " TEXT,"
                + ARABIC_ITEM_NAME + " TEXT,"
                + CREATED_DATE_TIME + " TEXT,"
                + CREATED_DATE + " TEXT,"
                + CREATED_BY + " TEXT,"
                + WEIGHING_ITEM+ " TEXT,"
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
            db.execSQL(CREATE_TEMP_LOADREQUEST_DETAIL_TABLE);
        }

        public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOADREQUEST_DETAIL);
            onCreate(db);
        }

        private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
            db.execSQL("ALTER TABLE " + TABLE_TEMP_LOADREQUEST_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
        }

        public static void deleteTableData(SQLiteDatabase db) {
            db.execSQL("delete from " + TABLE_TEMP_LOADREQUEST_DETAIL);
        }

        public static void deleteStockItemsData() {

            final SQLiteDatabase db = open();
            db.beginTransaction();

            try {
                db.delete(TABLE_TEMP_LOADREQUEST_DETAIL, null, null);
                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
            } finally {
                db.endTransaction();
            }
            db.close();
        }


        public static int insertAllLoadRequestDetail(LoadRequestDetailDataModel model) {
            int insertNo = 0;
            final SQLiteDatabase db = open();
            db.beginTransaction();
            try {
                db.execSQL("delete from "+ TABLE_TEMP_LOADREQUEST_DETAIL +" where item_ID = "+model.getItemId());
                ContentValues values = new ContentValues();
                values.put(HEADER_ID, "");
                values.put(TRANSACTION_ID,  model.getTransaction_id());
                values.put(UPLOAD_STATUS, "N");
                values.put(ITEM_NAME, model.getItemName());
                values.put(ITEM_ID, model.getItemId());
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
                values.put(HIGHER_UOM_NAME, model.getHuomName());
                values.put(LOWER_UOM_NAME, model.getLuomName());
                values.put(CURRENT_HQTY, model.getCurrentHqty());
                values.put(CURRENT_LQTY ,model.getCurrentLqty());
                values.put(CURRENT_HUPC ,model.getCurrentHupc());
                values.put(CURRENT_LUPC ,model.getCurrentLupc());
//            int totalQty = (Integer.parseInt(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Integer.parseInt(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc()));
                double totalQty = ((Double.parseDouble(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Double.parseDouble(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                        + ((Double.parseDouble(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Double.parseDouble(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
                values.put(TOTAL_QTY, String.valueOf(totalQty));
                values.put(ARABIC_ITEM_NAME, model.getArabicItemName());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(WEIGHING_ITEM, model.getWeighingItem());
                insertNo = (int) db.insert(TABLE_TEMP_LOADREQUEST_DETAIL, null, values);

                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "insertAllLoadRequestItems exception : " + e.getMessage());
            } finally {
                db.endTransaction();
            }
            db.close();
            return insertNo;
        }
    public static int insertAllLoadRequestDetailofftake(OffTakeSalesDetailDataModel model,String transactionid) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.execSQL("delete from "+ TABLE_TEMP_LOADREQUEST_DETAIL +" where item_ID = "+model.getItemId());
            ContentValues values = new ContentValues();
            values.put(HEADER_ID, "");
            values.put(TRANSACTION_ID,  transactionid);
            values.put(UPLOAD_STATUS, "N");
            values.put(ITEM_NAME, model.getItemName());
            values.put(ITEM_ID, model.getItemId());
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
            values.put(HIGHER_UOM_NAME, model.gethUomName());//model.getHuomName());
            values.put(LOWER_UOM_NAME, model.getlUomName());//model.getLuomName());
            values.put(CURRENT_HQTY, model.getCurrentHqty());
            values.put(CURRENT_LQTY ,model.getCurrentLqty());
            values.put(CURRENT_HUPC ,model.getCurrentHupc());
            values.put(CURRENT_LUPC ,model.getCurrentLupc());
//            int totalQty = (Integer.parseInt(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Integer.parseInt(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc()));
            if(model.getWeighingItem().equals("Y")) {
                double totalQty = ((Double.parseDouble(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Double.parseDouble(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                        + ((Double.parseDouble(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Double.parseDouble(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
                values.put(TOTAL_QTY, String.valueOf(totalQty));
            }
            else
            {
                int totalQty = ((Integer.parseInt(model.getCaseQty()) * Integer.parseInt(model.getHigherUpc())) + (Integer.parseInt(model.getPieceQty()) * Integer.parseInt(model.getLowerUpc())))
                        + ((Integer.parseInt(model.getCurrentHqty()) * Integer.parseInt(model.getCurrentHupc())) + (Integer.parseInt(model.getCurrentLqty()) * Integer.parseInt(model.getCurrentLupc())));
                values.put(TOTAL_QTY, String.valueOf(totalQty));

            }

            values.put(ARABIC_ITEM_NAME, model.getArabicItemName());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            insertNo = (int) db.insert(TABLE_TEMP_LOADREQUEST_DETAIL, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadRequestItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllLoadRequestDetailNew(ArrayList<PreviousLoadRequestDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                db.execSQL("delete from "+ TABLE_TEMP_LOADREQUEST_DETAIL +" where item_ID = "+model.get(i).getPrdId());

                ContentValues values = new ContentValues();
                values.put(HEADER_ID, "");
                values.put(TRANSACTION_ID,  model.get(i).getTransaction_id());
                values.put(UPLOAD_STATUS, "N");
                values.put(ITEM_NAME, model.get(i).getPrdName());
                values.put(ITEM_ID, model.get(i).getPrdId());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(CASE_QTY, model.get(i).getCaseQty());
                values.put(PIECE_QTY, model.get(i).getPieceQty());
                values.put(HIGHER_UOM_ID, model.get(i).getH_uom_id());
                values.put(LOWER_UOM_ID, model.get(i).getL_uom_id());
                values.put(LOWER_UOM_UPC, model.get(i).getLowerUpc());
                values.put(HIGHER_UOM_UPC, model.get(i).getHigherUpc());
                values.put(HIGHER_UOM_NAME, "");
                values.put(LOWER_UOM_NAME, "");
                if(model.get(i).getWeighingItem().equals("Y")) {
                    double totalQty = ((Double.parseDouble(model.get(i).getCaseQty()) * Integer.parseInt(model.get(i).getHigherUpc())) + (Double.parseDouble(model.get(i).getPieceQty()) * Integer.parseInt(model.get(i).getLowerUpc())));
                    values.put(TOTAL_QTY, String.valueOf(totalQty));
                }
                else
                {
                    int totalQty = ((Integer.parseInt(model.get(i).getCaseQty()) * Integer.parseInt(model.get(i).getHigherUpc())) + (Integer.parseInt(model.get(i).getPieceQty()) * Integer.parseInt(model.get(i).getLowerUpc())));
                    values.put(TOTAL_QTY, String.valueOf(totalQty));

                }

                values.put(ARABIC_ITEM_NAME, "");
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMP_LOADREQUEST_DETAIL, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadRequestItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }


    @SuppressLint("Range")
    public static ArrayList<LoadRequestDetailDataModel> getNewItemDetails(String query) {

            ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
            String selectQuery ="";
            // Select All Query
            if (query.equals("")) {
                 selectQuery = " SELECT b.item_ID,a.prd_name,a.prd_code,b.case_qty,b.piece_qty,b.lower_uom_id,b.higher_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,a.prd_brd_id FROM tb_temp_OffTakeSales_Detail b INNER JOIN tb_Route_Items a ON b.item_ID = a.prd_id WHERE (b.piece_qty <> 0 OR b.case_qty <> 0) order by CAST(ifnull(a.sort_id,0) as INT)";
            }else {
                selectQuery = " SELECT b.item_ID,a.prd_name,a.prd_code,b.case_qty,b.piece_qty,b.lower_uom_id,b.higher_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,a.prd_brd_id FROM tb_temp_OffTakeSales_Detail b INNER JOIN tb_Route_Items a ON b.item_ID = a.prd_id where (b.piece_qty <> 0 OR b.case_qty <> 0) and "+query+" order by CAST(ifnull(a.sort_id,0) as INT)";
            }
            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, null);

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                    data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                    data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                    data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                    data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                    data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                    data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                    data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                    data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                    data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
//                    data.setArabicItemName(cursor.getString(cursor.getColumnIndex(ARABIC_ITEM_NAME)));

                    model.add(data);
                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return model;
        }
        @SuppressLint("Range")
        public static ArrayList<LoadRequestDetailDataModel> getNewItemDetailsNew(String pkey, int count, String query1, String query2)


        {
            ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
            // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_LOADREQUEST_DETAIL + " WHERE " + HEADER_ID + " = ?";
            //      String selectQuery = "SELECT header_ID,item_name,item_ID,case_qty,piece_qty,upc,total_qty  FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?";
            //String selectQuery = "SELECT * FROM tb_LoadRequest_Detail a INNER JOIN tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
            // Open database for Read / Write


//        String selectQuery = " select A.* from(SELECT a.header_ID,a.item_name AS item_name,a.item_ID as item_ID," +
//                "a.case_qty,a.piece_qty,a.upc,a.total_qty,b.prd_cat_id,b.prd_sct_id," +
//                "a.arabic_item_name,a.higher_uom_upc,a.lower_uom_upc,a.lower_uom_id,a.higher_uom_id" +
//                ",a.lower_uom_name,a.higher_uom_name,-1 as sort_id  FROM tb_LoadRequest_Detail a INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?  " + query2 +
//                " union " +
//                " select '0' as header_ID,a.prd_Name as item_name,a.prd_id as item_ID,'0' case_qty,'0' as piece_qty,'0' as upc" +
//                ",'0' as total_qty, a.prd_cat_id,a.prd_sct_id, " +
//                " a.prd_NameArabic as arabic_item_name,'0' as higher_uom_upc,'0' as lower_uom_upc,'0' as lower_uom_id," +
//                "'0' as higher_uom_id" +
//                ",'0' as lower_uom_name,'0' as higher_uom_name,a.sort_id FROM tb_Route_Items a "+query1+")A " +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";
            String selectQuery = " select A.* from(SELECT a.header_ID,a.item_name AS item_name,a.item_ID as item_ID," +
                    "a.case_qty,a.piece_qty,a.upc,a.total_qty,b.prd_cat_id,b.prd_sct_id," +
                    "a.arabic_item_name,a.higher_uom_upc,a.lower_uom_upc,a.lower_uom_id,a.higher_uom_id" +
                    ",a.lower_uom_name,a.higher_uom_name,-1 as sort_id  FROM tb_LoadRequest_Detail a INNER JOIN  tb_Route_Items b ON a.item_ID=b.prd_id WHERE " + HEADER_ID + " = ?  " + query2 +
                    " union " +
                    " select '0' as header_ID,a.prd_Name as item_name,a.prd_id as item_ID,'0' case_qty,'0' as piece_qty,'0' as upc" +
                    ",'0' as total_qty, a.prd_cat_id,a.prd_sct_id, " +
                    " a.prd_NameArabic as arabic_item_name,'0' as higher_uom_upc,'0' as lower_uom_upc,'0' as lower_uom_id," +
                    "'0' as higher_uom_id" +
                    ",'0' as lower_uom_name,'0' as higher_uom_name,a.sort_id FROM tb_Route_Items a where a.prd_id  not in(select item_ID from tb_LoadRequest_Detail where header_ID='"+pkey+"' ) "+query1+")A " +
                    " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";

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
                db.delete(TABLE_TEMP_LOADREQUEST_DETAIL, HEADER_ID + " = ?", new String[]{pkey});
                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "deleteByID exception : " + e.getMessage());
            } finally {
                db.endTransaction();
            }
            db.close();
        }
    @SuppressLint("Range")
    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOADREQUEST_DETAIL+ " WHERE " + ITEM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static  void deleteTempLoadReqTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_LOADREQUEST_DETAIL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<LoadRequestDetailDataModel> getNewLoadReqDetailsToSave() {

        ArrayList<LoadRequestDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_OffTakeSales_Detail";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadRequestDetailDataModel data = new LoadRequestDetailDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setCurrentHqty("0");
                data.setCurrentHupc("0");
                data.setCurrentLqty("0");
                data.setCurrentLupc("0");
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    @SuppressLint("Range")
    public static ArrayList<OffTakeSalesDetailDataModel> getNewLoadReqDetailsToSaveNew() {

        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_OffTakeSales_Detail";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setItemName(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(HIGHER_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(LOWER_UOM_UPC)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setCurrentHqty("0");
                data.setCurrentHupc("0");
                data.setCurrentLqty("0");
                data.setCurrentLupc("0");
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<OffTakeSalesDetailDataModel> getNotUploadData() {

        ArrayList<OffTakeSalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT distinct transaction_ID FROM tb_temp_OffTakeSales_Detail where upload_status='N'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OffTakeSalesDetailDataModel data = new OffTakeSalesDetailDataModel();
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex("transaction_ID")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;

    }
    public static void updateUploadStatus(String pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_TEMP_LOADREQUEST_DETAIL, values, TRANSACTION_ID + " = '" + pkey+"'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateUploadStatus() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_TEMP_LOADREQUEST_DETAIL, values, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}
