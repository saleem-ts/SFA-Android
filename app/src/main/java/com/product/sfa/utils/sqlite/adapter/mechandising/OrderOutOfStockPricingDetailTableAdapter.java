package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingProductDataModel;

import java.util.ArrayList;

public class OrderOutOfStockPricingDetailTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL = "tb_Order_OOS_ItemPricing_detail";

    private static final String ID = "id";
    private static final String PRICING_HEADER_ID = "pricing_header_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_NAME = "prd_name";
    private static final String CUST_ID = "cust_id";
    private static final String PRD_CAT_ID = "prd_cat_ID";
    private static final String PRD_SCT_ID = "prd_sct_ID";
    private static final String PRD_LOC_NAME = "prd_loc_name";
    private static final String STOCK_TYPE = "stock_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_OUTOFSTOCK_ITEMPRICING_DETAIL = "CREATE TABLE " + TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRICING_HEADER_ID + " TEXT,"
            + CUST_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_CAT_ID + " TEXT,"
            + PRD_SCT_ID + " TEXT,"
            + PRD_LOC_NAME + " TEXT,"
            + STOCK_TYPE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT"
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
        Loggable.d(TAG, "CustomerProductsTableAdapter onCreate: ");
        db.execSQL(CREATE_OUTOFSTOCK_ITEMPRICING_DETAIL);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CustomerProductsTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllItemPricingProducts(ArrayList<ItemPricingProductDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL,PRD_ID + " = "+ model.get(0).getPrd_id(),null);
            for (int i = 0; i < model.size(); i++) {
                    ContentValues values = new ContentValues();
//                int itemId = IsItemExits(model.get(i).getPrd_id(),headerKey, db);
//                if (itemId == 0) {
                if(model.get(i).getStock_type().equals("In") || model.get(i).getStock_type().equals("Out")) {

                    values.put(TRANSACTION_ID, model.get(i).getTransaction_id());
                    values.put(CUST_ID, model.get(i).getCust_id());
                    values.put(PRD_ID, model.get(i).getPrd_id());
                    values.put(PRD_NAME, model.get(i).getPrd_name());
                    values.put(PRD_CODE, model.get(i).getPrd_code());
                    values.put(PRD_CAT_ID, model.get(i).getPrd_cat_ID());
                    values.put(PRD_SCT_ID, model.get(i).getPrd_sct_ID());
                    values.put(PRD_LOC_NAME, model.get(i).getPrd_loc_name());
                    values.put(STOCK_TYPE, model.get(i).getStock_type());
                    values.put(STATUS, "N");
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    db.insert(TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL, null, values);
                }

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllInventoryProducts exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static ArrayList<ItemPricingProductDataModel> getAllPricingProducts(String pKey) {

        ArrayList<ItemPricingProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL + " WHERE " + PRICING_HEADER_ID + " = ?" ;
//        String selectQuery = "SELECT a.id,a.prd_id,a.prd_name,a.prd_code,a.prd_loc_name,a.prd_cat_ID,a.prd_sct_ID,a.stock_type" +
//                " FROM tb_OOS_ItemPricing_detail a " +
//                "inner join tb_Customer_Products b on b.prd_id = a.prd_id where" +
//                " a.pricing_header_id = ? order by CAST(ifnull(b.sort_order,0) as INT)";
        String selectQuery = "SELECT * FROM tb_Order_OOS_ItemPricing_detail a " +
                "inner join tb_Route_Items b on b.prd_id = a.prd_id where" +
                " a.pricing_header_id = ? group by a.prd_id order by CAST(ifnull(b.sort_id,0) as INT)";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});
//        db.delete(TABLE_INVENTORY_PRODUCTS,null,
//               null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingProductDataModel data = new ItemPricingProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setPrd_cat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setStock_type(cursor.getString(cursor.getColumnIndex(STOCK_TYPE)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static void deleteOneRecord(String pkey) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL,ID + " = ?",
                new String[]{pkey});

        db.close();

    }

    public static  void deleteCollection(int headerId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL,PRICING_HEADER_ID + " = "+ headerId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deletebycustomerid(String cus_id){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL,CUST_ID + " = '"+ cus_id+"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ItemPricingProductDataModel> getAllPricingProductsHistory(String pKey) {

        ArrayList<ItemPricingProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_ITEMPRICING_DETAIL + " WHERE " + PRICING_HEADER_ID + " = ?" ;
//        String selectQuery = "SELECT a.id,a.prd_id,a.prd_name,a.prd_code,a.prd_loc_name,a.prd_cat_ID,a.prd_sct_ID,a.stock_type" +
//                " FROM tb_OOS_ItemPricing_detail a " +
//                "inner join tb_Customer_Products b on b.prd_id = a.prd_id where" +
//                " a.pricing_header_id = ? order by CAST(ifnull(b.sort_order,0) as INT)";
        String selectQuery = "SELECT * FROM tb_Order_OOS_ItemPricing_detail a " +
                "inner join tb_Route_Items b on b.prd_id = a.prd_id where" +
                " a.pricing_header_id = ? group by a.prd_id order by CAST(ifnull(b.sort_id,0) as INT)";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});
//        db.delete(TABLE_INVENTORY_PRODUCTS,null,
//               null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingProductDataModel data = new ItemPricingProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setPrd_cat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setStock_type(cursor.getString(cursor.getColumnIndex(STOCK_TYPE)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

}
