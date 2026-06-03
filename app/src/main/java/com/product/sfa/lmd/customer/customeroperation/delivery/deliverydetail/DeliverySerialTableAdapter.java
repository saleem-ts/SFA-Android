package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class DeliverySerialTableAdapter {
    private static final String TAG = "DeliverySerialMasterDBAdapter";

    //Table Name
    private static final String TABLE_DELIVERY_SERIAL = "tb_DeliverySerial";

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
    private static final String IS_CHECKED = "is_checked";
    private static final String TRANS_TYPE = "trans_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    private static final String CREATE_SERIAL_DELIVERY_TABLE = "CREATE TABLE " + TABLE_DELIVERY_SERIAL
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
            + IS_CHECKED+ " TEXT,"
            + TRANS_TYPE+ " TEXT,"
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

        db.execSQL(CREATE_SERIAL_DELIVERY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DELIVERY_SERIAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_DELIVERY_SERIAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_DELIVERY_SERIAL);
    }

    public static int insertAllSerialData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
                db.execSQL("delete from "+ TABLE_DELIVERY_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
                        +" and dsp_id = "  + model.get(i).getDspId());
                if(model.get(i).getLiQty().equals("1")) {
                    values.put(ITEM_ID, model.get(i).getItemId());
                    values.put(SERIAL_NUMBER, model.get(i).getBatch_Code());
                    values.put(EXP_DATE, model.get(i).getBatch_Date());
                    if (model.get(i).getLiQty().equals("1")) {
                        values.put(FLAG, "Y");
                        values.put(IS_CHECKED, "Y");

                    } else {
                        values.put(FLAG, "N");
                        values.put(IS_CHECKED, "N");

                    }
                    values.put(TOTAL_LOAD_IN_QTY, model.get(i).getLiQty());
                    values.put(ADJ_QTY, model.get(i).getAdjQty());
                    values.put(DSP_ID, model.get(i).getDspId());
                    values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                    values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                    values.put(LINE_NUMBER, model.get(i).getLineNumber());
                    values.put(TRANS_TYPE, model.get(i).getTransType());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());

                    insertNo = (int) db.insert(TABLE_DELIVERY_SERIAL, null, values);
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
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_DELIVERY_SERIAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<SerialBatchDataModel> getAllSerialData(String itemId, String dspId) {

        ArrayList<SerialBatchDataModel> model = new ArrayList<>();
        String selectQuery =   " SELECT * FROM tb_DeliverySerial WHERE item_ID = ? and " + DSP_ID + " = ? ";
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


    public static void updateSerial(String flag, String batchCode, String Luom, int LuomQty,String adjQty,String itemId,String dspId,String batchId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(FLAG,flag);
        values.put(TOTAL_LOAD_IN_QTY,LuomQty);
        values.put(UOM,Luom);
        values.put(ADJ_QTY,adjQty);
        //db.update(TABLE_DELIVERY_SERIAL, values, SERIAL_NUMBER + " = ? and "+ITEM_ID + " =? "   , new String[]{batchCode,itemId});
        db.update(TABLE_DELIVERY_SERIAL, values, SERIAL_NUMBER + " = ? and " + DSP_ID +" = ? and " +ITEM_ID + " = ? and " +DSP_SERIAL_ID + " = ? " , new String[]{batchCode,dspId,itemId,batchId});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int IsItemExits(String itemId, String lineNumber, String dspId) {

        int isItemExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_SERIAL + " WHERE " + ITEM_ID + " = ? and "+LINE_NUMBER + " =? and "+DSP_ID + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_SERIAL +" WHERE " + DSP_ID  + " = ? ";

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
                data.setBatch_Uom("");
                data.setSysQty("");
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataForInvoice(String dspId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_BATCH;
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_SERIAL +" WHERE " + DSP_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_Uom("");
                data.setLiQty(cursor.getString(cursor.getColumnIndex(TOTAL_LOAD_IN_QTY)));
                data.setSysQty("0");
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setAdj_Qty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setSpec("S");
//                data.setTransType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
//                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static  void deleteSerialTable(String dspId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_DELIVERY_SERIAL,DSP_ID + " = "+ dspId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_SERIAL +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and "+TRANS_TYPE+"=?" ;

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

        String selectQuery="SELECT L.item_ID,L.serial_number,L.load_in_uom,L.adj_qty,L.load_in_qty,L.dsp_id," +
                "L.dsp_detail_id,L.dsp_serial_id,ifnull(T.is_checked,L.is_checked) as  is_checked " +
                "FROM tb_DeliverySerial L left outer join tb_Temp_Serial_Delivery T on L.item_ID=T.item_id  "
                + " and L.serial_number=T.batch_no where L.item_ID='"+itemId+"' and L.dsp_id='"+dspId+"' and L.trans_type='"+transType+"'" +
                " LIMIT 200 OFFSET ("+count+" - 1) * 200";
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
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId, String dspId,String transType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_SERIAL +" WHERE " +  ITEM_ID + "= ? and "
                + DSP_ID  + " = ? and "+TRANS_TYPE+"=?";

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
    public static void UpdateCheckedStatus(String itemId,String dspId,String isChecked,String transType) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(TOTAL_LOAD_IN_QTY, "1" );
        values.put(ADJ_QTY, "0" );
        // updating row

        db.update(TABLE_DELIVERY_SERIAL, values, ITEM_ID + " = ? and " + DSP_ID  + " = ? and "+TRANS_TYPE+"=?"   , new String[]{itemId,dspId,transType});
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

        db.update(TABLE_DELIVERY_SERIAL, values, SERIAL_NUMBER + " = ? and " + DSP_ID  + " = ? and " + DSP_SERIAL_ID + " = ? and "+TRANS_TYPE+"=?" , new String[]{batchCode,dspId,batchId,transType});
        db.close();
        //return status;
    }
    @SuppressLint("Range")
    public static int getCount(String itemId,String dspId,String transType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_DELIVERY_SERIAL +" WHERE " +  ITEM_ID + "= ? and " + DSP_ID  + " = ? and "+TRANS_TYPE+"=?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId,transType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAHBatchDataPagination(String itemId, String dspId, int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT item_id,serial_number,exp_date,load_in_uom,adj_qty,load_in_qty,dsp_detail_id,dsp_serial_id FROM tb_DeliverySerial where item_id=? and dsp_id=? LIMIT 200 OFFSET ("+count+" - 1) * 200";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(SERIAL_NUMBER)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(UOM)));
//                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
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
    public static int insertDeliverySerialData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
                db.execSQL("delete from "+ TABLE_DELIVERY_SERIAL +" where dsp_detail_id = "+model.get(i).getDspDetailId()+" and dsp_serial_id = "  + model.get(i).getDspSerialId()
                        +" and dsp_id = "  + model.get(i).getLih_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(SERIAL_NUMBER, model.get(i).getBatch_Code());
                values.put(UOM, model.get(i).getBatch_Uom());
                values.put(EXP_DATE, model.get(i).getBatch_Date());
                if(model.get(i).getLiQty().equals("1")) {
                    values.put(FLAG, "Y");
                    values.put(IS_CHECKED, "Y");

                }
                else {
                    values.put(FLAG, "N");
                    values.put(IS_CHECKED, "N");

                }
                values.put(TOTAL_LOAD_IN_QTY, model.get(i).getLiQty());
                values.put(ADJ_QTY,  model.get(i).getAdjQty());
                values.put(DSP_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_DELIVERY_SERIAL, null, values);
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

}

