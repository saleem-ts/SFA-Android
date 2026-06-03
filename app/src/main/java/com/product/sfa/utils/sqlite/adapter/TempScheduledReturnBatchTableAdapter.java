package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempScheduledReturnBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_SCHEDULED_RETURN_BATCH = "tb_Temp_Scheduled_return_batch";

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
    private static final String RET_ID = "ret_id";
    private static final String RRD_RRH_ID = "rrd_rrh_ID";
    private static final String PAGE_RET_TYPE = "page_ret_Type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String ADD_STATUS = "add_status";
    private static final String TRANS_TYPE = "trans_type";

    //Create table query
    private static final String CREATE_TEMP_SCHEDULED_RETURN_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_SCHEDULED_RETURN_BATCH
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
            + RET_ID + " TEXT,"
            + RRD_RRH_ID + " TEXT,"
            + REQUEST_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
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
        db.execSQL(CREATE_TEMP_SCHEDULED_RETURN_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_SCHEDULED_RETURN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_TEMP_SCHEDULED_RETURN_BATCH);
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
            values.put(SALES_NUMBER, model.getInvoiceNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(REQUEST_ID, model.getReqId());
            values.put(BATCH_FLAG, model.getBatchFlag());
            values.put(RET_TYPE, model.getRetType());
            values.put(RET_ID, model.getSalId());
            values.put(RRD_RRH_ID, model.getSlbSalId());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(ADD_STATUS, model.getAdd_status());
            values.put(TRANS_TYPE, model.getTransType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_TEMP_SCHEDULED_RETURN_BATCH, null, values);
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
            values.put(RET_ID, model.getSalId());
            values.put(RRD_RRH_ID, model.getSlbSalId());
            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(TRANS_TYPE, model.getTransType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_TEMP_SCHEDULED_RETURN_BATCH, null, values);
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
                insertNo = (int) db.insert(TABLE_TEMP_SCHEDULED_RETURN_BATCH, null, values);
            }else {
                String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+ REQUEST_NUMBER+ " = ? AND "+ PAGE_RET_TYPE+ " = ? ";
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
                        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.getItemId(),model.getBatch_Code(),model.getRequestNumber(),model.getPageRetType()});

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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + SALES_NUMBER + " = ? and " + BATCH_NO + " = ?";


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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? and " + BATCH_NO + " = ? and " + PAGE_RET_TYPE + " = ?";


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

    public static  void deleteTempTableBatch(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTempTableBatch(SQLiteDatabase db){




            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, null, null);



        // db.close();
    }
    public static void deleteTempSerialDataTable(String returnNo,String itemId,String transType) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
