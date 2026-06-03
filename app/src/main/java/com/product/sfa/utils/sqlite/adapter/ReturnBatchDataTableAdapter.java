package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class ReturnBatchDataTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_RETURN_BATCH = "tb_return_batch";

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
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String IS_UPLOAD = "Is_Upload";
    private static final String UPLOAD_STATUS = "upload_status";



    //Create table query
    private static final String CREATE_RETURN_BATCH_TABLE = "CREATE TABLE " + TABLE_RETURN_BATCH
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
            + WEIGHING_ITEM + " TEXT,"
            + IS_UPLOAD + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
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
        db.execSQL(CREATE_RETURN_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RETURN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RETURN_BATCH);
    }

    public static int insertAllBatchData(BatchArrayListInvoice model) {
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
            values.put(IS_UPLOAD, "N");
            values.put(UPLOAD_STATUS, "N");
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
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
            values.put(IS_UPLOAD, "N");
            values.put(UPLOAD_STATUS, "N");
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_RETURN_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderr(String itemId,String headId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? ";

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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderrPagination(String itemId,String headId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " +CLD_CLR_ID + "= ?   LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? ";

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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderrPagination1(String itemId,String headId, String retType, String page,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " +CLD_CLR_ID + "= ? AND " +
                RET_TYPE + " = ? AND " +
                TRANS_TYPE + " NOT IN ('BBFGR', 'BBFBR') AND " +
                PAGE_RET_TYPE + " = ?   LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,retType,page});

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
    public static ArrayList<BatchArrayList>getAllBatchDataUsingHeaderrPaginationNew(String itemId,String headId,String type,String page,String retInvoiceNumber,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " +CLD_CLR_ID + "= ? AND " +  TRANS_TYPE + "= ? AND " +  PAGE_RET_TYPE + "= ? AND " + INV_NUMBER + "= ?  LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type,page,retInvoiceNumber});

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
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? AND " +  TRANS_TYPE + "= ? AND " +  PAGE_RET_TYPE + "= ? ";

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
    public static ArrayList<BatchArrayList> getAllBatchDataUsingHeader(String itemId, String headId, String retType, String page) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        // Updated query to exclude "BBFGR" and "BBFBR"
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " +
                CLD_CLR_ID + " = ? AND " +
                RET_TYPE + " = ? AND " +
                TRANS_TYPE + " NOT IN ('BBFGR', 'BBFBR') AND " +
                PAGE_RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, headId, retType, page});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setSysQty("0");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataInvoiceUsingHeader(String itemId, String headId,String type,String page,String retInvoiceNumber) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? AND "+  CLD_CLR_ID + "= ? AND " +  TRANS_TYPE + "= ? AND " +  PAGE_RET_TYPE + "= ? AND " + INV_NUMBER + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,headId,type,page,retInvoiceNumber});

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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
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
    public static int insertOpenAllBatchDatas(SQLiteDatabase db, ArrayList<BatchArrayList> model) {
        int insertNo = 0;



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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
                }
            }
            //}


        // db.close();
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
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(INV_NUMBER, model.get(i).getInvoiceNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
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
    public static int insertResAllBatchDatas(SQLiteDatabase db, ArrayList<BatchArrayList> model) {
        int insertNo = 0;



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
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(INV_NUMBER, model.get(i).getInvoiceNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
                }
            }
            //}


        // db.close();
        return insertNo;
    }


    public static int insertResReturnAllBatchDatas(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits1(model.get(i).getItemId(), model.get(i).getCld_clr_id(),model.get(i).getInvoiceNumber(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),model.get(i).getTransType(),db);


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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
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
    public static int insertResReturnAllBatchDatas(SQLiteDatabase db, ArrayList<BatchArrayList> model) {
        int insertNo = 0;



//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits1(model.get(i).getItemId(), model.get(i).getCld_clr_id(),model.get(i).getInvoiceNumber(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),model.get(i).getTransType(),db);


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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
                }
            }
            //}


        // db.close();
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
                int itmid = IsItemExits1(model.get(i).getItemId(), model.get(i).getCld_clr_id(),model.get(i).getInvoiceNumber(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),model.get(i).getTransType(),db);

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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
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
    public static int insertResBBFAllBatchDatas(SQLiteDatabase db, ArrayList<BatchArrayList> model) {
        int insertNo = 0;



//            db.delete(TABLE_RETURN_BATCH, null, null);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                int itmid = IsItemExits1(model.get(i).getItemId(), model.get(i).getCld_clr_id(),model.get(i).getInvoiceNumber(), model.get(i).getBatch_Code(),model.get(i).getRetType(),model.get(i).getPageRetType(),model.get(i).getTransType(),db);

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
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(IS_UPLOAD, "N");
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid == 0) {
                    insertNo = (int) db.insert(TABLE_RETURN_BATCH, null, values);
                }
            }
            //}


        // db.close();
        return insertNo;
    }


    @SuppressLint("Range")
    public static int IsItemExits(String itmId, String salNo, String batchNo, String retType,String pageRetType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + CLD_CLR_ID + " = ? and " + BATCH_NO + " = ? and " + RET_TYPE + " = ? and " + PAGE_RET_TYPE + " = ? ";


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
    @SuppressLint("Range")
    public static int IsItemExitsInvoice(String itmId, String salNo,String invoiceNo, String batchNo, String retType,String pageRetType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + CLD_CLR_ID + " = ? and " + INV_NUMBER + " = ? and " + BATCH_NO + " = ? and " + RET_TYPE + " = ? and " + PAGE_RET_TYPE + " = ? ";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, salNo, invoiceNo, batchNo,retType,pageRetType});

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
    @SuppressLint("Range")
    public static int IsItemExits1(String itmId, String salNo,String invoiceNo, String batchNo, String retType,String pageRetType,String transtype, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + CLD_CLR_ID + " = ? and " + INV_NUMBER + " = ? and " + BATCH_NO + " = ? and " + RET_TYPE + " = ? and " + PAGE_RET_TYPE + " = ? and " + TRANS_TYPE + " = ? ";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, salNo,invoiceNo, batchNo,retType,pageRetType,transtype});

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

    @SuppressLint("Range")
    public static int IsItemExitsBatchRE(String itmId, String reqNo, String batchNo, String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
            db.delete(TABLE_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(SQLiteDatabase db, String salNo,String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ? ";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }

    public static ArrayList<BatchArrayListInvoice> getAllSerialData(String itemId, String reqNumber, String spec, String cusId,String flag) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + IS_UPLOAD + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,flag});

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
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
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
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH ;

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
    public static ArrayList<BatchArrayList>getAllBatchData(String salNo,String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataVoid(String salNo,String itemId,String transType,String InvNumber) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ? and " + INV_NUMBER + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType,InvNumber});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataVoid(SQLiteDatabase db,String salNo,String itemId,String transType,String InvNumber) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ? and " + INV_NUMBER + " = ? ";


        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType,InvNumber});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
       // db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataVoidOP(String salNo,String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataVoidOP(SQLiteDatabase db,String salNo,String itemId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + ITEM_ID + " = ? and " + TRANS_TYPE + " = ?";


        // Open database for Read / Write
       // final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo,itemId,transType});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        //db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId, String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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


    public static void update_Total_qty(String req_qty, String reasonId, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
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

        db.update(TABLE_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

    public static void deleteSerialData(String serialNo) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int count = 0;

        try {
            count = (int) db.delete(TABLE_RETURN_BATCH, BATCH_NO + " = '" + serialNo + "'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateHeaderId(String headerId, String reqId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLD_CLR_ID, headerId);
        db.update(TABLE_RETURN_BATCH, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

        db.delete(TABLE_RETURN_BATCH, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH, ITEM_ID + " = ?",
                new String[]{itemid});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_RETURN_BATCH, values, ITEM_ID + " = ?", new String[]{itemId});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchOpenDataNotUpload(String headerId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? ";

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

        db.delete(TABLE_RETURN_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + CLD_CLR_ID + " = ?", new String[]{itemId,BatchNo,salNo});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_RETURN_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static String getReqQty(String invNumber, String itemId, String salId, String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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
    @SuppressLint("Range")
    public static String getRetReqQty(String invNumber, String itemId, String salId, String btNumber,String flag) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + IS_UPLOAD + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber,flag});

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
    public static String getRetBatchQty(String invNumber, String itemId, String salId, String btNumber,String flag) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + IS_UPLOAD + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static void updateUploadFlag(String flag,String itemId,String BatchNo,String salNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD, flag);
        // updating row

        db.update(TABLE_RETURN_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + CLD_CLR_ID + " = ? ", new String[]{itemId,BatchNo,salNo});
        db.close();
        //return status;
    }
    public static void updateUploadFlag(SQLiteDatabase db,String flag,String itemId,String BatchNo,String salNo) {
        int status = -1;
        //final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD, flag);
        // updating row

        db.update(TABLE_RETURN_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + CLD_CLR_ID + " = ? ", new String[]{itemId,BatchNo,salNo});
        //db.close();
        //return status;
    }
    public static int getReqBuyQty(String itemId, String salId,String isUpload,String uploadStatus) {
        int totalQty = 0;

        final SQLiteDatabase db = open();

        // Check which PAGE_RET_TYPE values are present
        String typeCheckQuery = "SELECT DISTINCT " + PAGE_RET_TYPE +
                " FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN ('BBFGR', 'BBFBR')";

        Cursor typeCursor = db.rawQuery(typeCheckQuery, new String[]{itemId, salId,isUpload,uploadStatus});
        List<String> validTypes = new ArrayList<>();

        if (typeCursor != null) {
            while (typeCursor.moveToNext()) {
                validTypes.add(typeCursor.getString(0));
            }
            typeCursor.close();
        }

        if (!validTypes.isEmpty()) {
            // Build dynamic placeholders (?, ?, ...) based on number of types
            StringBuilder placeholders = new StringBuilder();
            for (int i = 0; i < validTypes.size(); i++) {
                placeholders.append("?");
                if (i < validTypes.size() - 1) {
                    placeholders.append(", ");
                }
            }

            String selectQuery = "SELECT SUM(" + DEL_QTY + ") AS total_qty FROM " + TABLE_RETURN_BATCH +
                    " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN (" + placeholders + ")";

            // Combine arguments: itemId, salId, followed by valid PAGE_RET_TYPE values
            String[] args = new String[2 + validTypes.size()];
            args[0] = itemId;
            args[1] = salId;
            for (int i = 0; i < validTypes.size(); i++) {
                args[2 + i] = validTypes.get(i);
            }

            Cursor cursor = db.rawQuery(selectQuery, args);

            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    int colIndex = cursor.getColumnIndex("total_qty");
                    if (colIndex != -1) {
                        totalQty = cursor.getInt(colIndex);
                    }
                }
                cursor.close();
            }
        }

        db.close();
        return totalQty;
    }

    public static double getReqBuyQtyDb(String itemId, String salId,String isUpload,String uploadStatus) {
        double totalQty = 0;

        final SQLiteDatabase db = open();

        // Check which PAGE_RET_TYPE values are present
        String typeCheckQuery = "SELECT DISTINCT " + PAGE_RET_TYPE +
                " FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN ('BBFGR', 'BBFBR')";

        Cursor typeCursor = db.rawQuery(typeCheckQuery, new String[]{itemId, salId,isUpload,uploadStatus});
        List<String> validTypes = new ArrayList<>();

        if (typeCursor != null) {
            while (typeCursor.moveToNext()) {
                validTypes.add(typeCursor.getString(0));
            }
            typeCursor.close();
        }

        if (!validTypes.isEmpty()) {
            // Build dynamic placeholders (?, ?, ...) based on number of types
            StringBuilder placeholders = new StringBuilder();
            for (int i = 0; i < validTypes.size(); i++) {
                placeholders.append("?");
                if (i < validTypes.size() - 1) {
                    placeholders.append(", ");
                }
            }

            String selectQuery = "SELECT SUM(" + DEL_QTY + ") AS total_qty FROM " + TABLE_RETURN_BATCH +
                    " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN (" + placeholders + ")";

            // Combine arguments: itemId, salId, followed by valid PAGE_RET_TYPE values
            String[] args = new String[2 + validTypes.size()];
            args[0] = itemId;
            args[1] = salId;
            for (int i = 0; i < validTypes.size(); i++) {
                args[2 + i] = validTypes.get(i);
            }

            Cursor cursor = db.rawQuery(selectQuery, args);

            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    int colIndex = cursor.getColumnIndex("total_qty");
                    if (colIndex != -1) {
                        totalQty = cursor.getDouble(colIndex);
                    }
                }
                cursor.close();
            }
        }

        db.close();
        return totalQty;
    }

