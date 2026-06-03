package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class BuyBackReturnBatchTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_BUY_BACK_RETURN_BATCH = "tb_Buy_Back_Return_Batch";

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
    private static final String BATCH_NO = "batch_no";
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


    //Create table query
    private static final String CREATE_RESTRICTED_RETURN_SERIAL_TABLE = "CREATE TABLE " + TABLE_BUY_BACK_RETURN_BATCH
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
            + BATCH_NO + " TEXT,"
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
        db.execSQL(CREATE_RESTRICTED_RETURN_SERIAL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BUY_BACK_RETURN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BUY_BACK_RETURN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BUY_BACK_RETURN_BATCH);
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BUY_BACK_RETURN_BATCH,null,null);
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

        db.update(TABLE_BUY_BACK_RETURN_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,itemId,spec});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice> getAllBatchData(String itemId, String reqNumber, String spec) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? and "+ INV_ID + " = ? and "+SPEC + " =?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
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
public static ArrayList<BatchArrayListInvoice> getAllBatchDataPopulate(String itemId, String reqNumber, String spec) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
    String selectQuery = "SELECT DISTINCT BATCH_NO, EXP_DATE, SERIAL_NO, ITEM_ID, " +
            "RET_QTY, REQ_QTY, RET_UOM, SLB_SAL_ID, SAL_ID, INV_ID " +
            "FROM " + TABLE_BUY_BACK_RETURN_BATCH + " " +
            "WHERE " + ITEM_ID + " = ? AND " + INV_ID + " = ? AND " + SPEC + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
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

    public static ArrayList<BatchArrayListInvoice> getAllSerialData(String itemId, String reqNumber, String spec,String uploadStatus) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH +" WHERE " +  ITEM_ID + "= ? and "+ INV_ID + " = ? and "+SPEC + " =? and " +UPLOAD_STATUS + " =? ";

        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH +
                " WHERE item_id = '" + itemId + "'" +
                " AND inv_id = '" + reqNumber + "'" +
                " AND spec = '" + spec + "'" +
                " AND batch_no NOT IN (" +
                "    SELECT batch_no FROM tb_Temp_Buy_Back_Return_Batch" +
                "    WHERE item_id = '" + itemId + "'" +
                "    AND spec = '" + spec + "'" +
                "    AND Inv_Number = '" + reqNumber + "'" +
                "    AND is_checked = 'Y'" +
                ")" +
                " AND batch_no NOT IN (" +
                "    SELECT batch_no FROM tb_return_batch" +
                "    WHERE item_id = '" + itemId + "'" +
                "    AND spec = '" + spec + "'" +
                "    AND Inv_Number = '" + reqNumber + "'" +
                "    AND is_checked = 'Y'" +
                "    AND Is_Upload = 'N'" +
                ")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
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


    public static void update_Total_qty(String req_qty,String reasonId,String itemId,String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_BUY_BACK_RETURN_BATCH, values, SERIAL_NO + " = ? and " + ITEM_ID +" = ? "   , new String[]{batchNo,itemId});
        db.close();
        //return status;
    }
    public static  void deleteSerialData(String serialNo){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BUY_BACK_RETURN_BATCH,SERIAL_NO + " = "+ serialNo,null);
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
        db.update(TABLE_BUY_BACK_RETURN_BATCH, values,null,null);

        db.close();
    }
    public static void update_Total_qty(String qty,String itemId,String invId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RET_QTY, qty);
        // updating row

        db.update(TABLE_BUY_BACK_RETURN_BATCH, values,  ITEM_ID + " = ? and " + INV_ID + " = ?", new String[]{itemId,invId});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchData(String salNo) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH + " WHERE " + INV_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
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
        db.update(TABLE_BUY_BACK_RETURN_BATCH, contentValues,INV_ID + " = ?" + " AND " + ITEM_ID + " = ?" + " AND " + SAL_ID + " = ?" + " AND " + BATCH_NO + " = ?",
                new String[]{invNumber,itemId,salId,btNumber});
        db.close();

    }
    public static void updateRetQty(String reQty,String itemId,String invNumber,String salId,String btNumber) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(RET_QTY, reQty);
        db.update(TABLE_BUY_BACK_RETURN_BATCH, contentValues,INV_ID + " = ?" + " AND " + ITEM_ID + " = ?" + " AND " + SAL_ID + " = ?" + " AND " + BATCH_NO + " = ?",
                new String[]{invNumber,itemId,salId,btNumber});
        db.close();

    }
    public static String getRetQty(String invNumber,String itemId,String salId,String btNumber) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH + " WHERE " + INV_ID + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_BUY_BACK_RETURN_BATCH + " WHERE " + INV_ID + "= ? and " + ITEM_ID + " = ? and " + SAL_ID + " = ? and " + BATCH_NO + " = ?";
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

        db.update(TABLE_BUY_BACK_RETURN_BATCH, values, BATCH_NO + " = ? and " + INV_ID +" = ? and " + ITEM_ID +" = ? and " + SPEC + " = ?"   , new String[]{batchNo,reqNumber,itemId,spec});
        db.close();
        //return status;
    }
    public static int getTotalRequestedQtyPopulate(String itemId, String invId) {
        int totalQty = 0;

//        String selectQuery = "SELECT SUM(" + REQ_QTY + ") AS total_qty FROM " + TABLE_BUY_BACK_RETURN_BATCH +
//                " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ?";
        String selectQuery = "SELECT SUM(req_qty) AS total_qty " +
                "FROM (SELECT DISTINCT batch_no, req_qty " +
                "FROM tb_Buy_Back_Return_Batch " +
                "WHERE item_id = ? AND slb_sal_ID = ?) t;";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                totalQty = cursor.getInt(cursor.getColumnIndex("total_qty"));
            }
            cursor.close();
        }
        db.close();
        return totalQty;
    }
    public static int getTotalRequestedQty(String itemId, String invId) {
        int totalQty = 0;

        String selectQuery = "SELECT SUM(" + REQ_QTY + ") AS total_qty FROM " + TABLE_BUY_BACK_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                totalQty = cursor.getInt(cursor.getColumnIndex("total_qty"));
            }
            cursor.close();
        }
        db.close();
        return totalQty;
    }
    public static double getTotalRequestedQtyDb(String itemId, String invId) {
        double totalQty = 0;

        String selectQuery = "SELECT SUM(" + REQ_QTY + ") AS total_qty FROM " + TABLE_BUY_BACK_RETURN_BATCH +
                " WHERE " + ITEM_ID + " = ? AND " + SLB_SAL_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                totalQty = cursor.getDouble(cursor.getColumnIndex("total_qty"));
            }
            cursor.close();
        }
        db.close();
        return totalQty;
    }
}
