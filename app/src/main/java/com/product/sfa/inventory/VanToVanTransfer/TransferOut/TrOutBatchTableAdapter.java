package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TrOutBatchTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_TROUT_BATCH = "tb_trOut_batch";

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
    private static final String CHECKED = "checked";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_TROUT_BATCH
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
            + DSP_DETAIL_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + CHECKED + " TEXT,"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TROUT_BATCH);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TROUT_BATCH + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TROUT_BATCH);
    }
    public static int insertAllBatchData(ArrayList<TROUTBatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_serial_id = " + model.get(i).getDspSerialId() + " and lih_id = "+model.get(i).getLih_id());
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
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TROUT_BATCH, null, values);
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


    public static int insertAllDataNew(ArrayList<BatchArrayList> model,String transferIdG) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LIH_ID, transferIdG);
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO,model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM,model.get(i).getBatch_Uom() );
                values.put(SYS_QTY,model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TROUT_BATCH, null, values);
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

    public static int insertAllDataNew(SQLiteDatabase db,ArrayList<BatchArrayList> model,String transferIdG) {
        int insertNo = 0;


            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LIH_ID, transferIdG);
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO,model.get(i).getBatch_Code());
                values.put(BATCH_DATE, model.get(i).getBatch_Date());
                values.put(BATCH_UOM,model.get(i).getBatch_Uom() );
                values.put(SYS_QTY,model.get(i).getSysQty());
                values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(LI_QTY, model.get(i).getLiQty());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TROUT_BATCH, null, values);
            }

        return insertNo;
    }




    public static int insertAllBatchData(String transferIdG,String ItemId,String BatchCode,String BatchDate,String BatchUom,String SysQty,String AdjQty,String TrOutQty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
         //   for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where dsp_id = "  + model.get(i).getDspId());
             //   db.execSQL("delete from "+ TABLE_TROUT_BATCH +" where ITEM_ID = " + ItemId + " and BATCH_NO = "+BatchCode);

                values.put(LIH_ID, transferIdG);
                values.put(ITEM_ID, ItemId);
                values.put(BATCH_NO,BatchCode);
                values.put(BATCH_DATE, BatchDate);
                values.put(BATCH_UOM,BatchUom );
                values.put(SYS_QTY,SysQty);
                values.put(ADJ_QTY, AdjQty);
                values.put(LI_QTY, TrOutQty);
//                values.put(LIH_ID, model.get(i).getLih_id());
//                values.put(DSP_DETAIL_ID, model.get(i).getDspDetailId());
//                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
//                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_TROUT_BATCH, null, values);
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
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TROUT_BATCH,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<TROUTBatchArrayList>getAllBatchData(String itemId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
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
    public static ArrayList<TROUTBatchArrayList>getAllBatchDataForPark(String dspId, String itemId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " + LIH_ID  + " = ? and " + itemId;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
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
    public static ArrayList<TROUTBatchArrayList>getAllBatchDataForUpload(String dspId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " + LIH_ID  + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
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


    public static ArrayList<TROUTBatchArrayList>getAllBatchDataforAllItem(String dspId, String lineNumber, String itemId) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE  " + LIH_ID  + " = ? and " + LINE_NUMBER + " = ? and " + ITEM_ID + " = ? and "+SYS_QTY + " > '0'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId,lineNumber,itemId});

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

        db.update(TABLE_TROUT_BATCH, values, BATCH_NO + " = ? and " + LIH_ID  + " = ? and " + DSP_SERIAL_ID + " = ?"   , new String[]{batchCode,dspId,batchId});
        db.close();
        //return status;
    }

    public static ArrayList<TROUTBatchArrayList>getAllBatchDataTrout(String itemId,String trCode) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + LIH_ID + "= ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Log.d("trCode",trCode);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,trCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<TROUTBatchArrayList>getAllSerialDataTroutPagination(String itemId,String trCode,int count) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + LIH_ID + "= ? LIMIT 200 OFFSET " + ((count - 1) * 200);


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Log.d("trCode",trCode);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,trCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<TROUTBatchArrayList>getAllBatchDataPagination(String itemId,String trCode,int count) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
     //   String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + LIH_ID + "= ? LIMIT 200 OFFSET ("+count+" - 1) * 200";


        String selectQuery = "SELECT t.*, \n" +
                "       COALESCE(s.is_checked, t.checked,'N') AS checked_status \n" +
                "FROM tb_trOut_batch t \n" +
                "LEFT JOIN tb_Temp_Serial_Adjust s \n" +
                "    ON t.item_id = s.ITEM_ID  \n" +
                "    AND  t.batch_no = s.batch_no -- Ensure batch matching\n" +
                "WHERE t." + ITEM_ID + " = ? AND t." + LIH_ID + "= ?  " +
                "LIMIT 200 OFFSET ("+count+" - 1) * 200;";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,trCode});


        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Log.d("trCode",trCode);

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
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex("checked_status")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;



