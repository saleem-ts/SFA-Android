package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockItemsCustomerListDataModel;
import com.product.sfa.merchandisingothers.outofstock.OutOfStockItemsListDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;

import java.util.ArrayList;

public class OuOfStockItemPricingHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_OUTOFSTOCK_ITEMPRICING_HEADER = "tb_OOS_ItemPricing_header";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String PRICING_NUMBER = "pricing_number";
    private static final String LOCATION_NAME = "location_name";
    private static final String BRAND_NAME = "brand_name";
    private static final String BRAND_ID = "brand_id";
    private static final String BRD_HEADER_ID = "brd_header_id";
    private static final String INL_ID = "inl_id";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String MODE = "mode";



    public static int getOutOfStockItemCount(){
        int count = 0;
//        String sumQuery = "Select count(Distinct prd_id) as OutofStockCount  from  tb_OOS_ItemPricing_header h"+
//                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
//                " where stock_type='Out' and prd_id not in(  " +
//                "Select Distinct prd_id as count1  from  tb_OOS_ItemPricing_header h " +
//                "                 inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id" +
//                "                where stock_type='In') ";
        String sumQuery = "Select count(Distinct prd_id) as OutofStockCount  from  tb_OOS_ItemPricing_header h"+
                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
                " where stock_type='Out'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("OutofStockCount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static ArrayList<OutOfStockItemsListDataModel> getOutOfStockItem() {

        ArrayList<OutOfStockItemsListDataModel> model = new ArrayList<>();
        String selectQuery = "Select distinct ci.prd_id,p.prd_name,p.prd_code,C.cat_name,SC.sct_name,B.brand_name " +
                "from tb_Customer_Items ci inner join tb_Route_Items p on ci.prd_id = p.prd_id" +
                " inner join tb_Category C on P.prd_cat_id = C.cat_id " +
        "inner join tb_Sub_Category SC on SC.sct_id = P.prd_sct_id " +
                "inner join tb_Brand B on B.brand_id = P.prd_brd_id "+
                " where ci.prd_id in(Select Distinct prd_id  from  tb_OOS_ItemPricing_header h"+
                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
                " where stock_type='Out') order by cast(ci.prd_id as Integer) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockItemsListDataModel data = new OutOfStockItemsListDataModel();
                data.setPCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCompany_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItem_Brand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setPCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setPSubCategory(cursor.getString(cursor.getColumnIndex("sct_name")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<OutOfStockItemsCustomerListDataModel> getOutOfStockItemCustomer(String prd_id) {

        ArrayList<OutOfStockItemsCustomerListDataModel> model = new ArrayList<>();
        String selectQuery = "Select distinct c.customer_code,c.customer_name,h.transaction_date,h.transaction_time   from  tb_OOS_ItemPricing_header h"+
                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
                " inner join tb_Customer c on c.customer_id=h.cus_id"+
                " where stock_type='Out' and d.prd_id="+ prd_id +"";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockItemsCustomerListDataModel data = new OutOfStockItemsCustomerListDataModel();
                data.setCustomerCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustomerName(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTime(cursor.getString(cursor.getColumnIndex("transaction_time")));



                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int getOutOfStockItemCustomerCount(String prd_id){
        int count = 0;
        String sumQuery = "Select count(distinct customer_code) as   OutofStockCount from tb_Customer where customer_id in(Select Distinct cus_id  from  tb_OOS_ItemPricing_header h"+
                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
                " where stock_type='Out' and d.prd_id="+ prd_id +")";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("OutofStockCount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getStockOutCount(){
        int count = 0;
        String sumQuery = "Select count(Distinct cus_id) as OutofStockCount  from  tb_OOS_ItemPricing_header h"+
        " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
        " where stock_type='Out'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("OutofStockCount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getnotdoneCount(){
        int count = 0;
        String sumQuery = "Select count(Distinct cus_id) as OutofStockCount from tb_Customer_visit_status " +
                "where ifnull(cus_end_status,'N')='Y' and cus_id not in(Select Distinct cus_id   from  tb_OOS_ItemPricing_header h"+
                " inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id "+
                " where stock_type in('Out','In'))";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("OutofStockCount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getStockCount(){
        int count = 0;
        String sumQuery = "Select count(Distinct cus_id) as StockCount  from  tb_OOS_ItemPricing_header h " +
                "              inner join tb_OOS_ItemPricing_detail d on d.pricing_header_id=h.id " +
                "                where stock_type='In' and cus_id not in(  " +
                "Select Distinct cus_id as count1  from  tb_OOS_ItemPricing_header a " +
                "                 inner join tb_OOS_ItemPricing_detail b on b.pricing_header_id=a.id" +
                "                where stock_type='Out' and a.cus_id = h.cus_id) ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("StockCount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static boolean IsOutofStockPricing(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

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
    //Create table query
    private static final String CREATE_OUTOFSTOCK_ITEMPRICING_HEADER = "CREATE TABLE " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT NOT NULL,"
            + PRICING_NUMBER + " TEXT ,"
            + LOCATION_NAME + " TEXT NOT NULL,"
            + BRAND_NAME + " TEXT NOT NULL,"
            + BRAND_ID + " TEXT NOT NULL,"
            + BRD_HEADER_ID + " TEXT ,"
            + INL_ID + " TEXT NOT NULL,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + MODE + " TEXT"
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

        db.execSQL(CREATE_OUTOFSTOCK_ITEMPRICING_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_OUTOFSTOCK_ITEMPRICING_HEADER);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertNewInventoryHeader(OutOfStockPricingHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsInventoryHeaderExits(model.getTransactionID(),model.getLocationName(),model.getBrandName(), db);
            if (tranid == 0) {

                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CUS_ID, model.getCusId());
                values.put(USR_ID, model.getUsrId());
                values.put(LOCATION_NAME, model.getLocationName());
                values.put(BRAND_NAME, model.getBrandName());
                values.put(BRAND_ID, model.getBrandId());
                values.put(BRD_HEADER_ID, model.getBrdHeaderId());
                values.put(INL_ID, model.getInlId());
            }
            else {

            }
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(MODE, model.getMode());

            if (tranid == 0) {
                pKey = (long) db.insert(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER, null, values);
                Log.d("tras",model.getTransactionID());
            } else {
                db.update(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER, values, TRANSACTION_ID + " = ?", new String[]{model.getTransactionID()});
                pKey= Long.parseLong(model.getTransactionID());
            }

            db.setTransactionSuccessful();
        } catch(Exception e){
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally{
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
//
//
//    public static long IsInventoryHeaderExits(String tranID, SQLiteDatabase db) {
//
//        long isTranExits = 0;
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE "  + BRAND_NAME + " = ? AND " + LOCATION_NAME + " = ? ";
//        // Open database for Read / Write;
//        // Open database for Read / Write
//        //   final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(LOCATION_NAME)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        //db.close();
//        return isTranExits;
//    }
    public static long IsInventoryHeaderExits(String tranID,String location,String brandName, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + LOCATION_NAME + " = ? AND " + BRAND_NAME + " = ? ";
        // Open database for Read / Write;
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID,location,brandName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }
    public static long GetPricingHeaderID(String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER+ " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }

    public static ArrayList<OutOfStockPricingHeaderDataModel> getAllItemCheckHeaderData(String brandId,String Transaction_id) {

        ArrayList<OutOfStockPricingHeaderDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
//        String selectQuery = "Select A.inl_id,b.prd_id,b.stock_type  from  tb_OOS_ItemPricing_header a"+
//                " inner join tb_OOS_ItemPricing_detail b on b.pricing_header_id=a.id "+
//                " where a.brand_id = ? ";

        String selectQuery="SELECT \n" +
                "    C.id AS header_id, \n" +
                "    C.inl_id, \n" +
                "    B.prd_id,\n" +
                "B.prd_code,\n" +
                "B.stock_type\n" +
                "FROM tb_OOS_header A\n" +
                "INNER JOIN tb_OOS_ItemPricing_header C ON C.transaction_id = A.transaction_id AND C.brand_id = A.brand_id \n" +
                "INNER JOIN tb_OOS_ItemPricing_detail B ON B.pricing_header_id = C.id \n" +
                "WHERE A.transaction_id =? AND A.brand_id = ? AND A.upload_status = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Transaction_id,brandId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockPricingHeaderDataModel data = new OutOfStockPricingHeaderDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setInlId(cursor.getString(cursor.getColumnIndex(INL_ID)));
                data.setPrdId(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setInlId(cursor.getString(cursor.getColumnIndex(INL_ID)));
                data.setStockType(cursor.getString(cursor.getColumnIndex("stock_type")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static float getPricingCount(String transactionId,String brandName,String cusId,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? AND " + LOCATION_NAME + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,accessPoint});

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
    public static int getAHPricingCount(String transactionId,String brandName,String cusId,String accessPoint) {
        int amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? AND " + LOCATION_NAME + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,accessPoint});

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
    public static float getPricingCountHistory(String transactionId,String cusId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + CUS_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,cusId});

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
    public static float getPricingCountTick(String transactionId,String brandName,String cusId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? " ;


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId});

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

    public static long deleteItem(String transactionId,String brandName,String cusId,String accessPoint) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER, TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ?AND " + LOCATION_NAME + " = ?",
                new String[]{transactionId, brandName, cusId,accessPoint});
        db.close();
        return row;
    }
    public static float getItemCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ? ";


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
//    public static float getPricingCount(String brandName,String cusId,String accessPoint) {
//        float amount = 0;
//
//        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
//                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? AND " + LOCATION_NAME + " = ?";
//
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,cusId,accessPoint});
//
//        if (cursor != null && cursor.getColumnCount() != 0) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return amount;
//
//
//    }
    public static ArrayList<OutOfStockPricingHeaderDataModel> getNotUploadData() {

        ArrayList<OutOfStockPricingHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockPricingHeaderDataModel data = new OutOfStockPricingHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setInventoryNumber(cursor.getString(cursor.getColumnIndex(PRICING_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static  void deleteInventory(int pKey){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER,TRANSACTION_ID + " = "+ pKey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "DeleteInventory exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
//    public static  void deleteCollection(int clrId){
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static  void deleteInventoryHeader(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatePricingNumber(long pkey,String pricingNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(PRICING_NUMBER,pricingNumber);
            db.update(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_OUTOFSTOCK_ITEMPRICING_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleId(String transID,String brandId,String cusId,String location) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " +  TRANSACTION_ID + " = ? AND " + BRAND_ID + " = ? AND " + CUS_ID + " = ? AND "  + LOCATION_NAME  + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,brandId,cusId,location});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }

    public static long IsInvoiceHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }
//    public static void updateInventoryRemarks(long pkey,String collectionNumber){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            db.update(TABLE_INVENTORY_HEADER,values,ID + " = "+ pkey,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateInventoryRemark exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }


    public static float getPricingCountForAhHome(String brandName,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE "  + BRAND_NAME + " = ?  AND " + LOCATION_NAME + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,accessPoint});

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

    public static float getPricingCountTickForAhHome(String brandName) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE "  + BRAND_NAME + " = ? " ;


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName});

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

    public static String getSingleIdForAhHome(String brandId,String location) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_HEADER + " WHERE "  + BRAND_ID + " = ?  AND "  + LOCATION_NAME  + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandId,location});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
}
