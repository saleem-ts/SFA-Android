package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class KpiInventoryReconfirmationBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_KPI_INV_RECONFIRMATION_BATCH = "tb_kpi_inv_rec_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String SPEC = "spec";


    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_KPI_INV_RECONFIRMATION_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + SPEC + " TEXT"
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
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KPI_INV_RECONFIRMATION_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_KPI_INV_RECONFIRMATION_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_KPI_INV_RECONFIRMATION_BATCH);
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if (!model.isEmpty()) {

                String itemId = model.get(0).getItemId();
                String lihId = model.get(0).getLih_id();

                // DELETE only once for THIS item_id + lih_id
                db.execSQL("DELETE FROM " + TABLE_KPI_INV_RECONFIRMATION_BATCH +
                        " WHERE item_id = '" + itemId + "' AND lih_id = '" + lihId + "'");
            }

            // INSERT ALL BATCH ROWS
            for (BatchArrayList batch : model) {
                ContentValues values = new ContentValues();
                values.put(ITEM_ID, batch.getItemId());
                values.put(BATCH_NO, batch.getBatch_Code());
                values.put(BATCH_DATE, batch.getBatch_Date());
                values.put(BATCH_UOM, batch.getBatch_Uom());
                values.put(SYS_QTY, batch.getSysQty());
                values.put(LIH_ID, batch.getLih_id());
                values.put(SPEC, batch.getSpec());

                insertNo = (int) db.insert(TABLE_KPI_INV_RECONFIRMATION_BATCH, null, values);
            }

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBatchData exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }

        db.close();
        return insertNo;
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_KPI_INV_RECONFIRMATION_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId, String lih_id,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_KPI_INV_RECONFIRMATION_BATCH +" WHERE " +  ITEM_ID + "= ? and " + SPEC + "= ? and " + LIH_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,lih_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



}

