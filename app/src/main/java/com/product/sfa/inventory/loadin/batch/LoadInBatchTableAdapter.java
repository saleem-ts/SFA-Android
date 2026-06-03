package com.product.sfa.inventory.loadin.batch;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadInBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOAD_IN_BATCH = "tb_LoadIn_batch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String LI_QTY = "li_qty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";
    private static final String TRANS_TYPE = "trans_type";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_IN_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + LI_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + TRANS_TYPE + " TEXT,"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_IN_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_IN_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH);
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
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                if(model.get(i).getSpec().equals("S")) {
                    if (model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    } else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                else {
                    values.put(IS_CHECKED, "N");
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_IN_BATCH, null, values);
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
//
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                if(model.get(i).getSpec().equals("S")) {
                    if (model.get(i).getLiQty().equals("1")) {
                        values.put(IS_CHECKED, "Y");
                    } else {
                        values.put(IS_CHECKED, "N");
                    }
                }
                else {
                    values.put(IS_CHECKED, "N");
                }
                values.put(SPEC, model.get(i).getSpec());
                values.put(TRANS_TYPE, model.get(i).getTransType());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOAD_IN_BATCH, null, values);
            }
        return insertNo;
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_IN_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchData(SQLiteDatabase db,String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ?";


        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataLmd(String itemId,String dspId,String spec,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ? and "+TRANS_TYPE+" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedLmd(String itemId,String dspId,String spec,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ? and "+TRANS_TYPE+"=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataCheckedDataToView(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE is_checked='Y'  and " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayList>getAllBatchDataCheckedDataToViewNew(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedDataLmd(String itemId,String dspId,String spec,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + LIH_ID  + " = ? and " + SPEC + " = ? and "+TRANS_TYPE+"=?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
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
    public static ArrayList<BatchArrayList>getAllBatchDataNewchecked(String itemId,String dspId,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked("Y");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId,String dspId,String spec,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        String selectQuery = "SELECT L.item_id,L.batch_no,L.batch_date,L.batch_uom,L.sys_qty,L.adj_qty,L.li_qty,L.dsp_detail_id,L.dsp_serial_id,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_LoadIn_batch L left outer join tb_Temp_Serial_Adjust T on L.item_id=T.item_id  "
                + " and L.batch_no=T.batch_no where L.item_id='"+itemId+"' and L.lih_id='"+dspId+"' and L.spec='"+spec+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataPaginationLmd(String itemId,String dspId,String spec,int count,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        String selectQuery = "SELECT L.item_id,L.batch_no,L.batch_date,L.batch_uom,L.sys_qty,L.adj_qty,L.li_qty,L.dsp_detail_id,L.dsp_serial_id,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_LoadIn_batch L left outer join tb_Temp_Serial_Adjust T on L.item_id=T.item_id  "
                + " and L.batch_no=T.batch_no where L.item_id='"+itemId+"' and L.lih_id='"+dspId+"' and L.spec='"+spec+"' and L.trans_type='"+transType+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<BatchArrayList>getAllBatchDataPaginationAdjusted(String itemId,String dspId,String spec,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and " + SPEC + " = ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllSerialData(String itemId,String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and "+IS_CHECKED+"='Y'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllSerialData(SQLiteDatabase db,String itemId,String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? and "+IS_CHECKED+"='Y'";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setWeighingItem("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataForPark(String dspId,String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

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
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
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
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " + LIH_ID  + " = ? ";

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
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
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
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE  " + LIH_ID  + " = ? and " + LINE_NUMBER + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0'";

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
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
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

    public static void update_Total_qty(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }
    public static void update_Total_qtyLmd(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ? and " + DSP_SERIAL_ID + " = ? and "+TRANS_TYPE+"=?"   , new String[]{batchCode,dspId,batchId,transType});
        db.close();
        //return status;
    }
    public static void update_Total_qty_serial(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }

    public static void update_Total_qty_serial_lmd(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String isChecked,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(LI_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ? and " + DSP_SERIAL_ID + " = ? and "+TRANS_TYPE+"=?"   , new String[]{batchCode,dspId,batchId,transType});
        db.close();
        //return status;
    }
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId,String lih_id) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and " + DSP_DETAIL_ID + "=? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,lih_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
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
    public static void UpdateCheckedStatus(String itemId,String lihID,String Spec,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(LI_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ? and " + LIH_ID  + " = ? and " + SPEC + " = ?"   , new String[]{itemId,lihID,Spec});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatusLmd(String itemId,String lihID,String Spec,String isChecked,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(LI_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ? and " + LIH_ID  + " = ? and " + SPEC + " = ? and "+TRANS_TYPE+" =?"   , new String[]{itemId,lihID,Spec,transType});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});
        db.close();
        //return status;
    }


    @SuppressLint("Range")
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_LOAD_IN_BATCH +" WHERE is_checked='N' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAHSerialDataPagination(String itemId, String spec, int count,String lih_id) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT item_id,batch_no,batch_date,batch_uom,sys_qty,adj_qty,li_qty,dsp_detail_id,dsp_serial_id,spec FROM tb_LoadIn_batch where item_id=?  and spec=? and is_checked= 'Y' and dsp_detail_id=? LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,lih_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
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
    //KMD Changes
    public static int getCountChecked(String itemId,String spec,String transType,String dspId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_LOAD_IN_BATCH +" WHERE IS_CHECKED='Y' and " +  ITEM_ID + "= ? and " + SPEC + " = ? and "+TRANS_TYPE+" = ? and "+DSP_SERIAL_ID+" = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,transType,dspId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    //KMD Changes
    public static int getCountChecked(String itemId,String spec,String transType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_LOAD_IN_BATCH +" WHERE IS_CHECKED='Y' and " +  ITEM_ID + "= ? and " + SPEC + " = ? and "+TRANS_TYPE+" = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec,transType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
//lmd change
public static ArrayList<BatchArrayList>getAllBatchDataforAllItemLmd(String dspId,String itemId,String spec,String transType) {

    ArrayList<BatchArrayList> model = new ArrayList<>();
    // Select All Query
    String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE  " + LIH_ID  + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0' and "+SPEC + "=? and "+TRANS_TYPE+"=?";

    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId,itemId,spec,transType});

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            BatchArrayList data = new BatchArrayList();
            data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
            data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
            data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
            data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
            data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
            data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
            data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
            data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
            data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
            data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
            model.add(data);
            cursor.moveToNext();
        }
        cursor.close();
    }
    db.close();
    return model;
}
public static ArrayList<BatchArrayList>getAllBatchDataforAllItemFG(String dspId,String itemId,String spec,String transType) {

    ArrayList<BatchArrayList> model = new ArrayList<>();
    // Select All Query
    String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH +" WHERE  " + LIH_ID  + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0' and "+SPEC + "=? and "+TRANS_TYPE+"=?";

    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId,itemId,spec,transType});

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            BatchArrayList data = new BatchArrayList();
            data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
            data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
            data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
            data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
            data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
            data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
            data.setLiQty("0");
            data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
            data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
            data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
            model.add(data);
            cursor.moveToNext();
        }
        cursor.close();
    }
    db.close();
    return model;
}

    public static int getBatchCount(String itemId,String spec) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_LOAD_IN_BATCH +" WHERE " +  ITEM_ID + "= ? and "+SPEC+" = ? and "+TRANS_TYPE+" = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{itemId,spec,"FG"});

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

    public static String getBatchQtyForSales(String itemId,String batchNo,String batchId) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_IN_BATCH + " WHERE " + ITEM_ID + " = ? and " + BATCH_NO + " = ? AND " + DSP_SERIAL_ID + " = ? AND " + SPEC + " = ? AND " + TRANS_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,batchNo,batchId,"Y","FG"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(SYS_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }


}

