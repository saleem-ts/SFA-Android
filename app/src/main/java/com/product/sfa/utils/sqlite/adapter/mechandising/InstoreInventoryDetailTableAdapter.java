package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.merchandisingothers.InStoreInventory.InstoreInventoryDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InstoreInventoryDetailTableAdapter {
    private static final String TAG = "logValue";

    private static final String TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES = "tb_InstoreInventoryDetail";

    private static final String ID = "id";
    private static final String PRD_ID = "prd_ID";
    private static final String BATCH_NUMBER = "BatchNumber";
    private static final String EXPIRYDATE= "ExpiryDate";
    private static final String SOLD_QTY = "SoldQty";
    private static final String AVAIL_QTY = "AvailableQty";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    private static final String CREATE_OUTOFSTOCK_MESSAGES_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + BATCH_NUMBER + " TEXT,"
            + EXPIRYDATE + " TEXT,"
            + SOLD_QTY + " TEXT,"
            + AVAIL_QTY + " TEXT,"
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
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES);
    }
    public static void onCreate(SQLiteDatabase db) {
        Log.d(TAG, "onCreate: ");
        db.execSQL(CREATE_OUTOFSTOCK_MESSAGES_TABLE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertBatchDetail(ArrayList<InstoreInventoryDataModel> data) {
        final SQLiteDatabase db = open();  db.beginTransaction();
        long insertID=0;
        try{
            for (int i = 0; i < data.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRD_ID, data.get(i).getPrd_ID());
                values.put(BATCH_NUMBER, data.get(i).getBatchNumber());
                values.put(EXPIRYDATE, data.get(i).getExpiryDate());
                values.put(SOLD_QTY, data.get(i).getSoldQty());
                values.put(AVAIL_QTY, data.get(i).getAvailableQty());

                insertID = db.insert(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES, null, values);
            }
            db.setTransactionSuccessful();
        }
        catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertID;


    }

    public static int getDistinctPrdIdCount() {
        int count = 0;
        SQLiteDatabase db = open();
        Cursor cursor = null;
        try {
            String query = "SELECT COUNT(DISTINCT " + PRD_ID + ") as count FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES;
            cursor = db.rawQuery(query, null);
            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(cursor.getColumnIndexOrThrow("count"));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getDistinctPrdIdCount exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }
        return count;
    }

    @SuppressLint("Range")
    public static ArrayList<InstoreInventoryDataModel>getAllProduct(String prd_ID) {

        ArrayList<InstoreInventoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT prd_ID,BatchNumber,ExpiryDate,SoldQty,AvailableQty FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES +" WHERE " +  PRD_ID + "= ?  ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("SelectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InstoreInventoryDataModel data = new InstoreInventoryDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NUMBER)));
                data.setExpiryDate(cursor.getString(cursor.getColumnIndex(EXPIRYDATE)));
                data.setSoldQty(cursor.getString(cursor.getColumnIndex(SOLD_QTY)));
                data.setAvailableQty(cursor.getString(cursor.getColumnIndex(AVAIL_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
@SuppressLint("Range")
    public static ArrayList<InstoreInventoryDataModel>getAllProductNew() {

        ArrayList<InstoreInventoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT prd_ID,BatchNumber,ExpiryDate,SoldQty,AvailableQty FROM " + TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("SelectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InstoreInventoryDataModel data = new InstoreInventoryDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NUMBER)));
                data.setExpiryDate(cursor.getString(cursor.getColumnIndex(EXPIRYDATE)));
                data.setSoldQty(cursor.getString(cursor.getColumnIndex(SOLD_QTY)));
                data.setAvailableQty(cursor.getString(cursor.getColumnIndex(AVAIL_QTY)));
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
            db.delete(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int updateAvailableQty(String prdId, String batchNumber, String newAvailableQty) {
        int rowsUpdated = 0;
        SQLiteDatabase db = open();
        try {
            ContentValues values = new ContentValues();
            values.put(AVAIL_QTY, newAvailableQty);
            rowsUpdated = db.update(TABLE_CUSTOMER_OUTOFSTOCK_MESSAGES, values, PRD_ID + " = ? AND " + BATCH_NUMBER + " = ?",  new String[]{prdId, batchNumber});
        } catch (Exception e) {
            Loggable.d(TAG, "updateAvailableQty exception : " + e.getMessage());
        } finally {
            db.close();
        }
        return rowsUpdated;
    }


}
