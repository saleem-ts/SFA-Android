package com.product.sfa.inventory.inventoryreconfirmation.batch;

import android.annotation.SuppressLint;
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
import java.util.Iterator;
import java.util.List;

public class InvReconfirmBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_INV_RECONFIRM_BATCH = "tb_Inv_Reconfirm_Batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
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
    private static final String DSP_SERIAL_ID= "dsp_serial_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String ADD_STATUS = "add_status";
    private static final String WEIGHING_ITEM = "weighing_item";



    //Create table query
    private static final String CREATE_INV_RECONFIRM_BATCH = "CREATE TABLE " + TABLE_INV_RECONFIRM_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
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
            + DSP_SERIAL_ID+ " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + ADD_STATUS + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INV_RECONFIRM_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INV_RECONFIRM_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH);
    }
    public static void deleteBatchItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INV_RECONFIRM_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteBatchItemsData(SQLiteDatabase db){

        try {
            db.delete(TABLE_INV_RECONFIRM_BATCH,null,null);
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        }
    }


    public static int insertAllDetailsData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, "0");
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, "0");
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(IS_CHECKED, "Y");

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllDetailsData(ArrayList<BatchArrayList> model) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        // Simple check for duplicate item_id

        db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH);

        for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, model.get(i).getItemId());
            values.put(BATCH_NO, model.get(i).getBatchNumber());
            values.put(BATCH_DATE, model.get(i).getBatch_Date() == null ? "" : model.get(i).getBatch_Date());
            values.put(BATCH_UOM, model.get(i).getBatch_Uom());
            values.put(BATCH_QTY, model.get(i).getBatchQty());

            values.put(PHY_STK, "0");
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, "0");
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(IS_CHECKED, "N");
            values.put(SPEC, model.get(i).getSpec());
            values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
            values.put(WEIGHING_ITEM,model.get(i).getWeighingItem());

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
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
public static int insertData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, "0");
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, "0");
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(IS_CHECKED, "Y");

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


public static int insertStkBatchData(BatchArrayList list) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {

        String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
        db.execSQL(sql, new Object[]{list.getBatchNumber(), list.getItemId()});

        ContentValues values = new ContentValues();
        values.put(ITEM_ID, list.getItemId());
        values.put(BATCH_NO, list.getBatchNumber());
//        values.put(BATCH_DATE, Batch_date);
        values.put(BATCH_UOM, list.getBatch_Uom());
        values.put(BATCH_QTY, list.getBatchQty());

        values.put(PHY_STK, list.getPhy_stk());
        values.put(PHY_STK_H, "0");
        values.put(PHY_STK_H_UOM, "0");
        values.put(PHY_STK_L, "0");
        values.put(PHY_STK_L_UOM, "0");

        values.put(ADJ_QTY, list.getAdj_Qty());
        values.put(ADJ_QTY_H, "0");
        values.put(ADJ_QTY_H_UOM, "0");
        values.put(ADJ_QTY_L, "0");
        values.put(ADJ_QTY_L_UOM, "0");
        values.put(SPEC, list.getSpec());
        values.put(IS_CHECKED, "Y");
        values.put(DSP_SERIAL_ID, list.getDsp_serial_id());
        values.put(ADD_STATUS, list.getAdd_status());

        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
        //}
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
    } finally {
        db.endTransaction();
    }
    db.close();
    return insertNo;
}