//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Log.d("selectQuery",selectQuery);
//        Log.d("itemId",itemId);
//        Log.d("trCode",trCode);
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,trCode});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                TROUTBatchArrayList data = new TROUTBatchArrayList();
//                data.setItemId(itemId);
//                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
//                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(LIH_ID)));
//                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
//                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
//                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
//                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
    }



    public static ArrayList<TROUTBatchArrayList>getAllCheckedBatch(String itemId,String trCode) {

        ArrayList<TROUTBatchArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TROUT_BATCH +" WHERE " +  ITEM_ID + "= ? AND " + LIH_ID + "= ? AND " + LI_QTY + " >0 ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Log.d("itemId",itemId);
        Log.d("trCode",trCode);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,trCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TROUTBatchArrayList data = new TROUTBatchArrayList();
                data.setItemId(itemId);
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setBatchNumber(cursor.getString(cursor.getColumnIndex(LIH_ID)));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndex(BATCH_DATE)));
                data.setBatch_Uom(cursor.getString(cursor.getColumnIndex("batch_uom")));
                data.setSysQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static void deleteBatchDataByLIHIDAndItemID(String TRCode, String itemID) {
        final SQLiteDatabase db = open();

        // Deleting the rows where LIH_ID and ITEM_ID match
        //int rowsDeleted = db.delete(TABLE_TROUT_BATCH, LIH_ID + " = ? AND " + ITEM_ID + " = ?", new String[]{TRCode, itemID});
        int rowsDeleted = db.delete(TABLE_TROUT_BATCH, LIH_ID + " = ? ", new String[]{TRCode});

        // Logging the number of rows deleted
        Log.d("RowsDeleted", "Deleted " + rowsDeleted + " rows with LIH_ID = " + TRCode + " and ITEM_ID = " + itemID);

        if (rowsDeleted == 0) {
            Log.e("DeleteError", "No rows deleted. Check if LIH_ID and ITEM_ID exist: LIH_ID=" + TRCode + ", ITEM_ID=" + itemID);

            // Optional: Check if any rows exist with the given LIH_ID and ITEM_ID
            Cursor cursor = db.query(TABLE_TROUT_BATCH, null, LIH_ID + " = ? AND " + ITEM_ID + " = ?", new String[]{TRCode, itemID}, null, null, null);
            if (cursor != null && cursor.moveToFirst()) {
                Log.d("QueryResult", "Rows found: " + cursor.getCount());
                do {
                    Log.d("ExistingRow", "LIH_ID: " + cursor.getString(cursor.getColumnIndex(LIH_ID)) +
                            ", BATCH_NO: " + cursor.getString(cursor.getColumnIndex(BATCH_NO)) +
                            ", ITEM_ID: " + cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                } while (cursor.moveToNext());
                cursor.close();
            } else {
                Log.d("QueryResult", "No matching rows found in the table.");
            }
        }

        db.close();
    }


    public static void update_BatchdataRC(String itemid, String batchCode, String AdjQty, String Li_qty, String TRCode, String SysQty, String BatchDate, String BatchUom) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(SYS_QTY, SysQty);
        values.put(ADJ_QTY, AdjQty);
        values.put(LI_QTY, Li_qty);

        values.put(LIH_ID, TRCode);
        values.put(ITEM_ID, itemid);
        values.put(BATCH_NO,batchCode);
        values.put(BATCH_DATE, BatchDate);
        values.put(BATCH_UOM,BatchUom );
        // updating row
        int rowsAffected = db.update(TABLE_TROUT_BATCH, values, LIH_ID + " = ? AND " + BATCH_NO + " = ? AND " + ITEM_ID + " = ?", new String[]{TRCode, batchCode, itemid});
        if (rowsAffected == 0){
            db.insert(TABLE_TROUT_BATCH, null, values);

        }
            // Logging the number of rows affected and the input values
        Log.d("RowsAffected", String.valueOf(rowsAffected));
        Log.d("itemid", itemid);
        Log.d("batchCode", batchCode);
        Log.d("AdjQty", AdjQty);
        Log.d("Li_qty", Li_qty);
        Log.d("TRCode", TRCode);

        db.close();
    }

}

