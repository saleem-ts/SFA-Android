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

public class RRTempInvoiceBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH = "tb_Temp_Restricted_return_batch_invoice";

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
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String BATCH_FLAG = "batch_flag";
    private static final String RET_TYPE = "ret_Type";
    private static final String SLB_SAL_ID = "slb_sal_ID";
    private static final String SAL_ID = "sal_ID";
    private static final String INV_NUMBER = "Inv_Number";
    private static final String PAGE_RET_TYPE = "page_ret_Type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String TRANS_TYPE = "trans_type";
    private static final String IS_UPLOAD = "is_upload";
    private static final String FLAG = "flag";
    private static final String SYS_QTY = "sys_qty";
    private static final String PRMTN_ID = "prmtn_id";

    //Create table query
    private static final String CREATE_TEMP_RESTRICTED_RETURN_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH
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
            + PAGE_RET_TYPE + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + DEL_QTY + " TEXT,"
            + REQUEST_ID + " TEXT,"
            + SLB_SAL_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + INV_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + FLAG + " TEXT,"
            + IS_UPLOAD + " TEXT,"
            + SYS_QTY + " TEXT,"
            + PRMTN_ID + " TEXT"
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
        db.execSQL(CREATE_TEMP_RESTRICTED_RETURN_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH);
    }
    public static  void deleteTempTableBatch(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static int insertRestrictedReturnAllBatchDatas(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if the record already exists with the same Item, Batch, Page Type, and Invoice
            String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH + " WHERE " +
                    ITEM_ID + " = ? AND " +
                    BATCH_NO + " = ? AND " +
                    TRANS_TYPE + " = ? AND " +
                    INV_NUMBER + " = ?";

            Cursor cursor = db.rawQuery(selectQuery, new String[]{
                    model.getItemId(),
                    model.getBatch_Code(),
                    model.getType(),
                    model.getInvoiceNumber()
            });

            boolean isExists = false;

            if (cursor != null) {
                if (cursor.moveToFirst()) {
                    isExists = true; // Record already exists
                }
                cursor.close();
            }

            if (!isExists) {
                ContentValues values = new ContentValues();

                values.put(CLD_CLR_ID, "");
                values.put(ITEM_ID, model.getItemId());
                values.put(EXP_DATE, model.getBatch_Date());
                values.put(BATCH_NO, model.getBatch_Code());
                values.put(BATCH_QTY, "0");
                values.put(BATCH_UOM, model.getBatch_Uom());
                values.put(CUS_ID, model.getCusID());
                values.put(DEL_QTY, model.getDelQty());
                values.put(SPEC, model.getSpec());
                values.put(REQUEST_NUMBER, model.getRequestNumber());
                values.put(SALES_NUMBER, model.getSalesNumber());
                values.put(IS_CHECKED, model.getChecked());
                values.put(REQUEST_ID, model.getReqId());
                values.put(BATCH_FLAG, model.getBatchFlag());
                values.put(RET_TYPE, model.getRetType());
                values.put(PAGE_RET_TYPE, model.getPageRetType());
                values.put(SAL_ID, model.getSalId());
                values.put(SLB_SAL_ID, model.getSlbSalId());
                values.put(INV_NUMBER, model.getInvoiceNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(TRANS_TYPE, model.getType());
                values.put(FLAG, "N");
                values.put(IS_UPLOAD, "N");
                values.put(SYS_QTY, model.getDelQty());
                values.put(PRMTN_ID, model.getPrn_trn_id());

                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }



    @SuppressLint("Range")
    public static int IsItemExitsBatchRE(String itmId, String reqNo, String batchNo, String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? and "+ INV_NUMBER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchUomId(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRMTN_ID)));
                data.setSysQty("0");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }  @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusID,String transtype) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? and "+ INV_NUMBER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and "+ TRANS_TYPE + " =?  ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,transtype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchUomId(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRMTN_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataN(String itemId, String reqNumber, String spec, String cusID,String transtype) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH +" WHERE " +  ITEM_ID + "= ? and "+ INV_NUMBER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and "+ TRANS_TYPE + " =?  ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,transtype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchUomId(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRMTN_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void update_Total_qty(String batchCode, String itemId, String delqty, String invnumber) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, delqty);
        values.put(ITEM_ID, itemId);
        values.put(FLAG, "N");

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + INV_NUMBER  + " = ?" , new String[]{batchCode,itemId,invnumber});

        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId, String pageName, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH + " WHERE " + ITEM_ID + "= ? and " + INV_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + RET_TYPE + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,pageName});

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
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRMTN_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked,String batchqty,String batchcode,String invumber) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(BATCH_QTY, batchqty );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + INV_NUMBER  + " = ?" , new String[]{batchcode,itemId,invumber});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String dspId, String spec, String inv,String TransType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH +" WHERE is_checked='Y'  and " +  ITEM_ID + "= ? and "+ SPEC + " = ? and "+INV_NUMBER + "= ? and "+TRANS_TYPE + " = ? and "+FLAG + " = 'N' and "+IS_UPLOAD + " = 'N'";
//                + DSP_DETAIL_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,inv,TransType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setVan_stk_qty(cursor.getString(cursor.getColumnIndex(BAL_VANSTK)));
//                    data.setLi_qty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRMTN_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getBatchDataPagination(String itemId, int count,String invno,String transtype) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_RETURN_REQUEST_SINGLE_BATCH_BATCH +" WHERE " +  ITEM_ID + "= ?  LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        String selectQuery = "SELECT t1.batch_no, t1.item_id, t1.exp_date,t1.trans_type, t1.batch_uom, t1.del_qty,t1.batch_qty,t1.is_upload,t1.flag, ifnull(temp1.is_checked,t1.is_checked) AS is_checked,t1.Inv_Number " +
                "FROM tb_Temp_Restricted_return_batch_invoice t1 " +
                "LEFT OUTER JOIN tb_Temp_Serial_return temp1 ON t1.item_id = temp1.item_id AND t1.batch_no = temp1.batch_no " +
                "WHERE t1.item_id = ? AND t1.del_qty > 0 AND t1.Inv_Number = ? AND t1.trans_type = ?AND t1.flag = 'N' AND t1.is_upload = 'N' " +
                "LIMIT 200 OFFSET (("+count+" - 1) * 200)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,invno,transtype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
