package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;

import java.util.ArrayList;

public class TempReturnRequestBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_RETURN_REQUEST_BATCH = "tb_Temp_return_request_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String EXP_DATE = "exp_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";
    private static final String CREATE_TEMP_RETURN_REQUEST_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_RETURN_REQUEST_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + EXP_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT"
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
        db.execSQL(CREATE_TEMP_RETURN_REQUEST_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RETURN_REQUEST_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RETURN_REQUEST_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_RETURN_REQUEST_BATCH);
    }

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RETURN_REQUEST_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertOpenAllBatchData(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            String sql = "DELETE FROM " + TABLE_TEMP_RETURN_REQUEST_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{model.getBatch_Code(), model.getItemId()});
            values.put(ITEM_ID, model.getItemId());
            values.put(EXP_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            insertNo = (int) db.insert(TABLE_TEMP_RETURN_REQUEST_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<BatchArrayListInvoice> getNewCollectionDetails() {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Temp_return_request_batch";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static String IsSerialNumberExits(String itmId,String slNumber) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_REQUEST_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + BATCH_NO + " = '"+slNumber+"' " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getString(cursor.getColumnIndex(BATCH_NO));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
    public static void deleteByItemId(String itemid,String batchno) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_REQUEST_BATCH, ITEM_ID + " = ? and "  + BATCH_NO + " = ? " ,
                new String[]{itemid,batchno});

        db.close();
    }

    public static int insertOpenAllBatchData(ArrayList<BatchArrayListInvoice> batchList) {
        int insertCount = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (BatchArrayListInvoice model : batchList) {
                // Delete existing batch for same item ID and batch code
                String sql = "DELETE FROM " + TABLE_TEMP_RETURN_REQUEST_BATCH + " WHERE batch_no = ? AND item_id = ?";
                db.execSQL(sql, new Object[]{model.getBatch_Code(), model.getItemId()});

                // Insert new batch data
                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.getItemId());
                values.put(EXP_DATE, model.getBatch_Date());
                values.put(BATCH_NO, model.getBatch_Code());
                values.put(BATCH_QTY, model.getBatchQty());
                values.put(BATCH_UOM, model.getBatch_Uom());

                long rowId = db.insert(TABLE_TEMP_RETURN_REQUEST_BATCH, null, values);
                if (rowId != -1) {
                    insertCount++;
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertOpenAllBatchData exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertCount;
    }

}
