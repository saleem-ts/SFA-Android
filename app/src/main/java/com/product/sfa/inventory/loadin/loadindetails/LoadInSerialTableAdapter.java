package com.product.sfa.inventory.loadin.loadindetails;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;


import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesSerialList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadInSerialTableAdapter {
    private static final String TAG = "SalesSerialMasterDBAdapter";

    //Table Name
    private static final String TABLE_LOADIN_SALES_SERIAL = "tb_LoadinSerial";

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
    private static final String LIH_ID= "lih_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    private static final String CREATE_LOADIN_SERIAL_SALES_TABLE = "CREATE TABLE " + TABLE_LOADIN_SALES_SERIAL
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
            + LINE_NUMBER+ " TEXT,"
            + LIH_ID+ " TEXT,"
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

        db.execSQL(CREATE_LOADIN_SERIAL_SALES_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADIN_SALES_SERIAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOADIN_SALES_SERIAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOADIN_SALES_SERIAL);
    }

    public static int insertAllSerialData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
//                db.execSQL("delete from "+ TABLE_SALES_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_LOADIN_SALES_SERIAL+" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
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
                values.put(ADJ_QTY,  model.get(i).getAdjQty());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOADIN_SALES_SERIAL, null, values);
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
            db.delete(TABLE_LOADIN_SALES_SERIAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<BatchArrayList> getAllSerialData(String itemId, String lihId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_LoadinSerial WHERE item_ID = ? and " + LIH_ID + " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String [] {itemId,lihId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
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
        db.update(TABLE_LOADIN_SALES_SERIAL, values, SERIAL_NUMBER + " = ? and "+LINE_NUMBER + " =? "   , new String[]{batchCode,lineNumber});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int IsItemExits(String itemId, String lineNumber, String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOADIN_SALES_SERIAL + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllSerialUploadData(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOADIN_SALES_SERIAL +" WHERE " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex("")));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllSerialUploadDataForMDI(String dlnID) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT b.*,h.dlnId FROM tb_DeliverySerial b inner join tb_New_Delivery_Header h on h.dsp_id=b.dsp_id " +
                " where h.void_flag='0' and  h.dlnId in("+dlnID+")";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setDln_id(cursor.getString(cursor.getColumnIndex("dlnId")));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom("");
                data.setSysQty("0");
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}

