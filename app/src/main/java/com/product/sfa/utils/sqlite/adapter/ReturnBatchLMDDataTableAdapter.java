package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ReturnBatchLMDDataTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_RETURN_BATCH_LMD = "tb_return_batchLmd";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String EXP_DATE = "exp_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";
    private static final String REASON_ID = "reason_id";
    private static final String CUS_ID = "cus_id";
    private static final String DEL_QTY = "del_qty";
    private static final String SPEC = "spec";
    private static final String IS_CHECKED = "is_checked";
    private static final String REQUEST_NUMBER = "request_number";
    private static final String SALES_NUMBER = "sales_number";
    private static final String REQUEST_ID = "request_ID";
    private static final String PRM_ID = "prm_ID";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String BATCH_FLAG = "batch_flag";
    private static final String RET_TYPE = "ret_Type";
    private static final String TRANS_TYPE = "trans_Type";
    private static final String PAGE_RET_TYPE = "page_ret_Type";
    private static final String SLB_SAL_ID = "slb_sal_ID";
    private static final String SAL_ID = "sal_ID";
    private static final String INV_NUMBER = "Inv_Number";
    private static final String ADD_STATUS = "add_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_RETURN_BATCH_LMD_TABLE = "CREATE TABLE " + TABLE_RETURN_BATCH_LMD
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + EXP_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + REASON_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + SPEC + " TEXT,"
            + REQUEST_NUMBER + " TEXT,"
            + SALES_NUMBER + " TEXT,"
            + CLD_CLR_ID + " TEXT,"
            + BATCH_FLAG + " TEXT,"
            + RET_TYPE + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + PAGE_RET_TYPE + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + DEL_QTY + " TEXT,"
            + REQUEST_ID + " TEXT,"
            + PRM_ID + " TEXT,"
            + SLB_SAL_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + INV_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + ADD_STATUS + " TEXT"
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
        db.execSQL(CREATE_RETURN_BATCH_LMD_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BATCH_LMD);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RETURN_BATCH_LMD + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RETURN_BATCH_LMD);
    }

    public static int insertAllBatchData(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            //  int num = IsNumberExits(model.getItemId(),model.getBatch_Code(), db);
            // int num = IsNumberExits(model.getItemId(),db);
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(EXP_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(CUS_ID, model.getCusID());
            values.put(DEL_QTY, model.getDelQty());
            values.put(SPEC, model.getSpec());
            values.put(CUS_ID, model.getCusID());
            values.put(REQUEST_NUMBER, model.getRequestNumber());
            values.put(SALES_NUMBER, model.getSalesNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(REQUEST_ID, model.getReqId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(ADD_STATUS, model.getAdd_status());
            values.put(TRANS_TYPE, model.getTransType());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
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

    public static int insertAllBatchDataSerial(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("DROP TABLE IF EXISTS TABLE_TEMP_SERIAL_RETURN");

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from "+ TABLE_RETURN_BATCH_LMD +" where batch_no = '" + model.get(i).getBatch_Code() + "' ");
                values.put(CLD_CLR_ID, "");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(DEL_QTY, model.get(i).getDelQty());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(REQUEST_NUMBER, model.get(i).getRequestNumber());
                values.put(SALES_NUMBER, model.get(i).getSalesNumber());
                values.put(IS_CHECKED, model.get(i).getChecked());
                values.put(REQUEST_ID, model.get(i).getReqId());
                values.put(BATCH_FLAG, model.get(i).getBatchFlag());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(PAGE_RET_TYPE, model.get(i).getPageRetType());
                values.put(SAL_ID, model.get(i).getSalId());
                values.put(SLB_SAL_ID, model.get(i).getSlbSalId());
                values.put(INV_NUMBER, model.get(i).getInvoiceNumber());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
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


    @SuppressLint("Range")
    public static int insertRestrictedReturnAllBatchDatas(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

//            for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
            int itmid = IsItemExitsBatchRE(model.getItemId(), model.getRequestNumber(), model.getBatch_Code(), model.getPageRetType(), db);

//                if(itmid == 0) {
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(EXP_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(CUS_ID, model.getCusID());
            values.put(DEL_QTY, model.getDelQty());
            values.put(SPEC, model.getSpec());
            values.put(CUS_ID, model.getCusID());
            values.put(REQUEST_NUMBER, model.getRequestNumber());
            values.put(SALES_NUMBER, model.getSalesNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(REQUEST_ID, model.getReqId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
                int val=0;
                //    final SQLiteDatabase db = open();
                Cursor cursor = db.rawQuery(selectQuery, new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

                if (cursor != null) {
                    cursor.moveToFirst();
                    while (!cursor.isAfterLast()) {
                        val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                        ContentValues value = new ContentValues();
                        value.put(BATCH_QTY, val +Integer.parseInt(model.getBatchQty()) );
                        // updating row
                        db.update(TABLE_RETURN_BATCH_LMD, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

                        cursor.moveToNext();
                    }
                    cursor.close();
                }
            }
//            }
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
    public static ArrayList<BatchArrayList> getAllBatchDataUsingHeaderr(String itemId, String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setSysQty("0");
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderr(String itemId, String headId,String type,String page) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? AND " +  TRANS_TYPE + "= ? AND " +  PAGE_RET_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type,page});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setSysQty("0");
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeader(String itemId, String headId,String type,String page) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? AND " +  RET_TYPE + "= ? AND " +  PAGE_RET_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type,page});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setSysQty("0");
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

//    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice() {
//
//        ArrayList<BatchArrayList> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
//                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                data.setSysQty("0");
////                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
////                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }

    public static int insertOpenAllBatchDatas(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits(model.get(i).getItemId(), model.get(i).getCld_clr_id(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),db);

//                if(itmid == 0) {
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(DEL_QTY, model.get(i).getDelQty());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(REQUEST_NUMBER, model.get(i).getRequestNumber());
                values.put(SALES_NUMBER, model.get(i).getSalesNumber());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(REQUEST_ID, model.get(i).getReqId());
                values.put(BATCH_FLAG, model.get(i).getBatchFlag());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(PAGE_RET_TYPE, model.get(i).getPageRetType());
                values.put(SLB_SAL_ID, model.get(i).getSlbSalId());
                values.put(SAL_ID, model.get(i).getSalId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
                }
            }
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

    public static int insertResAllBatchDatas(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits(model.get(i).getItemId(), model.get(i).getCld_clr_id(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),db);

//                if(itmid == 0) {
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(DEL_QTY, model.get(i).getDelQty());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(REQUEST_NUMBER, model.get(i).getRequestNumber());
                values.put(SALES_NUMBER, model.get(i).getSalesNumber());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(REQUEST_ID, model.get(i).getReqId());
                values.put(BATCH_FLAG, model.get(i).getBatchFlag());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(PAGE_RET_TYPE, model.get(i).getPageRetType());
                values.put(SLB_SAL_ID, model.get(i).getSlbSalId());
                values.put(SAL_ID, model.get(i).getSalId());
                values.put(INV_NUMBER, model.get(i).getInvoiceNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
                }
            }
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
    public static int insertResBBFAllBatchDatas(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits(model.get(i).getItemId(), model.get(i).getCld_clr_id(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),db);

//                if(itmid == 0) {
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(DEL_QTY, model.get(i).getDelQty());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CUS_ID, model.get(i).getCusID());
                values.put(REQUEST_NUMBER, model.get(i).getRequestNumber());
                values.put(SALES_NUMBER, model.get(i).getSalesNumber());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(REQUEST_ID, model.get(i).getReqId());
                values.put(BATCH_FLAG, model.get(i).getBatchFlag());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(PAGE_RET_TYPE, model.get(i).getPageRetType());
                values.put(SLB_SAL_ID, model.get(i).getSlbSalId());
                values.put(SAL_ID, model.get(i).getSalId());
                values.put(INV_NUMBER, model.get(i).getInvoiceNumber());
                values.put(PRM_ID, model.get(i).getPrmId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
                }
            }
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

    @SuppressLint("Range")
    public static int IsItemExits(String itmId, String salNo, String batchNo, String retType,String pageRetType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + " = ? and " + CLD_CLR_ID + " = ? and " + BATCH_NO + " = ? and " + RET_TYPE + " = ? and " + PAGE_RET_TYPE + " = ? ";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, salNo, batchNo,retType,pageRetType});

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
    public static boolean IsExists(String itmId, String batchNo,String reqNo) {
        boolean isExists = false;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_RETURN_BATCH_LMD +
                " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND "+ REQUEST_NUMBER +" = ?";
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, batchNo, reqNo});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(0);
                isExists = count > 0;
            }
            cursor.close();
        }

        return isExists;
    }

    @SuppressLint("Range")
    public static int IsItemExitsBatchRE(String itmId, String reqNo, String batchNo, String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, reqNo, batchNo,pageType});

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

    public static void deleteTempTable(String returnNo) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
            db.delete(TABLE_RETURN_BATCH_LMD, REQUEST_NUMBER + " = '" + returnNo + "'", null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList< com.product.sfa.inventory.loadin.batch.BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList< com.product.sfa.inventory.loadin.batch.BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? GROUP BY " + BATCH_NO;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadin.batch.BatchArrayList data = new  com.product.sfa.inventory.loadin.batch.BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList< com.product.sfa.inventory.loadin.batch.BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusId,String transType) {

        ArrayList< com.product.sfa.inventory.loadin.batch.BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + TRANS_TYPE + " = ? GROUP BY " + BATCH_NO;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadin.batch.BatchArrayList data = new  com.product.sfa.inventory.loadin.batch.BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice>getAllBatchDataSC() {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSalesNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String salNo) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + CLD_CLR_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSalesNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId, String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId,retType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static void update_Total_qty(String req_qty, String reasonId, String itemId, String batchNo, String spec, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ? ", new String[]{batchNo, itemId, spec, transType});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }
    public static void update_Total_qty(String req_qty, String reasonId, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ? ", new String[]{batchNo, itemId, spec, transType});
        db.close();
        //return status;
    }

    public static void update_Total_qty_serial(String req_qty, String reasonId, String itemId, String batchNo, String spec, String checkedFlag) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        values.put(IS_CHECKED, checkedFlag);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }
    public static void update_Total_qty_serial(String req_qty, String reasonId, String itemId, String batchNo, String spec, String checkedFlag, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        values.put(IS_CHECKED, checkedFlag);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ? ", new String[]{batchNo, itemId, spec,transType});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

//    public static void deleteSerialData(String serialNo) {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        int count = 0;
//
//        try {
//            count = (int) db.delete(TABLE_RETURN_BATCH_LMD, BATCH_NO + " = '" + serialNo + "'", null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
public static void deleteSerialData(String serialNo, String itemID, String reqNo) {
    final SQLiteDatabase db = open();
    db.beginTransaction();
    int count = 0;

    try {
        count = db.delete(
                TABLE_RETURN_BATCH_LMD,
                BATCH_NO + " = ? AND " + ITEM_ID + " = ? AND " + REQUEST_NUMBER + " = ?",
                new String[]{serialNo, itemID, reqNo}
        );
        Log.d("DELETE_COUNT", "Rows deleted: " + count);
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Log.e(TAG, "deleteSerialData exception: " + e.getMessage());
    } finally {
        db.endTransaction();
        db.close();
    }
}

    public static void updateHeaderId(String headerId, String reqId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLD_CLR_ID, headerId);
        db.update(TABLE_RETURN_BATCH_LMD, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, spec, cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void deleteSerialRecord(String batchNo) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, ITEM_ID + " = ?",
                new String[]{itemid});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_RETURN_BATCH_LMD, values, ITEM_ID + " = ?", new String[]{itemId});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchOpenDataNotUpload(String headerId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + CLD_CLR_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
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
//    public static void update_Total_qty(String itemId,String delNo) {
//        int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(BATCH_QTY, "0");
//        // updating row
//
//        db.update(TABLE_RETURN_BATCH, values,  ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ?", new String[]{itemId,delNo});
//        db.close();
//        //return status;
//    }

    public static void deleteBatch(String itemId,String BatchNo,String salNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + SALES_NUMBER + " = ?", new String[]{itemId,BatchNo,salNo});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static String getReqQty(String invNumber, String itemId, String salId, String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DEL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String IsBatchNumberExits(String itmId,String batchNo,String reqNo,String spec) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD +  " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND "+ REQUEST_NUMBER +" = ? AND "+ SPEC +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, batchNo, reqNo,spec});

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
    public static void deleteItemBatch(String itemId,String spec) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, ITEM_ID + " = ? AND "+ SPEC +" = ?", new String[]{itemId,spec});

        db.close();
    }

    public static ArrayList<BatchArrayList> getAllBatchDataNewCheckedData(String itemId, String reqId) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL Query to fetch data
            String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD
                    + " WHERE is_checked='Y' AND "
                    + ITEM_ID + " = ? AND "
                    + REQUEST_NUMBER + " = ?";

            // Log the query and parameters for debugging
            Log.d("BatchDataQuery", "Query: " + selectQuery);
            Log.d("BatchDataParams", "itemId: " + itemId + ", reqId: " + reqId );

            // Open database connection
            db = open();

            // Execute the query
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqId});

            // Check if cursor has data
            if (cursor != null && cursor.getCount() > 0) {
                Log.d("BatchData", "Rows found: " + cursor.getCount());
                cursor.moveToFirst();

                // Process each row
                while (!cursor.isAfterLast()) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_NO)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow(EXP_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_UOM)));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_QTY)));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ID)));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow(DEL_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow(IS_CHECKED)));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow(SPEC)));
