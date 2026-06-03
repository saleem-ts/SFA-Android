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
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class PriceChangeTableAdapter {
    private static final String TAG = "PriceChangeDBAdapter";
    //Table Name
    private static final String TABLE_PRICE_CHANGE = "tb_price_change";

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


    private static final String CREATE_PRICE_CHANGE_TABLE = "CREATE TABLE " + TABLE_PRICE_CHANGE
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
            + REASON_ID + " TEXT"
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
        db.execSQL("delete from "+ TABLE_PRICE_CHANGE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PRICE_CHANGE);
        onCreate(db);
    }


    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_PRICE_CHANGE_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }


    public static  void deletePriceChangeTable(String dlnid){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
            db.delete(TABLE_PRICE_CHANGE, DLN_ID + " = " + dlnid, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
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
                db.execSQL("delete from "+ TABLE_PRICE_CHANGE +" where item_id = "+data.get(i).getItemId()  + " and uom_id = "+data.get(i).getUomId() + " and dsp_id = " + data.get(i).getDspId());
                values.put(ITEM_ID, data.get(i).getItemId());
                //values.put(LINE_NUMBER, data.get(i).getLineNumber());
                values.put(UOM_ID, data.get(i).getUomId());
                values.put(UOM_NAME, data.get(i).getUomName());
                values.put(CURRENT_UOM_PRICE, data.get(i).getCurrentHPrice());
                values.put(UPDATED_UOM_PRICE, data.get(i).getUpdatedHPrice());
                values.put(DSP_ID, data.get(i).getDspId());
                values.put(DLN_ID, data.get(i).getDlnID());
                values.put(UPLOAD_STATUS, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(REASON_ID, data.get(i).getReasonId());
                row = db.insert(TABLE_PRICE_CHANGE, null, values);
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

    public static int IsItemExistsInDb(String prdID,String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE + " WHERE " + ITEM_ID + " = ? and "+DSP_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,dspId});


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
        String selectQuery = "SELECT * FROM " + TABLE_PRICE_CHANGE + " WHERE " +DSP_ID + " = ? and " + UPDATED_UOM_PRICE + " > 0" ;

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

    public static ArrayList<PriceChangeDataModel> getPriceChangeNotUploadData() {

        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_price_change WHERE  " + UPLOAD_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCurrentHPrice(cursor.getString(cursor.getColumnIndex(CURRENT_UOM_PRICE)));
                data.setUpdatedHPrice(cursor.getString(cursor.getColumnIndex(UPDATED_UOM_PRICE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<PriceChangeDataModel> getPriceChangeDataUpload(String dspId) {

        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_price_change WHERE  " + UPLOAD_STATUS + " = ? and " + DSP_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"0",dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCurrentHPrice(cursor.getString(cursor.getColumnIndex(CURRENT_UOM_PRICE)));
                data.setUpdatedHPrice(cursor.getString(cursor.getColumnIndex(UPDATED_UOM_PRICE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
               // data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static long priceChangeUpdateStatus(long dspId, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS, status);

        long rowId = db.update(
                TABLE_PRICE_CHANGE,
                values,
                DSP_ID + " = ? ",
                new String[]{
                        String.valueOf(dspId)
                }
        );
        db.close();

        return rowId;
    }
}

