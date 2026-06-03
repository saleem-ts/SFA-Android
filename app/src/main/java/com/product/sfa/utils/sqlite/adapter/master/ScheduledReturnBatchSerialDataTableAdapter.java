package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ScheduledReturnBatchSerialDataTableAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_SCHEDULED_RETURN_BATCH_SERIAL = "tb_scheduled_return_batch_serial";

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
    private static final String REQ_NUMER = "req_number";
    private static final String SPEC = "spec";
    private static final String SLB_ID = "slb_ID";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String SLB_SAL_ID = "slb_sal_ID";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_Checked";
    private static final String RET_ID = "ret_id";
    private static final String RRD_RRH_ID= "rrd_rrh_ID";
    private static final String ADD_STATUS = "add_status";
    private static final String TRANS_TYPE = "trans_type";

    //Create table query
    private static final String CREATE_RETURN_SERIAL_TABLE = "CREATE TABLE " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL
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
            + REQ_NUMER + " TEXT,"
            + SPEC + " TEXT,"
            + SLB_ID + " TEXT,"
            + CLD_CLR_ID + " TEXT,"
            + SLB_SAL_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + RET_ID + " TEXT,"
            + RRD_RRH_ID + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + ADD_STATUS+ " TEXT,"
            + TRANS_TYPE+ " TEXT"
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
        db.execSQL(CREATE_RETURN_SERIAL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SCHEDULED_RETURN_BATCH_SERIAL);
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SCHEDULED_RETURN_BATCH_SERIAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    //    public static ArrayList<SerialBatchDataModel> getAllSerialData(String itemId, String reqNumber) {
//
//        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SerialBatchDataModel data = new SerialBatchDataModel();
//                data.setBatchCode(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
//                data.setBatchDate(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setRetQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
//                data.setRetUom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }
    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusID, String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and " + TRANS_TYPE + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String spec, String cusID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
                data.setInvoiceNumber(cursor.getString(cursor.getColumnIndex(INV_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList> getAllSerialData(String itemId, String reqNumber, String spec, String cusID, String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and "+SPEC + " =? and " +CUS_ID + " =? and " +TRANS_TYPE + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
//    public static ArrayList<BatchArrayList> getAllSerialDataPagination(String itemId, String reqNumber, String spec, String cusID,int count) {
//
//        ArrayList<BatchArrayList> model = new ArrayList<>();
//
//        String selectQuery = "SELECT L.item_id,L.serial_no,L.reason_id,L.ret_uom,L.ret_qty,L.req_qty,L.inv_id,L.number,L.req_number,L.upload_status,L.slb_ID,L.slb_sal_ID,L.cld_clr_id,L.created_date,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_scheduled_return_batch_serial L left outer join tb_Temp_Serial_return T on L.item_id=T.item_id  "
//                + " and L.number=T.batch_no where L.item_id='"+itemId+"' and L.req_number='"+reqNumber+"' and L.spec='"+spec+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";
////
////        // Select All Query
////        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and "+SPEC + " =? and " +CUS_ID + " =?  LIMIT 200 OFFSET ("+count+" - 1) * 200 ";
////
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,spec,cusID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                BatchArrayList data = new BatchArrayList();
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
//                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
//                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
//                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }

    public static ArrayList<BatchArrayList> getAllSerialDataPagination(String itemId, String reqNumber, String spec, String cusID, int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        // Use placeholders for parameters in the SQL query
        String selectQuery = "SELECT L.item_id, L.serial_no,L.cus_id, L.reason_id, L.ret_uom, L.ret_qty, L.req_qty, " +
                "L.inv_id, L.number, L.req_number, L.upload_status, L.slb_ID, L.slb_sal_ID, " +
                "L.cld_clr_id, L.created_date, L.spec, L.trans_type, ifnull(T.is_checked, L.is_checked) as is_checked " +
                "FROM tb_scheduled_return_batch_serial L " +
                "LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.number = T.batch_no " +
                "WHERE L.item_id = ? AND L.req_number = ? AND L.spec = ? AND L.cus_id = ? " +
                "LIMIT 200 OFFSET (? - 1) * 200";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Execute query
            cursor = db.rawQuery(selectQuery, new String[]{
                    itemId,
                    reqNumber,
                    spec,
                    cusID,
                    String.valueOf(count)
            });

            // Check if cursor has data
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();

                    // Use getColumnIndexOrThrow for safer column access
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("number")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Adjust as needed
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndexOrThrow("serial_no")));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("ret_qty")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("req_qty")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("ret_uom")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_ID")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow("cus_id")));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow("trans_type")));

                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    public static ArrayList<BatchArrayList> getAllSerialDatasPagination(String itemId, String reqNumber, String cusID, String transType, int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        // Use placeholders for parameters in the SQL query
        String selectQuery = "SELECT L.item_id, L.serial_no,L.cus_id, L.reason_id, L.ret_uom, L.ret_qty, L.req_qty, " +
                "L.inv_id, L.number, L.req_number, L.upload_status, L.slb_ID, L.slb_sal_ID, " +
                "L.cld_clr_id, L.created_date, L.spec, ifnull(T.is_checked, L.is_Checked) as is_Checked, L.trans_type " +
                "FROM tb_scheduled_return_batch_serial L " +
                "LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.number = T.batch_no " +
                "WHERE L.item_id = ? AND L.req_number = ? AND L.cus_id = ? AND L.trans_type = ? " +
                "LIMIT 200 OFFSET (? - 1) * 200";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Execute query
            cursor = db.rawQuery(selectQuery, new String[]{
                    itemId,
                    reqNumber,
                    cusID,
                    transType,
                    String.valueOf(count)
            });

            // Check if cursor has data
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();

                    // Use getColumnIndexOrThrow for safer column access
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("number")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Adjust as needed
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndexOrThrow("serial_no")));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("ret_qty")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("req_qty")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("ret_uom")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_ID")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_Checked")));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow("cus_id")));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow("trans_type")));

                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }

    public static ArrayList<BatchArrayList> getAllSerialDataPagination(String itemId, String reqNumber, String spec, String cusID,String transType, int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        // Use placeholders for parameters in the SQL query
//        String selectQuery = "SELECT L.item_id, L.serial_no,L.cus_id, L.reason_id, L.ret_uom, L.ret_qty, L.req_qty, " +
//                "L.inv_id, L.number, L.req_number, L.upload_status, L.slb_ID, L.slb_sal_ID, " +
//                "L.cld_clr_id, L.created_date, L.spec, ifnull(T.is_checked, L.is_checked) as is_checked, L.trans_type " +
//                "FROM tb_scheduled_return_batch_serial L " +
//                "LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.number = T.batch_no " +
//                "WHERE L.item_id = ? AND L.req_number = ? AND L.spec = ? AND L.cus_id = ? AND L.trans_type = ? " +
//                "LIMIT 200 OFFSET (? - 1) * 200";

        int offset = (count - 1) * 200;

        String selectQuery = "SELECT L.item_id, L.serial_no, L.cus_id, L.reason_id, L.ret_uom, L.ret_qty, L.req_qty, " +
                "L.inv_id, L.number, L.req_number, L.upload_status, L.slb_ID, L.slb_sal_ID, " +
                "L.cld_clr_id, L.created_date, L.spec, IFNULL(T.is_checked, L.is_checked) AS is_checked, L.trans_type " +
                "FROM tb_scheduled_return_batch_serial L " +
                "LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.number = T.batch_no " +
                "WHERE L.item_id = ? AND L.req_number = ? AND L.spec = ? AND L.cus_id = ? AND L.trans_type = ? " +
                "LIMIT 200 OFFSET " + offset;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Execute query
            cursor = db.rawQuery(selectQuery, new String[]{
                    itemId,
                    reqNumber,
                    spec,
                    cusID,
                    transType
            });

            // Check if cursor has data
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();

                    // Use getColumnIndexOrThrow for safer column access
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("number")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Adjust as needed
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndexOrThrow("serial_no")));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("ret_qty")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("req_qty")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("ret_uom")));
                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_ID")));
                    data.setIsChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow("cus_id")));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow("trans_type")));

                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }

    public static void update_Total_qty(String req_qty,String reasonId,String itemId,String batchNo) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        // updating row

        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, SERIAL_NO + " = ? and " + ITEM_ID +" = ? "   , new String[]{batchNo,itemId});
        db.close();
        //return status;
    }
    public static  void deleteSerialData(String serialNo){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SCHEDULED_RETURN_BATCH_SERIAL,SERIAL_NO + " = "+ serialNo,null);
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
        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values,null,null);

        db.close();
    }

    public static void UpdateCheckedStatus(String itemId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, ITEM_ID + " = ? "   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    //LMD Changes
    public static ArrayList<BatchArrayList> getAllBatchData(String itemId, String reqNumber, String cusID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " =? and " +CUS_ID + " =? GROUP BY " + NUMBER;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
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
    public static int insertAllSerialDataScheduled(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            String deleteQuery = "DELETE FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +
                    " WHERE " + REQ_NUMER + " = ? AND " + ITEM_ID + " = ? AND " + NUMBER + " = ?";
            db.execSQL(deleteQuery, new String[]{model.getRequestNumber(), model.getItemId(), model.getBatch_Code()});
            ContentValues values = new ContentValues();
            //  int num = IsNumberExits(model.getItemId(),model.getBatch_Code(), db);
            // int num = IsNumberExits(model.getItemId(),db);
            values.put(CLD_CLR_ID, "");
            values.put(ITEM_ID, model.getItemId());
            values.put(EXP_DATE, model.getBatch_Date());
            values.put(NUMBER, model.getBatch_Code());
            values.put(RET_QTY, model.getBatchQty());
            values.put(RET_UOM, model.getBatch_Uom());
            values.put(CUS_ID, model.getCusID());
            values.put(RET_QTY, model.getDelQty());
            values.put(SPEC, "S");
            values.put(CUS_ID, model.getCusID());
            values.put(REQ_NUMER, model.getRequestNumber());
            values.put(INV_ID, model.getInvoiceNumber());
            values.put(IS_CHECKED, model.getChecked());
            values.put(RET_ID, model.getReqId());
            values.put(TRANS_TYPE, model.getTransType());
//            values.put(BATCH_FLAG, model.getBatchFlag());
//            values.put(RET_TYPE, model.getRetType());
//            values.put(RET_ID, model.getSalId());
//            values.put(RRD_RRH_ID, model.getSlbSalId());
//            values.put(PAGE_RET_TYPE, model.getPageRetType());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            // if(num == 0) {
            insertNo = (int) db.insert(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, null, values);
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
    public static ArrayList<BatchArrayList> getAllBatchDataLMD(String itemId, String reqNumber, String cusID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " =? and " +CUS_ID + " =? GROUP BY " + NUMBER;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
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

    public static ArrayList<BatchArrayList> getAllBatchDataLMD(String itemId, String reqNumber, String cusID,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " =? and " +CUS_ID + " =? and " + TRANS_TYPE + " = ? GROUP BY " + NUMBER;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,cusID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(RRD_RRH_ID)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(RET_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getAllBatchDataNewCheckedData(String itemId, String reqId) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL Query to fetch data
            String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL
                    + " WHERE "    // is_checked='Y' AND "
                    + ITEM_ID + " = ? AND "
                    + REQ_NUMER + " = ?";
//                    + SPEC + " = ?";

            // Log the query and parameters for debugging
            Log.d("BatchDataQuery", "Query: " + selectQuery);
            Log.d("BatchDataParams", "itemId: " + itemId + ", reqId: " + reqId );

            // Open database connection
            db = open();

            // Execute the query
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqId});

            // Check if cursor has data
            if (cursor != null && cursor.getCount() > 0) {
                Log.d("BatchData", "Rows found: " + cursor.getCount());
                cursor.moveToFirst();

                // Process each row
                while (!cursor.isAfterLast()) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow(NUMBER)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow(EXP_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow(RET_UOM)));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow(RET_QTY)));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ID)));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow(REQ_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow(IS_CHECKED)));
                    data.setSpec("S");
