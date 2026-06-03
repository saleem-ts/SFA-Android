package com.product.sfa.actionhistory.ReturnRequest.RRDetail;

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

public class AHReturnRequestBatchSerialTableAdapter {
    private static final String TAG = "DBRequestBatchAdapters";

    //Table Name
    private static final String TABLE_AH_RETURN_REQUEST_TEMP_BATCH = "tb_Ah_Return_Request_Temp_Batch";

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

    //Create table query
    private static final String CREATE_RETURN_REQUEST_SINGLE_BATCH_TABLE = "CREATE TABLE " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH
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
        db.execSQL(CREATE_RETURN_REQUEST_SINGLE_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH);
    }


    public static int insertReturnAllBatchDatas(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_RETURN_REQUEST_TEMP_BATCH +" where  batch_no = "+model.get(i).getBatch_Code() + " and item_id = "+model.get(i).getItemId());
//                db.execSQL("delete from "+ TABLE_RETURN_REQUEST_TEMP_BATCH);
                String sql = "DELETE FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE batch_no = ? AND item_id = ? AND sal_ID = ?";
                db.execSQL(sql, new Object[]{model.get(i).getBatch_Code(), model.get(i).getItemId(),model.get(i).getSalId()});

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(REQUEST_ID, model.get(i).getReqId());
                values.put(SAL_ID, model.get(i).getSalId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, null, values);
            }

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
    public static int IsItemExits(String itmId, String salNo, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + ITEM_ID + " = ? and " + SALES_NUMBER + " = ? and " + BATCH_NO + " = ?";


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

    @SuppressLint("Range")
    public static int IsItemExitsBatchRE(String itmId, String reqNo, String batchNo, String pageType, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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
            db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, null, null);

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
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice>getAllBatchDataSC() {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH ;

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
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + SALES_NUMBER + " = ?";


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

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice>getAllBatchData2(String invNumber) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + INV_NUMBER + " = ?";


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
    @SuppressLint("Range")
    public static String getRetQty(String invNumber, String itemId, String salId, String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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

    @SuppressLint("Range")
    public static String getReqQty(String invNumber, String itemId, String salId, String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + INV_NUMBER + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId, String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? ", new String[]{batchNo, itemId});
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

        db.update(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ?", new String[]{batchNo, itemId, spec});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
            count = (int) db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, BATCH_NO + " = '" + serialNo + "'", null);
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
        db.update(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForUpload() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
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

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, ITEM_ID + " = ?",
                new String[]{itemid});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, values, ITEM_ID + " = ?", new String[]{itemId});
        db.close();
        //return status;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayListInvoice> getAllBatchOpenDataNotUpload(String headerId, String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH + " WHERE " + SALES_NUMBER + " = ? and " + RET_TYPE + " = ?";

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

    public static void deleteBatch(String itemId,String salNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, ITEM_ID + " = ? and " + SALES_NUMBER + " = ?", new String[]{itemId,salNo});

        db.close();
    }
    public static void deleteBatchData(String itemId,String salId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, ITEM_ID + " = ? and " + SAL_ID + " = ?", new String[]{itemId,salId});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_AH_RETURN_REQUEST_TEMP_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getBatchDataPagination(String itemId,String invId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + SAL_ID + "= ? LIMIT 200 OFFSET " + ((count - 1) * 200);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,invId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getBatchData(String itemId,String invId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + SAL_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,invId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getMulIvoiceBatchData(String itemId,String reqId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + REQUEST_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getBatchDataPagination(String itemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? LIMIT 200 OFFSET " + ((count - 1) * 200);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getMulIvoiceBatchDataPagination(String itemId,String reqId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + REQUEST_ID + "= ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
        String selectQuery = "SELECT * FROM " + TABLE_AH_RETURN_REQUEST_TEMP_BATCH +
                " WHERE " + ITEM_ID + "= ? AND " + REQUEST_ID + "= ? LIMIT 200 OFFSET " + ((count - 1) * 200);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