//                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
//                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void UpdateCheckedStatus(String itemId,String isChecked,String inv,String type) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND "+ TRANS_TYPE + " = ?"  , new String[]{itemId,inv,type});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void updateSerialChecked(String status,String qty, String itemId, String batchNo,String inv,String type ) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, status);
        values.put(BATCH_QTY, qty);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + INV_NUMBER + " = ? and " + TRANS_TYPE + " = ?", new String[]{batchNo,itemId,inv,type});
        db.close();
        //return status;
    }
    public static void UpdateflagStatus(String itemId,String isChecked,String inv,String type) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(FLAG, "Y" );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND "+ TRANS_TYPE + " = ? AND "+ IS_CHECKED + " = ?"  , new String[]{itemId,inv,type,isChecked});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void updateflag(String itemId, String invnumber, String transtype) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(FLAG, "N");
        values.put(BATCH_QTY, "0");

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values,  ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANS_TYPE  + " = ?" , new String[]{itemId,invnumber,transtype});

        db.close();
    }
    public static void UpdateCheckedcancelStatus(String itemId,String isChecked,String inv,String type) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(FLAG, "N" );
        values.put(DEL_QTY, "1" );
        values.put(BATCH_QTY, "0" );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND "+ TRANS_TYPE + " = ? AND "+ IS_UPLOAD + " = 'N' "  , new String[]{itemId,inv,type});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedcancelBatchStatus(String itemId,String inv,String type,String sysqty,String batchcode) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(FLAG, "N" );
        values.put(DEL_QTY, sysqty );
        values.put(BATCH_QTY, "0" );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND "+ TRANS_TYPE + " = ? AND " + BATCH_NO +" = ? "  , new String[]{itemId,inv,type,batchcode});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static String getSysQty(String itemId, String invNumber, String type) {
        String sysQty = "0"; // default if not found
        final SQLiteDatabase db = open();

        Cursor cursor = db.query(
                TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH,
                new String[]{SYS_QTY},
                ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANS_TYPE + " = ?",
                new String[]{itemId, invNumber, type},
                null, null, null
        );

        if (cursor != null && cursor.moveToFirst()) {
            sysQty = cursor.getString(cursor.getColumnIndexOrThrow(SYS_QTY));
            cursor.close();
        }

        db.close();
        return sysQty;
    }
    public static void UpdateCheckedBatchStatus() {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED,"N");
        values.put(BATCH_QTY, "0" );
        // updating row

//        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND "+ TRANS_TYPE + " = ? "  , new String[]{itemId,inv,type});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void updateStatus(String uploadstatus,String batchNo,String reqNumber,String itemId,String spec) {
        int status1 = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD, uploadstatus);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_INVOICE_BATCH, values, BATCH_NO + " = ? and " + INV_NUMBER +" = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,reqNumber,itemId,spec});
        db.close();
        //return status;
    }

}