//                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow(RRD_RRH_ID)));
//                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow(RET_ID)));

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

    public static ArrayList<BatchArrayList> getAllBatchDataNewCheckedData(String itemId, String reqId, String transType) {
        ArrayList<BatchArrayList> model = new ArrayList<>();
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // SQL Query to fetch data
            String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL
                    + " WHERE "    // is_checked='Y' AND "
                    + ITEM_ID + " = ? AND "
                    + REQ_NUMER + " = ? AND "
                    + TRANS_TYPE + " = ?";
//                    + SPEC + " = ?";

            // Log the query and parameters for debugging
            Log.d("BatchDataQuery", "Query: " + selectQuery);
            Log.d("BatchDataParams", "itemId: " + itemId + ", reqId: " + reqId );

            // Open database connection
            db = open();

            // Execute the query
            cursor = db.rawQuery(selectQuery, new String[]{itemId, reqId, transType});

            // Check if cursor has data
            if (cursor != null && cursor.getCount() > 0) {
                Log.d("BatchData", "Rows found: " + cursor.getCount());
                cursor.moveToFirst();

                // Process each row
                while (!cursor.isAfterLast()) {
                    BatchArrayList data = new BatchArrayList();
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow(NUMBER)));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow(EXP_DATE)));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow(RET_UOM)));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow(RET_QTY)));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow(CUS_ID)));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow(REQ_QTY)));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow(IS_CHECKED)));
                    data.setTransType(cursor.getString(cursor.getColumnIndexOrThrow(TRANS_TYPE)));
                    data.setRequestNumber(cursor.getString(cursor.getColumnIndexOrThrow(REQ_NUMER)));
                    data.setSpec("S");
