package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;

import java.util.ArrayList;

public class SpecialPricerRequestTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_SPECIAL_PRICE_REQUEST = "tb_special_price_request";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_NAME = "prd_mame";

    private static final String HIGHER_UOM_ID = "higher_uom_id";
    private static final String STD_HIGHER_PRICE = "std_Higher_Price";
    private static final String SPCL_HIGHER_PRICE = "spcl_Higher_Price";
    private static final String REQ_HIGHER_PRICE = "req_Higher_Price";

    private static final String LOWER_UOM_ID = "lower_uom_id";
    private static final String STD_LOWER_PRICE = "std_lower_Price";
    private static final String SPCL_LOWER_PRICE = "spcl_lower_Price";
    private static final String REQ_LOWER_PRICE = "req_lower_Price";

    private static final String RSN_ID = "rsn_id";
    private static final String RSN_NAME = "rsn_Name";

    private static final String REMARK = "remark";
    private static final String CUS_ID = "cus_id";

    private static final String IS_ADDED = "is_added";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    //Create table query
    private static final String CREATE_ITEM_AVAILABILITY_TABLE = "CREATE TABLE " + TABLE_SPECIAL_PRICE_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + PRD_ID + " TEXT NOT NULL,"
            + PRD_NAME + " TEXT ,"
            + HIGHER_UOM_ID + " TEXT ,"
            + STD_HIGHER_PRICE + " TEXT ,"
            + SPCL_HIGHER_PRICE + " TEXT ,"
            + REQ_HIGHER_PRICE + " TEXT ,"
            + LOWER_UOM_ID + " TEXT ,"
            + STD_LOWER_PRICE + " TEXT ,"
            + SPCL_LOWER_PRICE + " TEXT ,"
            + REQ_LOWER_PRICE + " TEXT ,"
            + RSN_ID + " TEXT ,"
            + RSN_NAME + " TEXT,"
            + REMARK + " TEXT ,"
            + CUS_ID + " TEXT NOT NULL,"
            + IS_ADDED + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_ITEM_AVAILABILITY_TABLE);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SPECIAL_PRICE_REQUEST);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SPECIAL_PRICE_REQUEST);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SPECIAL_PRICE_REQUEST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllData(ItemAvailabilityDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IS_ADDED, model.getIs_available());
            values.put(RSN_ID, model.getRsn_id());
            values.put(TRANSACTION_ID,model.getTransaction_id());
            values.put(PRD_ID,model.getPrd_id());
            values.put(RSN_NAME,model.getRsn_Name());
            values.put(REMARK,model.getRemark());
            values.put(CUS_ID,model.getCus_id());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_SPECIAL_PRICE_REQUEST, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllItemAvailability exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getReasonId(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SPECIAL_PRICE_REQUEST   +" WHERE " + PRD_ID + " = ?"
                ;
        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(RSN_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static void deleteByPrdID(String prdID) {
        SQLiteDatabase db = open();
        try {
            db.delete(TABLE_SPECIAL_PRICE_REQUEST, PRD_ID + " = ?", new String[]{prdID});
        } finally {
            db.close();
        }
    }

    public static String getRemark(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SPECIAL_PRICE_REQUEST   +" WHERE " + PRD_ID + " = ?"
                ;
        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(REMARK));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

//    public static long insertPriceChange(ArrayList<PriceChangeDataModel> data, String Reason, String Remark, String itemId, String customer_id, String transaction_id) {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        long row = 0;
//        try {
//            for (int i = 0; i < data.size(); i++) {
//                double updatePrice = Double.parseDouble(data.get(i).getUpdatePrice().trim());
//
//// Skip if price is 0 or negative
//                if (updatePrice <= 0) {
//                    continue;
//                }
//                double normalizedPrice = updatePrice % 1 == 0 ? (long) updatePrice : updatePrice;
//                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_SPECIAL_PRICE_REQUEST +" where prd_id = "+ itemId + " and higher_uom_id = "+data.get(i).getUomId());
//                values.put(PRD_ID, itemId);
//                values.put(HIGHER_UOM_ID, data.get(i).getUomId());
//                values.put(REQ_HIGHER_PRICE, normalizedPrice);
//                values.put(REMARK, Remark);
//                values.put(RSN_ID, Reason);
//                values.put(CUS_ID, customer_id);
//                values.put(TRANSACTION_ID, transaction_id);
//                values.put(IS_ADDED, "Y");
//
//
//                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                row = db.insert(TABLE_SPECIAL_PRICE_REQUEST, null, values);
//            }
//
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "Insert exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//        return row;
//    }


    public static long insertPriceChange(ArrayList<PriceChangeDataModel> data, String Reason, String Remark, String itemId, String customer_id, String transaction_id, String autoallocate) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;

        try {
            for (int i = 0; i < data.size(); i++) {
                String priceStr = data.get(i).getUpdatePrice().trim();

                double updatePrice;
                try {
                    updatePrice = Double.parseDouble(priceStr);
                } catch (NumberFormatException e) {
                    Loggable.d(TAG, "Invalid price format: " + priceStr);
                    continue; // Skip invalid price values
                }

                // Skip if price is 0 or negative
                if (updatePrice <= 0) {
                    continue;
                }

                // Normalize price: Convert "05" → "5", but keep decimals like "0.5"
                String normalizedPrice = updatePrice % 1 == 0 ? String.valueOf((int) updatePrice) : String.valueOf(updatePrice);

                ContentValues values = new ContentValues();

                // Use db.delete() instead of unsafe string concatenation
                db.delete(TABLE_SPECIAL_PRICE_REQUEST, "prd_id = ? AND higher_uom_id = ?", new String[]{itemId, data.get(i).getUomId()});

                values.put(PRD_ID, itemId);
                values.put(HIGHER_UOM_ID, data.get(i).getUomId());
                values.put(REQ_HIGHER_PRICE, normalizedPrice);
                if (Remark == null || Remark.trim().isEmpty()) {
                    values.put(REMARK, "0");}
                else
                    values.put(REMARK, Remark);
                values.put(RSN_ID, Reason);
                values.put(CUS_ID, customer_id);
                values.put(TRANSACTION_ID, transaction_id);
                values.put(IS_ADDED, "Y");
                values.put(LOWER_UOM_ID, autoallocate);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

                row = db.insert(TABLE_SPECIAL_PRICE_REQUEST, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }


    public static void delete(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SPECIAL_PRICE_REQUEST,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SpecialPriceDataModel> getAllItems() {
        ArrayList<SpecialPriceDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT \n" +
                "    a.prd_id AS item_id, \n" +
                "    a.higher_uom_id AS huom, \n" +
                "    a.req_higher_price AS hprice, \n" +
                "    a.remark AS remark, \n" +
                "    a.rsn_id AS reason \n" +
               "FROM tb_special_price_request a\n" ;
//                "LEFT JOIN tb_special_price_request b \n" +
//                "    ON a.prd_id = b.prd_id \n" +
//                "    AND a.higher_uom_id < b.higher_uom_id\n" +
//                "WHERE a.higher_uom_id = (" +
//                " SELECT MIN(higher_uom_id) \n" +
//                "    FROM tb_special_price_request \n" +
//                "    WHERE prd_id = a.prd_id)" ;


        Log.d("selectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpecialPriceDataModel data = new SpecialPriceDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("item_id")));
                data.setHuom(cursor.getString(cursor.getColumnIndex("huom")));
                data.setHprice(cursor.getString(cursor.getColumnIndex("hprice")));
//                data.setLuom(cursor.getString(cursor.getColumnIndex("luom")));
//                data.setLprice(cursor.getString(cursor.getColumnIndex("lprice")));
//                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
//                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getCount() {
        int count = 0;
        String selectQuery = "SELECT COUNT(DISTINCT prd_id) AS distinct_item_count FROM " + TABLE_SPECIAL_PRICE_REQUEST  ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("distinct_item_count"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;

    }


    public static ArrayList<SpecialPriceDataModel> getAllItemsForJson() {
        ArrayList<SpecialPriceDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * " +
                "FROM tb_special_price_request WHERE req_Higher_Price <> 0" ;


        Log.d("selectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpecialPriceDataModel data = new SpecialPriceDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setHuom(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setHprice(cursor.getString(cursor.getColumnIndex("req_Higher_Price")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getItemStatus(String itemId) {

        //   String selectQuery = "SELECT lower_uom_id FROM priceChangeTable WHERE itemId=? LIMIT 1" ;
        String prdName = "Y";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SPECIAL_PRICE_REQUEST + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(LOWER_UOM_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }


}
