package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.TRINBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempTrIntBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_TEMP_TROUT_BATCH = "tb_temp_trInBatch";

    //Columns
    private static final String ID = "id";
    private static final String TRANSFER_CODE = "transferCode";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_DATE = "batch_date";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String BATCH_NO = "batch_no";
    private static final String BATCH_UOM = "batch_uom";
    private static final String LIH_ID = "lih_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String BATCH_QTY = "btchQty";
    private static final String CHECKED = "checked";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_TEMP_TROUT_BATCH
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSFER_CODE + " TEXT,"
            + ITEM_ID + " TEXT,"
            + BATCH_DATE + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + BATCH_UOM + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + BATCH_QTY + " TEXT,"
            + CHECKED + " TEXT,"
            + LIH_ID + " TEXT,"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_TROUT_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_TROUT_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_TROUT_BATCH);
    }
    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_TROUT_BATCH);
        onCreate(db);
    }
    public static int insertAllBatchData(String ItemId,String BatchCode,String BatchDate,String BatchUom,String SysQty,String AdjQty,String TrOutQty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //   for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
          //  db.execSQL("delete from "+ TABLE_TEMP_TROUT_BATCH +" where ITEM_ID = " + ItemId + " and BATCH_NO = "+BatchCode);
            values.put(ITEM_ID, ItemId);
            values.put(BATCH_NO,BatchCode);
            values.put(BATCH_DATE, BatchDate);
            values.put(BATCH_UOM,BatchUom );
            values.put(SYS_QTY,SysQty);
            values.put(ADJ_QTY, AdjQty);
            values.put(BATCH_QTY, TrOutQty);
//                values.put(LIH_ID, model.get(i).getLih_id());
//                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            insertNo = (int) db.insert(TABLE_TEMP_TROUT_BATCH, null, values);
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
    public static ArrayList<BatchArrayList>getAllBatchData() {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH ;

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

    public static int insertAllBatchData(ArrayList<TRINBatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            //    db.execSQL("delete from "+ TABLE_TEMP_TROUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());

                int itmid = IsStockItemExits(model.get(i).getItemId(),model.get(i).getBatchNumber(), db);

                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(TRANSFER_CODE, model.get(i).getBatchNumber());
                values.put(BATCH_NO, model.get(i).getBatchId());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
                values.put(SYS_QTY, model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(BATCH_QTY, model.get(i).getLiQty());
                values.put(CHECKED, model.get(i).getChecked());
                values.put(LIH_ID, model.get(i).getDln_id());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

//                values.put(ITEM_ID, model.get(i).getItemId());
//                values.put(TRANSFER_CODE, model.get(i).getBatchNumber());
//                values.put(BATCH_NO, model.get(i).getBatchId());
//                values.put(BATCH_DATE, model.get(i).getBatch_Date());
//                values.put(BATCH_UOM, model.get(i).getBatch_Uom());
//                values.put(SYS_QTY, model.get(i).getSysQty());
//                values.put(ADJ_QTY, model.get(i).getAdjQty());
//                values.put(BATCH_QTY, model.get(i).getLiQty());
//                values.put(LIH_ID, model.get(i).getDln_id());
//                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                if (itmid==0)
                insertNo = (int) db.insert(TABLE_TEMP_TROUT_BATCH, null, values);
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



    public static int IsStockItemExits(String itmId, String batchnum, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH + " WHERE " + ITEM_ID + " = ? AND " + TRANSFER_CODE + " = ? ";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,batchnum});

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
            db.delete(TABLE_TEMP_TROUT_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<TROUTBatchArrayList>getAllBatchDataPagination(String itemId,int count) {
        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
//        // Select All Query
//        //      String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? ";
//        String selectQuery = "SELECT " +
//                "    item_id,transferCode," +
//                "    batch_no,batch_date," +
//                "batch_uom ,btchQty,adj_qty, sys_qty" +
//                " FROM tb_temp_trInBatch where item_id " +" = ? LIMIT 200 OFFSET ("+count+" - 1) * 200" ;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Log.d("selectQuery",selectQuery);
//        Log.d("itemId",itemId);
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                TROUTBatchArrayList data = new TROUTBatchArrayList();
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
//                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }



        String selectQuery = "SELECT t.*, \n" +
                "       COALESCE(s.is_checked, t.checked,'N') AS checked_status \n" +
                "FROM tb_temp_trInBatch t \n" +
                "LEFT JOIN tb_Temp_Serial_Adjust s \n" +
                "    ON t.item_id = s.ITEM_ID  \n" +
                "    AND  t.transferCode = s.batch_no -- Ensure batch matching\n" +
                "WHERE t." + ITEM_ID + " = ? " +
                "LIMIT 200 OFFSET ("+count+" - 1) * 200;";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                //   data.setLiQty(cursor.getString(cursor.getColumnIndex("batchqty")));
                data.setChecked(cursor.getString(cursor.getColumnIndex("checked_status")));
                data.setDln_id(cursor.getString(cursor.getColumnIndex(LIH_ID)));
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
        String selectQuery = "SELECT " +
                "    item_id,transferCode," +
                "    batch_no,batch_date," +
                "batch_uom ,btchQty,adj_qty, sys_qty" +
                " FROM tb_temp_trInBatch where item_id " +" = ? " ;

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
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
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


    public static ArrayList<TROUTBatchArrayList>getAllBatchData(String itemId,String dspId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? and " + LIH_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " + LIH_ID  + " = ? ";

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
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE  " + LIH_ID  + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0'";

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
        values.put(BATCH_QTY, Li_qty );
        // updating row

        db.update(TABLE_TEMP_TROUT_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }


    public static void updateChecked(String itemid,String batchCode,String checked) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CHECKED, checked );
        if (checked.equals("Y")){
            values.put(ADJ_QTY, "0" );
            values.put(BATCH_QTY, "1" );
           // values.put(APPR_ADJ_QTY, "1" );
        }
        else{
            values.put(ADJ_QTY, "1" );
            values.put(BATCH_QTY, "0" );
         //   values.put(APPR_ADJ_QTY, "0" );
        }
        // updating row

        db.update(TABLE_TEMP_TROUT_BATCH, values, TRANSFER_CODE + " = ? and " + ITEM_ID  + " = ?"   , new String[]{batchCode,itemid});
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

        db.update(TABLE_TEMP_TROUT_BATCH, values, TRANSFER_CODE + " = ? and " + ITEM_ID  + " = ?"   , new String[]{batchCode,itemid});
        db.close();
        //return status;
    }

    public static ArrayList<BatchArrayList>getAllBatchDataTrout(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
             // String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? ";
                String selectQuery ="SELECT s.*, rt.Spec " +
                "FROM tb_temp_trInBatch s " +
                "LEFT JOIN tb_Route_Items rt ON rt.prd_id = s.item_id " +
                "WHERE s.item_id = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(BATCH_QTY)));
                data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count("+ITEM_ID+") as 'count1' FROM " + TABLE_TEMP_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static ArrayList<TROUTBatchArrayList>getAllChecked(String itemID) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        //  String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH ;
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_TROUT_BATCH + " WHERE " + ITEM_ID + "= ? AND CHECKED ='Y' ";
//        String selectQuery = "SELECT t.*, CASE WHEN s.ITEM_ID IS NOT NULL THEN 1 ELSE 0 END AS batchqty FROM tb_temp_trOutBatch t" +
//                " LEFT JOIN tb_Temp_Serial_Adjust s " +
//                "    ON t.ITEM_ID = s.ITEM_ID AND s.is_checked = 'Y' " +
//                " WHERE t." + ITEM_ID + " = ? " +
//                "LIMIT 200 OFFSET (" + count + " - 1) * 200;";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemID});
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(TRANSFER_CODE)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex(BATCH_UOM)));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                // data.setLiQty(cursor.getString(cursor.getColumnIndex("batchqty")));
                data.setChecked(cursor.getString(cursor.getColumnIndex(CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


}

