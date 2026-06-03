package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class BadStockBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_BAD_STOCK_BATCH = "tb_Bad_Stock_batch";
    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String BATCH_QTY = "batchQty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String SPEC = "Spec";
    private static final String WEIGHING_ITEM = "weighing_item";


    //Create table query
    private static final String CREATE_BAD_STOCK_BATCH_TABLE = "CREATE TABLE " + TABLE_BAD_STOCK_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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
        db.execSQL(CREATE_BAD_STOCK_BATCH_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BAD_STOCK_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BAD_STOCK_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BAD_STOCK_BATCH);
    }
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItemId(),model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getSysQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid==0)
                    insertNo = (int) db.insert(TABLE_BAD_STOCK_BATCH, null, values);
                else{

                    String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
                    int val=0;
                    //    final SQLiteDatabase db = open();
                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});

                    if (cursor != null) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                            String tot =String.valueOf(val +Integer.parseInt(model.get(i).getBatchQty()));
                            ContentValues value = new ContentValues();
                            value.put(BATCH_QTY, tot );
                            // updating row
                            int x=     db.update(TABLE_BAD_STOCK_BATCH, value,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
                            Log.d("x", String.valueOf(x));
                            cursor.moveToNext();
                        }
                        cursor.close();
                    }




                }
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
    public static int insertAllBatchData(SQLiteDatabase db,ArrayList<BatchArrayList> model) {
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItemId(),model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getSysQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid==0)
                    insertNo = (int) db.insert(TABLE_BAD_STOCK_BATCH, null, values);
                else{

                    String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
                    int val=0;
                    //    final SQLiteDatabase db = open();
                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});

                    if (cursor != null) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                            String tot =String.valueOf(val +Integer.parseInt(model.get(i).getBatchQty()));
                            ContentValues value = new ContentValues();
                            value.put(BATCH_QTY, tot );
                            // updating row
                            int x=     db.update(TABLE_BAD_STOCK_BATCH, value,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
                            Log.d("x", String.valueOf(x));
                            cursor.moveToNext();
                        }
                        cursor.close();
                    }




                }
            }

        return insertNo;
    }

    public static int insertAllResBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItemId(),model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(DSP_SERIAL_ID, model.get(i).getSalId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid==0) {
                    insertNo = (int) db.insert(TABLE_BAD_STOCK_BATCH, null, values);
                }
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

    public static int insertAllResBatchData(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(model.getItemId(), model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatch_Uom());
            if(model.getWeighingItem().equals("Y")) {
                values.put(BATCH_QTY, Double.parseDouble(model.getBatchQty()));
            }else {
                values.put(BATCH_QTY, model.getBatchQty());
            }
            values.put(DSP_SERIAL_ID, model.getSalId());
            values.put(SPEC, model.getSpec());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());

            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_BAD_STOCK_BATCH, null, values);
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
    public static int insertAllResBatchData(SQLiteDatabase db, BatchArrayList model) {
        int insertNo = 0;

            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(model.getItemId(), model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatch_Uom());
            if(model.getWeighingItem() != null && model.getWeighingItem().equals("Y")) {
                values.put(BATCH_QTY, Double.parseDouble(model.getBatchQty()));
            }else {
                values.put(BATCH_QTY, model.getBatchQty());
            }
            values.put(DSP_SERIAL_ID, model.getSalId());
            values.put(SPEC, model.getSpec());
            values.put(WEIGHING_ITEM, model.getWeighingItem());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());

            if (itmid == 0) {
                insertNo = (int) db.insert(TABLE_BAD_STOCK_BATCH, null, values);
            }


        return insertNo;
    }




    public static int IsStockItemExits(String itmId, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ BATCH_NO + " = ?";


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


    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BAD_STOCK_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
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


    public static ArrayList<BatchArrayList>getAllBatchData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForPark(String dspId,String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataForUpload(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH +" WHERE " + LIH_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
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


    public static ArrayList<BatchArrayList>getAllBatchDataforAllItem(String dspId,String lineNumber,String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH +" WHERE  " + LIH_ID  + " = ? and " + LINE_NUMBER + " = ? and " + ITEM_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId,lineNumber,itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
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

    public static void update_Total_qty(String ItemId,String batchCode,String batchQty) {
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
        int val=0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                ContentValues values = new ContentValues();
                values.put(BATCH_QTY, val +Integer.parseInt(batchQty) );
                // updating row
                db.update(TABLE_BAD_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{ItemId,batchCode});

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        //return status;
    }
    public static void update_Total_qtySub(String ItemId,String batchCode,String batchQty) {
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
        int val=0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                ContentValues values = new ContentValues();
                values.put(BATCH_QTY, val - Integer.parseInt(batchQty) );
                // updating row
                db.update(TABLE_BAD_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{ItemId,batchCode});

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        //return status;
    }
    public static ArrayList<BatchArrayList> getDetailData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery= "SELECT * FROM " + TABLE_BAD_STOCK_BATCH;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList list = new BatchArrayList();
                list.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                list.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                list.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                list.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                list.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;


    }

    public static void updateInvReconfirmStockQty(int itm_id,String batchNo,String phyStk){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK_BATCH+" SET QUANTITY =  " + phyStk  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int IsItemExits(String itmId,String batchNo) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + BATCH_NO  + " = ? ";


        final SQLiteDatabase db = open();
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
    public static ArrayList<BatchArrayList>getAllBatchDataLoad() {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery= "SELECT * FROM " + TABLE_BAD_STOCK_BATCH;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList list = new BatchArrayList();
                list.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                list.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                list.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                list.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                list.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                list.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                list.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;


    }



    public static ArrayList<BatchArrayList>getAllBatchDataLoad(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();


        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " +BATCH_QTY+ " > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList list = new BatchArrayList();
                list.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                list.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                list.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                list.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                list.setBatchQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;


    }

    public static void update_Batch_qty(String itemid, String vanqty,String batchno) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, vanqty);

        db.update(TABLE_BAD_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? "    , new String[]{batchno,itemid});

    }
    public static void update_Batch_qty(SQLiteDatabase db,String itemid, String vanqty,String batchno) {
//        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, vanqty);

        db.update(TABLE_BAD_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? "    , new String[]{batchno,itemid});

    }
    public static void deleteBatch(String itemId,String BatchNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_BAD_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,BatchNo});

        db.close();
    }
    public static void deleteBatch(SQLiteDatabase db,String itemId,String BatchNo) {
        //final SQLiteDatabase db = open();

        db.delete(TABLE_BAD_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,BatchNo});

        //db.close();
    }
    public static void updateStockBatchQty(int itm_id,int qty,String batchNo){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK_BATCH+" SET BATCH_QTY =BATCH_QTY-  " + qty  + "  WHERE ITEM_ID = '"+itm_id+"' AND BATCH_NO = '"+batchNo+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getBatchQtyId(String itemId,String batchNo) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,batchNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String getBatchQtyId(SQLiteDatabase db,String itemId,String batchNo) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ?";

        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,batchNo});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return SalesID;
    }
    public static ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> getAllItemsGRBR(String itemType) {
        ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery;
        if (itemType.equals("GR")) {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'GR' as ItemType FROM tb_Stock_batch";
        } else  {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'BR' as ItemType FROM tb_Bad_Stock_batch";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadout.batch.BatchArrayList data = new com.product.sfa.inventory.loadout.batch.BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex("item_id")));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex("batch_date")));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex("batch_no")));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
                data.setLiQty(cursor.getString(cursor.getColumnIndex("batchQty")));
                data.setType(cursor.getString(cursor.getColumnIndex("ItemType")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static int IsBatchExists(String itmId, String batchNo) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itmId, batchNo});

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
    public static int IsBatchExists(SQLiteDatabase db, String itmId, String batchNo) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";


        Cursor cursor = null;


            cursor = db.rawQuery(selectQuery, new String[]{itmId, batchNo});

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }

            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            //cursor.close();


        return isExists;
    }


    public static int getBatchQty(String itemid,String batchno,String spec) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,batchno,spec});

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
    public static int getBatchQty(SQLiteDatabase db, String itemid,String batchno,String spec) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,batchno,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return batch;
    }

    public static double getBatchQtyD(String itemid,String batchno,String spec) {

        double batch = 0.0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,batchno,spec});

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
    public static double getBatchQtyD(SQLiteDatabase db, String itemid,String batchno,String spec) {

        double batch = 0.0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,batchno,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return batch;
    }

    public static void updateBatchQty(String itemid, String batchQty,String batchno,String batchId) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_BAD_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + DSP_SERIAL_ID  + " = ? " , new String[]{batchno,itemid,batchId});
        Log.d("val", String.valueOf(x));
    }
    public static void updateBatchQtyOp(String itemid, String batchQty,String batchno,String spec) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_BAD_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + SPEC  + " = ? " , new String[]{batchno,itemid,spec});
        Log.d("val", String.valueOf(x));
    }
    public static void updateBatchQtyOp(SQLiteDatabase db, String itemid, String batchQty,String batchno,String spec) {

        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_BAD_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + SPEC  + " = ? " , new String[]{batchno,itemid,spec});
        Log.d("val", String.valueOf(x));
    }

    public static void updateStockBatchQtyNew(String ItemId,String batchCode,String batchQty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        db.update(TABLE_BAD_STOCK_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO  + " = ? "    , new String[]{ItemId,batchCode});
    }

    public static void updateStockBatchQtyNew(SQLiteDatabase db,String ItemId,String batchCode,String batchQty) {
        //SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        db.update(TABLE_BAD_STOCK_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO  + " = ? "    , new String[]{ItemId,batchCode});
    }


}