//                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow(RRD_RRH_ID)));
//                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow(RET_ID)));

                    // Add to the model list
                    model.add(data);

                    // Move to the next row
                    cursor.moveToNext();
                }
            } else {
                Log.d("BatchData", "No rows found for the given query.");
            }
        } catch (Exception e) {
            Log.e("BatchDataError", "Error fetching batch data: " + e.getMessage(), e);
        } finally {
            // Close the cursor and database to avoid memory leaks
            if (cursor != null) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }

        // Return the populated list or an empty list if no data is found
        return model;
    }
    public static ArrayList<BatchArrayList> getAllBatchDataNewCheckedData(String itemId, String reqId, String transType) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL Query to fetch data
            String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH_LMD
                    + " WHERE  "
                    + ITEM_ID + " = ? AND "
                    + REQUEST_NUMBER + " = ? AND "
                    + TRANS_TYPE + " = ?";

            // Log the query and parameters for debugging
            Log.d("BatchDataQuery", "Query: " + selectQuery);
            Log.d("BatchDataParams", "itemId: " + itemId + ", reqId: " + reqId );

            // Open database connection
            db = open();

            // Execute the query
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqId,transType});

            // Check if cursor has data
            if (cursor != null && cursor.getCount() > 0) {
                Log.d("BatchData", "Rows found: " + cursor.getCount());
                cursor.moveToFirst();

                // Process each row
                while (!cursor.isAfterLast()) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_NO)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow(EXP_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_UOM)));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow(BATCH_QTY)));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ID)));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow(DEL_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow(IS_CHECKED)));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow(SPEC)));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow(TRANS_TYPE)));