public static int insertStkBatchDataNew(BatchArrayList list) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {

        String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
        db.execSQL(sql, new Object[]{list.getBatchNumber(), list.getItemId()});

        ContentValues values = new ContentValues();
        values.put(ITEM_ID, list.getItemId());
        values.put(BATCH_NO, list.getBatchNumber());
//        values.put(BATCH_DATE, Batch_date);
        values.put(BATCH_UOM, list.getBatch_Uom());
        values.put(BATCH_QTY, 1);

        values.put(PHY_STK, "1");
        values.put(PHY_STK_H, "0");
        values.put(PHY_STK_H_UOM, "0");
        values.put(PHY_STK_L, "0");
        values.put(PHY_STK_L_UOM, "0");

        values.put(ADJ_QTY, "0");
        values.put(ADJ_QTY_H, "0");
        values.put(ADJ_QTY_H_UOM, "0");
        values.put(ADJ_QTY_L, "0");
        values.put(ADJ_QTY_L_UOM, "0");
        values.put(SPEC, list.getSpec());
        values.put(IS_CHECKED, "Y");
        values.put(DSP_SERIAL_ID, list.getDsp_serial_id());
        values.put(ADD_STATUS, list.getAdd_status());
        values.put(WEIGHING_ITEM, list.getWeighingItem());

        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
        //}
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
    } finally {
        db.endTransaction();
    }
    db.close();
    return insertNo;
}
    public static int insertStkSerialData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty,String dsp_serial_id,String spec) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no + " and item_id = "+Item_id);
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no);
            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{Batch_no, Item_id});
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH );

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, Item_id);
            values.put(BATCH_NO, Batch_no);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, Batch_qty);
            values.put(PHY_STK_H, "0");
            values.put(PHY_STK_H_UOM, "0");
            values.put(PHY_STK_L, "0");
            values.put(PHY_STK_L_UOM, "0");

            values.put(ADJ_QTY, Batch_qty);
            values.put(ADJ_QTY_H, "0");
            values.put(ADJ_QTY_H_UOM, "0");
            values.put(ADJ_QTY_L, "0");
            values.put(ADJ_QTY_L_UOM, "0");
            values.put(SPEC, spec);
            values.put(IS_CHECKED, "Y");

            values.put(DSP_SERIAL_ID, dsp_serial_id);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
            //}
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
            db.delete(TABLE_INV_RECONFIRM_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteSerialRecord(String batchNo) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_INV_RECONFIRM_BATCH,BATCH_NO + " = ?" ,
                new String[]{batchNo});

        db.close();

    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH
                + " WHERE " + ITEM_ID + " = ? "
                + " AND (" + BATCH_QTY + " > 0 OR " + PHY_STK + " <> 0)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getDataToInsert(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT t1.batch_no, t1.item_id, t1.adj_qty, t1.phy_stk, t1.batch_date, t1.batch_uom, t1.batch_qty, " +
                "ifnull(temp.is_checked,t1.is_checked) as  is_checked, t1.dsp_serial_id, t1.phy_stk_h, t1.phy_stk_h_uom, " +
                "t1.phy_stk_l, t1.phy_stk_l_uom, t1.adj_qty_h_uom, t1.adj_qty_h, t1.adj_qty_l_uom, t1.adj_qty_l, t1.spec " +
                "FROM tb_Inv_Reconfirm_Batch t1 " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust temp ON t1.item_id = temp.item_id AND t1.batch_no = temp.batch_no " +
                "WHERE t1.item_id = ? AND (t1.phy_stk > 0 OR t1.batch_qty > 0) " +
                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";

