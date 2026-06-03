package com.product.sfa.utils.sqlite.adapter;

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

public class KPIBatchDetailsTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_KPI_BATCH = "tb_Kpi_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_KPI_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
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

    public static void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_KPI_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_KPI_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_KPI_BATCH);
    }
    public static int insertAllBatch(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_KPI_BATCH +" where lih_id = "+model.get(i).getBatchID());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getBatchID());
                values.put(DSP_DETAIL_ID, model.get(i).getInvoiceNumber());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(IS_CHECKED, "N");
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_KPI_BATCH, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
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
            db.delete(TABLE_KPI_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<BatchArrayList> getAllBatchDetailsDataByID(String itemid,String transaction_id) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        String query = "SELECT * FROM " + TABLE_KPI_BATCH + " WHERE " + ITEM_ID + " = ? and " + DSP_DETAIL_ID + " = ?" ;

        final SQLiteDatabase db = open();

        Log.d("DB", "Executing query: " + query + " | ItemID: " + itemid);

        Cursor cursor = db.rawQuery(query, new String[]{itemid,transaction_id});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_NO)));
                data.setOrderedQty(cursor.getString(cursor.getColumnIndexOrThrow(SYS_QTY)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_UOM)));
                model.add(data);
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            Log.d("DB", "No data returned.");
        }

        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderrPagination(String itemId,String transaction_id,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_KPI_BATCH + " WHERE " + ITEM_ID + " = ? AND " +DSP_DETAIL_ID + "= ?   LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,transaction_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setOrderedQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