//                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow(RRD_RRH_ID)));
//                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow(RET_ID)));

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
    public static void deleteTempSerialDataTable(String returnNo,String itemId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.delete(TABLE_PRICE_CHANGE_TEMP,null,null);
//            db.delete(TABLE_TEMP_SCHEDULED_RETURN_BATCH, REQUEST_NUMBER + " = '" + returnNo + "'", null);
            db.delete(TABLE_SCHEDULED_RETURN_BATCH_SERIAL,
                    REQ_NUMER + " = ? AND " + ITEM_ID + " = ? AND "+ADD_STATUS + " = ?",
                    new String[]{returnNo, itemId, "N"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<BatchArrayList> getAllSerialDataLmdNew(String itemId, String reqNumber, String cusID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and " +CUS_ID + " =? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
//                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getAllSerialDataLmdNew(String itemId, String reqNumber, String cusID, String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_BATCH_SERIAL +" WHERE " +  ITEM_ID + "= ? and "+REQ_NUMER + " = ? and " +CUS_ID + " =? and " + TRANS_TYPE + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,reqNumber,cusID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(SERIAL_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setDelQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(RET_UOM)));
//                data.setSlbSalId(cursor.getString(cursor.getColumnIndex(SLB_SAL_ID)));
//                data.setSalId(cursor.getString(cursor.getColumnIndex(SLB_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void UpdateADDSerialStatus(String itemId,String reqno) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADD_STATUS, "Y" );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, ITEM_ID + " = ?  and " + REQ_NUMER + " = ?  and " + ADD_STATUS + " = ?"  , new String[]{itemId,reqno,"N"});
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
        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, ITEM_ID + " = ?  and " + REQ_NUMER + " = ?  and " + ADD_STATUS + " = ? and " + TRANS_TYPE + " = ? "  , new String[]{itemId,reqno,"N",transType});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatusLmd(String itemId,String isChecked,String reqno) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, ITEM_ID + " = ?  and " + REQ_NUMER + " = ?"   , new String[]{itemId,reqno});
        db.close();
        //return status;
    }

    public static void UpdateCheckedStatusLmd(String itemId,String isChecked,String reqno, String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        // updating row

//        db.update(TABLE_TEMP_SCHEDULED_RETURN_BATCH, values, ITEM_ID + " = ? "  and "REQUEST_NUMBER + " = ? " , new String[]{itemId,reqno});
        db.update(TABLE_SCHEDULED_RETURN_BATCH_SERIAL, values, ITEM_ID + " = ?  and " + REQ_NUMER + " = ? and " + TRANS_TYPE + " = ? "   , new String[]{itemId,reqno,transType});
        db.close();
        //return status;
    }

    public static int getSerialDataCount(String itemId, String reqNumber, String cusID) {
        int count = 0;

        String countQuery = "SELECT COUNT(*) FROM tb_scheduled_return_batch_serial " +
                "WHERE item_id = ? AND req_number = ? AND cus_id = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(countQuery, new String[] {
                    itemId,
                    reqNumber,
                    cusID
            });

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return count;
    }
    public static int getSerialDataCount(String itemId, String reqNumber, String cusID,String trans_type) {
        int count = 0;

        String countQuery = "SELECT COUNT(*) FROM tb_scheduled_return_batch_serial " +
                "WHERE item_id = ? AND req_number = ? AND cus_id = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(countQuery, new String[] {
                    itemId,
                    reqNumber,
                    cusID
            });

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return count;
    }

    public static ArrayList<BatchArrayList> getAllSerialDataPagination(String itemId, String reqNumber, String cusID, int count) {
        ArrayList<BatchArrayList> model = new ArrayList<>();

        // Use placeholders for parameters in the SQL query
        String selectQuery = "SELECT L.item_id, L.serial_no,L.cus_id, L.reason_id, L.ret_uom, L.ret_qty, L.req_qty, " +
                "L.inv_id, L.number, L.req_number, L.upload_status, " +
                "L.cld_clr_id, L.created_date, L.spec, ifnull(T.is_checked, L.is_checked) as is_checked " +
                "FROM tb_scheduled_return_batch_serial L " +
                "LEFT OUTER JOIN tb_Temp_Serial_return T ON L.item_id = T.item_id AND L.number = T.batch_no " +
                "WHERE L.item_id = ? AND L.req_number = ? AND L.cus_id = ? " +
                "LIMIT 200 OFFSET (? - 1) * 200";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Execute query
            cursor = db.rawQuery(selectQuery, new String[]{
                    itemId,
                    reqNumber,
                    cusID,
                    String.valueOf(count)
            });

            // Check if cursor has data
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    BatchArrayList data = new BatchArrayList();

                    // Use getColumnIndexOrThrow for safer column access
                    data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("number")));
                    data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("created_date"))); // Adjust as needed
                    data.setDspSerialId(cursor.getString(cursor.getColumnIndexOrThrow("serial_no")));
                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                    data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("ret_qty")));
                    data.setDelQty(cursor.getString(cursor.getColumnIndexOrThrow("req_qty")));
                    data.setBatch_Uom(cursor.getString(cursor.getColumnIndexOrThrow("ret_uom")));
