package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.ItemMappingArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;


public class CouponItemMappingTableAdapter {

    private static final String TAG = "DBCouponItemMappingTableAdapters";

    //Table Name
    private static final String TABLE_COUPON_ITEM_MAPPING = "tb_Coupon_Item_Mapping";
    //Columns
    private static final String ID = "id";
    //private static final String CPH_ID = "cph_id";
    private static final String CPM_ID = "cpm_id";
    private static final String ITEM_ID = "itemID";
    private static final String ITEM_CODE= "itemCode";
    private static final String ITEM_NAME = "itemName";
    private static final String ITEM_PRICE = "Prd_Price";
    private static final String QTY = "qty";


    //Create table query
    private static final String CREATE_COUPON_ITEM_MAPPING_TABLE = "CREATE TABLE " + TABLE_COUPON_ITEM_MAPPING
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
          //  + CPH_ID + " TEXT,"
            + CPM_ID + " TEXT,"
            + ITEM_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + ITEM_PRICE + " TEXT"
          //  + QTY + " INTERGER,"
          //  + "UNIQUE("+ITEM_ID+")"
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
        db.execSQL(CREATE_COUPON_ITEM_MAPPING_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_ITEM_MAPPING);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_ITEM_MAPPING + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COUPON_ITEM_MAPPING);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_ITEM_MAPPING,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllCouponMapping(ArrayList<ItemMappingArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItm_id(),model.get(i).getCpm_ID(), db);

                if (itmid == 0) {

                    values.put(CPM_ID, model.get(i).getCpm_ID());
                    values.put(ITEM_ID, model.get(i).getItm_id());
                    values.put(ITEM_CODE, model.get(i).getItm_Code());
                    values.put(ITEM_NAME, model.get(i).getItm_Name());
                    values.put(ITEM_PRICE, model.get(i).getItm_Price());
                    insertNo = (int) db.insert(TABLE_COUPON_ITEM_MAPPING, null, values);
                } else {

                   // int qty = Integer.parseInt(model.get(i).getQty());
                   // db.execSQL("UPDATE " + TABLE_COUPON_ITEM_MAPPING + " SET QUANTITY = QUANTITY+ " + qty + "  WHERE ITM_ID = '" + model.get(i).getItem_ID() + "'");
                }
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int IsStockItemExits(String itmId,String cpmid, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_COUPON_ITEM_MAPPING + " WHERE " + ITEM_ID + " = ?" +
                " AND " + CPM_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,cpmid});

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
    public static String getItemPriceFromID(String itemID) {
        String price = "";
        String selectQuery = "SELECT " + ITEM_PRICE + " FROM " + TABLE_COUPON_ITEM_MAPPING + " WHERE " + ITEM_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemID});
        if (cursor != null) {
            cursor.moveToFirst();
            price = cursor.getString(cursor.getColumnIndex(ITEM_PRICE));
            cursor.close();
        }
        db.close();
        return price;
    }

    // after clearing app cache and start day
    public static int insertCouponItemMapping(ArrayList<ItemMappingArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItm_id(),model.get(i).getCpm_ID(), db);

                if (itmid == 0) {

                    values.put(CPM_ID, model.get(i).getCpm_ID());
                    values.put(ITEM_ID, model.get(i).getItm_id());
                    values.put(ITEM_CODE, model.get(i).getItm_Code());
                    values.put(ITEM_NAME, model.get(i).getItm_Name());
                    values.put(ITEM_PRICE, model.get(i).getItm_Price());
                    insertNo = (int) db.insert(TABLE_COUPON_ITEM_MAPPING, null, values);
                } else {

                    // int qty = Integer.parseInt(model.get(i).getQty());
                    // db.execSQL("UPDATE " + TABLE_COUPON_ITEM_MAPPING + " SET QUANTITY = QUANTITY+ " + qty + "  WHERE ITM_ID = '" + model.get(i).getItem_ID() + "'");
                }
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }






}
