package com.product.sfa.utils.sqlite.adapter;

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

public class BuyBackTempReturnBatchSerialTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN = "tb_Buy_Back_Temp_Batch_Serial_Return";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String PRM_ITEM_ID = "prm_item_id";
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
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String SPA_PRM_ID = "spa_prm_id";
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
    private static final String WEIGHING_ITEM = "weighing_item";

    //Create table query
    private static final String CREATE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN_TABLE = "CREATE TABLE " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + PRM_ITEM_ID + " TEXT,"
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
            + PRM_TRN_ID + " TEXT,"
            + SLB_SAL_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + INV_NUMBER + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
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
        db.execSQL(CREATE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN);
    }


    public static  void deleteTempTableBatch(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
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
            values.put(PRM_ITEM_ID, model.getPrmItemId());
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
            values.put(PRM_TRN_ID, model.getPrn_trn_id());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(SAL_ID, model.getSalId());
            values.put(SLB_SAL_ID, model.getSlbSalId());
            values.put(INV_NUMBER, model.getInvoiceNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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
    public static int insertRestrictedReturnAllBuyBatchDatas(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

//            for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
            int itmid = IsItemExitsBatchBuy(model.getItemId(), model.getPrmItemId(), model.getRequestNumber(), model.getBatch_Code(), model.getPageRetType(), db);

//                if(itmid == 0) {
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(PRM_ITEM_ID, model.getPrmItemId());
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
            values.put(PRM_TRN_ID, model.getPrn_trn_id());
            values.put(SPA_PRM_ID, model.getPrmId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(SAL_ID, model.getSalId());
            values.put(SLB_SAL_ID, model.getSlbSalId());
            values.put(INV_NUMBER, model.getInvoiceNumber());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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


        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + " = ? and " + SALES_NUMBER + " = ? and " + BATCH_NO + " = ?";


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


        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
    public static int IsItemExitsBatchBuy(String itmId,String prmItmId, String reqNo, String batchNo,String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + " = ? and " + PRM_ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,prmItmId, reqNo, batchNo,pageType});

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

    public static int IsItemExitsBatchBuyPopulate(String itmId, String reqNo, String batchNo,String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
            db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + INV_NUMBER + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec,PageName});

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
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchBuyData(String itemId, String reqNumber, String spec, String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + INV_NUMBER + " = ? and " + SPEC + " = ? and " + RET_TYPE + " = ? and " + BATCH_QTY + " > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec,PageName});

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
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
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
    public static ArrayList<BatchArrayListInvoice> getAllBuyBatchData(String itemId,String prmItemId, String reqNumber, String spec,String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + PRM_ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, prmItemId, reqNumber, spec,PageName});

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
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllSerialData(String itemId, String reqNumber, String spec,String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ? AND " +
                IS_CHECKED + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec,PageName,"Y"});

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
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + BATCH_QTY + " > 0";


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
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchData(String salNo) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + SALES_NUMBER + " = ?";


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

    public static ArrayList<BatchArrayListInvoice>getAllBatchData2(String invNumber) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + INV_NUMBER + " = ?";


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
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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


    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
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

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
            count = (int) db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, BATCH_NO + " = '" + serialNo + "'", null);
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
        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, PRM_TRN_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid,String pageName,String invNumber,String transType) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + INV_NUMBER + " = ? and " + RET_TYPE + " = ? " ,
                new String[]{itemid,pageName,invNumber,transType});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, ITEM_ID + " = ?", new String[]{itemId});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchOpenDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + SALES_NUMBER + " = ? and " + RET_TYPE + " = ?";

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

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? ", new String[]{itemId,salNo,pageName,spec});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN;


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

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? " ,
                new String[]{itemid,pageName});

        db.close();
    }
    public static void updateTotalQty(String req_qty,String reqNumber,String itemId,String batchNo,String spec,String pageName) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, REQUEST_NUMBER + " = ? and " + ITEM_ID +" = ? and " + BATCH_NO + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ? "  , new String[]{reqNumber,itemId,batchNo,spec,pageName});
        db.close();
        //return status;
    }
    public static void updateIsChecked(String isChecked,String reqNumber,String itemId,String batchNo,String spec,String pageName) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked);
        // updating row

        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values, REQUEST_NUMBER + " = ? and " + ITEM_ID +" = ? and " + BATCH_NO + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ? "  , new String[]{reqNumber,itemId,batchNo,spec,pageName});
        db.close();
        //return status;
    }
    public static void deleteByPageName(String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, PAGE_RET_TYPE + " = ? " ,
                new String[]{pageName});

        db.close();
    }
    public static void deleteByItemIdPm(String prmId,String pageName,String invNumber,String transType) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, PRM_TRN_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + INV_NUMBER + " = ? and " + RET_TYPE + " = ? " ,
                new String[]{prmId,pageName,invNumber,transType});

        db.close();
    }
    public static boolean isNoData(String itemId, String invNumber, String spec, String pageRetType,String retType) {
        boolean isValid = false;

        String selectQuery = "SELECT COUNT(*) as count FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                SPEC + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + RET_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, pageRetType,retType});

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
    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllBuyBatchDataPopulate(String itemId,String prmItemId, String reqNumber, String spec,String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID + "= ? and " +  REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec,PageName});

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
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static int insertRestrictedReturnAllBuyBatchDatasPopulate(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_RETURN_BATCH, null, null);

//            for (int i = 0; i < model.size(); i++) {

            ContentValues values = new ContentValues();
          //  int itmid = IsItemExitsBatchBuyPopulate(model.getItemId(), model.getBatch_Code(), model.getPageRetType(), db);
            int itmid = IsItemExitsBatchBuyPopulate(model.getItemId(), model.getRequestNumber(), model.getBatch_Code(), model.getPageRetType(), db);

//                if(itmid == 0) {
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(PRM_ITEM_ID, model.getPrmItemId());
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
            values.put(PRM_TRN_ID, model.getPrn_trn_id());
            values.put(SPA_PRM_ID, model.getPrmId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(SAL_ID, model.getSalId());
            values.put(SLB_SAL_ID, model.getSlbSalId());
            values.put(INV_NUMBER, model.getInvoiceNumber());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_BUY_BACK_TEMP_BATCH_SERIAL_RETURN, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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

}
