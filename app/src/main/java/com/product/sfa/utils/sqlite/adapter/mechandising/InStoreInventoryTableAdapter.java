package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.merchandisingothers.InStoreInventory.InstoreInventoryDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;

import java.util.ArrayList;

public class InStoreInventoryTableAdapter {


    private static final String TAG = "logValue";

    private static final String TABLE_INSTORE_INVENTORY = "tb_InstoreInventory";

    private static final String ID = "id";
    private static final String CUS_LOCATION = "CusLocation";
    private static final String PRD_ID = "prd_ID";
    private static final String PRD_CODE = "prd_Code";
    private static final String PRD_NAME = "prd_Name";
    private static final String BATCH_COUNT = "BatchCount";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    private static final String CREATE_OUTOFSTOCK_MESSAGES_TABLE = "CREATE TABLE " + TABLE_INSTORE_INVENTORY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + BATCH_COUNT + " TEXT,"
            + CUS_LOCATION + " TEXT"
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
        db.execSQL("delete from " + TABLE_INSTORE_INVENTORY);
    }
    public static void onCreate(SQLiteDatabase db) {
        Log.d(TAG, "onCreate: ");
        db.execSQL(CREATE_OUTOFSTOCK_MESSAGES_TABLE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INSTORE_INVENTORY);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INSTORE_INVENTORY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertSingleOutOftStockMsg(ArrayList<InstoreInventoryDataModel> data) {
        final SQLiteDatabase db = open();  db.beginTransaction();
        long insertID=0;
        try{
        for (int i = 0; i < data.size(); i++) {
            ContentValues values = new ContentValues();
            values.put(PRD_ID, data.get(i).getPrd_ID());
            values.put(PRD_CODE, data.get(i).getPrd_Code());
            values.put(PRD_NAME, data.get(i).getPrd_Name());
            values.put(BATCH_COUNT, data.get(i).getBatchCount());

             insertID = db.insert(TABLE_INSTORE_INVENTORY, null, values);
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
            String query = "SELECT COUNT(DISTINCT " + PRD_ID + ") as count FROM " + TABLE_INSTORE_INVENTORY;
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
    public static ArrayList<InstoreInventoryDataModel>getAllProduct() {

        ArrayList<InstoreInventoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT prd_ID,prd_Code,prd_Name,BatchCount FROM " + TABLE_INSTORE_INVENTORY ;//+" WHERE " +  ITEM_ID + "= ? and "+SPEC + "=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InstoreInventoryDataModel data = new InstoreInventoryDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setBatchCount(cursor.getString(cursor.getColumnIndex(BATCH_COUNT)));                model.add(data);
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
            db.delete(TABLE_INSTORE_INVENTORY,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}
