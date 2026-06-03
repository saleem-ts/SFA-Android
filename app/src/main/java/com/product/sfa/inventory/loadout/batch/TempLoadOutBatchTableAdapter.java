package com.product.sfa.inventory.loadout.batch;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempLoadOutBatchTableAdapter {

    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_TEMP_LOAD_OUT_BATCH = "tb_LoadOutBatch";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String BATCH_QTY = "btchQty";
    private static final String DSP_DETAIL_ID = "dsp_detail_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String IS_CHECKED = "is_checked";
    private static final String SPEC = "spec";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_TEMP_LOAD_OUT_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + SPEC + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_OUT_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_LOAD_OUT_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_BATCH);
    }
    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_OUT_BATCH);
        onCreate(db);
    }
    public static int insertAllBatchData(String ItemId,String BatchCode,String BatchDate,String BatchUom,String SysQty,String AdjQty,String TrOutQty,String spec) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //   for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            //  db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_BATCH +" where ITEM_ID = " + ItemId + " and BATCH_NO = "+BatchCode);
            db.execSQL("delete from " + TABLE_TEMP_LOAD_OUT_BATCH + " where item_id = " + ItemId + " and batch_no = '" + BatchCode + "'");

            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO,BatchCode);
            values.put(BATCH_DATE, BatchDate);
            values.put(SYS_QTY,SysQty);
            values.put(ADJ_QTY, AdjQty);
            values.put(BATCH_QTY, TrOutQty);
            values.put(IS_CHECKED, "Y");
            values.put(SPEC, spec);
            if(spec.equals("S"))
                values.put(BATCH_UOM,"2" );
            else
                values.put(BATCH_UOM,BatchUom );



//                values.put(LIH_ID, model.get(i).getLih_id());
//                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_BATCH, null, values);
            //    }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchDataUpdated(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

//                db.execSQL("delete from " + TABLE_TEMP_LOAD_OUT_BATCH + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                db.execSQL("delete from " + TABLE_TEMP_LOAD_OUT_BATCH + " where item_id = " + model.get(i).getItemId() + " and batch_no = '" + model.get(i).getBatch_Code() + "'");




                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM,model.get(i).getBatch_Uom() );
                values.put(SYS_QTY,model.get(i).getLiQty());
                values.put(ADJ_QTY, "0");
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                //values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(IS_CHECKED, "Y");
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_BATCH, null, values);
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



    public static ArrayList<BatchArrayList> getAllBatchData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH ;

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
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList> getAllBatchData(SQLiteDatabase db) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH ;

        // Open database for Read / Write
        //final SQLiteDatabase db = open();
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
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
       // db.close();
        return model;
    }

    public static ArrayList<TROUTBatchArrayList> getAllBatchDataForTRout(String itemID) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        //  String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH ;
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static int insertAllBatchData(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TEMP_LOAD_OUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(LIH_ID, model.get(i).getLih_id());
                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TEMP_LOAD_OUT_BATCH, null, values);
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
            db.delete(TABLE_TEMP_LOAD_OUT_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchData(SQLiteDatabase db,String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
       // db.close();
        return model;
    }
 public static ArrayList<BatchArrayList>getAllserialDataPagination(String itemId,int count) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query

     String selectQuery = "SELECT * FROM tb_LoadOutBatch WHERE item_id = ? AND spec='S' AND btchQty > 0 LIMIT 200 OFFSET (1 - 1) * 200 ";
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllLoadoutBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='Y' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataNewUnchecked(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE spec='S' and  " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked("N");
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<BatchArrayList>getAllBatchDataPagination(String itemId,int count,String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE " +  ITEM_ID + "= ? LIMIT 200 OFFSET ("+count+" - 1) * 200 ";


//        String selectQuery = "SELECT L.item_id,L.batch_no,L.batch_date,L.batch_uom,L.sys_qty,L.adj_qty,L.lih_id,L.btchQty,L.dsp_serial_id,L.spec,ifnull(T.is_checked,L.is_checked) as  is_checked FROM tb_LoadOutBatch L left outer join tb_Temp_Serial_Adjust_loadout T on L.item_id=T.item_id  "
//                + " and L.batch_no=T.batch_no where L.item_id='"+itemId+"' and L.spec='"+ spec +"' LIMIT 200 OFFSET ("+count+" - 1) * 200";
        String selectQuery = "SELECT L.item_id, L.batch_no, L.batch_date, L.batch_uom, L.sys_qty, L.adj_qty, L.lih_id, L.btchQty, L.dsp_serial_id,L.dsp_detail_id ,L.spec, ifnull(Temp.checked, L.is_checked) as is_checked " +
                "FROM tb_LoadOutBatch L " +
                "LEFT OUTER JOIN tb_Temp_Serial_Adjust_loadout Temp  ON L.item_id = Temp.item_id AND L.batch_no = Temp.batch_no "+
                "WHERE L.item_id = ? AND L.spec = ? " +
                "LIMIT 200 OFFSET ((" + count + " - 1) * 200)";

            // Open database for Read / Write
        final SQLiteDatabase db = open();

        // Pass the parameters to the query
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, spec});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE " + LIH_ID  + " = ? ";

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE  " + LIH_ID  + " = ? and " + LINE_NUMBER + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0'";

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
    public static void update_Total_qty_serial(String batchCode,String dspId,String AdjQty,String Li_qty,String isChecked) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        if (isChecked.equals("N")){
        values.put(ADJ_QTY, "1" );
        values.put(BATCH_QTY, "0" );}
        else{
            values.put(ADJ_QTY, "0" );
            values.put(BATCH_QTY, "1" );
        }
        values.put(IS_CHECKED, isChecked);
        insertNo = (int)db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " +ITEM_ID + " = ? " , new String[]{batchCode,dspId});
        db.close();
    }
    public static void update_Total_qty_serialUncheck(String batchCode,String dspId,String AdjQty,String Li_qty,String isChecked) {
        int status = -1;
        int insertNo = 0;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, "1" );
        values.put(IS_CHECKED, "N");
        insertNo = (int)db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " +ITEM_ID + " = ? " , new String[]{batchCode,dspId});
        db.close();
    }

    public static void update_Total_qty(String batchCode,String dspId,String AdjQty,String Li_qty) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(BATCH_QTY, Li_qty );
        // updating row

      int x=  db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ? "   , new String[]{batchCode,dspId});
       Log.d("x", String.valueOf(x));
        db.close();
        //return status;
    }

    public static void update_Batchdata(String itemid,String batchCode,String AdjQty,String Li_qty) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty );
        values.put(BATCH_QTY, Li_qty );
        // updating row

        db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, BATCH_NO + " = ? and " + ITEM_ID  + " = ?"   , new String[]{batchCode,itemid});
        db.close();
        //return status;
    }