//        String selectQuery= "SELECT * FROM (\n" +
//                "    SELECT \n" +
//                "        t1.batch_no, \n" +
//                "        t1.item_id, \n" +
//                "        t1.adj_qty, \n" +
//                "        t1.phy_stk, \n" +
//                "        t1.batch_date, \n" +
//                "        t1.batch_uom, \n" +
//                "        t1.batch_qty, \n" +
//                "        IFNULL(t1.is_checked, tempnew.is_checked) AS is_checked,\n" +
//                "        t1.dsp_serial_id, \n" +
//                "        t1.phy_stk_h, t1.phy_stk_h_uom, \n" +
//                "        t1.phy_stk_l, t1.phy_stk_l_uom,\n" +
//                "        t1.adj_qty_h_uom, t1.adj_qty_h,\n" +
//                "        t1.adj_qty_l_uom, t1.adj_qty_l,\n" +
//                "        t1.spec \n" +
//                "    FROM tb_Inv_Reconfirm_Batch t1 \n" +
//                "    LEFT OUTER JOIN tb_Temp_Serial_Adjust tempnew \n" +
//                "    ON t1.item_id = tempnew.item_id AND t1.batch_no = tempnew.batch_no\n" +
//                "    WHERE t1.item_id = ? AND (t1.phy_stk > 0 OR t1.batch_qty > 0)\n" +
//                "\n" +
//                "    UNION\n" +
//                "\n" +
//                "    SELECT \n" +
//                "        tempnew.batch_no, \n" +
//                "        tempnew.item_id, \n" +
//                "        adjqty AS adj_qty, \n" +
//                "        vanstk_qty AS phy_stk, \n" +
//                "        NULL AS batch_date, \n" +
//                "        tempnew.batch_uom, \n" +
//                "        liqty AS batch_qty, \n" +
//                "        tempnew.is_checked,\n" +
//                "        NULL AS dsp_serial_id, \n" +
//                "        NULL AS phy_stk_h, NULL AS phy_stk_h_uom, \n" +
//                "        NULL AS phy_stk_l, NULL AS phy_stk_l_uom,\n" +
//                "        NULL AS adj_qty_h_uom, NULL AS adj_qty_h,\n" +
//                "        NULL AS adj_qty_l_uom, NULL AS adj_qty_l,\n" +
//                "        NULL AS spec \n" +
//                "    FROM tb_Temp_Serial_Adjust tempnew\n" +
//                "    WHERE tempnew.is_checked IS NOT NULL\n" +
//                "    AND NOT EXISTS (\n" +
//                "        SELECT 1 \n" +
//                "        FROM tb_Inv_Reconfirm_Batch t1 \n" +
//                "        WHERE t1.item_id = tempnew.item_id AND t1.batch_no = tempnew.batch_no\n" +
//                "    )\n" +
//                ") AS combined_results\n" +
//                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllSerialDataAfterAdd(String itemId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT t1.batch_no, t1.item_id, t1.adj_qty, t1.phy_stk, t1.batch_date, t1.batch_uom, t1.batch_qty, " +
                "CASE WHEN temp.is_checked = 'Y' THEN 'Y' ELSE 'N' END AS is_checked, t1.dsp_serial_id, t1.phy_stk_h, t1.phy_stk_h_uom, " +
                "t1.phy_stk_l, t1.phy_stk_l_uom, t1.adj_qty_h_uom, t1.adj_qty_h, t1.adj_qty_l_uom, t1.adj_qty_l, t1.spec " +
                "FROM tb_Inv_Reconfirm_Batch t1 " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust temp ON t1.item_id = temp.item_id AND t1.batch_no = temp.batch_no " +
                "WHERE t1.item_id = ? AND (t1.phy_stk > 0 OR t1.batch_qty > 0) " +
                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataToSave() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataToSave(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH ;


        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }


    public static void update_Total_qty(String ItemId,String batchNumber,String Batch_date,String Batch_uom,String Batch_qty,String PhyStk_h,String PhyStk_l,String AdjQty_h,String AdjQty_l,String PhyStk,String AdjQty,String Phy_Stk_Huom,String Phy_Stk_Luom,String AdjH_uom,String AdjL_uom,String spec,String IsChecked,String Dsp_Serial_id,String weighingItem) {    //,String BatchQty
        int insertNo = 0;
        if ((PhyStk != null && Double.parseDouble(PhyStk) != 0.0) || Double.parseDouble(Batch_qty) > 0) {
            final SQLiteDatabase db = open();

            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{batchNumber, ItemId});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO, batchNumber);
            values.put(BATCH_DATE, Batch_date);
            values.put(BATCH_UOM, Batch_uom);
            values.put(BATCH_QTY, Batch_qty);

            values.put(PHY_STK, PhyStk);
            values.put(PHY_STK_H, PhyStk_h);
            values.put(PHY_STK_H_UOM, Phy_Stk_Huom);
            values.put(PHY_STK_L, PhyStk_l);
            values.put(PHY_STK_L_UOM, Phy_Stk_Luom);

            values.put(ADJ_QTY, AdjQty);
            values.put(ADJ_QTY_H, AdjQty_h);
            values.put(ADJ_QTY_H_UOM, AdjH_uom);
            values.put(ADJ_QTY_L, AdjQty_l);
            values.put(ADJ_QTY_L_UOM, AdjL_uom);
            values.put(DSP_SERIAL_ID, Dsp_Serial_id);
            values.put(IS_CHECKED, IsChecked);
            values.put(SPEC,spec);
            values.put(WEIGHING_ITEM,weighingItem);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
            db.close();
        }
        else
        {
            final SQLiteDatabase db = open();
            db.delete(TABLE_INV_RECONFIRM_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? " ,
                    new String[]{batchNumber, ItemId});

            db.close();
        }
        //return status;
    }
    public static void update_Total_qty(String ItemId,String batchNumber,String PhyStk_h,String PhyStk_l,String AdjQty_h,String AdjQty_l,String PhyStk,String AdjQty,String Phy_Stk_Huom,String Phy_Stk_Luom,String AdjH_uom,String AdjL_uom,String spec,String IsChecked,String Dspserial_id) {    //,String BatchQty
        int status = -1;
//        if (PhyStk != null && Double.parseDouble(PhyStk) != 0.0) {
            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO, batchNumber);
            values.put(PHY_STK, PhyStk);
            values.put(PHY_STK_H, PhyStk_h);
            values.put(PHY_STK_H_UOM, Phy_Stk_Huom);
            values.put(PHY_STK_L, PhyStk_l);
            values.put(PHY_STK_L_UOM, Phy_Stk_Luom);
            values.put(ADJ_QTY, AdjQty);
            values.put(ADJ_QTY_H, AdjQty_h);
            values.put(ADJ_QTY_H_UOM, AdjH_uom);
            values.put(ADJ_QTY_L, AdjQty_l);
            values.put(ADJ_QTY_L_UOM, AdjL_uom);
            values.put(DSP_SERIAL_ID, Dspserial_id);
            values.put(SPEC, spec);
            values.put(IS_CHECKED, IsChecked);
            // updating row
