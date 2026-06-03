package com.product.sfa.inventory.inventoryreconfirmation.batch;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvRTemporaryBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_INVR_TEMPORARY_BATCH = "tb_InvR_Temporary_Batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String HEADER_ID = "header_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";

    private static final String PHY_STK = "phy_stk";
    private static final String PHY_STK_H= "phy_stk_h";
    private static final String PHY_STK_H_UOM= "phy_stk_h_uom";
    private static final String PHY_STK_L = "phy_stk_l";
    private static final String PHY_STK_L_UOM = "phy_stk_l_uom";

    private static final String ADJ_QTY = "adj_qty";
    private static final String ADJ_QTY_H_UOM = "adj_qty_h_uom";
    private static final String ADJ_QTY_H = "adj_qty_h";
    private static final String ADJ_QTY_L_UOM= "adj_qty_l_uom";
    private static final String ADJ_QTY_L= "adj_qty_l";
    private static final String WEIGHING_ITEM = "weighing_item";

    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    //Create table query
    private static final String CREATE_INV_RECONFIRM_BATCH = "CREATE TABLE " + TABLE_INVR_TEMPORARY_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + HEADER_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + PHY_STK + " TEXT,"
            + PHY_STK_H + " TEXT,"
            + PHY_STK_H_UOM + " TEXT,"
            + PHY_STK_L + " TEXT,"
            + PHY_STK_L_UOM + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + ADJ_QTY_H + " TEXT,"
            + ADJ_QTY_H_UOM + " TEXT,"
            + ADJ_QTY_L + " TEXT,"
            + ADJ_QTY_L_UOM+ " TEXT,"
            + WEIGHING_ITEM+ " TEXT,"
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
        db.execSQL(CREATE_INV_RECONFIRM_BATCH);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVR_TEMPORARY_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVR_TEMPORARY_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVR_TEMPORARY_BATCH);
    }
    public static void deleteBatchItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVR_TEMPORARY_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllDetailsData(ArrayList<BatchArrayList> model,int pkey) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id

//            db.execSQL("delete from "+ TABLE_INVR_TEMPORARY_BATCH);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatchNumber());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());

                values.put(HEADER_ID,pkey);
                values.put(PHY_STK,model.get(i).getPhy_stk());
                values.put(PHY_STK_H,model.get(i).getPhy_StkH() );
                values.put(PHY_STK_H_UOM, model.get(i).getPhy_StkH_uom());
                values.put(PHY_STK_L, model.get(i).getPhy_StkL());
                values.put(PHY_STK_L_UOM, model.get(i).getPhy_StkL_uom());

                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(ADJ_QTY_H, model.get(i).getAdj_QtyH());
                values.put(ADJ_QTY_H_UOM, model.get(i).getAdj_QtyH_uom());
                values.put(ADJ_QTY_L, model.get(i).getAdj_QtyL());
                values.put(ADJ_QTY_L_UOM, model.get(i).getAdj_QtyL_uom());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

                insertNo = (int) db.insert(TABLE_INVR_TEMPORARY_BATCH, null, values);
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }
    public static int insertAllDetailsData(SQLiteDatabase db,ArrayList<BatchArrayList> model,int pkey) {
        int insertNo = 0;


            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatchNumber());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());

                values.put(HEADER_ID,pkey);
                values.put(PHY_STK,model.get(i).getPhy_stk());
                values.put(PHY_STK_H,model.get(i).getPhy_StkH() );
                values.put(PHY_STK_H_UOM, model.get(i).getPhy_StkH_uom());
                values.put(PHY_STK_L, model.get(i).getPhy_StkL());
                values.put(PHY_STK_L_UOM, model.get(i).getPhy_StkL_uom());

                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(ADJ_QTY_H, model.get(i).getAdj_QtyH());
                values.put(ADJ_QTY_H_UOM, model.get(i).getAdj_QtyH_uom());
                values.put(ADJ_QTY_L, model.get(i).getAdj_QtyL());
                values.put(ADJ_QTY_L_UOM, model.get(i).getAdj_QtyL_uom());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

                insertNo = (int) db.insert(TABLE_INVR_TEMPORARY_BATCH, null, values);
            }

        return insertNo;
    }
    public static ArrayList<BatchArrayList>getAllBatchData(String headerId,String ItemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH +" WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH
                + " WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? "
                + " AND (" + BATCH_QTY + " > 0 OR " + PHY_STK + " <> 0)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,ItemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
//                data.setItemId((itemId));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllAhSerialData(String headerId,String ItemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH +" WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH
                + " WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? "
                + " AND (" + BATCH_QTY + " > 0 OR " + PHY_STK + " <> 0) LIMIT 200 OFFSET " + ((count - 1) * 200);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,ItemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
//                data.setItemId((itemId));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllSerialData(String headerId,String ItemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH
                + " WHERE " +  HEADER_ID + "= ? and " + ITEM_ID + " = ? "
                + " AND " + PHY_STK + " > 0";
//        String selectQuery = "SELECT * FROM " + TABLE_INVR_TEMPORARY_BATCH
//                + " WHERE " + HEADER_ID + " = ? AND " + ITEM_ID + " = ? "
//                + " AND (" + PHY_STK + " > 0 OR " + BATCH_QTY + " > 0)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,ItemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
//                data.setItemId((itemId));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setPhy_StkH(cursor.getString(cursor.getColumnIndex(PHY_STK_H)));
                data.setPhy_StkH_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_H_UOM)));
                data.setPhy_StkL(cursor.getString(cursor.getColumnIndex(PHY_STK_L)));
                data.setPhy_StkL_uom(cursor.getString(cursor.getColumnIndex(PHY_STK_L_UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setAdj_QtyH(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H)));
                data.setAdj_QtyH_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_H_UOM)));
                data.setAdj_QtyL_uom(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L_UOM)));
                data.setAdj_QtyL(cursor.getString(cursor.getColumnIndex(ADJ_QTY_L)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


}

