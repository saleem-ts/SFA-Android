package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TotalBatchQtyTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TOTAL_BATCH_QTY = "tb_Total_Batch_Qty";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String TOTAL_QTY = "total_qty";
    private static final String INV_NUMBER = "Inv_Number";

    //Create table query
    private static final String CREATE_TOTAL_BATCH_QTY_TABLE = "CREATE TABLE " + TABLE_TOTAL_BATCH_QTY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + INV_NUMBER + " TEXT"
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
        db.execSQL(CREATE_TOTAL_BATCH_QTY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TOTAL_BATCH_QTY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TOTAL_BATCH_QTY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_TOTAL_BATCH_QTY);
    }

    public static int insertAllBatchDataSales(String invoiceNumber,String itemId,String totalQty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();

            db.execSQL("delete from "+ TABLE_TOTAL_BATCH_QTY +" where Inv_Number = '" + invoiceNumber + "' and item_id = '" + itemId + "' ");
            values.put(ITEM_ID,itemId);
            values.put(INV_NUMBER, invoiceNumber);
            values.put(TOTAL_QTY, totalQty);
            insertNo = (int) db.insert(TABLE_TOTAL_BATCH_QTY, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static ArrayList<ReturnArrayList> getAllAddBatchData2(String itemId) {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TOTAL_BATCH_QTY +" WHERE " +  ITEM_ID + "= ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TOTAL_BATCH_QTY, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

}
