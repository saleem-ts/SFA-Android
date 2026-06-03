package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.lmd.customer.customeroperation.Return.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class AHScheduleReturnSerialTableAdapter {
    private static final String TAG = "SerialMasterDBAdapter";

    //Table Name
    private static final String TABLE_SERIAL_RETURN_Ah = "tb_Serial_Return_Ah";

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


    private static final String CREATE_SERIAL_RETURN_Ah_TABLE = "CREATE TABLE " + TABLE_SERIAL_RETURN_Ah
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

        db.execSQL(CREATE_SERIAL_RETURN_Ah_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERIAL_RETURN_Ah);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SERIAL_RETURN_Ah + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SERIAL_RETURN_Ah);
    }

    public static int insertAllSerialData(ArrayList<BatchArrayList> model, String type) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_SERIAL_RETURN_Ah +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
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
                values.put(TYPE, type);
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_SERIAL_RETURN_Ah, null, values);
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
            db.delete(TABLE_SERIAL_RETURN_Ah,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SerialBatchDataModel> getAllSerialDataReturn(String itemId, String dspId) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_Serial_Return_Ah WHERE item_ID = ? and " + DSP_ID + " = ? ";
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
    public static int getSerialDataCount(String itemId, String dspId) {

        int count = 0;
        String selectQuery = "SELECT * FROM tb_Serial_Return_Ah WHERE item_ID = ? and " + DSP_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, dspId});

        if (cursor != null) {
            count = cursor.getCount();
            cursor.close();
        }

        db.close();
        return count;
    }
    public static ArrayList<SerialBatchDataModel> getAllBatchDataPagination(String itemId, String dspId, int count) {
        ArrayList<SerialBatchDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM tb_Serial_Return_Ah WHERE item_ID = ? AND " + DSP_ID + " = ? LIMIT 200 OFFSET ?";

        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, dspId, String.valueOf((count - 1) * 200)});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialBatchDataModel data = new SerialBatchDataModel();
                data.setItemId(itemId);
                data.setBatchCode(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatchDate(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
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

}