//    public static void update_BatchdataRC(String itemid,String batchCode,String AdjQty,String Li_qty,String TRCode) {
//        int status = -1;
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(ADJ_QTY, AdjQty );
//        values.put(BATCH_QTY, Li_qty );
//        // updating row
//
//     int x=   db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, LIH_ID + " = ? and " +BATCH_NO + " = ? and " + ITEM_ID  + " = ?"   , new String[]{TRCode,batchCode,itemid});
//     Log.d("x", String.valueOf(x));
//     Log.d("itemid", itemid);
//     Log.d("batchCode", batchCode);
//     Log.d("AdjQty", AdjQty);
//     Log.d("Li_qty", Li_qty);
//     Log.d("TRCode", TRCode);
//     db.close();
//        //return status;
//    }


    public static void update_BatchdataRC(String itemid, String batchCode, String AdjQty, String Li_qty, String TRCode) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADJ_QTY, AdjQty);
        values.put(BATCH_QTY, Li_qty);

        // updating row
        int rowsAffected = db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, LIH_ID + " = ? AND " + BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{TRCode, batchCode, itemid});

        // Logging the number of rows affected and the input values
        Log.d("RowsAffected", String.valueOf(rowsAffected));
        Log.d("itemid", itemid);
        Log.d("batchCode", batchCode);
        Log.d("AdjQty", AdjQty);
        Log.d("Li_qty", Li_qty);
        Log.d("TRCode", TRCode);

        // If no rows were affected, log an additional message
        if (rowsAffected == 0) {
            Log.e("UpdateError", "No rows updated. Check if the provided keys exist in the table.");

            // Optionally, log the existing rows to see if the keys match any existing data
            Cursor cursor = db.query(TABLE_TEMP_LOAD_OUT_BATCH, null, LIH_ID + " = ? AND " + BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{TRCode, batchCode, itemid}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                Log.d("QueryResult", "Rows found: " + cursor.getCount());
                do {
                    Log.d("ExistingRow", "LIH_ID: " + cursor.getString(cursor.getColumnIndex(LIH_ID)) +
                            ", BATCH_NO: " + cursor.getString(cursor.getColumnIndex(BATCH_NO)) +
                            ", ITEM_ID: " + cursor.getString(cursor.getColumnIndex(ITEM_ID)) +
                            ", ADJ_QTY: " + cursor.getString(cursor.getColumnIndex(ADJ_QTY)) +
                            ", BATCH_QTY: " + cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                } while (cursor.moveToNext());
                cursor.close();
            } else {
                Log.d("QueryResult", "No matching rows found in the table.");
            }
        }

        db.close();
    }


    public static void update_checked_qty(String itemID, String batchNo, String checked, String phyStk) {
            int status = -1;

            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(IS_CHECKED, checked );
            values.put(BATCH_QTY, phyStk );

            // updating row

//        db.update(TABLE_INV_RECONFIRM_BATCH, values, BATCH_NO + " = ? ", new String[]{batchNumber});
            db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{batchNo, itemID});

            db.close();
            //return status;


    }

    public static void UpdateCheckedStatus(String itemId,String lihID,String Spec,String isChecked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_CHECKED, isChecked );
        values.put(ADJ_QTY, "0" );
        values.put(BATCH_QTY, "1" );
        // updating row

       int x=  db.update(TABLE_TEMP_LOAD_OUT_BATCH, values, ITEM_ID + " = ? and "+ SPEC + " = ?"   , new String[]{itemId,Spec});
//        db.update(TABLE_LOAD_IN_BATCH, values, ITEM_ID + " = ?  and " + SPEC + " = ?"   , new String[]{itemId,Spec});

        Log.d("update", String.valueOf(x));
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataNewUncheckedData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +" WHERE is_checked='N'  and " +  ITEM_ID + "= ? and " + SPEC +" = ?";
//                + LIH_ID  + " = ? and " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataNewGDUncheckedData(String itemId, String spec) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_LOAD_OUT_BATCH +
                " WHERE is_checked IN ('N', 'Y') AND " + ITEM_ID + " = ? AND " + SPEC + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,spec});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDspDetailId(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}

