package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.merchandisingothers.brochure.BrochureArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class ReturnEmptyBottleLoadTransfer {
    private static final String TAG = "DBReturnEmptyBottleTableAdapters";

    //Table Name
    private static final String TABLE_RETURN_BOTTLE_LOAD_TRANSFER = "tb_return_bottle_load_transfer";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String ITEM_CODE = "item_code";
    private static final String ITEM_NAME = "item_name";
    private static final String RET_QTY = "ret_qty";
    private static final String BAL_QTY = "bal_qty";
    private static final String SYS_QTY = "sys_qty";


    //Create table query
    private static final String CREATE_RETURN_BOTTLE_TABLE = "CREATE TABLE " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + RET_QTY + " TEXT,"
            + BAL_QTY + " TEXT,"
            + SYS_QTY + " TEXT"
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
        db.execSQL(CREATE_RETURN_BOTTLE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER);
        onCreate(db);
    }


    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_BOTTLE_LOAD_TRANSFER);
    }


    //    public static int insertReturnBottleStock(ArrayList<StockDataModel> model) {
//        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//
//            for (int i = 0; i < model.size(); i++) {
//                ContentValues values = new ContentValues();
//                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);
//
//                if (itmid == 0) {
//                    values.put(ITEM_ID, model.get(i).getItem_id());
//                    values.put(RET_QTY, model.get(i).getQuantity());
//
//                    insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_TABLE, null, values);
//                } else {
//                    int qty = Integer.parseInt(model.get(i).getQuantity());
//                    String qry="UPDATE " + TABLE_RETURN_BOTTLE_TABLE + " SET RET_QTY = RET_QTY+ " + qty + "  WHERE item_id = '" + model.get(i).getItem_id() + "'";
//                    db.execSQL("UPDATE " + TABLE_RETURN_BOTTLE_TABLE + " SET RET_QTY = RET_QTY+ " + qty + "  WHERE item_id = '" + model.get(i).getItem_id() + "'");
//                }
//            }
//
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//        return insertNo;
//    }


    public static int insertReturnBottleStock(String itemId,String itemName,String itemCode,String Qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.execSQL("delete from "+ TABLE_RETURN_BOTTLE_LOAD_TRANSFER);

//            for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(itemId, db);

            if (itmid == 0) {
                values.put(ITEM_ID, itemId);
                values.put(ITEM_NAME, itemName);
                values.put(ITEM_CODE,itemCode );
                values.put(RET_QTY, Qty);
                values.put(BAL_QTY, 0);
                values.put(SYS_QTY, Qty);

                insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_LOAD_TRANSFER, null, values);
            } else {
                int qty = Integer.parseInt(Qty);
                db.execSQL("UPDATE " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER + " SET RET_QTY = RET_QTY+ " + qty + "  WHERE item_id = '" + itemId + "'");
            }
//            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


    public static boolean isStockItemExists(String itmId, SQLiteDatabase db) {
        String selectQuery = "SELECT 1 FROM " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER + " WHERE " + ITEM_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        return exists;
    }
    public static int insertAllDetailsData(ArrayList<EmptyBottleReturnDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id
            db.execSQL("delete from " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemCode());
                values.put(ITEM_CODE, model.get(i).getItemID());
                values.put(RET_QTY, model.get(i).getReturn_qty());
                values.put(BAL_QTY, "0");
                values.put(ITEM_NAME, model.get(i).getItemname());
                values.put(SYS_QTY, model.get(i).getReturn_qty());
                insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_LOAD_TRANSFER, null, values);
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }
    public static int insertAllDetailsDataLoadOut(ArrayList<EmptyBottleReturnDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id
            db.execSQL("delete from " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(ITEM_ID, model.get(i).getItemCode());
                values.put(RET_QTY, model.get(i).getReturn_qty_du());
                values.put(BAL_QTY, model.get(i).getBal_Qty());
                values.put(SYS_QTY, model.get(i).getReturn_qty());
                insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_LOAD_TRANSFER, null, values);
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }
    public static int IsStockItemExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER + " WHERE " + ITEM_ID + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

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








    public static ArrayList<EmptyBottleReturnDataModel> getAllRetDataLoad() {
        ArrayList<EmptyBottleReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER ;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
                    data.setItemCode(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setItemname(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                    data.setReturn_qty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                    data.setReturn_qty_du(cursor.getString(cursor.getColumnIndex(SYS_QTY)));


                    model.add(data);
                } while (cursor.moveToNext());
            } else {
//                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    public static ArrayList<EmptyBottleReturnDataModel> getAllRetData(String itemId) {
        ArrayList<EmptyBottleReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BOTTLE_LOAD_TRANSFER + " WHERE " + ITEM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
                    data.setItemCode(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                    data.setItemID(cursor.getString(cursor.getColumnIndex(ITEM_CODE)));
                    data.setItemname(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                    data.setReturn_qty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                    data.setBal_Qty(cursor.getString(cursor.getColumnIndex(BAL_QTY)));
                    data.setReturn_qty_du(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                    data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
//                    data.setDsp_detail_id(cursor.getString(cursor.getColumnIndex(DSP_DETAIL_ID)));
//                    data.setDsp_serial_id(cursor.getString(cursor.getColumnIndex(DSP_SERIAL_ID)));
                    // Add more fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }

    public static void update_Total_qty(String itemId, String retqty, String balqty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(RET_QTY, balqty);
        values.put(BAL_QTY, retqty);
        values.put(ITEM_ID, itemId);
//    values.put(BATCH_QTY, SysQty);

        db.update(TABLE_RETURN_BOTTLE_LOAD_TRANSFER, values, ITEM_ID  + " = ? " , new String[]{itemId});

        db.close();



    }
}
