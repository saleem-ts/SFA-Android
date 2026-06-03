package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.inventory.selectitem.ProductPriceModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;

import java.util.ArrayList;

public class ItemPricingTableAdapter {

    private static final String TAG = "ItemPricingTableAdapter";

    //Table Name
    private static final String TABLE_ITEM_PRICING = "tb_ITEM_PRICING";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_NAME = "prd_name";
    private static final String PRD_CODE = "prd_code";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_id";
    private static final String PRD_CAT_ID = "cat_ID";
    private static final String PRD_SCT_ID = "sct_ID";
    private static final String PRD_BRD_ID = "brd_ID";
    private static final String PRD_UOM_ID = "uom_ID";
    private static final String SELL_PRICE = "sell_price";
    private static final String RETAIL_PRICE = "retail_price";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_ITEM_PRICING_TABLE = "CREATE TABLE " + TABLE_ITEM_PRICING
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT NOT NULL,"
            + PRD_NAME + " TEXT NOT NULL,"
            + PRD_CODE + " TEXT NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + PRD_CAT_ID + " TEXT NOT NULL,"
            + PRD_SCT_ID + " TEXT NOT NULL,"
            + PRD_BRD_ID + " TEXT NOT NULL,"
            + PRD_UOM_ID + " TEXT NOT NULL,"
            + SELL_PRICE + " TEXT NOT NULL,"
            + RETAIL_PRICE + " TEXT NOT NULL,"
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



    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ITEM_PRICING + " WHERE " + TRANSACTION_ID + " = ?";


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


    public static void onCreate(SQLiteDatabase db) {
        Loggable.d(TAG, " onCreate: ");
        db.execSQL(CREATE_ITEM_PRICING_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEM_PRICING);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ITEM_PRICING + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertItemPricing(ArrayList<ItemPricingModel> data, String transId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_ITEM_PRICING,PRD_ID + " = ? "  + "AND " + TRANSACTION_ID + " = ? ",
                    new String[]{data.get(0).getPrd_ID(),transId});
            for (int i = 0; i < data.size(); i++) {
                if (!((data.get(i).getRetailPrice().equals("0")))) {
                    ContentValues values = new ContentValues();
                    values.put(PRD_ID, data.get(i).getPrd_ID());
                    values.put(PRD_NAME, data.get(i).getPrd_Name());
                    values.put(TRANSACTION_ID, data.get(i).getTransaction_ID());
                    values.put(CUS_ID, data.get(i).getCusID());
                    values.put(PRD_CAT_ID, data.get(i).getCat_ID());
                    values.put(PRD_SCT_ID, data.get(i).getSct_ID());
                    values.put(PRD_BRD_ID, data.get(i).getBrandID());
                    values.put(PRD_UOM_ID, data.get(i).getUom_ID());
                    values.put(SELL_PRICE, data.get(i).getSellPrice());
                    values.put(RETAIL_PRICE, data.get(i).getRetailPrice());
                    values.put(PRD_CODE, data.get(i).getPrd_code());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(STATUS, "N");
                    db.insert(TABLE_ITEM_PRICING, null, values);
                }
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, " exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean IsItemPricing(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_ITEM_PRICING + " WHERE " + TRANSACTION_ID + " = ?";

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

    public static ArrayList<ItemPricingModel> getAllCustomerProducts() {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));

                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return itemPricingList;
    }

    public static ArrayList<ItemPricingModel> getAllCustomerProducts(String cusID, String transactionID) {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + CUS_ID + " = ? AND "
//                + TRANSACTION_ID + " = ? order by ";
//        String selectQuery = "SELECT * FROM tb_ITEM_PRICING a " +
//                "inner join tb_Customer_Items b on b.prd_id = a.prd_id " +
//                "inner join tb_Route_items rt on a.prd_id=rt.prd_id where" +
//                " a.cus_id = ? and transaction_id = ? order by CAST(ifnull(rt.sort_id,0) as INT)";
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + CUS_ID + " = ? and " + TRANSACTION_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));


                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return itemPricingList;
    }

    public static ArrayList<ItemPricingModel> getAllCustomerProducts(String cusID, String transactionID, String itemID) {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + CUS_ID + " = ? AND "
                + TRANSACTION_ID + " = ? AND " + PRD_ID + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, transactionID, itemID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));

                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return itemPricingList;
    }

    public static ArrayList<ItemPricingModel> getAllCustomerProductsNotSyncedData(String status) {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + STATUS + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));

                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return itemPricingList;
    }

    public static ArrayList<ItemPricingModel> getAllCustomerProductsNotSyncedData(String status, String transactionID) {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + STATUS + " = ? AND "
                + TRANSACTION_ID + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status, transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));

                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return itemPricingList;
    }

    public static long updateItemPricingEntryStatus(String id, String status) {
        long row = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        row = db.update(
                TABLE_ITEM_PRICING,
                values,
                STATUS + " = ? ",
                new String[]{"N"}
        );
        db.close();
        return row;
    }

    public static long removeItemPricingWithID(String id) {

        long row = 0;
        final SQLiteDatabase db = open();
        row = db.delete(TABLE_ITEM_PRICING, ID + " = ?", new String[]{id});
        db.close();
        return row;
    }

    public static long deleteRowAlreadyExits(String cusID, String transactionID, String itemID,String uomId) {

        long row = 0;
        final SQLiteDatabase db = open();
        row = db.delete(TABLE_ITEM_PRICING, CUS_ID + " = ? AND "
                + TRANSACTION_ID + " = ? AND " + PRD_ID + " = ? AND " + PRD_UOM_ID + " = ? ", new String[]{cusID,transactionID,itemID,uomId});
        db.close();
        return row;
    }

    public static void deleteRows() {
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE " + TABLE_ITEM_PRICING);
        db.execSQL(CREATE_ITEM_PRICING_TABLE);
        db.close();
    }


    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<ItemPricingModel> getAllCustomerProductsForAhHome() {

        ArrayList<ItemPricingModel> itemPricingList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + CUS_ID + " = ? AND "
//                + TRANSACTION_ID + " = ? order by ";
//        String selectQuery = "SELECT * FROM tb_ITEM_PRICING a " +
//                "inner join tb_Customer_Items b on b.prd_id = a.prd_id " +
//                "inner join tb_Route_items rt on a.prd_id=rt.prd_id where" +
//                " a.cus_id = ? and transaction_id = ? order by CAST(ifnull(rt.sort_id,0) as INT)";
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemPricingModel data = new ItemPricingModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_ID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSellPrice(cursor.getString(cursor.getColumnIndex(SELL_PRICE)));
                data.setRetailPrice(cursor.getString(cursor.getColumnIndex(RETAIL_PRICE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setUom_ID(cursor.getString(cursor.getColumnIndex(PRD_UOM_ID)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));


                itemPricingList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return itemPricingList;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static boolean CheckIsDataAlreadyInDBorNotForAhHome(String transaction_id) {

        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " WHERE " + TRANSACTION_ID +
                " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static ArrayList<ProductPriceModel> getItemData() {

        ArrayList<ProductPriceModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_PRICING + " GROUP BY  " + TRANSACTION_ID + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductPriceModel data = new ProductPriceModel();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCustomerID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