//            db.update(TABLE_INV_RECONFIRM_BATCH, values,  ITEM_ID + " = ? ", new String[]{ItemId});
            db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNumber, ItemId});

            db.close();

    }
    public static void update_Total_qtySerial(String ItemId,String batchNumber,String PhyStk_h,String PhyStk_l,String AdjQty_h,String AdjQty_l,String PhyStk,String AdjQty,String Phy_Stk_Huom,String Phy_Stk_Luom,String AdjH_uom,String AdjL_uom,String spec,String IsChecked,String weighingItem) {    //,String BatchQty
        int status = -1;
//        if (PhyStk != null && Double.parseDouble(PhyStk) != 0.0) {
            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO, batchNumber);
            if (IsChecked.equals("Y"))
            {
                values.put(ADJ_QTY, "0");
            values.put(PHY_STK, "1");
//            values.put(BATCH_QTY, "1");
            }
            else
            {
                values.put(ADJ_QTY, "1");
                values.put(PHY_STK, "0");
//                values.put(BATCH_QTY, "0");
            }
            values.put(PHY_STK_H, PhyStk_h);
            values.put(PHY_STK_H_UOM, Phy_Stk_Huom);
            values.put(PHY_STK_L, PhyStk_l);
            values.put(PHY_STK_L_UOM, Phy_Stk_Luom);

            values.put(ADJ_QTY_H, AdjQty_h);
            values.put(ADJ_QTY_H_UOM, AdjH_uom);
            values.put(ADJ_QTY_L, AdjQty_l);
            values.put(ADJ_QTY_L_UOM, AdjL_uom);
            values.put(SPEC, spec);
            values.put(IS_CHECKED, IsChecked);
            values.put(WEIGHING_ITEM, "N");
            // updating row
