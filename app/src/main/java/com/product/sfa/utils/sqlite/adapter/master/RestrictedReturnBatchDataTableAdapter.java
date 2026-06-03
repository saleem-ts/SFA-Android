package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class RestrictedReturnBatchDataTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_RESTRICTED_RETURN_BATCH_SERIAL = "tb_restricted_return_batch_serial";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String EXP_DATE = "exp_date";
    private static final String SERIAL_NO = "serial_no";
    private static final String REASON_ID = "reason_id";
    private static final String RET_UOM = "ret_uom";
    private static final String RET_QTY = "ret_qty";
    private static final String REQ_QTY = "req_qty";
    private static final String INV_ID = "inv_id";
    private static final String NUMBER = "number";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CUS_ID = "cus_id";
    private static final String SLB_SLD_ID = "slb_sld_ID";
    private static final String SPEC = "spec";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String SLB_SAL_ID = "slb_sal_ID";
    private static final String SAL_ID = "sal_ID";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String INVOICE_DATE = "invoice_date";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String ADD_BATCH = "add_batch";


    //Create table query
    private static final String CREATE_RESTRICTED_RETURN_SERIAL_TABLE = "CREATE TABLE " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + EXP_DATE + " TEXT,"
            + SERIAL_NO + " TEXT,"
            + REASON_ID + " TEXT,"
            + RET_UOM + " TEXT,"
            + RET_QTY + " TEXT,"
            + REQ_QTY + " TEXT,"
            + INV_ID+ " TEXT,"
            + NUMBER+ " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CUS_ID + " TEXT,"
            + SLB_SLD_ID + " TEXT,"
            + SPEC + " TEXT,"
            + CLD_CLR_ID + " TEXT,"
            + SLB_SAL_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + INVOICE_DATE + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + ADD_BATCH + " TEXT,"
            + IS_CHECKED + " TEXT"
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
        db.execSQL(CREATE_RESTRICTED_RETURN_SERIAL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RESTRICTED_RETURN_BATCH_SERIAL);
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RESTRICTED_RETURN_BATCH_SERIAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void update_bacth_qty(String req_qty,String itemId,String batchNo,String spec) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RET_QTY, req_qty);
        // updating row

        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, values, NUMBER + " = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,itemId,spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec, String cusID) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+ INV_ID + " = ? and "+SPEC + " =? and " +CUS_ID + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayListInvoice> getAllSerialData(String itemId, String reqNumber, String spec, String cusID,String uploadStatus) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+ INV_ID + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and " +UPLOAD_STATUS + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,uploadStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllSerialDataPagination(String itemId, String reqNumber, String spec, String cusID,String uploadStatus,int count) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+ INV_ID + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and " +UPLOAD_STATUS + " =? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        String selectQuery = "SELECT t1.number, t1.exp_date, t1.serial_no, t1.item_id, t1.ret_qty, t1.req_qty, " +
                "t1.slb_sal_ID, t1.sal_ID, t1.inv_id, ifnull(temp.is_checked,t1.is_checked) AS is_checked " +
                "FROM tb_restricted_return_batch_serial t1 " +
                "LEFT OUTER JOIN tb_Temp_Serial_return temp ON t1.item_id = temp.item_id AND t1.number = temp.batch_no " +
                "WHERE t1.item_id = ? AND t1.INV_ID = ? AND t1.SPEC = ? AND t1.CUS_ID = ? AND t1.UPLOAD_STATUS = ? " +
                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,uploadStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static void update_Total_qty(String req_qty,String reasonId,String itemId,String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, values, SERIAL_NO + " = ? and " + ITEM_ID +" = ? "   , new String[]{batchNo,itemId});
        db.close();
        //return status;
    }
    public static  void deleteSerialData(String serialNo){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RESTRICTED_RETURN_BATCH_SERIAL,SERIAL_NO + " = "+ serialNo,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateHeaderId(String headerId){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLD_CLR_ID, headerId);
        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, values,null,null);

        db.close();
    }
    public static void update_Total_qty(String qty,String itemId,String invId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RET_QTY, qty);
        // updating row

        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, values,  ITEM_ID + " = ? and " + INV_ID + " = ?", new String[]{itemId,invId});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchData(String salNo) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL + " WHERE " + INV_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setRetType("RE");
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

    public static void updateReqQty(String reQty,String itemId,String invNumber,String salId,String btNumber) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(REQ_QTY, reQty);
        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, contentValues,INV_ID + " = ?" + " AND " + ITEM_ID + " = ?" + " AND " + SAL_ID + " = ?" + " AND " + NUMBER + " = ?",
                new String[]{invNumber,itemId,salId,btNumber});
        db.close();

    }
    public static void updateRetQty(String reQty,String itemId,String invNumber,String salId,String btNumber) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(RET_QTY, reQty);
        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, contentValues,INV_ID + " = ?" + " AND " + ITEM_ID + " = ?" + " AND " + SAL_ID + " = ?" + " AND " + NUMBER + " = ?",
                new String[]{invNumber,itemId,salId,btNumber});
        db.close();

    }
    public static String getRetQty(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL + " WHERE " + INV_ID + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + NUMBER + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(RET_QTY));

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
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL + " WHERE " + INV_ID + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + NUMBER + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,salId,btNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(REQ_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static void updateStatus(String uploadstatus,String batchNo,String reqNumber,String itemId,String spec) {
        int status1 = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS, uploadstatus);
        // updating row

        db.update(TABLE_RESTRICTED_RETURN_BATCH_SERIAL, values, NUMBER + " = ? and " + INV_ID +" = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,reqNumber,itemId,spec});
        db.close();
        //return status;
    }
    public static ArrayList<BatchArrayListInvoice> getAllSerialDataUnchecked(String itemId, String spec) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +" WHERE UPLOAD_STATUS='Y'  and " +  ITEM_ID + "= ? and "+ SPEC + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataDelNumber(String itemId, String spec, String cusID) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();

        // Correct SQL with placeholders
        String selectQuery = "SELECT * FROM tb_restricted_return_batch_serial " +
                "WHERE id IN ( " +
                "  SELECT MAX(id) FROM tb_restricted_return_batch_serial " +
                "  WHERE item_id = ? AND spec = ? AND cus_id = ? " +
                "  GROUP BY number " +
                ")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, spec, cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex("number")));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex("exp_date")));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex("serial_no")));
                data.setItemId(cursor.getString(cursor.getColumnIndex("item_id")));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex("ret_qty")));
                data.setDelQty(cursor.getString(cursor.getColumnIndex("req_qty")));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("ret_uom")));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex("slb_sld_ID")));
                data.setSalId(cursor.getString(cursor.getColumnIndex("sal_ID"))); // Make sure sal_id exists
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex("inv_id")));
                data.setInvDate(cursor.getString(cursor.getColumnIndex("invoice_date"))); // Ensure column exists
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<BatchArrayListInvoice> getAllBatchDataDelNumber(String itemId,String spec, String cusID,String batchCode) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+SPEC + " =? and " +CUS_ID + " =? and " +NUMBER + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,cusID,batchCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setInvDate(cursor.getString(cursor.getColumnIndex(INVOICE_DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getSalId(String invNumber,String itemId,String btNumber) {
        String salId = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL + " WHERE " + INV_ID + "= ? and " + ITEM_ID + " = ? and " + NUMBER + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itemId,btNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                salId = cursor.getString(cursor.getColumnIndex(SAL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return salId;
    }
    public static String IsBatchExits(String itmId,String slNumber,String spec,String batchNo) {
        String isExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RESTRICTED_RETURN_BATCH_SERIAL +  " WHERE " + ITEM_ID + " = '"+itmId+"' AND " + INV_ID + " = '"+slNumber+"' AND " + SPEC + " = '"+spec+"' AND " + NUMBER + " = '"+batchNo+"' " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getString(cursor.getColumnIndex(NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
}
