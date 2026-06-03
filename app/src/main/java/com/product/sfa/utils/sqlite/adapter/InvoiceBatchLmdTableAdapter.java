package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvoiceBatchLmdTableAdapter {
    private static final String TAG = "DBDeliveryBatchLmdAdapters";

    //Table Name
    private static final String TABLE_INVOICE_BATCH_LMD = "tb_invoice_batch_lmd";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String DSP_ID = "dsp_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String REASON_ID = "reason_id";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String HEADER_ID = "header_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String RET_TYPE = "ret_Type";
    private static final String IS_CHECKED = "is_checked";
    private static final String ADD_STATUS = "add_status";
    private static final String TRANS_TYPE = "trans_type";


    //Create table query
    private static final String CREATE_INVOICE_BATCH_TABLE = "CREATE TABLE " + TABLE_INVOICE_BATCH_LMD
//    itmID, prdID,
//    ExpDate,Expiry,OrdQty, OrderedQty, baseUOM,UOM,AdjQty,AdjustedQty,LIQty,
//    LoadInQty,  dnsNumber,BatchNo,TransType,  ReturnType
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + REASON_ID + " TEXT,"
            + HEADER_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + RET_TYPE + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + ADD_STATUS + " TEXT,"
            + TRANS_TYPE + " TEXT"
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
        db.execSQL(CREATE_INVOICE_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_BATCH_LMD);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_BATCH_LMD + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVOICE_BATCH_LMD);
    }
    public static int insertAllBatchData(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            String sql = "DELETE FROM " + TABLE_INVOICE_BATCH_LMD + " WHERE batch_no = ? AND item_id = ? AND header_id = ? AND trans_type = ?";
            db.execSQL(sql, new Object[]{model.getBatch_Code(), model.getItemId(),model.getRequestNumber(), model.getTransType()});

            ContentValues values = new ContentValues();
            //  int num = IsNumberExits(model.getItemId(),model.getBatch_Code(), db);
            // int num = IsNumberExits(model.getItemId(),db);
            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(SYS_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(LI_QTY, model.getDelQty());
            values.put(RET_TYPE, model.getRetType());
            values.put(HEADER_ID, model.getRequestNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(TRANS_TYPE, model.getTransType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_INVOICE_BATCH_LMD, null, values);
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBatch exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //  db.execSQL("delete from "+ TABLE_INVOICE_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                db.execSQL("delete from "+ TABLE_INVOICE_BATCH_LMD +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
                        +" and dsp_id = "  + model.get(i).getDspId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(HEADER_ID, model.get(i).getHeader_id());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_INVOICE_BATCH_LMD, null, values);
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

    public static ArrayList<BatchArrayList> getAllBatchOpenDataNotUpload(String headerId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_BATCH_LMD + " WHERE " + HEADER_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CREATED_BY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void deleteSerialData(String serialNo, String itemID, String reqNo) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int count = 0;

        try {
            count = db.delete(
                    TABLE_INVOICE_BATCH_LMD,
                    BATCH_NO + " = ? AND " + ITEM_ID + " = ? AND " + HEADER_ID + " = ?",
                    new String[]{serialNo, itemID, reqNo}
            );
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteSerialData exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    public static void deleteByReqNumber(String returnNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVOICE_BATCH_LMD, HEADER_ID + " = ?  " ,
                new String[]{returnNumber});

        db.close();
    }
    public static int insertAllSerialDataScheduled(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            //  int num = IsNumberExits(model.getItemId(),model.getBatch_Code(), db);
            // int num = IsNumberExits(model.getItemId(),db);
            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(SYS_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(LI_QTY, model.getDelQty());
            values.put(RET_TYPE, model.getRetType());
            values.put(HEADER_ID, model.getRequestNumber());
            values.put(IS_CHECKED, model.getChecked());
//            values.put(RET_ID, model.getSalId());
//            values.put(RRD_RRH_ID, model.getSlbSalId());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_INVOICE_BATCH_LMD, null, values);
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
    public static void deleteTempSerialDataTable(String returnNo,String itemId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
//            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);
            db.delete(TABLE_INVOICE_BATCH_LMD,
                    HEADER_ID + " = ? AND " + ITEM_ID + " = ? AND "+ADD_STATUS + " = ?",
                    new String[]{returnNo, itemId, "N"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateCheckedStatus(String itemId,String isChecked,String reqno) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_INVOICE_BATCH_LMD, values, ITEM_ID + " = ?  and " + HEADER_ID + " = ?"   , new String[]{itemId,reqno});
        db.close();
        //return status;
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked,String reqno, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_INVOICE_BATCH_LMD, values, ITEM_ID + " = ?  and " + HEADER_ID + " = ? and " + TRANS_TYPE + " = ? "   , new String[]{itemId,reqno,transType});
        db.close();
        //return status;
    }
    public static void UpdateADDSerialStatus(String itemId,String reqno) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADD_STATUS, "Y" );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_INVOICE_BATCH_LMD, values, ITEM_ID + " = ?  and " + HEADER_ID + " = ?  and " + ADD_STATUS + " = ?"  , new String[]{itemId,reqno,"N"});
        db.close();
        //return status;
    }

    public static void UpdateADDSerialStatus(String itemId,String reqno, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADD_STATUS, "Y" );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_INVOICE_BATCH_LMD, values, ITEM_ID + " = ?  and " + HEADER_ID + " = ?  and " + ADD_STATUS + " = ? and " + TRANS_TYPE + "= ? "  , new String[]{itemId,reqno,"N",transType});
        db.close();
        //return status;
    }
    public static void update_Total_qty_serial(String req_qty, String reasonId, String itemId, String batchNo, String checkedFlag) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(SYS_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        values.put(IS_CHECKED, checkedFlag);
        // updating row

        db.update(TABLE_INVOICE_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNo, itemId});
        db.close();
        //return status;
    }

    public static void update_Total_qty_serial(String req_qty, String reasonId, String itemId, String batchNo, String checkedFlag, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(SYS_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        values.put(IS_CHECKED, checkedFlag);
        // updating row

        db.update(TABLE_INVOICE_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNo, itemId,transType});
        db.close();
        //return status;
    }
}
