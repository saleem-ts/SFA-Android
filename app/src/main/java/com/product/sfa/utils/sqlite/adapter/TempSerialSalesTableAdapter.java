package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempSerialSalesTableAdapter {

    private static final String TAG = "DBTempSerialSalesAdapters";

    //Table Name
    private static final String TABLE_TEMP_LOAD_IN_DETAILS = "tb_Temp_Serial_Sales";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_NO = "batch_no";
    private static final String LIH_ID = "lih_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LI_QTY = "liqty";
    private static final String ADJ_QTY = "adjqty";
    private static final String CHECKED = "checked";
    private static final String SPEC = "spec";
    private static final String IS_CHECKED = "is_checked";
    private static final String VANSTK_QTY = "vanstk_qty";
    private static final String RET_TYPE = "ret_Type";
    private static final String PRM_ID = "Prm_Id";

    //Create table query
    private static final String CREATE_TEMP_LOADIN_DETAILS_TABLE = "CREATE TABLE " + TABLE_TEMP_LOAD_IN_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LI_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + RET_TYPE + " TEXT,"
            + PRM_ID + " TEXT,"
            + VANSTK_QTY + " TEXT"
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
        db.execSQL(CREATE_TEMP_LOADIN_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_IN_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_LOAD_IN_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS);
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_LOAD_IN_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertAllBatchDataUpdatedFOC(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED,"Y");
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(LI_QTY, model.get(i).getLiQty());
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedFreegood(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, model.get(i).getIsChecked());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(LI_QTY, model.get(i).getLiQty());
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedFreegoodNew(ArrayList<BatchArrayList> model,String Checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, Checked);
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(LI_QTY, model.get(i).getLiQty());
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdated(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, model.get(i).getIsChecked());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(LI_QTY, model.get(i).getLiQty());
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatednew(ArrayList<BatchArrayList> model,String Checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CHECKED, Checked);
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(LI_QTY, model.get(i).getLiQty());
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());
                values.put(RET_TYPE, model.get(i).getTransType());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedInventory(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where dsp_serial_id = '" + model.get(i).getDspSerialId()+"'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatchNumber());
                values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedLoadTransfer(ArrayList<LoadTransferBatchDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = " + model.get(i).getBatch_no());

                db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + model.get(i).getBatch_no() + "'");

                values.put(ITEM_ID, model.get(i).getItem_id());
                values.put(BATCH_NO, model.get(i).getBatch_no());
                values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
                values.put(IS_CHECKED, model.get(i).getChecked());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedLoadTransferBR(ArrayList<LoadTransferBRBatchDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where dsp_serial_id = " + model.get(i).getDsp_serial_id());
                values.put(ITEM_ID, model.get(i).getItem_id());
                values.put(BATCH_NO, model.get(i).getBatch_no());
                values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
                values.put(IS_CHECKED, model.get(i).getChecked());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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
    public static int insertAllBatchDataUpdatedLoadout(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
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

    public static int insertAllBatchData(String itemid,String batchno,String serialid) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
//                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
            db.execSQL("delete from " + TABLE_TEMP_LOAD_IN_DETAILS + " where batch_no = '" + batchno + "'");

            values.put(ITEM_ID,itemid);
                values.put(BATCH_NO, batchno);
                values.put(DSP_SERIAL_ID, serialid);
                values.put(IS_CHECKED,"N");
               insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }public static int insertAllBatchDataLoad(String itemid,String batchno,String serialid,String vanstk,String adjqty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
                values.put(ITEM_ID,itemid);
                values.put(BATCH_NO, batchno);
                values.put(DSP_SERIAL_ID, serialid);
                values.put(CHECKED,"Y");
                values.put(VANSTK_QTY,vanstk);
                values.put(ADJ_QTY,adjqty);
               insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllBatchDataLoadin(String itemid,String batchno,String serialid,String spec,String liqty,String adjqty,String ischecked,String lih_id) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(SPEC,spec);
            values.put(LI_QTY,liqty);
            values.put(ADJ_QTY,adjqty);
            values.put(IS_CHECKED,ischecked);
            values.put(LIH_ID,lih_id);
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchData(String itemid,String batchno) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllSerialData(String itemid,String batchno,String liQty,String adjQty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
//            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(LI_QTY, liQty);
            values.put(ADJ_QTY, adjQty);
            values.put(CHECKED,"Y");
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllBatchDataSales(String itemid,String batchno,String serialid,String liqty,String checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
            values.put(ITEM_ID,itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY, liqty);
            values.put(CHECKED, checked);
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


    public static void deleteDetaildata(String itemid,String batchno,String serialid) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteDetaildata(String itemid,String batchno) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS +" where batch_no = '" + batchno + "' and item_id = '" + itemid + "' ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteDetaildataserial(String itemid, String batchno, String serialid) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Use parameterized queries to prevent SQL injection
            String sql = "DELETE FROM " + TABLE_TEMP_LOAD_IN_DETAILS + " WHERE batch_no = ?";
            db.execSQL(sql, new Object[]{batchno});

            db.setTransactionSuccessful();
        } catch (Exception e) {
//            Log.e(TAG, "deleteDetaildataserial exception: " + e.getMessage(), e);
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    public static void deleteDetaildataserial(String itemid, String batchno) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Use parameterized queries to prevent SQL injection
            String sql = "DELETE FROM " + TABLE_TEMP_LOAD_IN_DETAILS + " WHERE batch_no = ?";
            db.execSQL(sql, new Object[]{batchno});

            db.setTransactionSuccessful();
        } catch (Exception e) {
//            Log.e(TAG, "deleteDetaildataserial exception: " + e.getMessage(), e);
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_LOAD_IN_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataSl(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? AND (" + RET_TYPE + " IS NULL OR " + RET_TYPE + " != 'FC')";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    @SuppressLint("Range")
    public static ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> getAllBatchDataArr(String itemId) {

        ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadout.batch.BatchArrayList data = new com.product.sfa.inventory.loadout.batch.BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<LoadTransferBRBatchDataModel>getAllBatchDataserialBR(String itemId) {

        ArrayList<LoadTransferBRBatchDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadTransferBRBatchDataModel data = new LoadTransferBRBatchDataModel();
                data.setItem_id((itemId));
                data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(VANSTK_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<LoadTransferBatchDataModel>getAllBatchDataserial(String itemId) {

        ArrayList<LoadTransferBatchDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadTransferBatchDataModel data = new LoadTransferBatchDataModel();
                data.setItem_id((itemId));
                data.setBatch_no(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(VANSTK_QTY)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<TROUTBatchArrayList>getAllSerialData(String itemId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    @SuppressLint("Range")
    public static int getCountNew(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE   CHECKED='Y' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }


    @SuppressLint("Range")
    public static int getCountNewFG(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_LOAD_IN_DETAILS +" WHERE   CHECKED='Y' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    @SuppressLint("Range")
    public static boolean isdataexist(String itemId,String batchcode,String dspserialid ) {
        boolean isdataexist = false;


        // Select All Query
        String selectQuery = "SELECT batch_no FROM  tb_Temp_Serial_Adjust WHERE item_id='"+itemId+"' and batch_no='"+batchcode+"' and dsp_serial_id='"+dspserialid+"'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = true;
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static ArrayList<BatchArrayList> getAllBatchDataFOC(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_IN_DETAILS + " WHERE " + ITEM_ID + "= ?  ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
