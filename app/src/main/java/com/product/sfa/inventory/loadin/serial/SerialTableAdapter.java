package com.product.sfa.inventory.loadin.serial;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class SerialTableAdapter {
    private static final String TAG = "SerialMasterDBAdapter";

    //Table Name
    private static final String TABLE_SERIAL = "tb_Serial";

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
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    private static final String CREATE_SERIAL_COLLECTION_TABLE = "CREATE TABLE " + TABLE_SERIAL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + SERIAL_NUMBER + " TEXT,"
            + EXP_DATE + " TEXT,"
            + FLAG + " TEXT,"
            + TOTAL_LOAD_IN_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + UOM + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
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

    public static int insertAllSerialData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
                db.execSQL("delete from "+ TABLE_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
                        +" and dsp_id = "  + model.get(i).getDspId());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(SERIAL_NUMBER, model.get(i).getBatch_Code());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                if(model.get(i).getLiQty().equals("1")) {
                    values.put(FLAG, "Y");
                }
                else {
                    values.put(FLAG, "N");
                }
                values.put(TOTAL_LOAD_IN_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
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

    public static ArrayList<SerialBatchDataModel> getAllSerialData(String itemId,String dspId,String lineNumber) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Serial WHERE item_ID = ? and " + DSP_ID + " = ? and "+LINE_NUMBER + " =?";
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

    public static ArrayList<BatchArrayList> getAllSerialDataForLoadin(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Serial WHERE  " + DSP_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(FLAG)));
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


    public static ArrayList<SerialBatchDataModel> getAllSerialDataforAllItem(String itemId,String dspId,String lineNumber) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Serial WHERE " + DSP_ID + " = ? and " + ITEM_ID + " = ? and "+LINE_NUMBER + " = ? ";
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


    public static void updateSerial(String flag, String batchCode, String Luom, int LuomQty,String adjQty,String lineNumber) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(FLAG,flag);
        values.put(TOTAL_LOAD_IN_QTY,LuomQty);
        values.put(UOM,Luom);
        values.put(ADJ_QTY,adjQty);
        db.update(TABLE_SERIAL, values, SERIAL_NUMBER + " = ? and "+LINE_NUMBER + " = ?"   , new String[]{batchCode,lineNumber});
        db.close();
        //return status;
    }
}
