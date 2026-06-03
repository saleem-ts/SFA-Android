package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempSerialAdjustDeliveryTableAdapter {
    private static final String TAG = "DBTempSerialSalesAdapters";

    //Table Name
    private static final String TABLE_TEMP_SERIAL_ADJUST_DELIVERY = "tb_temp_serial_adjust_delivery";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String BATCH_NO = "batch_no";
    private static final String LIH_ID = "lih_id";
    private static final String DSP_SERIAL_ID = "dsp_serial_id";
    private static final String LI_QTY = "liqty";
    private static final String ADJ_QTY = "adjqty";
    private static final String SPEC = "spec";
    private static final String IS_CHECKED = "is_checked";
    private static final String VANSTK_QTY = "vanstk_qty";
    private static final String DEL_TYPE = "del_Type";

    //Create table query
    private static final String CREATE_TABLE_TEMP_SERIAL_ADJUST_DELIVERY = "CREATE TABLE " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + BATCH_NO + " TEXT,"
            + LIH_ID + " TEXT,"
            + DSP_SERIAL_ID + " TEXT,"
            + LI_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + SPEC + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + VANSTK_QTY + " TEXT,"
            + DEL_TYPE + " TEXT"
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
        db.execSQL(CREATE_TABLE_TEMP_SERIAL_ADJUST_DELIVERY);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_SERIAL_ADJUST_DELIVERY);
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_SERIAL_ADJUST_DELIVERY,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllBatchDataUpdated(ArrayList<BatchArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
        for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();

            db.execSQL("DELETE FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +
                    " WHERE batch_no = '" + model.get(i).getBatch_Code() + "'" +
                    " AND del_Type = '" + model.get(i).getDelType() + "'");
            values.put(ITEM_ID, model.get(i).getItemId());
            values.put(BATCH_NO, model.get(i).getBatch_Code());
            values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
            values.put(IS_CHECKED, model.get(i).getIsChecked());
            values.put(LIH_ID, model.get(i).getLih_id());
            values.put(LI_QTY, model.get(i).getLiQty());
            values.put(DEL_TYPE, model.get(i).getDelType());
            //values.put(ADJ_QTY, model.get(i).getAdjQty());
            values.put(SPEC, model.get(i).getSpec());

            insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);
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
    public static int insertAllBatchDataUpdatednew(ArrayList<BatchArrayList> model,String Checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                db.execSQL("delete from " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(IS_CHECKED, Checked);

//                values.put(LIH_ID, model.get(i).getLih_id());
                if(Checked.equals("Y"))
                {
                    values.put(LI_QTY, "1");
                }
                else {
                    values.put(LI_QTY, "0");
                }
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);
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

    public static int insertAllBatchDataUpdatednewDelivery(ArrayList<BatchArrayList> model,String Checked,String delType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

//                db.execSQL("delete from " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY + " where batch_no = '" + model.get(i).getBatch_Code() + "'");
                db.execSQL("DELETE FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +
                        " WHERE batch_no = '" + model.get(i).getBatch_Code() + "'" +
                        " AND del_Type = '" + model.get(i).getDelType() + "'");
                values.put(ITEM_ID, model.get(i).getItemId());
                values.put(BATCH_NO, model.get(i).getBatch_Code());
                values.put(DSP_SERIAL_ID, model.get(i).getDspSerialId());
                values.put(IS_CHECKED, Checked);
                values.put(DEL_TYPE, delType);

//                values.put(LIH_ID, model.get(i).getLih_id());
                if(Checked.equals("Y"))
                {
                    values.put(LI_QTY, "1");
                }
                else {
                    values.put(LI_QTY, "0");
                }
                //values.put(ADJ_QTY, model.get(i).getAdjQty());
                values.put(SPEC, model.get(i).getSpec());

                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);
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





    public static void deleteDetaildataserial(String itemid, String batchno, String serialid) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
//        try {
        // Use parameterized queries to prevent SQL injection
        String sql = "DELETE FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY + " WHERE batch_no = ?";
        db.execSQL(sql, new Object[]{batchno});

        db.setTransactionSuccessful();
//        } catch (Exception e) {
////            Log.e(TAG, "deleteDetaildataserial exception: " + e.getMessage(), e);
//        } finally {
        db.endTransaction();
        db.close();
//        }
    }
    public static void deleteDetaildata(String itemid,String batchno,String serialid) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
            //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
            db.execSQL("delete from "+ TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" where batch_no = '" + batchno + "'");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllBatchDataSales(String itemid,String batchno,String serialid,String liqty,String checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

        ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
        //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
        db.execSQL("delete from "+ TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" where batch_no = '" + batchno + "' and dsp_serial_id = '" + serialid + "' ");
        values.put(ITEM_ID,itemid);
        values.put(BATCH_NO, batchno);
        values.put(DSP_SERIAL_ID, serialid);
        values.put(LI_QTY, liqty);
        values.put(IS_CHECKED, checked);
        insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);

        db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllBatchDataDelivery(String itemid, String batchno, String serialid, String liqty, String checked,String delType) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if entry already exists
            String query = "SELECT COUNT(*) FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +
                    " WHERE batch_no = ? AND dsp_serial_id = ? AND del_Type = ?";
            Cursor cursor = db.rawQuery(query, new String[]{batchno,serialid,delType});
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY, liqty);
            values.put(IS_CHECKED, checked);
            values.put(DEL_TYPE, delType);

            if (count > 0) {
                // Update existing record instead of inserting duplicate
                insertNo = db.update(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, values,
                        "batch_no = ? AND dsp_serial_id = ? AND del_Type = ?", new String[]{batchno,serialid,delType});
            } else {
                // Insert new record
                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        return insertNo;
    }
    public static int insertAllBatchData(String itemid, String batchno, String serialid, String liqty, String checked) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if entry already exists
            String query = "SELECT COUNT(*) FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +
                    " WHERE batch_no = ? AND dsp_serial_id = ? ";
            Cursor cursor = db.rawQuery(query, new String[]{batchno,serialid});
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, itemid);
            values.put(BATCH_NO, batchno);
            values.put(DSP_SERIAL_ID, serialid);
            values.put(LI_QTY, liqty);
            values.put(IS_CHECKED, checked);

            if (count > 0) {
                // Update existing record instead of inserting duplicate
                insertNo = db.update(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, values,
                        "batch_no = ? AND dsp_serial_id = ? ", new String[]{batchno,serialid});
            } else {
                // Insert new record
                insertNo = (int) db.insert(TABLE_TEMP_SERIAL_ADJUST_DELIVERY, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        return insertNo;
    }
    @SuppressLint({"Range", "LongLogTag"})
    public static int getCount(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE " +  ITEM_ID + "= ? ";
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
    public static int getCountNew(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE  IS_CHECKED='Y' and " +  ITEM_ID + "= ? ";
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
    public static int getCountNewDelivery(String itemId,String delType) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE  IS_CHECKED='Y' and " +  ITEM_ID + "= ? and " +  DEL_TYPE + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,delType});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }



    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchData(String itemId) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE " +  ITEM_ID + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<BatchArrayList>getAllBatchDataDelivery(String itemId,String delType) {

        ArrayList<BatchArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE " +  ITEM_ID + "= ? and " +  DEL_TYPE + "= ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Log.d("selectQuery",selectQuery);
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId,delType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BatchArrayList data = new BatchArrayList();
                data.setItemId((itemId));
                data.setBatch_Code(cursor.getString(cursor.getColumnIndex(BATCH_NO)));
                data.setDspSerialId(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                data.setLiQty(cursor.getString(cursor.getColumnIndex(LI_QTY)));
                data.setChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setDelType(cursor.getString(cursor.getColumnIndex(DEL_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static int getCountUncheckNew(String itemId) {
        int isdataexist = 0;

        // Select All Query
        String selectQuery = "SELECT count(*) as 'count1' FROM " + TABLE_TEMP_SERIAL_ADJUST_DELIVERY +" WHERE IS_CHECKED='N' and " +  ITEM_ID + "= ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

}