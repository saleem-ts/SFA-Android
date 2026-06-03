package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class StockBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_STOCK_BATCH = "tb_Stock_batch";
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
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_STOCK_BATCH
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
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT,"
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
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STOCK_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_STOCK_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_STOCK_BATCH);
    }
    @SuppressLint("Range")
    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from " + TABLE_STOCK_BATCH + " where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = " + model.get(i).getLih_id());
                int itmid = IsStockItemExits(model.get(i).getItemId(), model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
//                if (model.get(i).getSpec().equals("S")) {
//                    values.put(IS_CHECKED, "N");
//                }
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                //    if(model.get(i).getSpec().equals("S")){
//                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
//                }
//                else {
                if (itmid == 0) {
                    Log.d("insertNo", String.valueOf(insertNo));
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                } else {
                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? ";

                    //    final SQLiteDatabase db = open();
                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});

                    if (cursor != null) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            if(model.get(i).getWeighingItem().equals("Y")){
                                double val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Double.parseDouble(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            else {
                                int val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Integer.parseInt(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            //Log.d("x", String.valueOf(x));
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

    @SuppressLint("Range")
    public static int insertAllBatchData(SQLiteDatabase db,ArrayList<BatchArrayList> model) {
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from " + TABLE_STOCK_BATCH + " where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = " + model.get(i).getLih_id());
                int itmid = IsStockItemExits(model.get(i).getItemId(), model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
//                if (model.get(i).getSpec().equals("S")) {
//                    values.put(IS_CHECKED, "N");
//                }
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                //    if(model.get(i).getSpec().equals("S")){
//                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
//                }
//                else {
                if (itmid == 0) {
                    Log.d("insertNo", String.valueOf(insertNo));
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                } else {
                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? ";

                    //    final SQLiteDatabase db = open();
                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});

                    if (cursor != null) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            if(model.get(i).getWeighingItem().equals("Y")){
                                double val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Double.parseDouble(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            else {
                                int val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Integer.parseInt(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            //Log.d("x", String.valueOf(x));
                            cursor.moveToNext();
                        }
                        cursor.close();
                    }


                }
            }

        return insertNo;
    }


    @SuppressLint("Range")
    public static int insertAllBatchDataVanTovan(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from " + TABLE_STOCK_BATCH + " where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = " + model.get(i).getLih_id());
                int itmid = IsStockItemExits(model.get(i).getItemId(), model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDsp_serial_id());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
//                if (model.get(i).getSpec().equals("S")) {
//                    values.put(IS_CHECKED, "N");
//                }
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                //    if(model.get(i).getSpec().equals("S")){
//                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
//                }
//                else {
                if (itmid == 0) {
                    Log.d("insertNo", String.valueOf(insertNo));
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                } else {
                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? ";

                    //    final SQLiteDatabase db = open();
                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});

                    if (cursor != null) {
                        cursor.moveToFirst();
                        while (!cursor.isAfterLast()) {
                            if(model.get(i).getWeighingItem().equals("Y")){
                                double val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Double.parseDouble(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            else {
                                int val = 0;
                                val = cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                                String tot = String.valueOf(val + Integer.parseInt(model.get(i).getLiQty()));
                                ContentValues value = new ContentValues();
                                value.put(BATCH_QTY, tot);
                                // updating row
                                /*status = db.update(TABLE_TRANSFER_IN_DETAIL,values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",new String[]{id});*/
                                int x = db.update(TABLE_STOCK_BATCH, value, ITEM_ID + " = ? AND " + BATCH_NO + " = ? ", new String[]{model.get(i).getItemId(), model.get(i).getBatch_Code()});
                            }
                            //Log.d("x", String.valueOf(x));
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

    public static int insertAllOpenReturnBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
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
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                }
                else{


                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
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
                            int x=     db.update(TABLE_STOCK_BATCH, value,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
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

    public static int insertAllResReturnBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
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
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                }
//                else{
//
//
//                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
//                    int val=0;
//                    //    final SQLiteDatabase db = open();
//                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
//
//                    if (cursor != null) {
//                        cursor.moveToFirst();
//                        while (!cursor.isAfterLast()) {
//                            val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
//                            String tot =String.valueOf(val +Integer.parseInt(model.get(i).getBatchQty()));
//                            ContentValues value = new ContentValues();
//                            value.put(BATCH_QTY, tot );
//                            // updating row
//                            int x=     db.update(TABLE_STOCK_BATCH, value,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
//                            Log.d("x", String.valueOf(x));
//                            cursor.moveToNext();
//                        }
//                        cursor.close();
//                    }
//
//
//
//
//                }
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
            //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            int itmid = IsStockItemExits(model.getItemId(),model.getBatch_Code(), db);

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
            if (itmid==0) {
                insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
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
            //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            int itmid = IsStockItemExits(model.getItemId(),model.getBatch_Code(), db);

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
            if (itmid==0) {
                insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
            }


        // db.close();
        return insertNo;
    }


    public static int insertSerialData(BatchArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            int itmid = IsStockItemExits(model.getItemId(),model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(BATCH_QTY, "1");
            values.put(DSP_SERIAL_ID, model.getDspSerialId());
            values.put(SPEC, model.getSpec());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid==0) {
                insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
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
    public static int insertSerialData(SQLiteDatabase db,BatchArrayList model) {
        int insertNo = 0;
        //final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
            ContentValues values = new ContentValues();
            //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            int itmid = IsStockItemExits(model.getItemId(),model.getBatch_Code(), db);

            values.put(ITEM_ID, model.getItemId());
            values.put(BATCH_NO, model.getBatch_Code());
            values.put(BATCH_DATE, model.getBatch_Date());
            values.put(BATCH_UOM, model.getBatch_Uom());
            values.put(BATCH_QTY, "1");
            values.put(DSP_SERIAL_ID, model.getDspSerialId());
            values.put(SPEC, model.getSpec());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            if (itmid==0) {
                insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
            }
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
        return insertNo;
    }

    public static String getBatchQtyId(String itemId,String batchNo) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ?";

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
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ?";

        // Open database for Read / Write
       // final SQLiteDatabase db = open();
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
    public static String getBatchQtyForSales(String itemId,String batchNo,String batchId) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ? AND " + SPEC + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,batchNo,batchId,"Y"});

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


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllItemsGRBR(String itemType) {
        ArrayList<BatchArrayList> list = new ArrayList<>();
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
                BatchArrayList data = new BatchArrayList();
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllItemsGRBR(SQLiteDatabase db,String itemType) {
        ArrayList<BatchArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery;
        if (itemType.equals("GR")) {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'GR' as ItemType FROM tb_Stock_batch";
        } else  {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'BR' as ItemType FROM tb_Bad_Stock_batch";
        }
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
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

        return list;
    }
    public static ArrayList<BatchArrayList> getAllItemsGRBRINV(String itemType) {
        ArrayList<BatchArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery;
        if (itemType.equals("GR")) {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'GR' as ItemType FROM tb_Stock_batch WHERE batchQty > 0 ";
        } else  {
            selectQuery = "SELECT item_id, batch_date, batch_no, batch_uom, batchQty, 'BR' as ItemType FROM tb_Bad_Stock_batch";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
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


    public static int IsStockItemExits(String itmId, String batchNo, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND "+ BATCH_NO + " = ?";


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
            db.delete(TABLE_STOCK_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

     public static  void deleteTempTable(SQLiteDatabase db){



            db.delete(TABLE_STOCK_BATCH,null,null);


    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? ";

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
    public static ArrayList<TROUTBatchArrayList>getAllBatchData(String itemId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? ";
//        String selectQuery = "SELECT " +
//                "    sb.item_id," +
//                "    sb.batch_no,sb.batch_date," +
//                "    COALESCE(tb.btchQty, sb.batchQty) AS batchqty " +
//                "FROM tb_Stock_batch sb" +
//                "LEFT JOIN tb_temp_trOutBatch tb ON sb.itemId = tb.itemId AND sb.batchcode = tb.batchcode;";
//
//        String selectQuery = "SELECT " +
//                "    sb.item_id," +
//                "    sb.batch_no,sb.batch_date," +
//                "    COALESCE(tb.btchQty, sb.batchQty) AS batch_qty " +
//                "FROM tb_Stock_batch sb\n" +
//                "LEFT JOIN tb_temp_trOutBatch tb ON sb.item_id = tb.item_id AND sb.batch_no = tb.batch_no "+
//                "WHERE sb.item_id = ?";
        String selectQuery = "SELECT    sb.item_id, sb.batch_no,  sb.batch_date, sb.batchQty,   COALESCE(tb.btchQty, 0) AS li_qty, COALESCE(tb.adj_qty, 0) AS AdjQty\n" +
                "    FROM tb_Stock_batch sb LEFT JOIN tb_temp_trOutBatch tb ON sb.item_id = tb.item_id AND sb.batch_no = tb.batch_no WHERE sb.item_id = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                // data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex("li_qty")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex("batchQty")));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex("AdjQty")));
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH ;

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
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList>getAllBatchDataNew() {

        ArrayList<com.product.sfa.inventory.loadout.batch.BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " + BATCH_QTY + " > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                com.product.sfa.inventory.loadout.batch.BatchArrayList data = new com.product.sfa.inventory.loadout.batch.BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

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
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " + LIH_ID  + " = ? ";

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
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE  " + LIH_ID  + " = ? and " + LINE_NUMBER + " = ? and " + ITEM_ID + " = ? ";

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

//    public static void update_Total_qty(String ItemId,String batchCode,String batchQty,String batchId) {
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND " + DSP_SERIAL_ID + "= ?";
//        int val=0;
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode,batchId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
//                ContentValues values = new ContentValues();
//                values.put(BATCH_QTY, val +Integer.parseInt(batchQty) );
//                // updating row
//        /*status = db.update(
//                TABLE_TRANSFER_IN_DETAIL,
//                values,
//                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
//                new String[]{id});*/
//                int x =  db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + " = ?" , new String[]{ItemId,batchCode,batchId});
//                Log.d("Hai3", String.valueOf(x));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//
//        //return status;
//    }
//public static void update_Total_qty(String ItemId, String batchCode, String batchQty,
//                                    String batchId, String isWeighing) {
//
//    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +
//            " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + "= ?";
//
//    final SQLiteDatabase db = open();
//    Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId, batchCode, batchId});
//
//    if (cursor != null) {
//        cursor.moveToFirst();
//
//        while (!cursor.isAfterLast()) {
//
//            ContentValues values = new ContentValues();
//
//            // Existing quantity
//            double existingQty = cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));
//
//            // New quantity based on weighing OR not
//            if ("N".equalsIgnoreCase(isWeighing)) {
//                // Non-weighing item → integer addition
//                int val = (int) existingQty;
//                int addVal = Integer.parseInt(batchQty);
//                values.put(BATCH_QTY, val + addVal);
//
//            } else {
//                // Weighing item → double addition
//                double addVal = Double.parseDouble(batchQty);
//                values.put(BATCH_QTY, existingQty + addVal);
//            }
//
//            // Update row
//            db.update(TABLE_STOCK_BATCH, values,
//                    ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ?",
//                    new String[]{ItemId, batchCode, batchId});
//
//            cursor.moveToNext();
//        }
//
//        cursor.close();
//    }
//
//    db.close();
//}
public static void update_Total_qty(String ItemId, String batchCode, String batchQty,
                                    String batchId, String isWeighing) {

    // Parse values first to ensure validity before touching DB
    double addVal;
    try {
        addVal = Double.parseDouble(batchQty);
        // If "N", we can cast to int if strictly needed,
        // but adding a double to an SQLite numeric column works fine for both usually.
        // If you strictly need integer math for Non-weighing:
        if ("N".equalsIgnoreCase(isWeighing)) {
            addVal = (int) addVal;
        }
    } catch (NumberFormatException e) {
        e.printStackTrace();
        return; // Or throw exception
    }
    final SQLiteDatabase db = open();

    try {
        String updateQuery = "UPDATE " + TABLE_STOCK_BATCH +
                " SET " + BATCH_QTY + " = " + BATCH_QTY + " + ?" +
                " WHERE " + ITEM_ID + " = ? AND " +
                BATCH_NO + " = ? AND " +
                DSP_SERIAL_ID + " = ?";
        // Object array for bind args handles different types (Double/String) automatically
        db.execSQL(updateQuery, new Object[]{addVal, ItemId, batchCode, batchId});

    } catch (Exception e) {
        e.printStackTrace();
    } finally {
        // Ensure db is always closed, even if errors occur
        if (db != null && db.isOpen()) {
            db.close();
        }
    }
}
    public static void update_Total_qty(SQLiteDatabase db,String ItemId, String batchCode, String batchQty,
                                        String batchId, String isWeighing) {

        // Parse values first to ensure validity before touching DB
        double addVal;
       // try {
            addVal = Double.parseDouble(batchQty);
            // If "N", we can cast to int if strictly needed,
            // but adding a double to an SQLite numeric column works fine for both usually.
            // If you strictly need integer math for Non-weighing:
            if ("N".equalsIgnoreCase(isWeighing)) {
                addVal = (int) addVal;
            }
        //} catch (NumberFormatException e) {
        //    e.printStackTrace();
        //    return; // Or throw exception
        //}
        //final SQLiteDatabase db = open();

        //try {
            String updateQuery = "UPDATE " + TABLE_STOCK_BATCH +
                    " SET " + BATCH_QTY + " = " + BATCH_QTY + " + ?" +
                    " WHERE " + ITEM_ID + " = ? AND " +
                    BATCH_NO + " = ? AND " +
                    DSP_SERIAL_ID + " = ?";
            // Object array for bind args handles different types (Double/String) automatically
            db.execSQL(updateQuery, new Object[]{addVal, ItemId, batchCode, batchId});

//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            // Ensure db is always closed, even if errors occur
//            if (db != null && db.isOpen()) {
//                db.close();
//            }
//        }
    }

    public static void update_Total_qtySub(String ItemId,String batchCode,String batchQty) {
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
        double val=0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val=cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));
                ContentValues values = new ContentValues();
                values.put(BATCH_QTY, val - Double.parseDouble(batchQty) );
                // updating row
        /*status = db.update(
                TABLE_TRANSFER_IN_DETAIL,
                values,
                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
                new String[]{id});*/
                int x=db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{ItemId,batchCode});
                Log.d("Hai2", String.valueOf(x));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        //return status;
    }
    @SuppressLint("Range")
    public static void update_Total_qty_subInvoice(String ItemId, String batchCode, String batchQty, String batchId,String weighingItem) {
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + " = ?";
        double valDb=0,qtyDb=0;
        int val=0,qty=0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode,batchId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                if(weighingItem.equals("Y")){
                    valDb=cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));
                    qtyDb=valDb - Double.parseDouble(batchQty);
                    ContentValues values = new ContentValues();
                    values.put(BATCH_QTY, qtyDb);
                    int x = db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + "= ? " , new String[]{ItemId,batchCode,batchId});

                }
                else {
                    val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                    qty=val - Integer.parseInt(batchQty);
                    ContentValues values = new ContentValues();
                    values.put(BATCH_QTY, qty);
                    int x = db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + "= ? " , new String[]{ItemId,batchCode,batchId});

                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        //return status;
    }
    @SuppressLint("Range")
    public static void update_Total_qty_subInvoice(SQLiteDatabase db, String ItemId, String batchCode, String batchQty, String batchId,String weighingItem) {
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + " = ?";
        double valDb=0,qtyDb=0;
        int val=0,qty=0;

        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId,batchCode,batchId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                if(weighingItem.equals("Y")){
                    valDb=cursor.getDouble(cursor.getColumnIndex(BATCH_QTY));
                    qtyDb=valDb - Double.parseDouble(batchQty);
                    ContentValues values = new ContentValues();
                    values.put(BATCH_QTY, qtyDb);
                    int x = db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + "= ? " , new String[]{ItemId,batchCode,batchId});

                }
                else {
                    val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                    qty=val - Integer.parseInt(batchQty);
                    ContentValues values = new ContentValues();
                    values.put(BATCH_QTY, qty);
                    int x = db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? AND "+DSP_SERIAL_ID + "= ? " , new String[]{ItemId,batchCode,batchId});

                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();

        //return status;
    }

    public static void updateTotal_qty_subInvoice(String ItemId,String batchCode,String batchQty) {
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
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
        /*status = db.update(
                TABLE_TRANSFER_IN_DETAIL,
                values,
                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
                new String[]{id});*/
                int x = db.update(TABLE_STOCK_BATCH, values,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{ItemId,batchCode});
                @SuppressLint("Range") int valN=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
                Log.d("Haiii123",String.valueOf(x));
                Log.d("valN",String.valueOf(val - Integer.parseInt(batchQty)));
                Log.d("valN",String.valueOf(val));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getDetailData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery= "SELECT * FROM " + TABLE_STOCK_BATCH;
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + BATCH_QTY + " > 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemId});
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
                list.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                list.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                list.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;


    }
    public static int insertBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                //db.execSQL("delete from "+ TABLE_STOCK_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                int itmid = IsStockItemExits(model.get(i).getItemId(),model.get(i).getBatch_Code(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(BATCH_QTY, model.get(i).getBatchQty());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (itmid==0) {
                    insertNo = (int) db.insert(TABLE_STOCK_BATCH, null, values);
                }
//                else{
//
//
//                    String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID+ " = ? AND "+ BATCH_NO+ " = ? ";
//                    int val=0;
//                    //    final SQLiteDatabase db = open();
//                    Cursor cursor = db.rawQuery(selectQuery, new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
//
//                    if (cursor != null) {
//                        cursor.moveToFirst();
//                        while (!cursor.isAfterLast()) {
//                            val=cursor.getInt(cursor.getColumnIndex(BATCH_QTY));
//                            String tot =String.valueOf(val +Integer.parseInt(model.get(i).getBatchQty()));
//                            ContentValues value = new ContentValues();
//                            value.put(BATCH_QTY, tot );
//                            // updating row
//                            int x=     db.update(TABLE_STOCK_BATCH, value,   ITEM_ID + " = ? AND "+ BATCH_NO+ " = ? " , new String[]{model.get(i).getItemId(),model.get(i).getBatch_Code()});
//                            Log.d("x", String.valueOf(x));
//                            cursor.moveToNext();
//                        }
//                        cursor.close();
//                    }
//
//
//
//
//                }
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
    public static void InsertTransferIn(String id, String batchNo,String phyStk,String date,String batchUom,String dsp_SerialId,String spec,String weighingItem) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        ContentValues values = new ContentValues();

        values.put(ITEM_ID, id);
        values.put(BATCH_QTY, phyStk);
        values.put(BATCH_NO, batchNo);
        values.put(BATCH_DATE, date);
        values.put(BATCH_UOM, batchUom);
        values.put(DSP_SERIAL_ID, dsp_SerialId);
        values.put(SPEC, spec);
        values.put(WEIGHING_ITEM, weighingItem);


        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK_BATCH, null, values);
        db.setTransactionSuccessful();
        db.endTransaction();
        db.close();
    }

    public static void InsertTransferIn(SQLiteDatabase db,String id, String batchNo,String phyStk,String date,String batchUom,String dsp_SerialId,String spec,String weighingItem) {

        ContentValues values = new ContentValues();

        values.put(ITEM_ID, id);
        values.put(BATCH_QTY, phyStk);
        values.put(BATCH_NO, batchNo);
        values.put(BATCH_DATE, date);
        values.put(BATCH_UOM, batchUom);
        values.put(DSP_SERIAL_ID, dsp_SerialId);
        values.put(SPEC, spec);
        values.put(WEIGHING_ITEM, weighingItem);


        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_STOCK_BATCH, null, values);

    }
    public static void updateInvReconfirmStockQty(int itm_id,String batchNo,String phyStk){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK_BATCH+" SET QUANTITY =  " + phyStk  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateInvReconfirmStockQty(SQLiteDatabase db,int itm_id,String batchNo,String phyStk){


            db.execSQL("UPDATE "+TABLE_STOCK_BATCH+" SET QUANTITY =  " + phyStk  + "  WHERE ITM_ID = '"+itm_id+"'");

    }
    public static int IsBatchExist(String itmId,String batchNo) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + BATCH_NO  + " = ? ";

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
    public static int IsItemExits(String itmId,String batchNo) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + BATCH_NO  + " = ? ";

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
    public static int IsItemExits(SQLiteDatabase db, String itmId,String batchNo) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and " + BATCH_NO  + " = ? ";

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
    public static int IsBatchExists(String itmId, String batchNo) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";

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
    public static int IsBatchExists(SQLiteDatabase db, String itmId, String batchNo) {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";


        Cursor cursor = null;


            cursor = db.rawQuery(selectQuery, new String[]{itmId,batchNo});

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }

            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            cursor.close();


        return isExists;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataLoad() {

        ArrayList<BatchArrayList> model = new ArrayList<>();

        String selectQuery= "SELECT * FROM " + TABLE_STOCK_BATCH;
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + "= ?  ";
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemID});
        Cursor cursor = db.rawQuery(selectQuery, null);
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});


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
                list.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;


    }



    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataLoad(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();

//        String selectQuery= "SELECT * FROM " + TABLE_STOCK_BATCH;
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + "= ?  ";
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH
                + " WHERE " + ITEM_ID + " = ?" +" and batchQty > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{ItemID});
//        Cursor cursor = db.rawQuery(selectQuery, null);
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
    //    public static void update_Batch_qty(String itemid, String SysQty,String batchno) {
//        SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(BATCH_QTY, SysQty);
//
//        int x= db.update(TABLE_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? "    , new String[]{batchno,itemid});
//        Log.d("Hai1", String.valueOf(x));
//    }
    public static void update_Batch_qty(String itemid, String sysQty, String batchno) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, sysQty);


        // Execute the update query
        int affectedRows = db.update(
                TABLE_STOCK_BATCH,
                values,
                BATCH_NO + " = ? AND " + ITEM_ID + " = ?",
                new String[]{batchno, itemid}
        );

        // Log the result
        if (affectedRows > 0) {
            Log.d("UpdateStatus", "Batch quantity updated successfully for itemid: " + itemid + ", batchno: " + batchno);
        } else {
            Log.d("UpdateStatus", "No rows updated. Check itemid and batchno values.");
        }

        db.close();  // Ensure the database is closed after the operation
    }
    public static void update_Batch_qty(SQLiteDatabase db,String itemid, String sysQty, String batchno) {
//        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, sysQty);


        // Execute the update query
        int affectedRows = db.update(
                TABLE_STOCK_BATCH,
                values,
                BATCH_NO + " = ? AND " + ITEM_ID + " = ?",
                new String[]{batchno, itemid}
        );

        // Log the result
        if (affectedRows > 0) {
            Log.d("UpdateStatus", "Batch quantity updated successfully for itemid: " + itemid + ", batchno: " + batchno);
        } else {
            Log.d("UpdateStatus", "No rows updated. Check itemid and batchno values.");
        }

//        db.close();  // Ensure the database is closed after the operation
    }
    public static void deleteSerialRows(ArrayList<BatchArrayList> model){
        final SQLiteDatabase db = open();
        try {
            for (int i = 0; i < model.size(); i++) {
                // Get the spec and is_checked values from the current model item
                String spec = "S";
                String isChecked ="N";

                // Define the WHERE clause
                String whereClause = SPEC + " = ? AND " + IS_CHECKED + " = ?";
                String[] whereArgs = new String[] { spec, isChecked };

                // Perform the delete operation
                int deletedRows = db.delete(TABLE_STOCK_BATCH, whereClause, whereArgs);

                // Log the result
                Log.d(TAG, "Deleted rows for SPEC: " + spec + ", IS_CHECKED: " + isChecked + ", Count: " + deletedRows);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error deleting rows: ", e);
        } finally {
            db.close();
        }
    }
    public static void deleteBatchRows(ArrayList<BatchArrayList> model){
        final SQLiteDatabase db = open();
        try {
            for (int i = 0; i < model.size(); i++) {
                // Get the spec and is_checked values from the current model item
                String spec = "Y";
                String isChecked ="0";

                // Define the WHERE clause
                String whereClause = SPEC + " = ? AND " + BATCH_QTY + " = ?";
                String[] whereArgs = new String[] { spec, "0" };

                // Perform the delete operation
                int deletedRows = db.delete(TABLE_STOCK_BATCH, whereClause, whereArgs);

                // Log the result
                Log.d(TAG, "Deleted rows for SPEC: " + spec + ", IS_CHECKED: " + isChecked + ", Count: " + deletedRows);
            }
        } catch (Exception e) {
            Log.e(TAG, "Error deleting rows: ", e);
        } finally {
            db.close();
        }
    }



    public static void deleteBatch(String itemId,String BatchNo) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,BatchNo});

        db.close();
    }
    public static void deleteBatch(SQLiteDatabase db,String itemId,String BatchNo) {
        //final SQLiteDatabase db = open();

        db.delete(TABLE_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ?", new String[]{itemId,BatchNo});

        //db.close();
    }
    public static void updateStockBatchQty(int itm_id,int qty,String batchNo){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK_BATCH+" SET BATCH_QTY =BATCH_QTY-  " + qty  + "  WHERE ITEM_ID = '"+itm_id+"' AND BATCH_NO = '"+batchNo+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockBatchQtyForSales(int itm_id,int qty,String batchNo,String batchId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_STOCK_BATCH+" SET BATCH_QTY =BATCH_QTY+ " + qty  + "  WHERE ITEM_ID = '"+itm_id+"' AND BATCH_NO = '"+batchNo+"' AND DSP_SERIAL_ID = '"+batchId+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForSerialSales(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','FC') and is_checked='Y')  ";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationForSerialSales(String itemId, String spec,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','FC') and is_checked='Y') LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static ArrayList<TROUTBatchArrayList>getAllBatchDataVanPagination(String itemId, String spec,int count) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' LIMIT 200 OFFSET ("+count+" - 1) * 200 "  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataAllForSerialSales(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','FC') and is_checked='Y') ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                //  data.setTransType("SL");
                //data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setLiQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllSerialDataAllForSerialSales(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +
                " WHERE item_id='" + itemId + "' AND spec='" + spec + "' " +
                " AND batch_no NOT IN (" +
                "SELECT batch_no FROM tb_sales_batch " +
                "WHERE spec='" + spec + "' AND is_checked='Y' " +
                "AND (ret_Type IN ('FG', 'SL') OR del_Type IN ('FG', 'SL'))" +
                ")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                //  data.setTransType("SL");
                //data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setLiQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataAllForSerialdataSales(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' and batchQty>0" +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','FC') and is_checked='Y') ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                //  data.setTransType("SL");
                //data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setLiQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataAllForSerialFC(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' and batchQty>0" +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','SL') and is_checked='Y') ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                // data.setTransType("FC");
                //data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setLiQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataAllForSerialFG(String itemId, String spec,String prmId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
//        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' and batchQty>0" +
//                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FC','SL') and is_checked='Y') ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +
                " WHERE item_id = '" + itemId + "'" +
                " AND spec = '" + spec + "'" +
                " AND batchQty > 0" +
                " AND batch_no NOT IN (" +
                "SELECT batch_no FROM tb_sales_batch" +
                " WHERE spec = '" + spec + "'" +
                " AND is_checked = 'Y'" +
                " AND (" +
                "ret_Type IN ('FC', 'SL')" +
                " OR (ret_Type = 'FG' AND Prm_Id != '" + prmId + "')" +
                ")" +
                ")";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setTransType("FG");
                //data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setLiQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataForSales(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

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
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForSerialFoc(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','SL') and is_checked='Y')  ";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationForSerialFoc(String itemId, String spec,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('FG','SL') and is_checked='Y')  LIMIT 200 OFFSET ("+count+" - 1) * 200";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataForSerialPromo(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('SL','FC') and is_checked='Y')  ";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationForSerialPromo(String itemId, String spec,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE item_id='"+itemId+"'  and  spec='"+spec+"' " +
                " and batch_no not in( select batch_no  from tb_sales_batch where spec='"+spec+"' and ret_Type in('SL','FC') and is_checked='Y')  LIMIT 200 OFFSET ("+count+" - 1) * 200";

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataForSerial(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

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
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void updateBatchQty(String itemid, String batchQty,String batchno,String batchId) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + DSP_SERIAL_ID  + " = ? " , new String[]{batchno,itemid,batchId});
        Log.d("val", String.valueOf(x));
    }
    public static void updateBatchQtyOp(String itemid, String batchQty,String batchno,String spec) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + SPEC  + " = ? " , new String[]{batchno,itemid,spec});
        Log.d("val", String.valueOf(x));
    }

    public static void updateBatchQtyOp(SQLiteDatabase db, String itemid, String batchQty,String batchno,String spec) {

        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        int x= db.update(TABLE_STOCK_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? and " + SPEC  + " = ? " , new String[]{batchno,itemid,spec});
        Log.d("val", String.valueOf(x));
    }


    @SuppressLint("Range")
    public static int getBatchQty(String itemid, String batchno, String spec) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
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
    @SuppressLint("Range")
    public static int getBatchQty(SQLiteDatabase db, String itemid, String batchno, String spec) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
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

    @SuppressLint("Range")
    public static double getBatchQtyD(String itemid, String batchno, String spec) {

        double batch = 0.0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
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
    @SuppressLint("Range")
    public static double getBatchQtyD(SQLiteDatabase db, String itemid, String batchno, String spec) {

        double batch = 0.0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_STOCK_BATCH + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ? AND " + SPEC + " = ?";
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


    public static void deleteSerial(String itemId,String BatchNo,String batchId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + DSP_SERIAL_ID + " = ?", new String[]{itemId,BatchNo,batchId});

        db.close();
    }
    public static void deleteSerial(SQLiteDatabase db, String itemId,String BatchNo,String batchId) {


        db.delete(TABLE_STOCK_BATCH, ITEM_ID + " = ? and " + BATCH_NO + " = ? and " + DSP_SERIAL_ID + " = ?", new String[]{itemId,BatchNo,batchId});

        // db.close();
    }

    public static void deleteQtyZero() {
        final SQLiteDatabase db = open();
        try {
            db.execSQL("DELETE FROM " + TABLE_STOCK_BATCH + " WHERE " + BATCH_QTY + " = 0");
        } finally {
            db.close(); // Always close the database to prevent leaks
        }
    }
    public static void deleteZeroBatchQty() {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Delete rows where batchQty = 0
            db.delete("tb_Stock_batch", "batchQty = ?", new String[]{"0"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(TAG, "deleteZeroBatchQty exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int getBatchCount(String itemId,String spec) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_STOCK_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{itemId,spec});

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
    public static void updateStockBatchQtyNew(String ItemId,String batchCode,String batchQty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        db.update(TABLE_STOCK_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO  + " = ? "    , new String[]{ItemId,batchCode});
    }
    public static void updateStockBatchQtyNew(SQLiteDatabase db,String ItemId,String batchCode,String batchQty) {
       // SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BATCH_QTY, batchQty);

        //db.update(TABLE_STOCK_BATCH, values, ITEM_ID + " = ? and " + BATCH_NO  + " = ? "    , new String[]{ItemId,batchCode});
    }
    public static int deleteZeroBatchQtyWithCount() {

        SQLiteDatabase db = open();

        int rowsDeleted = db.delete(
                TABLE_STOCK_BATCH,
                "CAST(IFNULL(batchQty, '0') AS REAL) = 0",
                null
        );

        db.close();
        return rowsDeleted;
    }


}