//                    data.setSlbSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
//                    data.setSalId(cursor.getString(cursor.getColumnIndexOrThrow("slb_ID")));
                    data.setChecked(cursor.getString(cursor.getColumnIndexOrThrow("is_checked")));
                    data.setCusID(cursor.getString(cursor.getColumnIndexOrThrow("cus_id")));

                    model.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    public static void UpdateCheckedAndSerialStatus(String itemId, String isChecked, String reqno, String transType) {
        final SQLiteDatabase db = open();

        try {
            db.beginTransaction();

            ContentValues checkValues = new ContentValues();
            checkValues.put(IS_CHECKED, isChecked);
            db.update(
                    TABLE_SCHEDULED_RETURN_BATCH_SERIAL,
                    checkValues,
                    ITEM_ID + " = ? AND " + REQ_NUMER + " = ? AND " + TRANS_TYPE + " = ?",
                    new String[]{itemId, reqno, transType}
            );

            ContentValues addValues = new ContentValues();
            addValues.put(ADD_STATUS, "Y");
            db.update(
                    TABLE_SCHEDULED_RETURN_BATCH_SERIAL,
                    addValues,
                    ITEM_ID + " = ? AND " + REQ_NUMER + " = ? AND " + ADD_STATUS + " = ? AND " + TRANS_TYPE + " = ?",
                    new String[]{itemId, reqno, "N", transType}
            );

            db.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
            db.close();
        }
    }

}
