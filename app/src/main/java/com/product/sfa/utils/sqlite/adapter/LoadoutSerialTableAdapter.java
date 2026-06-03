package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadoutSerialTableAdapter {
    private static final String TAG = "SerialMasterDBAdapter";

    //Table Name
    private static final String TABLE_SERIAL = "tb_Loadout_Serial";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_ID";
    private static final String ITEM_NAME = "item_NAME";
    private static final String SERIAL_NUMBER = "serial_number";
    private static final String EXP_DATE = "exp_date";
    private static final String FLAG = "flag";
    private static final String DSP_ID = "dsp_id";
    private static final String TOTAL_LOAD_IN_QTY = "load_in_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String UOM = "load_in_uom";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String TYPE = "type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String TRANS_TYPE = "trans_type";



    private static final String CREATE_SERIAL_COLLECTION_TABLE = "CREATE TABLE " + TABLE_SERIAL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + SERIAL_NUMBER + " TEXT,"
            + EXP_DATE + " TEXT,"
            + FLAG + " TEXT,"
            + TYPE + " TEXT,"
            + TOTAL_LOAD_IN_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + UOM + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_SERIAL_COLLECTION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERIAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SERIAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SERIAL);
    }

    public static int insertAllSerialData(ArrayList<BatchArrayList> model, String type,String itemId,String dspId) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Delete all rows from the table before inserting new data
            db.execSQL("DELETE FROM " + TABLE_SERIAL +" where item_id = " + itemId + " and dsp_id = "+dspId);
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
//                        +" and dsp_id = "  + model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(SERIAL_NUMBER, model.get(i).getBatch_Code());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                if(model.get(i).getLiQty().equals("1")) {
                    values.put(IS_CHECKED, "Y");
                }
                else {
                    values.put(IS_CHECKED, "N");
                }
                values.put(TYPE, type);
                values.put(TOTAL_LOAD_IN_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(TRANS_TYPE, model.get(i).getTransType());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_SERIAL, null, values);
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
    public static int insertAllSerialData(ArrayList<BatchArrayList> model, String type,String itemId,String dspId,String transType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Delete all rows from the table before inserting new data
            String sql = "DELETE FROM " + TABLE_SERIAL + " WHERE item_id = ? AND dsp_id = ? AND trans_type = ?";
            db.execSQL(sql, new Object[]{itemId, dspId,transType});
//            db.execSQL("DELETE FROM " + TABLE_SERIAL +" where item_id = " + itemId + " and dsp_id = "+dspId + "and trans_type = "+ transType);
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
//                        +" and dsp_id = "  + model.get(i).getDspId());

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(SERIAL_NUMBER, model.get(i).getBatch_Code());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                if(model.get(i).getLiQty().equals("1")) {
                    values.put(IS_CHECKED, "Y");
                }
                else {
                    values.put(IS_CHECKED, "N");
                }
                values.put(TYPE, type);
                values.put(TOTAL_LOAD_IN_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(TRANS_TYPE, model.get(i).getTransType());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                if (!model.get(i).getLiQty().equals("0"))
                insertNo = (int) db.insert(TABLE_SERIAL, null, values);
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
            db.delete(TABLE_SERIAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<SerialBatchDataModel> getAllSerialData(String itemId, String dspId, String lineNumber) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE item_ID = ? and " + DSP_ID + " = ? and "+LINE_NUMBER + " =?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {itemId,dspId,lineNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialBatchDataModel data = new SerialBatchDataModel();
                data.setBatchCode(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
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
    @SuppressLint("Range")
    public static ArrayList<SerialBatchDataModel> getAllSerialDataReturn(String itemId, String dspId) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE item_ID = ? and " + DSP_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialBatchDataModel data = new SerialBatchDataModel();
                data.setBatchCode(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDatand(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE item_ID = ? and " + DSP_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDatapd(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE item_ID = ? and " + DSP_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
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

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and " + TRANS_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDatanp(String itemId, String dspId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
//        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE item_ID = ? and " + DSP_ID + " = ?  ";
//        String selectQuery="SELECT L.item_ID,L.serial_number,L.load_in_uom,L.adj_qty,L.load_in_qty,L.dsp_id,L.dsp_detail_id,L.dsp_serial_id,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_Loadout_Serial L left outer join tb_Temp_Serial_NP T on L.item_ID=T.item_id  "  + " and L.serial_number=T.batch_no where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";
        String selectQuery = "SELECT L.item_ID,L.serial_number,L.load_in_uom,L.load_in_qty,L.adj_qty,L.dsp_id,L.dsp_detail_id,L.dsp_serial_id,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_Loadout_Serial L left outer join tb_Temp_Serial_NP T on L.item_ID=T.item_ID  "
                + " and L.serial_number=T.serial_number where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
//                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDatanp(String itemId, String dspId, int count,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT L.item_ID,L.serial_number,L.load_in_uom,L.load_in_qty,L.adj_qty,L.dsp_id,L.dsp_detail_id,L.dsp_serial_id,L.trans_type,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_Loadout_Serial L left outer join tb_Temp_Serial_NP T on L.item_ID=T.item_ID  "
                + " and L.serial_number=T.serial_number where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' and L.trans_type ='"+transType+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
//                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialDataForLoadin(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE  " + DSP_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setSysQty("1");

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<SerialBatchDataModel> getAllSerialDataforAllItem(String itemId, String dspId, String lineNumber) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Loadout_Serial WHERE " + DSP_ID + " = ? and " + ITEM_ID + " = ? and "+LINE_NUMBER + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {dspId,itemId,lineNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialBatchDataModel data = new SerialBatchDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatchCode(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(FLAG)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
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


    public static void updateSerial(String flag, String batchCode, String Luom, int LuomQty,String adjQty,String lineNumber,String dspSerialId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(TOTAL_LOAD_IN_QTY,LuomQty);
        values.put(UOM,Luom);
        if (adjQty.equals("1")){
            values.put(FLAG,"N");
            values.put(IS_CHECKED,"N");}
        else{
            values.put(FLAG,"Y");
            values.put(IS_CHECKED,"Y");}
        values.put(ADJ_QTY,adjQty);
        db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and "+DSP_SERIAL_ID + " = ? "   , new String[]{batchCode,dspSerialId});
        db.close();
        //return status;
    }
    public static void updateSerialforreturn(String flag, String batchCode, String Luom, int LuomQty,String adjQty,String dspSerialId,String itemId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(FLAG,flag);
        values.put(TOTAL_LOAD_IN_QTY,LuomQty);
        values.put(UOM,Luom);
        values.put(ADJ_QTY,adjQty);
        // db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and " + DSP_ID + " = ? and " + ITEM_ID + " = ? "   , new String[]{batchCode,dspId,itemId});
        db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and "+ITEM_ID + " = ? and " + DSP_SERIAL_ID + "=? "   , new String[]{batchCode,itemId,dspSerialId});
        db.close();
        //return status;
    }
    public static void update_Total_qty_serial(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(TOTAL_LOAD_IN_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
        // updating row

        db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and " + DSP_ID  + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }

    public static void update_Total_qty_serial(String batchCode,String dspId,String AdjQty,String Li_qty,String batchId,String isChecked,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(TOTAL_LOAD_IN_QTY, Li_qty );
        values.put(IS_CHECKED, isChecked);
        // updating row

        db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and " + DSP_ID  + " = ? and " + DSP_SERIAL_ID + " = ? and " + TRANS_TYPE + " = ? "   , new String[]{batchCode,dspId,batchId,transType});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
//                data.setLih_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId, String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and "+ TRANS_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    public static void UpdateCheckedNPStatus(String itemId,String dspId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_SERIAL, values, ITEM_ID + " = ? and " + DSP_ID  + " = ? "   , new String[]{itemId,dspId});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int getCountChecked(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SERIAL +" WHERE IS_CHECKED='Y' and " +  ITEM_ID + "= ? ";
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
    public static int getCountChecked(String itemId,String transType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SERIAL +" WHERE IS_CHECKED='Y' and " +  ITEM_ID + "= ? and " + TRANS_TYPE + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,transType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }



    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ?";
//                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


//        String selectQuery = "SELECT L.item_id,L.batch_no,L.batch_date,L.batch_uom,L.sys_qty,L.adj_qty,L.lih_id,L.btchQty,L.dsp_serial_id,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_LoadOutBatch L left outer join tb_Temp_Serial_Adjust_loadout T on L.item_id=T.item_id  "
//                + " and L.batch_no=T.batch_no where L.item_id='"+itemId+"' and L.spec='"+ spec +"' LIMIT 200 OFFSET ("+count+" - 1) * 200";
        String selectQuery = "SELECT L.item_ID, L.serial_number, L.exp_date, L.load_in_uom, L.load_in_qty, L.adj_qty, L.dsp_serial_id,L.dsp_detail_id ,L.type, ifnull(Temp.is_checked, L.is_checked) as is_checked " +
                "FROM tb_Loadout_Serial L " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust_loadout Temp  ON L.item_ID = Temp.item_id AND L.serial_number = Temp.batch_no "+
                "WHERE L.item_ID = ?  " +
                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        // Pass the parameters to the query
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setSpec(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static void UpdateCheckedStatus(String itemId,String lihID,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(ADJ_QTY, "0" );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        // updating row

        int x=  db.update(TABLE_SERIAL, values, ITEM_ID + " = ?"   , new String[]{itemId});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});

        Log.d("update", String.valueOf(x));
        db.close();
        //return status;
    }
    public static void UpdateCheckedStatus(String itemId,String lihID,String isChecked,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(ADJ_QTY, "0" );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        // updating row

//        int x=  db.update(TABLE_SERIAL, values, ITEM_ID + " = ? and "    , new String[]{itemId});
        int x=  db.update(TABLE_SERIAL, values, ITEM_ID + " = ? and " + TRANS_TYPE  + " = ? "   , new String[]{itemId,transType});

//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});

        Log.d("update", String.valueOf(x));
        db.close();
        //return status;
    }

    public static void update_Total_qty_serial(String batchCode,String dspId,String AdjQty,String Li_qty,String isChecked) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(TOTAL_LOAD_IN_QTY, "0" );
        values.put(IS_CHECKED, isChecked);
        insertNo = (int)db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and " +ITEM_ID + " = ? " , new String[]{batchCode,dspId});
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE type='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked("N");
                data.setSpec(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataND(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataND(String itemId, String dspId,String TransType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and " + TRANS_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,TransType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchUncheckedData(String itemId, String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchUncheckedData(String itemId, String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and " + TRANS_TYPE + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, String dspId, int count,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

        String selectQuery=   "SELECT L.item_ID,L.serial_number,L.load_in_uom,L.adj_qty,L.load_in_qty,L.dsp_id,L.dsp_detail_id,L.dsp_serial_id,L.trans_type,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_Loadout_Serial L left outer join tb_Temp_Serial_LoadOut T on L.item_ID=T.item_id  "  + " and L.serial_number=T.batch_no where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' and L.trans_type='"+transType+"'LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId, String dspId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

        String selectQuery=   "SELECT L.item_ID,L.serial_number,L.load_in_uom,L.adj_qty,L.load_in_qty,L.dsp_id,L.dsp_detail_id,L.dsp_serial_id,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_Loadout_Serial L left outer join tb_Temp_Serial_LoadOut T on L.item_ID=T.item_id  "  + " and L.serial_number=T.batch_no where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' LIMIT 200 OFFSET ("+count+" - 1) * 200";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void UpdateCheckedStatusND(String itemId,String dspId,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_SERIAL, values, ITEM_ID + " = ? and " + DSP_ID  + " = ? "  , new String[]{itemId,dspId});
        db.close();
        //return status;
    }

    public static void UpdateCheckedStatusND(String itemId,String dspId,String isChecked,String TransType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_SERIAL, values, ITEM_ID + " = ? and " + DSP_ID  + " = ? and "+TRANS_TYPE+"=?"   , new String[]{itemId,dspId,TransType});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int getCount(String itemId,String dspId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SERIAL +" WHERE " + DSP_ID +" = ? and " +  ITEM_ID + "= ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static int getCount(String itemId,String dspId,String transType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_SERIAL +" WHERE " + DSP_ID +" = ? and " +  ITEM_ID + "= ? and " + TRANS_TYPE + "= ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
}