//                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow(RRD_RRH_ID)));
//                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow(RET_ID)));

                    // Add to the model list
                    model.add(data);

                    // Move to the next row
                    cursor.moveToNext();
                }
            } else {
                Log.d("BatchData", "No rows found for the given query.");
            }
        } catch (Exception e) {
            Log.e("BatchDataError", "Error fetching batch data: " + e.getMessage(), e);
        } finally {
            // Close the cursor and database to avoid memory leaks
            if (cursor != null) {
                cursor.close();
            }
            if (db != null && db.isOpen()) {
                db.close();
            }
        }

        // Return the populated list or an empty list if no data is found
        return model;
    }

    public static void deleteTempSerialDataTable(String returnNo,String itemId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
//            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);
            db.delete(TABLE_RETURN_BATCH_LMD,
                    REQUEST_NUMBER + " = ? AND " + ITEM_ID + " = ? AND "+ADD_STATUS + " = ?",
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
        db.update(TABLE_RETURN_BATCH_LMD, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ?"   , new String[]{itemId,reqno});
        db.close();
        //return status;
    }
    public static void UpdateCheckedAndSerialStatus(String itemId, String isChecked, String reqno, String transType) {
        final SQLiteDatabase db = open();

        try {
            db.beginTransaction();

            ContentValues checkValues = new ContentValues();
            checkValues.put(IS_CHECKED, isChecked);
            db.update(
                    TABLE_RETURN_BATCH_LMD,
                    checkValues,
                    ITEM_ID + " = ? AND " + REQUEST_NUMBER + " = ? AND " + TRANS_TYPE + " = ?",
                    new String[]{itemId, reqno, transType}
            );

            ContentValues addValues = new ContentValues();
            addValues.put(ADD_STATUS, "Y");
            db.update(
                    TABLE_RETURN_BATCH_LMD,
                    addValues,
                    ITEM_ID + " = ? AND " + REQUEST_NUMBER + " = ? AND " + ADD_STATUS + " = ? AND " + TRANS_TYPE + " = ?",
                    new String[]{itemId, reqno, "N", transType}
            );
            Log.d("UpdateDebug", "itemId=" + itemId + ", reqno=" + reqno + ", transType=" + transType + ", isChecked=" + isChecked);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked,String reqno, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_RETURN_BATCH_LMD, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ? and " + TRANS_TYPE + " = ? "   , new String[]{itemId,reqno,transType});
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
        db.update(TABLE_RETURN_BATCH_LMD, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ?  and " + ADD_STATUS + " = ? and " + TRANS_TYPE + " = ? "  , new String[]{itemId,reqno,"N",transType});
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
        db.update(TABLE_RETURN_BATCH_LMD, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ?  and " + ADD_STATUS + " = ?"  , new String[]{itemId,reqno,"N"});
        db.close();
        //return status;
    }


    public static ArrayList<BatchArrayList> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId, int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL query for pagination
            String selectQuery = "SELECT L.item_id, L.batch_no, L.batch_uom, L.reason_id, L.del_qty, L.request_number, " +
                    "L.sales_number, L.request_ID, L.batch_flag, L.ret_Type, L.page_ret_Type, L.created_date, L.spec,L.cus_id, " +
                    "ifnull(L.is_checked, T.is_checked) as is_checked " +
                    "FROM tb_return_batchLmd L " +
                    "LEFT OUTER JOIN tb_Temp_Serial_return T " +
                    "ON L.item_id = T.item_id AND L.batch_no = T.batch_no " +
                    "WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ? " +
                    "LIMIT 200 OFFSET " + ((count - 1) * 200);

            // Open database
            db = open();
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId});

            // Process query results
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("batch_no")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Assuming EXP_DATE is created_date
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("batch_uom")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("del_qty"))); // Assuming BATCH_QTY is del_qty
                    data.setCusID(cusId); // Already passed as a parameter
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("del_qty")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow("spec")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("request_ID"))); // Assuming RRD_RRH_ID is request_ID
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("sales_number"))); // Assuming RET_ID is sales_number
                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Log or handle error here
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return model;
    }

    public static ArrayList<BatchArrayList> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId, int count, String transType) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL query for pagination
            String selectQuery = "SELECT L.item_id, L.batch_no, L.batch_uom, L.reason_id, L.del_qty, L.request_number, " +
                    "L.sales_number, L.request_ID, L.batch_flag, L.ret_Type, L.page_ret_Type, L.created_date, L.spec,L.cus_id, " +
                    "ifnull(L.is_checked, T.is_checked) as is_checked, L.trans_Type " +
                    "FROM tb_return_batchLmd L " +
                    "LEFT OUTER JOIN tb_Temp_Serial_return T " +
                    "ON L.item_id = T.item_id AND L.batch_no = T.batch_no " +
                    "WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ? AND L.trans_Type = ?  " +
                    "LIMIT 200 OFFSET " + ((count - 1) * 200);

            // Open database
            db = open();
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId, transType});

            // Process query results
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("batch_no")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Assuming EXP_DATE is created_date
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("batch_uom")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("del_qty"))); // Assuming BATCH_QTY is del_qty
                    data.setCusID(cusId); // Already passed as a parameter
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("del_qty")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow("spec")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("request_ID"))); // Assuming RRD_RRH_ID is request_ID
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("sales_number"))); // Assuming RET_ID is sales_number
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow("trans_Type"))); // Assuming RET_ID is sales_number
                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Log or handle error here
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return model;
    }
    public static int getBatchDataCount(String itemId, String reqNumber, String spec, String cusId) {
        int totalCount = 0;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL query to get the count of batches
            String countQuery = "SELECT COUNT(*) AS total_count " +
                    "FROM tb_return_batchLmd L " +
                    "LEFT OUTER JOIN tb_Temp_Serial_return T " +
                    "ON L.item_id = T.item_id AND L.batch_no = T.batch_no " +
                    "WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ?";

            // Open database
            db = open();
            cursor = db.rawQuery(countQuery, new String[]{itemId, reqNumber, spec, cusId});

            // Process the query result
            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(cursor.getColumnIndexOrThrow("total_count"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Log or handle error here
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return totalCount;
    }
    public static int getBatchDataCount(String itemId, String reqNumber, String spec, String cusId, String transType) {
        int totalCount = 0;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL query to get the count of batches
            String countQuery = "SELECT COUNT(*) AS total_count " +
                    "FROM tb_return_batchLmd L " +
                    "LEFT OUTER JOIN tb_Temp_Serial_return T " +
                    "ON L.item_id = T.item_id AND L.batch_no = T.batch_no " +
                    "WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ? AND L.trans_Type = ?";

            // Open database
            db = open();
            cursor = db.rawQuery(countQuery, new String[]{itemId, reqNumber, spec, cusId,transType});

            // Process the query result
            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(cursor.getColumnIndexOrThrow("total_count"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            // Log or handle error here
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return totalCount;
    }

    public static int insertAllSerialDataScheduled(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            //  int num = IsNumberExits(model.getItemId(),model.getBatch_Code(), db);
            // int num = IsNumberExits(model.getItemId(),db);
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(EXP_DATE, model.getBatch_Date());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_QTY, model.getBatchQty());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(CUS_ID, model.getCusID());
            values.put(DEL_QTY, model.getDelQty());
            values.put(SPEC, "S");
            values.put(CUS_ID, model.getCusID());
            values.put(REQUEST_NUMBER, model.getRequestNumber());
            values.put(SALES_NUMBER, model.getInvoiceNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(REQUEST_ID, model.getReqId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
//            values.put(RET_ID, model.getSalId());
//            values.put(RRD_RRH_ID, model.getSlbSalId());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_RETURN_BATCH_LMD, null, values);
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
    public static void deleteByReqNumber(String returnNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH_LMD, REQUEST_NUMBER + " = ?  " ,
                new String[]{returnNumber});

        db.close();
    }
    public static void deleteTable() {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RETURN_BATCH_LMD, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateCheckedStatus(String itemId, String batchCode, String requestNumber, String checked, String transType) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put("is_checked", checked);

        db.update(
                "tb_return_batchLmd",
                values,
                "item_id = ? AND batch_no = ? AND request_number = ? AND trans_Type = ?",
                new String[]{itemId, batchCode, requestNumber, transType}
        );

        db.close();
    }


}