//            db.update(TABLE_INV_RECONFIRM_BATCH, values,  ITEM_ID + " = ? ", new String[]{ItemId});
            db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNumber, ItemId});

            db.close();

    }
    public static void update_newly_added_qty(String ItemId,String batchNumber,String batchUom,String PhyStk_h,String PhyStk_l,String AdjQty_h,String AdjQty_l,String PhyStk,String AdjQty,String BatchQty,String Phy_Stk_Huom,String Phy_Stk_Luom,String AdjH_uom,String AdjL_uom,String spec,String IsChecked) {    //,String BatchQt

        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            String sql = "DELETE FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE batch_no = ? AND item_id = ?";
            db.execSQL(sql, new Object[]{batchNumber, ItemId});

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO, batchNumber);
            values.put(BATCH_QTY, BatchQty);
            values.put(BATCH_UOM, batchUom);
            values.put(PHY_STK, PhyStk);
            values.put(PHY_STK_H, PhyStk_h);
            values.put(PHY_STK_H_UOM, Phy_Stk_Huom);
            values.put(PHY_STK_L, PhyStk_l);
            values.put(PHY_STK_L_UOM, Phy_Stk_Luom);
            values.put(ADJ_QTY, AdjQty);
            values.put(ADJ_QTY_H, AdjQty_h);
            values.put(ADJ_QTY_H_UOM, AdjH_uom);
            values.put(ADJ_QTY_L, AdjQty_l);
            values.put(ADJ_QTY_L_UOM, AdjL_uom);
            values.put(SPEC, spec);
            values.put(IS_CHECKED, IsChecked);

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INV_RECONFIRM_BATCH, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
//        return insertNo;

    }

    public static void update_Stock_qty(String ItemId,String batchNumber,String PhyStk,String AdjQty) {
        int status = -1;

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
//        values.put(ITEM_ID, ItemId );
//        values.put(BATCH_NO, batchNumber );
//        values.put(BATCH_QTY, BatchQty );
        values.put(PHY_STK, PhyStk );
        values.put(ADJ_QTY, AdjQty );

        // updating row

//        db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? ", new String[]{batchNumber});
        db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{batchNumber, ItemId});

        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForUpload() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH ;
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH +" WHERE " +  PHY_STK + "> 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static int IsBatchNumberExits(String itmId, String BatchNumber) {
        int isExits = 0;
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH +  " WHERE " + ITEM_ID + " = "+itmId;
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ BATCH_NO + " = ? ";
        Log.d("batch",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, BatchNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getInt(cursor.getColumnIndex(BATCH_NO));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchDataLoad(String itemId) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE " + ITEM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                    data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchDataLoad(SQLiteDatabase db,String itemId) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE " + ITEM_ID + " = ?";


        Cursor cursor = null;


            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                    data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                    data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                    data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
            if (cursor != null) {
                cursor.close();
            }

        return model;
    }


    @SuppressLint("Range")
    public static int IsNumberExits(String number, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH + " WHERE " + BATCH_NO + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{number});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(BATCH_NO)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static void update_checked_qty(String ItemId,String batchNumber,String ischecked,String PhyStk) {
        int status = -1;

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(IS_CHECKED, ischecked );
        values.put(PHY_STK, PhyStk );

        // updating row
        db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{batchNumber, ItemId});

        db.close();
        //return status;
    }

    public static void UpdateCheckedStatusAll(String itemId,String isChecked,String PhyStock) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(PHY_STK, PhyStock);

        // updating row

        db.update(TABLE_INV_RECONFIRM_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }

    public static void deleteRows(ArrayList<BatchArrayList> model){
        final SQLiteDatabase db = open();
        try {
            for (int i = 0; i < model.size(); i++) {
                // Get the spec and is_checked values from the current model item
                String spec = "S";
                String isChecked ="N";

                // Define the WHERE clause
                String whereClause = SPEC + " = ? AND " + IS_CHECKED + " = ?";
                String[] whereArgs = new String[] { spec, isChecked };

                // Perform the delete operation
                int deletedRows = db.delete(TABLE_INV_RECONFIRM_BATCH, whereClause, whereArgs);

                // Log the result
                Log.d(TAG, "Deleted rows for SPEC: " + spec + ", IS_CHECKED: " + isChecked + ", Count: " + deletedRows);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error deleting rows: ", e);
        } finally {
            db.close();
        }
    }
    public static void UpdateQtyfornonselect(String itemId,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(PHY_STK, 0 );
        values.put(ADJ_QTY, -1);
        values.put(PHY_STK_H, 0 );
        values.put(PHY_STK_H_UOM, 0 );
        values.put(PHY_STK_L, 0);
        values.put(PHY_STK_L_UOM, 0);
        values.put(SPEC, spec);
        // updating row

//        db.update(TABLE_INV_RECONFIRM_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
        db.update(TABLE_INV_RECONFIRM_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,spec});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INV_RECONFIRM_BATCH +" WHERE is_checked='Y'  and " +  ITEM_ID + "= ? and "+ SPEC + " = ?";
//                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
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
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void UpdateCheckedStatus(String itemId,String Spec,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_INV_RECONFIRM_BATCH, values, ITEM_ID + " = ? and " + SPEC + " = ?"   , new String[]{itemId,Spec});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void deleteTempSerialDataTable(String itemId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {

            db.delete(TABLE_INV_RECONFIRM_BATCH,
                     ITEM_ID + " = ? AND "+ADD_STATUS + " = ?",
                    new String[]{ itemId, "N"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateADDSerialStatus(String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADD_STATUS, "Y" );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_INV_RECONFIRM_BATCH, values, ITEM_ID + " = ? and " + ADD_STATUS + " = ?"  , new String[]{itemId,"N"});
        db.close();
        //return status;
    }
}

