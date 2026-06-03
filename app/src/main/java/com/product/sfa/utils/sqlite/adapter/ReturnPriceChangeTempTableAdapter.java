package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ReturnPriceChangeTempTableAdapter {

    private static final String TAG = "ReturnPriceChangeDBAdapter";
    //Table Name
    private static final String TABLE_RETURN_PRICE_CHANGE = "tb_returnprice_change";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String UOM_ID = "uom_id";
    private static final String UOM_NAME = "uom_name";
    private static final String UOM_PRICE = "uom_price";
    private static final String UOM_NEW_PRICE = "uom_new_price";
    private static final String UOM_UPC = "uom_upc";
    private static final String IS_CHANGE = "is_change";
    private static final String IS_APPROVED = "is_approved";
    private static final String RETURN_PRICE = "return_price";
    private static final String CREATED_DATE = "created_date";
    private static final String SPECIAL_PRICE_ID = "special_price_Id";



    private static final String CREATE_PRICE_CHANGE_TABLE = "CREATE TABLE " + TABLE_RETURN_PRICE_CHANGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + UOM_ID + " TEXT,"
            + UOM_NAME + " TEXT,"
            + UOM_PRICE + " TEXT,"
            + UOM_NEW_PRICE + " TEXT,"
            + UOM_UPC + " TEXT,"
            + RETURN_PRICE + " TEXT,"
            + IS_APPROVED + " TEXT,"
            + IS_CHANGE + " TEXT,"
            + SPECIAL_PRICE_ID + " TEXT,"
            + CREATED_DATE + " TEXT"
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

        db.execSQL(CREATE_PRICE_CHANGE_TABLE);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_PRICE_CHANGE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_PRICE_CHANGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_PRICE_CHANGE_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertPriceChange(ArrayList<PriceChangeDataModel> data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            for (int i = 0; i < data.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_RETURN_PRICE_CHANGE +" where item_id = "+data.get(i).getItemId() + " and uom_id = "+data.get(i).getUomId());
                values.put(ITEM_ID, data.get(i).getItemId());
                values.put(UOM_ID, data.get(i).getUomId());
                values.put(UOM_NAME, data.get(i).getUomName());
                values.put(UOM_PRICE, data.get(i).getSpclPrice());
                values.put(UOM_UPC, data.get(i).getUomUpc());
                values.put(RETURN_PRICE, data.get(i).getReturnPrice());
                values.put(UOM_NEW_PRICE, data.get(i).getUpdatePrice());
                values.put(IS_APPROVED, data.get(i).getIsApproved());
                values.put(IS_CHANGE, data.get(i).getIsChanged());
                values.put(SPECIAL_PRICE_ID, data.get(i).getSplPriceId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                row = db.insert(TABLE_RETURN_PRICE_CHANGE, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }
    public static  void deletePriceChangeTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RETURN_PRICE_CHANGE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? " ;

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
    public static int IsItemExistsInDbpricechange(String prdID) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? AND " + IS_CHANGE +"='Y'" ;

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
    public static int IsItemExistsInDbSales(String prdID) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and " + IS_CHANGE + " = 'Y'" ;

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
    public static int IsPriceChange() {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE +" WHERE " + IS_CHANGE+ " = 'Y'" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);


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
    public static int IsUomExist(String itemId,String uomId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE +" WHERE " + ITEM_ID+ " = ? and "+UOM_ID + " = ? and " + IS_CHANGE+ " = 'Y'" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{itemId,uomId});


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
    public static int IsPriceChangeApproved() {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE +" WHERE " + IS_CHANGE+ " = 'Y' ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);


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
    public static String getNewPrice(String prdID,String uomId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
    public static ArrayList<SpinnerDataModelUOM> getNewPriceList(String prdID) {

        ArrayList< SpinnerDataModelUOM> model = new ArrayList<>();
        String selectQuery = "select * from tb_returnprice_change where " + ITEM_ID + " = ? order by uom_upc desc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setPrice(cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getUpdatedSellingPrice(String prdID,String uomId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
    public static String getSellingPrice(String prdID,String uomId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UOM_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
    public static ArrayList< SpinnerDataModelUOM> getPriceChangeData(String prdId) {

        ArrayList< SpinnerDataModelUOM> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_returnprice_change WHERE  " + ITEM_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex(UOM_NAME));
                data.setUomName(name);
                data.setUpdatePrice(cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UOM_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(RETURN_PRICE)));
                data.setSpclPrice(cursor.getString(cursor.getColumnIndex(UOM_PRICE)));
                data.setSplPriceId(cursor.getString(cursor.getColumnIndex(SPECIAL_PRICE_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList< SpinnerDataModelUOM> getPriceChangeDataForApproval() {

        ArrayList< SpinnerDataModelUOM> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_returnprice_change";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex(UOM_NAME));
                data.setUomName(name);
                data.setPrice(cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UOM_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(RETURN_PRICE)));
                data.setSpclPrice(cursor.getString(cursor.getColumnIndex(UOM_PRICE)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void UpdateUomPrice(String uomId,String itemId,String price){

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UOM_NEW_PRICE,price);

        db.update(TABLE_RETURN_PRICE_CHANGE,values,UOM_ID +" = ? and "+ITEM_ID + " = ? ",new String[]{uomId,itemId});
        db.close();
    }

    public static String getNewPriceSB(String prdID,String uomId) {

        String newPrice = "0.00";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UOM_NEW_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }

    public static String getSellingPriceNew(String prdID,String uomId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UOM_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
    public static String getSpecialPriceId(String prdID,String uomId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+UOM_ID+" =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(SPECIAL_PRICE_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
}
