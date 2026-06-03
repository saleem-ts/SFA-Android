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
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class TempOpenReturnBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_RETURN_BATCH = "tb_Temp_return_batch";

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
    private static final String PAGE_RET_TYPE = "page_ret_Type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String WEIGHING_ITEM = "weighing_item";


    //Create table query
    private static final String CREATE_TEMP_RETURN_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_RETURN_BATCH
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
        db.execSQL(CREATE_TEMP_RETURN_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RETURN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RETURN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_RETURN_BATCH);
    }

    public static int insertOpenAllBatchData(BatchArrayListInvoice model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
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
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_TEMP_RETURN_BATCH, null, values);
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

    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RETURN_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTempTable(SQLiteDatabase db){




            db.delete(TABLE_TEMP_RETURN_BATCH, null, null);



        // db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " +SPEC + " = ? and "+CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusId});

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
    public static ArrayList<BatchArrayListInvoice>getAllBatchDataNotUpload(String headerId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +" WHERE " + CLD_CLR_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId});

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

    public static void update_Total_qty(String req_qty,String reasonId,String itemId,String batchNo,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_TEMP_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,itemId,spec});
        db.close();
        //return status;
    }
    public static void update_bacth_qty(String req_qty,String itemId,String batchNo,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_TEMP_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,itemId,spec});
        db.close();
        //return status;
    }
    public static void update_Total_qty_serial(String req_qty,String reasonId,String itemId,String batchNo,String spec,String checkedFlag) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        values.put(REASON_ID, reasonId);
        values.put(IS_CHECKED,checkedFlag);
        // updating row

        db.update(TABLE_TEMP_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,itemId,spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " +SPEC + " = ? and "+CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusId});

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
    public static  void deleteSerialData(String serialNo){
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int count =0;

        try {
            count = (int) db.delete(TABLE_TEMP_RETURN_BATCH,BATCH_NO + " = '"+ serialNo+"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateHeaderId(String headerId,String reqId){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLD_CLR_ID, headerId);
        db.update(TABLE_TEMP_RETURN_BATCH, values,REQUEST_ID + " = ? "   , new String[]{reqId});

        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId,String PageName) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? and " +SPEC + " = ? and " +CUS_ID + " = ? and "+ PAGE_RET_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,cusId,PageName});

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
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void deleteSerialRecord(String batchNo,String itemid,String pageName,String spec) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{batchNo,itemid,pageName,spec});

        db.close();

    }

    public static void deleteByItemId(String itemid,String pageName,String spec) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_BATCH, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? " ,
                new String[]{itemid,pageName,spec});

        db.close();
    }
    public static void deleteByBatchFlag(String flag,String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_BATCH, BATCH_FLAG + " = ? and " + PAGE_RET_TYPE + " = ?" ,
                new String[]{flag,pageName});

        db.close();
    }

    public static void updateBatchFlag(String flag,String itemId,String pagename,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_TEMP_RETURN_BATCH, values,  ITEM_ID +" = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? "   , new String[]{itemId,pagename,spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchOpenDataNotUpload(String headerId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +" WHERE " + SALES_NUMBER + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerId});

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

    public static ArrayList<BatchArrayList> getAllBatchData(String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query with WHERE clause
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + BATCH_QTY + " > 0";
        String selectQuery =
                "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +
                        " WHERE " + ITEM_ID + " = ? " +
                        " AND " + PAGE_RET_TYPE + " = ? " +
                        " AND CAST(" + BATCH_QTY + " AS REAL) > 0";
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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalesNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getAllBatchData(SQLiteDatabase db, String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query with WHERE clause
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + BATCH_QTY + " > 0";
        String selectQuery =
                "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +
                        " WHERE " + ITEM_ID + " = ? " +
                        " AND " + PAGE_RET_TYPE + " = ? " +
                        " AND CAST(" + BATCH_QTY + " AS REAL) > 0";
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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalesNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }


    public static void updateQty(String itemId,String salNo,String batchNo,String spec,String recQty) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, recQty);
        // updating row

        db.update(TABLE_TEMP_RETURN_BATCH, values, ITEM_ID + " = ? AND " + SALES_NUMBER + " = ?  AND " + BATCH_NO + " = ? AND " + SPEC + " = ?", new String[]{itemId,salNo,batchNo,spec});
        db.close();
        //return status;
    }

    public static int IsItemExits(int itm_id,int batchNo){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        int isExits = 0;
        try {



            String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(itm_id),String.valueOf(batchNo)});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(BATCH_NO)));

                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return isExits;
    }
    public static void deleteBatch(String itemId,String pageName,String spec) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_BATCH, ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? ", new String[]{itemId,pageName,spec});

        db.close();
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH ;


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

    public static String IsSerialNumberExits(String itmId,String slNumber,String spec) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + BATCH_NO + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' " ;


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
    public static ArrayList<BatchArrayList> getAllBatchDataSummary(String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query with WHERE clause
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + RET_TYPE + " = ? AND " + BATCH_QTY + " > 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{itemId,pageType});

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
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setSalesNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getBatchQtyDataSummary(String itemId,String pageType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query with WHERE clause
        String selectQuery = "SELECT batch_qty FROM " + TABLE_TEMP_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + RET_TYPE + " = ? AND " + BATCH_QTY + " > 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{itemId,pageType});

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

}
