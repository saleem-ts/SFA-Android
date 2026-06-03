package com.product.sfa.utils.sqlite.adapter;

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

public class FreeGoodTempBatchAdapter {
    private static final String TAG = "DBDeliveryBatchAdapters";

    //Table Name
    private static final String TABLE_TEMP_FREEGOOD_BATCH = "tb_Temp_FreeGood_Batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String DSP_ID = "dsp_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String REASON_ID = "reason_id";
    private static final String RET_TYPE = "ret_Type";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String PROMO_ID = "promo_Id";

    //Create table query
    private static final String CREATE_TEMP_FREEGOOD_BATCH_TABLE = "CREATE TABLE " + TABLE_TEMP_FREEGOOD_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + REASON_ID + " TEXT,"
            + RET_TYPE + " TEXT,"
            + PROMO_ID + " TEXT,"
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
        db.execSQL(CREATE_TEMP_FREEGOOD_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_FREEGOOD_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_FREEGOOD_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_FREEGOOD_BATCH);
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMP_FREEGOOD_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatchUomId());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(REASON_ID, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMP_FREEGOOD_BATCH, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchData(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(model.getItemId(), model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatchUomId());
            values.put(LI_QTY, model.getLiQty());
            values.put(SYS_QTY, model.getSysQty());
            values.put(DSP_DETAIL_ID, model.getDspDetailId());
            values.put(DSP_SERIAL_ID, model.getDspSerialId());
            values.put(REASON_ID, "");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());

            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_TEMP_FREEGOOD_BATCH, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchData1(BatchArrayList model,String prmId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(model.getItemId(), model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatchUomId());
            values.put(LI_QTY, model.getLiQty());
            values.put(SYS_QTY, model.getSysQty());
            values.put(PROMO_ID, prmId);
            values.put(DSP_DETAIL_ID, model.getDspDetailId());
            values.put(DSP_SERIAL_ID, model.getDspSerialId());
            values.put(REASON_ID, "");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());

            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_TEMP_FREEGOOD_BATCH, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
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
            db.delete(TABLE_TEMP_FREEGOOD_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteBatchTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_FREEGOOD_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteBatchTable(SQLiteDatabase db){



            db.delete(TABLE_TEMP_FREEGOOD_BATCH,null,null);


        // db.close();
    }

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH;
     //   String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + LI_QTY + " > 0";
        String selectQuery = "SELECT b.*, r.spec AS route_spec " +
                "FROM tb_Temp_FreeGood_Batch AS b " +
                "LEFT JOIN tb_Route_Items AS r " +
                "    ON b.item_id = r.prd_id " +
                "WHERE b.li_qty > 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex("route_spec")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT b.*, r.spec AS route_spec " +
                "FROM tb_Temp_FreeGood_Batch AS b " +
                "LEFT JOIN tb_Route_Items AS r " +
                "    ON b.item_id = r.prd_id " +
                "WHERE b.li_qty > 0 ";

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex("route_spec")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }


    public static void update_Total_qty(String batchCode,String Li_qty,String batchId) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        // updating row

        insertNo = (int)db.update(TABLE_TEMP_FREEGOOD_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }
    public static void update_Total_qty(String batchCode,String Li_qty,String batchId,String reasonID) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, Li_qty );
        values.put(REASON_ID, reasonID );
        // updating row

        insertNo = (int)db.update(TABLE_TEMP_FREEGOOD_BATCH, values, BATCH_NO + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,batchId});
        db.close();
        //return status;
    }
    public static int IsItemExits(String itemId,String lineNumber,String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,lineNumber,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isItemExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isItemExits;
    }

    public static ArrayList<BatchArrayListInvoice>getAllBatchUploadDataForMDI(String dlnID) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT b.*,h.dlnId FROM tb_Delivery_batch b inner join tb_New_Delivery_Header h on h.dsp_id=b.dsp_id " +
                " where h.void_flag='0' and  h.dlnId in("+dlnID+")";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setDln_id(cursor.getString(cursor.getColumnIndex("dlnId")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayListInvoice>getAllBatchUploadData(String dspId) {

        ArrayList<BatchArrayListInvoice> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH +" WHERE " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayListInvoice data = new BatchArrayListInvoice();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? "  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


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
    public static int IsItemExistsInDbReason(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? AND " + LI_QTY + " = '0' AND " + REASON_ID + " IS NULL"  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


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
    public static String getLiQty(String btNumber,String itemId,String batchId) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{btNumber,itemId,batchId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(LI_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getLiQty(String btNumber,String itemId,String batchId,String rettype) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + BATCH_NO + "= ? and " + ITEM_ID + " = ? and " + DSP_SERIAL_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{btNumber,itemId,batchId,rettype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(LI_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static int IsBatchExists(String itmId, String batchNo) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itmId,batchNo});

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
    public static int IsStockItemExits(String itmId, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ BATCH_NO + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,batchNo});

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
    public static void updateBatchQty(String itemid, String batchQty,String batchno,String batchId) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LI_QTY, batchQty);

        int x= db.update(TABLE_TEMP_FREEGOOD_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + DSP_SERIAL_ID  + " = ? " , new String[]{batchno,itemid,batchId});
        Log.d("val", String.valueOf(x));
    }
    public static int getBatchCount(String itemId) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_TEMP_FREEGOOD_BATCH +" WHERE " +  ITEM_ID + "= ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{itemId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;


    }
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoiceSummary(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH;
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + LI_QTY + " > 0 AND " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getBatchQtyDataForInvoiceSummary(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH;
        String selectQuery = "SELECT li_qty FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + LI_QTY + " > 0 AND " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static int IsBatchExistsPromoId(String itmId, String batchNo,String prmId) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_FREEGOOD_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?  AND " + PROMO_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itmId,batchNo,prmId});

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
    public static int deleteBatchRecord(String itemId, String prmId, String batch) {

        int rowsDeleted;

        SQLiteDatabase db = open();

        rowsDeleted = db.delete(
                TABLE_TEMP_FREEGOOD_BATCH,
                ITEM_ID + " = ? AND " + PROMO_ID + " = ? AND " + BATCH_NO + " = ?",
                new String[]{itemId, prmId, batch}
        );

        db.close();

        return rowsDeleted; // ✅ number of rows deleted
    }
    public static int getBatchCountNew(String itemId, String prmId) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") AS TOTAL FROM "
                + TABLE_TEMP_FREEGOOD_BATCH
                + " WHERE " + ITEM_ID + " = ?"
                + " AND " + PROMO_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{itemId, prmId});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndexOrThrow("TOTAL"));
            cursor.close();
        }

        db.close();
        return count;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataNew(String itemId,String prmId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_FREEGOOD_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + PROMO_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,prmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatchUomId(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType("FG");
                data.setSpec("Y");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getLiQtyNew(String btNumber, String itemId, String batchId, String prmId) {

        String qty = "0";

        String selectQuery = "SELECT " + LI_QTY +
                " FROM " + TABLE_TEMP_FREEGOOD_BATCH +
                " WHERE " + BATCH_NO + " = ? " +
                " AND " + ITEM_ID + " = ? " +
                " AND " + DSP_SERIAL_ID + " = ? " +
                " AND " + PROMO_ID + " != ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,
                new String[]{btNumber, itemId, batchId, prmId});

        if (cursor != null && cursor.moveToFirst()) {
            qty = cursor.getString(cursor.getColumnIndexOrThrow(LI_QTY));
            cursor.close();
        }

        db.close();
        return qty;
    }

}
