package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempRestrictedReturnBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_RESTRICTED_RETURN_BATCH = "tb_Temp_Restricted_return_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String EXP_DATE = "exp_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String BATCH_QTY = "batch_qty";
    private static final String REASON_ID = "reason_id";
    private static final String APPROVAL_STATUS = "approval_status";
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
    private static final String INVOICE_DATE = "invoice_date";
    private static final String ADD_BATCH = "add_batch";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String WEIGHING_ITEM = "weighing_item";



    //Create table query
    private static final String CREATE_TEMP_RESTRICTED_RETURN_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_RESTRICTED_RETURN_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + EXP_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + REASON_ID + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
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
            + ADD_BATCH + " TEXT,"
            + PRM_TRN_ID + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + INVOICE_DATE + " TEXT,"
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
        db.execSQL(CREATE_TEMP_RESTRICTED_RETURN_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RESTRICTED_RETURN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_TEMP_RESTRICTED_RETURN_BATCH);
    }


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
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CUS_ID, model.getCusID());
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
            values.put(PRM_TRN_ID, model.getPrn_trn_id());
            values.put(SPA_PRM_ID, model.getPrmId());
            values.put(APPROVAL_STATUS, "");
            values.put(REASON_ID, "");
            values.put(ADD_BATCH, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_BATCH, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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

    public static int insertRestrictedAllBatchDatas(BatchArrayListInvoice model) {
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
            values.put(SAL_ID, model.getSalId());
            values.put(SLB_SAL_ID, model.getSlbSalId());
            values.put(INV_NUMBER, model.getInvoiceNumber());
            values.put(ADD_BATCH, model.getAddNewBatchFlag());
            values.put(APPROVAL_STATUS, "");
            values.put(REASON_ID, "");
            values.put(PRM_TRN_ID, model.getPrn_trn_id());
            values.put(SPA_PRM_ID, model.getPrmId());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_BATCH, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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


    public static int IsItemExits(String itmId, String salNo, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + SALES_NUMBER + " = ? and " + BATCH_NO + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, salNo, batchNo});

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

    public static int IsItemExitsBatchRE(String itmId, String reqNo, String batchNo,String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTempTable(SQLiteDatabase db){




            db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, null, null);



        // db.close();
    }


    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String cusId,String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,pageName});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndex(ADD_BATCH)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId,String pageName,int count) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,pageName});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndex(ADD_BATCH)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchDataSC() {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH ;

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

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                        " WHERE " + ITEM_ID + " = ? AND " +
                        PAGE_RET_TYPE + " = ? AND " +
                        "CAST(" + BATCH_QTY + " AS REAL) > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,pageType});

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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchData(SQLiteDatabase db, String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                        " WHERE " + ITEM_ID + " = ? AND " +
                        PAGE_RET_TYPE + " = ? AND " +
                        "CAST(" + BATCH_QTY + " AS REAL) > 0";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,pageType});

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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }

    public static ArrayList<BatchArrayList>getBatchQtyData(String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT batch_qty FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                        " WHERE " + ITEM_ID + " = ? AND " +
                        RET_TYPE + " = ? AND " +
                        "CAST(" + BATCH_QTY + " AS REAL) > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,pageType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayListInvoice>getAllBatchData2(String invNumber) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + INV_NUMBER + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber});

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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getRetQty(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + BATCH_FLAG + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber,"Y"});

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
    public static String getRetQtyN(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber});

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

    public static String getReqQty(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + BATCH_FLAG + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber,"Y"});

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


    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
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

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
            count = (int) db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, BATCH_NO + " = '" + serialNo + "'", null);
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
        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid,String pageName,String invNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + INV_NUMBER + " = ? " ,
                new String[]{itemid,pageName,invNumber});

        db.close();
    }
    public static void deleteByItemIdPrmId(String PrmId,String pageName,String invNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, SPA_PRM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + INV_NUMBER + " = ? " ,
                new String[]{PrmId,pageName,invNumber});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId,String delNo,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ?", new String[]{itemId,delNo,spec});
        db.close();
        //return status;
    }
    public static void updateBatchFlag(String flag, String itemId,String delNo,String spec,String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,delNo,spec,batchNo});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchOpenDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + SALES_NUMBER + " = ? and " + RET_TYPE + " = ?";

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

    public static void deleteBatch(String itemId,String salNo,String pageName,String spec) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? ", new String[]{itemId,salNo,pageName,spec});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH ;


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
    public static void deleteByItemId(String itemid,String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? " ,
                new String[]{itemid,pageName});

        db.close();
    }
    public static void UpdateCheckedStatus(String itemId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static String IsBatchExits(String itmId,String slNumber,String spec,String batchNo) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + INV_NUMBER + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' AND " + BATCH_NO + " = '"+batchNo+"' " ;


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

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataInvoiceNumber(String itemId, String spec, String cusId, String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, spec, cusId,pageName});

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
    public static int IsItemExits(String itmId,String invNumber,String batchCode) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ INV_NUMBER+ " = ? AND "+ BATCH_NO+ " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,invNumber,batchCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int getReqQty(String itemid,String invoiceNo,String batchNo) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,batchNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(DEL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static int getBatchQty(String itemid,String invoiceNo,String batchNo) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,batchNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static double getBatchQtyDb(String itemid,String invoiceNo,String batchNo) {

        double batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,batchNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static void updateBatchQty(String itemid, String batchQty,String invNo,String batchNo) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + BATCH_NO  + " = ? " , new String[]{itemid,invNo,batchNo});
        Log.d("val", String.valueOf(x));

    }public static void updateBatchQtyinvoice(String itemid, String batchQty,String invNo,String batchNo) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);
        values.put(BATCH_FLAG, "N");

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + BATCH_NO  + " = ? " , new String[]{itemid,invNo,batchNo});
        Log.d("val", String.valueOf(x));
    }
    public static String IsSerialNumberExits(String itmId,String slNumber,String spec) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + BATCH_NO + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' " ;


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
    public static void deleteByPageName(String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH, PAGE_RET_TYPE + " = ? " ,
                new String[]{pageName});

        db.close();
    }
   public static void updateQtyWithReasonInvoice(String batchNo,String itemId,String invoiceId,String spec,String approvalStatus,String reasonId,String transType,String retType,String batchType) {
       final SQLiteDatabase db = open();
       ContentValues values = new ContentValues();
       values.put(REASON_ID, reasonId);
       values.put(APPROVAL_STATUS, approvalStatus);

       // Trim spaces from parameters
       batchNo = batchNo.trim();
       itemId = itemId.trim();
       invoiceId = invoiceId.trim();
       spec = spec.trim();
       transType = transType.trim();
       retType = retType.trim();
       batchType = batchType.trim();

       int rows = db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values,
               "TRIM(" + BATCH_NO + ")=? AND " + ITEM_ID + "=? AND " + SLB_SAL_ID + "=? AND " +
                       SPEC + "=? AND " + PAGE_RET_TYPE + "=? AND " + RET_TYPE + "=? AND " + ADD_BATCH + "=?",
               new String[]{batchNo, itemId, invoiceId, spec, transType, retType, batchType});

       Log.e("DB_UPDATE", "Rows updated: " + rows);
       db.close();
    }
    public static int IsExists(String itmId,String slNumber,String status,String batchType) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH  +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + INV_NUMBER + " = '"+slNumber+"' AND " + APPROVAL_STATUS + " = '"+status+"' AND " + ADD_BATCH + " = '"+batchType+"' " ;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, null);

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }
        } catch (SQLiteException e) {
            // Handle database exception
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            cursor.close();
        }

        return isExists;
    }

    public static boolean isAllApprovalStatusA(String itemId, String invNumber, String spec, String cusId, String pageName, String type) {
        boolean isValid = true;

        String selectQuery = "SELECT " + APPROVAL_STATUS + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + CUS_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + ADD_BATCH + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, cusId, pageName, type});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    String status = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
                    if ("R".equalsIgnoreCase(status)) {
                        isValid = false;  // If any row is "R", return false
                        break;
                    }
                } while (cursor.moveToNext());
            } else {
                isValid = false; // No rows found → invalid
            }
            cursor.close();
        } else {
            isValid = false; // Cursor null → invalid
        }

        db.close();
        return isValid;
    }
    public static String IsBatchStatusExits(String itmId, String slNumber, String spec,String pageName,String batchType) {
        String isExits = "";

        String selectQuery = "SELECT " + APPROVAL_STATUS + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + ADD_BATCH + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, slNumber, spec,pageName,batchType});

        if (cursor != null && cursor.moveToFirst()) {
            isExits = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
            cursor.close();
        }

        db.close();
        return isExits;
    }

    public static String IsBatchApprovalExits(String itmId, String slNumber, String spec,String pageName) {
        String isExits = "";

        String selectQuery = "SELECT " + APPROVAL_STATUS + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + PAGE_RET_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, slNumber, spec,pageName});

        if (cursor != null && cursor.moveToFirst()) {
            isExits = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
            cursor.close();
        }

        db.close();
        return isExits;
    }
    public static int IsManualaBtchExists(String pageName,String batchType) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH  +  " WHERE " + PAGE_RET_TYPE + " = '"+pageName+"' AND " + ADD_BATCH + " = '"+batchType+"' " ;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, null);

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }
        } catch (SQLiteException e) {
            // Handle database exception
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            cursor.close();
        }

        return isExists;
    }
    public static void deleteSerialRecord(String batchNo,String itemid,String invNumber,String pageName,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + INV_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{batchNo,itemid,invNumber,pageName,spec});

        db.close();

    }
    public static int getNullOrEmptyApprovalStatusCount(String manualBatchFlag,String spec, String pageName) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ADD_BATCH + " = ? AND " +
                SPEC + " = ? AND " +
                PAGE_RET_TYPE + " = ? AND " +
                "(" + APPROVAL_STATUS + " IS NULL OR " + APPROVAL_STATUS + " = '')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{manualBatchFlag, spec, pageName});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0); // First column is COUNT(*)
            cursor.close();
        }

        db.close();
        return count;
    }
    public static int insertReturnBatchDataSales(String itemId,String batchno,String expDate,String batchQty,String reqQty,String batchUom,String cusId,String invNumber,String pageName,String salId,String slbSalId,String addBatch,String prmTrnId,String prmId,String weighingItem) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, itemId);
            values.put(BATCH_NO, batchno);
            values.put(EXP_DATE, expDate);
            values.put(BATCH_QTY, batchQty);
            values.put(BATCH_UOM, batchUom);
            values.put(CUS_ID, cusId);
            values.put(DEL_QTY, reqQty);
            values.put(SPEC, "Y");
            values.put(REQUEST_NUMBER, invNumber);
            values.put(SALES_NUMBER, invNumber);
            values.put(REQUEST_ID, "");
            values.put(RET_TYPE, "RE");
            values.put(PAGE_RET_TYPE, pageName);
            values.put(SAL_ID, salId);
            values.put(SLB_SAL_ID, slbSalId);
            values.put(INV_NUMBER, invNumber);
            values.put(ADD_BATCH, addBatch);
            values.put(APPROVAL_STATUS, "");
            values.put(REASON_ID, "");
            values.put(PRM_TRN_ID, prmTrnId);
            values.put(SPA_PRM_ID, prmId);
            values.put(WEIGHING_ITEM, weighingItem);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_BATCH, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int isItemExistsBatch(String itmId, String reqNo, String batchNo, String pageType,String flag) {
        int itemId = 0;

        String selectQuery = "SELECT " + ITEM_ID + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " +
                REQUEST_NUMBER + " = ? AND " +
                BATCH_NO + " = ? AND " +
                RET_TYPE + " = ? LIMIT 1";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, reqNo, batchNo, pageType});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int index = cursor.getColumnIndex(ITEM_ID);
                if (index != -1) {
                    try {
                        itemId = Integer.parseInt(cursor.getString(index));
                    } catch (NumberFormatException e) {
                        itemId = 1; // fallback if ITEM_ID is not numeric
                    }
                }
            }
            cursor.close();
        }

        return itemId;
    }
    public static boolean isNoData(String itemId, String invNumber, String spec, String pageRetType) {
        boolean isValid = false;

        String selectQuery = "SELECT COUNT(*) as count FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + PAGE_RET_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, pageRetType});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(cursor.getColumnIndex("count"));
                // Return true if no matching rows found
                isValid = (count == 0);
            }
            cursor.close();
        }
        db.close();

        return isValid;
    }
    public static boolean isAllApprovalStatusEmptyOrNull(String itemId, String invNumber, String spec, String cusId, String pageName, String type) {
        boolean isValid = true;

        String selectQuery = "SELECT " + APPROVAL_STATUS + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + CUS_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + ADD_BATCH + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, cusId, pageName, type});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                while (!cursor.isAfterLast()) {
                    String status = cursor.getString(cursor.getColumnIndexOrThrow(APPROVAL_STATUS));

                    // Treat blank and null as valid; everything else is invalid
                    if (status != null && !status.trim().isEmpty()) {
                        isValid = false;  // Found non-empty value like "A" or "R"
                        break;
                    }
                    cursor.moveToNext();
                }
            } else {
                isValid = true; // No rows → return true if that's what you want
            }
            cursor.close();
        }

        db.close();
        return isValid;
    }
    public static boolean isAllApprovalStatusR(String itemId, String invNumber, String spec, String cusId, String pageName) {
        boolean isAllR = true;

        String selectQuery = "SELECT " + APPROVAL_STATUS + " FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + CUS_ID + " = ? AND " + PAGE_RET_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, cusId, pageName});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    String status = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
                    if (!"R".equalsIgnoreCase(status)) {
                        isAllR = false; // If any status is not "R", return false
                        break;
                    }
                } while (cursor.moveToNext());
            } else {
                isAllR = false; // No data means cannot say all are "R"
            }
            cursor.close();
        } else {
            isAllR = false; // Cursor is null
        }

        db.close();
        return isAllR;
    }
    public static boolean isNoDataBuy(String itemId, String invNumber, String spec, String pageRetType,String batchType,String prmId) {
        boolean isValid = false;

        String selectQuery = "SELECT COUNT(*) as count FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + ADD_BATCH + " = ? AND " + PRM_TRN_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, pageRetType,batchType,prmId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(cursor.getColumnIndex("count"));
                // Return true if no matching rows found
                isValid = (count == 0);
            }
            cursor.close();
        }
        db.close();

        return isValid;
    }
    public static int getNullOrEmptyApprovalNormalCount(String manualBatchFlag,String invNumber,String batchNo, String pageName) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ADD_BATCH + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ? AND "+
                PAGE_RET_TYPE + " = ? AND " +
                "(" + APPROVAL_STATUS + " IS NULL OR " + APPROVAL_STATUS + " = '')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{manualBatchFlag, invNumber, batchNo, pageName});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0); // First column is COUNT(*)
            cursor.close();
        }

        db.close();
        return count;
    }
    public static int getNullOrEmptyApprovalNormalCountSerial(String manualBatchFlag,String invNumber,String pageName) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ADD_BATCH + " = ? AND " + INV_NUMBER + " = ? AND "+
                PAGE_RET_TYPE + " = ? AND " +
                "(" + APPROVAL_STATUS + " IS NULL OR " + APPROVAL_STATUS + " = '')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{manualBatchFlag, invNumber, pageName});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0); // First column is COUNT(*)
            cursor.close();
        }

        db.close();
        return count;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataWithFlag(String cusId, String pageName,String flag) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + ADD_BATCH + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId,pageName,flag});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INVOICE_DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataPaginationSerial(String itemId, String reqNumber, String spec, String cusId,String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,pageName});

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndex(ADD_BATCH)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static int getCountNew(String itemId,String reqNumber, String spec, String cusId,String pageName) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +" WHERE IS_CHECKED='Y' and " +  ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,pageName});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static int IsItemBatchExits(String itmId, String invNumber, String batchNo, String transTypeNew) {
        int isExists = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                BATCH_NO + " = ? AND " + PAGE_RET_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId, invNumber, batchNo, transTypeNew});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // get the count directly
            }
            cursor.close();
        }
        db.close();

        return isExists; // returns 0 if not found, >0 if exists
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNew(
            String itemId, String reqNumber, String spec, String cusId, String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();

        String selectQuery =
                "SELECT " +
                        "t.BATCH_NO AS batch_code, " +
                        "t.EXP_DATE AS batch_date, " +
                        "t.BATCH_UOM AS batch_uom, " +
                        "t.BATCH_QTY AS batch_qty, " +
                        "t.CUS_ID AS cus_id, " +
                        "t.ITEM_ID AS item_id, " +
                        "t.DEL_QTY AS del_qty, " +
                        "t.IS_CHECKED AS is_checked, " +
                        "t.SPEC AS spec, " +
                        "t.SLB_SAL_ID AS slb_sal_id, " +
                        "t.SAL_ID AS sal_id, " +
                        "t.REQUEST_NUMBER AS request_number, " +
                        "t.ADD_BATCH AS add_batch, " +  // ✅ use from temp table first
                        "t.REASON_ID AS reason_id, " +
                        "t.APPROVAL_STATUS AS approval_status, " +
                        "t.INV_NUMBER AS invoice_number, " +
                        "t.PRM_TRN_ID AS prm_trn_id, " +
                        "t.SPA_PRM_ID AS spa_prm_id " +
                        "FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " t " +
                        "WHERE t.ITEM_ID = ? AND t.REQUEST_NUMBER = ? AND t.SPEC = ? AND t.CUS_ID = ? " +
                        "AND t.PAGE_RET_TYPE = ? " +

                        "UNION ALL " +

                        "SELECT " +
                        "s.NUMBER AS batch_code, " +
                        "s.EXP_DATE AS batch_date, " +
                        "s.RET_UOM AS batch_uom, " +
                        "s.RET_QTY AS batch_qty, " +
                        "s.CUS_ID AS cus_id, " +
                        "s.ITEM_ID AS item_id, " +
                        "s.REQ_QTY AS del_qty, " +
                        "NULL AS is_checked, " +
                        "s.SPEC AS spec, " +
                        "s.SLB_SAL_ID AS slb_sal_id, " +
                        "s.SAL_ID AS sal_id, " +
                        "s.INV_ID AS request_number, " +
                        // ✅ use ADD_BATCH from serial table only if not present in temp table
                        "COALESCE(s.ADD_BATCH, 'N') AS add_batch, " +
                        "s.REASON_ID AS reason_id, " +
                        "s.APPROVAL_STATUS AS approval_status, " +
                        "s.INV_ID AS invoice_number, " +
                        "NULL AS prm_trn_id, " +
                        "NULL AS spa_prm_id " +
                        "FROM tb_restricted_return_batch_serial s " +
                        "WHERE s.ITEM_ID = ? AND s.INV_ID = ? AND s.SPEC = ? AND s.CUS_ID = ? " +
                        "AND NOT EXISTS ( " +
                        "SELECT 1 FROM " + TABLE_TEMP_RESTRICTED_RETURN_BATCH + " t2 " +
                        "WHERE t2.ITEM_ID = s.ITEM_ID " +
                        "AND t2.BATCH_NO = s.NUMBER " +
                        "AND t2.REQUEST_NUMBER = ? " +
                        "AND t2.SPEC = ? " +
                        "AND t2.CUS_ID = ? " +
                        "AND t2.PAGE_RET_TYPE = ? " +
                        ") ";

        final SQLiteDatabase db = open();

        // Parameter order must follow the '?' sequence in the SQL above:
        // 1-5: for first SELECT (temp)
        // 6-9: for second SELECT (serial)
        // 10-13: for NOT EXISTS subquery (request_number, spec, cusId, pageName)
        Cursor cursor = db.rawQuery(selectQuery, new String[]{
                itemId, reqNumber, spec, cusId, pageName,   // first SELECT (temp)
                itemId, reqNumber, spec, cusId,             // second SELECT (serial -> s.ITEM_ID, s.INV_ID, s.SPEC, s.CUS_ID)
                reqNumber, spec, cusId, pageName            // NOT EXISTS subquery (t.REQUEST_NUMBER, t.SPEC, t.CUS_ID, t.PAGE_RET_TYPE)
        });

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    BatchArrayListInvoice data = new BatchArrayListInvoice();

                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("batch_code")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("batch_date")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("batch_uom")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("batch_qty")));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow("cus_id")));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("del_qty")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow("spec")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_id")));
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("sal_id")));
                    data.setRequestNumber(cursor.getString(cursor.getColumnIndexOrThrow("request_number")));
                    data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndexOrThrow("add_batch")));
                    data.setReasonId(cursor.getString(cursor.getColumnIndexOrThrow("reason_id")));
                    data.setApprovalStatus(cursor.getString(cursor.getColumnIndexOrThrow("approval_status")));
                    data.setInvoiceNumber(cursor.getString(cursor.getColumnIndexOrThrow("invoice_number")));
                    data.setPrn_trn_id(cursor.getString(cursor.getColumnIndexOrThrow("prm_trn_id")));
                    data.setPrmId(cursor.getString(cursor.getColumnIndexOrThrow("spa_prm_id")));

                    model.add(data);
                } while (cursor.moveToNext());
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateNewBatchQty(String itemid,String invNo, String batchQty,String batchNo,String transType,String spec) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN_BATCH, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + BATCH_NO  + " = ? and " + PAGE_RET_TYPE  + " = ? and " + SPEC  + " = ? " , new String[]{itemid,invNo,batchNo,transType,spec});
        Log.d("val", String.valueOf(x));
    }
}