//    public static int getBatchBuyQty(String itemId,String salId,String isUpload,String uploadStatus) {
//            int totalQty = 0;
//
//            final SQLiteDatabase db = open();
//
//            // Check which PAGE_RET_TYPE values are present
//            String typeCheckQuery = "SELECT DISTINCT " + PAGE_RET_TYPE +
//                    " FROM " + TABLE_RETURN_BATCH +
//                    " WHERE " + ITEM_ID + " = ? AND " + SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN ('BBFGR', 'BBFBR')";
//
//            Cursor typeCursor = db.rawQuery(typeCheckQuery, new String[]{itemId, salId,isUpload,uploadStatus});
//            List<String> validTypes = new ArrayList<>();
//
//            if (typeCursor != null) {
//                while (typeCursor.moveToNext()) {
//                    validTypes.add(typeCursor.getString(0));
//                }
//                typeCursor.close();
//            }
//
//            if (!validTypes.isEmpty()) {
//                // Build dynamic placeholders (?, ?, ...) based on number of types
//                StringBuilder placeholders = new StringBuilder();
//                for (int i = 0; i < validTypes.size(); i++) {
//                    placeholders.append("?");
//                    if (i < validTypes.size() - 1) {
//                        placeholders.append(", ");
//                    }
//                }
//
//                String selectQuery = "SELECT SUM(" + BATCH_QTY + ") AS total_qty FROM " + TABLE_RETURN_BATCH +
//                        " WHERE " + ITEM_ID + " = ? AND " + SAL_ID + " = ? AND " + IS_UPLOAD + " = ? AND " + UPLOAD_STATUS + " = ? AND " + PAGE_RET_TYPE + " IN (" + placeholders + ")";
//
//                // Combine arguments: itemId, salId, followed by valid PAGE_RET_TYPE values
//                String[] args = new String[2 + validTypes.size()];
//                args[0] = itemId;
//                args[1] = salId;
//                for (int i = 0; i < validTypes.size(); i++) {
//                    args[2 + i] = validTypes.get(i);
//                }
//
//                Cursor cursor = db.rawQuery(selectQuery, args);
//
//                if (cursor != null) {
//                    if (cursor.moveToFirst()) {
//                        int colIndex = cursor.getColumnIndex("total_qty");
//                        if (colIndex != -1) {
//                            totalQty = cursor.getInt(colIndex);
//                        }
//                    }
//                    cursor.close();
//                }
//            }
//
//            db.close();
//            return totalQty;
//        }
    @SuppressLint("Range")
    public static int getBatchBuyQty(String itemId, String salId,String flag,String uploadStatus) {
        int qty = 0;

        // Use SUM to get total DEL_QTY and add PAGE_RET_TYPE filter
        String selectQuery = "SELECT SUM(" + BATCH_QTY + ") AS total_qty FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " +
                SLB_SAL_ID + " = ? AND " +
                IS_UPLOAD + " = ? AND " +
                UPLOAD_STATUS + " = ? AND " +
                TRANS_TYPE + " IN ('BBFGR', 'BBFBR')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, salId, flag,uploadStatus});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int colIndex = cursor.getColumnIndex("total_qty");
                if (colIndex != -1 && !cursor.isNull(colIndex)) {
                    qty = cursor.getInt(colIndex);
                }
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    @SuppressLint("Range")
    public static double getBatchBuyQtyDb(String itemId, String salId,String flag,String uploadStatus) {
        double qty = 0;

        // Use SUM to get total DEL_QTY and add PAGE_RET_TYPE filter
        String selectQuery = "SELECT SUM(" + BATCH_QTY + ") AS total_qty FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " +
                SLB_SAL_ID + " = ? AND " +
                IS_UPLOAD + " = ? AND " +
                UPLOAD_STATUS + " = ? AND " +
                TRANS_TYPE + " IN ('BBFGR', 'BBFBR')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, salId, flag,uploadStatus});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int colIndex = cursor.getColumnIndex("total_qty");
                if (colIndex != -1 && !cursor.isNull(colIndex)) {
                    qty = cursor.getDouble(colIndex);
                }
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static void updateUploadStatus(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_RETURN_BATCH, values, CLD_CLR_ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int getcaseqty(String itemid, String invoiceNo, String spec,String status,String batchcode) {
        int batch = 0;

        // Query to get sum of batchqty directly
        String selectQuery = "SELECT SUM(" + BATCH_QTY + ") as total_batch " +
                "FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? " +
                " AND " + INV_NUMBER + " = ? " +
                " AND " + UPLOAD_STATUS + " = ? " +
                " AND " + BATCH_NO + " = ? " +
                " AND " + SPEC + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid, invoiceNo,status,batchcode, spec});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                batch = cursor.getInt(cursor.getColumnIndexOrThrow("total_batch"));
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static double getcaseqtyd(String itemid, String invoiceNo, String spec,String status,String batchcode) {
        double batch = 0;

        // Query to get sum of batchqty directly
        String selectQuery = "SELECT SUM(" + BATCH_QTY + ") as total_batch " +
                "FROM " + TABLE_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? " +
                " AND " + INV_NUMBER + " = ? " +
                " AND " + UPLOAD_STATUS + " = ? " +
                " AND " + BATCH_NO + " = ? " +
                " AND " + SPEC + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid, invoiceNo,status, batchcode,spec});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                batch = cursor.getInt(cursor.getColumnIndexOrThrow("total_batch"));
            }
            cursor.close();
        }

        db.close();
        return batch;
    }


}
