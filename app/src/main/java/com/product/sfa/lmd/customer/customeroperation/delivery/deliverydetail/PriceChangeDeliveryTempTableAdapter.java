package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;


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

public class PriceChangeDeliveryTempTableAdapter {
    private static final String TAG = "PriceChangeDBAdapter";
    //Table Name
    private static final String TABLE_PRICE_CHANGE_DELIVERY_TEMP = "tb_price_change_delivery_temp";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String UOM_ID = "uom_id";
    private static final String UOM_NAME = "uom_name";
    private static final String CURRENT_UOM_PRICE = "current_uom_price";
    private static final String UPDATED_UOM_PRICE = "updated_uom_price";
    private static final String DSP_ID= "dsp_id";
    private static final String DLN_ID= "dln_id";
    private static final String CUS_ID= "cus_id";
    private static final String UPLOAD_STATUS= "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String REASON_ID = "reason_id";
    private static final String TRANS_TYPE = "trans_type";

    private static final String CREATE_PRICE_CHANGE_DELIVERY_TEMP_TABLE = "CREATE TABLE " + TABLE_PRICE_CHANGE_DELIVERY_TEMP
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + UOM_ID + " TEXT,"
            + UOM_NAME + " TEXT,"
            + CURRENT_UOM_PRICE + " TEXT,"
            + UPDATED_UOM_PRICE + " TEXT,"
            + DSP_ID + " TEXT,"
            + DLN_ID + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CUS_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + REASON_ID + " TEXT,"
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

        db.execSQL(CREATE_PRICE_CHANGE_DELIVERY_TEMP_TABLE);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PRICE_CHANGE_DELIVERY_TEMP);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRICE_CHANGE_DELIVERY_TEMP);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_PRICE_CHANGE_DELIVERY_TEMP_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deletePriceChangeData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PRICE_CHANGE_DELIVERY_TEMP,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete Price change data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static long insertPriceChange(ArrayList<PriceChangeDataModel> data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            for (int i = 0; i < data.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_PRICE_CHANGE_DELIVERY_TEMP +" where item_id = "+data.get(i).getItemId() + " and uom_id = "+data.get(i).getUomId() + " and dsp_id = " + data.get(i).getDspId());
                values.put(ITEM_ID, data.get(i).getItemId());
             //   values.put(LINE_NUMBER, data.get(i).getLineNumber());
                values.put(ITEM_ID, data.get(i).getItemId());
                values.put(UOM_ID, data.get(i).getUomId());
                values.put(UOM_NAME, data.get(i).getUomName());
                values.put(CURRENT_UOM_PRICE, data.get(i).getCurrentHPrice());
                values.put(UPDATED_UOM_PRICE, data.get(i).getUpdatedHPrice());
                values.put(DSP_ID, data.get(i).getDspId());
                values.put(DLN_ID, data.get(i).getDlnID());
                values.put(TRANS_TYPE, data.get(i).getTransType());
                values.put(UPLOAD_STATUS, "0");
                values.put(REASON_ID, data.get(i).getReasonId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                row = db.insert(TABLE_PRICE_CHANGE_DELIVERY_TEMP, null, values);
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
    public static  void deletePriceChangeTable(String dspId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
            db.delete(TABLE_PRICE_CHANGE_DELIVERY_TEMP, DSP_ID + " = " + dspId, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int IsItemExistsInDb(String itemId,String dspId) {

        int isExits = 0;
//        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE_DELIVERY_TEMP + " WHERE " + ITEM_ID + " = ? and "+DSP_ID + " = ? and CAST (updated_uom_price AS DOUBLE) > 0" ;
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE_DELIVERY_TEMP + " WHERE " + ITEM_ID + " = ? and "+DSP_ID + " = ? and CAST (updated_uom_price AS DOUBLE) > 0 and " + TRANS_TYPE + "<> 'FG '" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{itemId,dspId});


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
    public static int IsItemExistsInDb(String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE_DELIVERY_TEMP + " WHERE " +DSP_ID + " = ? and " + UPDATED_UOM_PRICE + " > 0" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(DSP_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String getNewPrice(String prdID,String lineNo,String uomId,String dspId,String transType) {

        String newPrice = "0";
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE_DELIVERY_TEMP + " WHERE " + ITEM_ID + " = ? and  "+UOM_ID+" =? and "+DSP_ID + " = ? and "+TRANS_TYPE + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId,dspId,transType});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(UPDATED_UOM_PRICE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
    public static ArrayList<SpinnerDataModelUOM> getPriceChangeData(String prdId) {

        ArrayList< SpinnerDataModelUOM> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_price_change_delivery_temp WHERE  " + ITEM_ID + " = ? ";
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

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PriceChangeDataModel> getPriceChange() {

        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_price_change_delivery_temp";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setUomId(cursor.getString(cursor.getColumnIndex(UOM_ID)));
                data.setUomName(cursor.getString(cursor.getColumnIndex(UOM_NAME)));
                data.setCurrentHPrice(cursor.getString(cursor.getColumnIndex(CURRENT_UOM_PRICE)));
                data.setUpdatedHPrice(cursor.getString(cursor.getColumnIndex(UPDATED_UOM_PRICE)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
             //   data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String getReasonId(String prdID,String lineNo,String uomId,String dspId) {

        String newPrice = "";
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE_DELIVERY_TEMP + " WHERE " + ITEM_ID + " = ? and  "+UOM_ID+" =? and "+DSP_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,uomId,dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                newPrice = cursor.getString(cursor.getColumnIndex(REASON_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return newPrice;
    }
}