//            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);
            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH,
                    REQUEST_NUMBER + " = ? AND " + ITEM_ID + " = ? AND "+ADD_STATUS + " = ? AND "+TRANS_TYPE + " = ?",
                    new String[]{returnNo, itemId, "N",transType});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteTempTable(String returnNo) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusId, String transtype) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ? and " + TRANS_TYPE + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,transtype});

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
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
//
//    public static ArrayList<BatchArrayList> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId, int count) {
//
//        ArrayList<BatchArrayList> model = new ArrayList<>();
//
////        // Select All Query
////        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?  LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
//
//
//        String selectQuery = "SELECT L.item_id, L.batch_no, L.batch_uom, L.reason_id, L.del_qty, L.request_number, L.sales_number, L.request_ID, L.batch_flag, L.ret_Type, L.page_ret_Type, L.created_date, L.spec, ifnull(T.is_checked, L.is_checked) as is_checked FROM tb_Temp_Scheduled_return_batch L LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.batch_no = T.batch_no WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ? LIMIT 200 OFFSET ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId, String.valueOf((count - 1) * 200)});
//
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
//                data.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setDelQty(cursor.getString(cursor.getColumnIndex(DEL_QTY)));
//                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
//                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
//                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }
public static ArrayList<BatchArrayList> getAllBatchDataPagination(String itemId, String reqNumber, String spec, String cusId, String trans_type, int count) {
    ArrayList<BatchArrayList> model = new ArrayList<>();
    SQLiteDatabase db = null;
    Cursor cursor = null;

    try {
        // SQL query for pagination
        String selectQuery = "SELECT L.item_id, L.batch_no, L.batch_uom, L.reason_id, L.del_qty, L.request_number, " +
                "L.sales_number, L.request_ID, L.batch_flag, L.ret_Type, L.page_ret_Type, L.created_date, L.spec,L.cus_id,L.trans_type, " +
                "ifnull(T.is_checked, L.is_checked) as is_checked " +
                "FROM tb_Temp_Scheduled_return_batch L " +
                "LEFT OUTER JOIN tb_Temp_Serial_return T " +
                "ON L.item_id = T.item_id AND L.batch_no = T.batch_no " +
                "WHERE L.item_id = ? AND L.request_number = ? AND L.spec = ? AND L.cus_id = ?  AND L.trans_type = ?" +
                "LIMIT 200 OFFSET " + ((count - 1) * 200);

        // Open database
        db = open();
        cursor = db.rawQuery(selectQuery, new String[]{itemId, reqNumber, spec, cusId,trans_type});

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
                data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow("trans_type"))); // Assuming RET_ID is sales_number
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

    public static ArrayList<BatchArrayList> getAllSerialData(String itemId, String invNumber, String spec, String pageName) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + SALES_NUMBER + " = ? and " + SPEC + " = ? and " + PAGE_RET_TYPE + " = ? and " + IS_CHECKED + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, spec, pageName,"Y"});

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
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH ;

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + BATCH_QTY + " > 0";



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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + PAGE_RET_TYPE + " = ? AND " + BATCH_QTY + " > 0";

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
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setPageRetType(cursor.getString(cursor.getColumnIndex(PAGE_RET_TYPE)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setRequestNumber(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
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
        String selectQuery = "SELECT batch_qty FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + " = ? AND " + RET_TYPE + " = ? AND " + BATCH_QTY + " > 0";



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

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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

        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ?", new String[]{batchNo, itemId, spec, transType});
        db.close();
        //return status;
    }

    public static void update_bacth_qty(String req_qty, String itemId, String batchNo, String spec, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, req_qty);
        // updating row

        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ?", new String[]{batchNo, itemId, spec, transType});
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

        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ?", new String[]{batchNo, itemId, spec, transType});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchDataKpi(String itemId, String reqNumber, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + REQUEST_NUMBER + " = ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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
//            count = (int) db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, BATCH_NO + " = '" + serialNo + "'", null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
    public static void deleteSerialRecord(String batchNo,String itemid,String pageName,String spec,String transtype) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH,BATCH_NO + " = ? and " + ITEM_ID + " = ? and " + PAGE_RET_TYPE + " = ? and " + SPEC + " = ? and " + TRANS_TYPE + " = ? " ,
                new String[]{batchNo,itemid,pageName,spec,transtype});

        db.close();

    }

    public static void updateHeaderId(String headerId, String reqId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLD_CLR_ID, headerId);
        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, REQUEST_ID + " = ? ", new String[]{reqId});

        db.close();
    }

    public static ArrayList<BatchArrayListInvoice> getAllOpenBatchData(String itemId, String spec, String cusId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + ITEM_ID + "= ? and " + SPEC + " = ? and " + CUS_ID + " = ?";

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

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, BATCH_NO + " = ?",
                new String[]{batchNo});

        db.close();

    }

    public static void deleteByItemId(String itemid) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, ITEM_ID + " = ?",
                new String[]{itemid});

        db.close();
    }

    public static void deleteByBatchFlag(String flag) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, BATCH_FLAG + " = ?",
                new String[]{flag});

        db.close();
    }

    public static void updateBatchFlag(String flag, String itemId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_FLAG, flag);
        // updating row

        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ?", new String[]{itemId});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchOpenDataNotUpload(String headerId,String retType) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH + " WHERE " + CLD_CLR_ID + " = ? and " + RET_TYPE + " = ?";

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

    public static void deleteBatch(String itemId,String BatchNo,String salNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + REQUEST_NUMBER + " = ?", new String[]{itemId,BatchNo,salNo});

        db.close();
    }

    public static void update_Total_qty(String itemId,String delNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, ITEM_ID + " = ? and " + REQUEST_NUMBER + " = ? ", new String[]{itemId,delNo});

        db.close();
        //return status;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchItems() {
        ArrayList<BatchArrayListInvoice> list = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH ;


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
    public static void deleteItemBatch(String itemId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, ITEM_ID + " = ? ", new String[]{itemId});

        db.close();
    }

    public static String IsSerialNumberExits(String itmId,String slNumber,String spec) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + BATCH_NO + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' " ;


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

    public static void UpdateCheckedStatus(String itemId,String isChecked,String reqno,String TransType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ? and " + TRANS_TYPE + " = ?"   , new String[]{itemId,reqno,TransType});
        db.close();
        //return status;
    }
    public static void UpdateADDSerialStatus(String itemId,String reqno,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADD_STATUS, "Y" );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ?  and " + REQUEST_NUMBER + " = ?  and " + ADD_STATUS + " = ? and " + TRANS_TYPE + " = ?"  , new String[]{itemId,reqno,"N",transType});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayList> getAllBatchDataNewCheckedData(String itemId, String reqId, String spec, String transType) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL Query to fetch data
            String selectQuery = "SELECT * FROM " + TABLE_TEMP_SCHEDULED_RETURN_BATCH
                    + " WHERE is_checked='Y' AND "
                    + ITEM_ID + " = ? AND "
                    + REQUEST_NUMBER + " = ? AND "
                    + TRANS_TYPE + " = ? AND "
                    + SPEC + " = ?";

            // Log the query and parameters for debugging
            Log.d("BatchDataQuery", "Query: " + selectQuery);
            Log.d("BatchDataParams", "itemId: " + itemId + ", reqId: " + reqId + ", spec: " + spec);

            // Open database connection
            db = open();

            // Execute the query
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqId, transType, spec});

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
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow(RRD_RRH_ID)));
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow(RET_ID)));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow(TRANS_TYPE)));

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



}
