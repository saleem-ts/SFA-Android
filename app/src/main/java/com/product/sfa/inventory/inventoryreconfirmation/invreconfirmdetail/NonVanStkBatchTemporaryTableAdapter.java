package com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class NonVanStkBatchTemporaryTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_NON_VAN_STK_BATCH_TEMP = "tb_non_vanStk_BatchTemp";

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

    private static final String NEWLY_ADDED= "status";
    private static final String DSP_SERIAL_ID= "dsp_serial_id";

    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_TABLE_NON_VAN_STK_BATCH_TEMP = "CREATE TABLE " + TABLE_NON_VAN_STK_BATCH_TEMP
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
            + NEWLY_ADDED+ " TEXT,"
            + DSP_SERIAL_ID+ " TEXT,"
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
        db.execSQL(CREATE_TABLE_NON_VAN_STK_BATCH_TEMP);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NON_VAN_STK_BATCH_TEMP);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NON_VAN_STK_BATCH_TEMP + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_NON_VAN_STK_BATCH_TEMP);
    }


    public static int insertAllDetailsData(String Item_id,String Batch_no,String Batch_date,String Batch_uom,String Batch_qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.execSQL("delete from "+ TABLE_INV_RECONFIRM_BATCH +" where batch_no = " + Batch_no);
            db.execSQL("delete from "+ TABLE_NON_VAN_STK_BATCH_TEMP );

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

            values.put(NEWLY_ADDED, "N");

            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_NON_VAN_STK_BATCH_TEMP, null, values);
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
            db.delete(TABLE_NON_VAN_STK_BATCH_TEMP,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteBatchRecord(String batchNo) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_NON_VAN_STK_BATCH_TEMP,BATCH_NO + " = ?" ,
                new String[]{batchNo});

        db.close();

    }
    public static void deleteBatchItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NON_VAN_STK_BATCH_TEMP,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NON_VAN_STK_BATCH_TEMP +" WHERE " +  ITEM_ID + "= ? ";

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
                data.setStatus(cursor.getString(cursor.getColumnIndex(NEWLY_ADDED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void update_Total_qty(String ItemId,String batchNumber,String Phy_stk,String PhyHuom,String PhyHQty,String PhyLuom,String PhyLQty) {    //,String BatchQty
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ITEM_ID, ItemId );
        values.put(BATCH_NO, batchNumber );
//        values.put(BATCH_QTY, BatchQty );
        values.put(PHY_STK, Phy_stk );
        values.put(PHY_STK_H, PhyHQty );
        values.put(PHY_STK_H_UOM, PhyHuom );
        values.put(PHY_STK_L, PhyLQty);
        values.put(PHY_STK_L_UOM, PhyLuom);
//        values.put(ADJ_QTY, AdjQty );
//        values.put(ADJ_QTY_H, AdjQty_h );
//        values.put(ADJ_QTY_H_UOM, AdjH_uom );
//        values.put(ADJ_QTY_L, AdjQty_l );
//        values.put(ADJ_QTY_L_UOM, AdjL_uom );

        values.put(NEWLY_ADDED, "N" );
        // updating row

        db.update(TABLE_NON_VAN_STK_BATCH_TEMP, values, BATCH_NO + " = ? ", new String[]{batchNumber});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForUpload() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NON_VAN_STK_BATCH_TEMP ;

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
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForUpload(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NON_VAN_STK_BATCH_TEMP ;

//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPhy_stk(cursor.getString(cursor.getColumnIndex(PHY_STK)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    @SuppressLint("Range")
    public static int IsBatchNumberExits(String itmId, String number) {
        int isExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NON_VAN_STK_BATCH_TEMP +  " WHERE " + ITEM_ID + " = "+itmId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
    public static int insertBatchDataInsideBatch(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.execSQL("delete from "+ TABLE_NON_VAN_STK_BATCH_TEMP );

            ContentValues values = new ContentValues();
            int num = IsNumberExits(model.getBatchNumber(), db);
            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatchNumber());
//            values.put(BATCH_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(PHY_STK, model.getPhy_stk());
            values.put(ADJ_QTY, model.getAdjQty());
            values.put(BATCH_QTY, model.getBatchQty());
//            values.put(PHY_STK_H, model.getPhy_StkH());
//            values.put(PHY_STK_H_UOM, model.getPhy_StkH_uom());
//            values.put(PHY_STK_L, model.getPhy_StkL());
//            values.put(PHY_STK_L_UOM, model.getPhy_StkL_uom());
            values.put(NEWLY_ADDED, "Y");

            if(num == 0) {
                insertNo = (int) db.insert(TABLE_NON_VAN_STK_BATCH_TEMP, null, values);
            }
//            else {
//                Toast.makeText( context,"Same batch number and exp.date  is not allowed", Toast.LENGTH_SHORT).show();
//            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static int IsNumberExits(String number, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_NON_VAN_STK_BATCH_TEMP + " WHERE " + BATCH_NO + " = ?";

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






}

