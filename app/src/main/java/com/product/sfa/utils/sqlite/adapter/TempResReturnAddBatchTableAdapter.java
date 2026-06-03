package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempResReturnAddBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH = "tb_Temp_Restricted_return_add_batch";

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
    private static final String INVOICE_DATE = "invoice_date";
    private static final String ADD_BATCH = "add_batch";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String WEIGHING_ITEM = "weighing_item";

    //Create table query
    private static final String CREATE_TEMP_RESTRICTED_RETURN_ADD_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH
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
        db.execSQL(CREATE_TEMP_RESTRICTED_RETURN_ADD_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH);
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
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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

    public static int insertReturnBatchDataSales(String itemId,String batchno,String expDate,String batchQty,String reqQty,String batchUom,String cusId,String invNumber,String pageName,String salId,String slbSalId,String addBatch,String prnTrnId,String prmId,String weighingItem) {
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
            values.put(PRM_TRN_ID, prnTrnId);
            values.put(SPA_PRM_ID, prmId);
            values.put(WEIGHING_ITEM, weighingItem);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


    public static int IsItemExits(String itmId, String salNo, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + " = ? and " + SALES_NUMBER + " = ? and " + BATCH_NO + " = ?";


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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
            db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String cusId, String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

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
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList>getAllAddBatchData2(String itemId) {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH +" WHERE " +  ITEM_ID + "= ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(itemId);
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
//                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayListInvoice> getAllAddBatchData(String itemId,String spec, String cusId, String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndex(ADD_BATCH)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH;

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

    public static ArrayList<BatchArrayList>getAllBatchData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + BATCH_QTY + " > 0";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + INV_NUMBER + " = ?";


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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + BATCH_FLAG + " = ?";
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

    public static String getReqQty(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ? and " + BATCH_FLAG + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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

        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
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

        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
            count = (int) db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, BATCH_NO + " = '" + serialNo + "'", null);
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
        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, ITEM_ID + " = ?",
                new String[]{itemid});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId,String delNo,String spec,String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,delNo,spec,batchNo});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchOpenDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + SALES_NUMBER + " = ? and " + RET_TYPE + " = ?";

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

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? ", new String[]{itemId,salNo,pageName,spec});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH;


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
    public static void deleteByItemId(String itemid,String pageName,String invNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + INV_NUMBER + " = ? " ,
                new String[]{itemid,pageName,invNumber});

        db.close();
    }
    public static void UpdateCheckedStatus(String itemId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataInvoiceNumber(String itemId, String spec, String cusId, String pageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + PAGE_RET_TYPE + " = ? ";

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
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INVOICE_DATE)));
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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ INV_NUMBER+ " = ? AND "+ BATCH_NO+ " = ? ";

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + BATCH_NO + " = ?";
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
    public static void updateBatchQty(String itemid, String batchQty,String invNo,String batchNo) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + BATCH_NO  + " = ? " , new String[]{itemid,invNo,batchNo});
        Log.d("val", String.valueOf(x));
    }
    public static String IsSerialNumberExits(String itmId,String slNumber,String spec) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + BATCH_NO + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' " ;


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
    public static void deleteRecord(String batchNo,String itemid,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? " ,
                new String[]{batchNo,itemid,spec});

        db.close();

    }
    public static int getTotalBatchQty(String itemId, String invoiceNumber) {
        int totalQty = 0;
        SQLiteDatabase db = open(); // Open your database connection
        Cursor cursor = null;

        try {
            String query = "SELECT SUM(BATCH_QTY) as total_qty FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH +
                    " WHERE ITEM_ID = ? AND INV_NUMBER = ?";
            cursor = db.rawQuery(query, new String[]{itemId, invoiceNumber});

            if (cursor != null && cursor.moveToFirst()) {
                totalQty = cursor.getInt(cursor.getColumnIndexOrThrow("total_qty"));
            }
        } catch (Exception e) {
            e.printStackTrace(); // handle error
        } finally {
            if (cursor != null) cursor.close();
            if (db != null && db.isOpen()) db.close(); // ✅ Proper fix
        }

        return totalQty;
    }
    public static double getTotalBatchQtyDb(String itemId, String invoiceNumber) {
        double totalQty = 0;
        SQLiteDatabase db = open(); // Open your database connection
        Cursor cursor = null;

        try {
            String query = "SELECT SUM(BATCH_QTY) as total_qty FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH +
                    " WHERE ITEM_ID = ? AND INV_NUMBER = ?";
            cursor = db.rawQuery(query, new String[]{itemId, invoiceNumber});

            if (cursor != null && cursor.moveToFirst()) {
                totalQty = cursor.getDouble(cursor.getColumnIndexOrThrow("total_qty"));
            }
        } catch (Exception e) {
            e.printStackTrace(); // handle error
        } finally {
            if (cursor != null) cursor.close();
            if (db != null && db.isOpen()) db.close(); // ✅ Proper fix
        }

        return totalQty;
    }
    public static double getTotalBatchQtyDB(String itemId, String invoiceNumber) {
        double totalQty = 0;
        SQLiteDatabase db = open(); // Open your database connection
        Cursor cursor = null;

        try {
            String query = "SELECT SUM(BATCH_QTY) as total_qty FROM " + TABLE_TEMP_RESTRICTED_RETURN_ADD_BATCH +
                    " WHERE ITEM_ID = ? AND INV_NUMBER = ?";
            cursor = db.rawQuery(query, new String[]{itemId, invoiceNumber});

            if (cursor != null && cursor.moveToFirst()) {
                totalQty = cursor.getDouble(cursor.getColumnIndexOrThrow("total_qty"));
            }
        } catch (Exception e) {
            e.printStackTrace(); // handle error
        } finally {
            if (cursor != null) cursor.close();
            if (db != null && db.isOpen()) db.close(); // ✅ Proper fix
        }

        return totalQty;
    }
}
