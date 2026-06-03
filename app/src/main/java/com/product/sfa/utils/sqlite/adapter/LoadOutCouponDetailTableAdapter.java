package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class LoadOutCouponDetailTableAdapter {
    private static final String TAG = "DBReturnEmptyBottleTableAdapters";

    //Table Name
    private static final String TABLE_LOADOUT_COUPON_DETAIL = "tb_Loadout_coupon_detail";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String ITEM_CODE = "item_Code";
    private static final String ITEM_NAME = "item_Name";
    private static final String RET_QTY = "ret_qty";
    private static final String BAL_QTY = "bal_qty";
    private static final String SYS_QTY = "sys_qty";
    private static final String LOAD_OUT_ID = "load_out_id";

    //Create table query
    private static final String CREATE_RETURN_BOTTLE_TABLE = "CREATE TABLE " + TABLE_LOADOUT_COUPON_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + RET_QTY + " TEXT,"
            + SYS_QTY + " TEXT,"
            + BAL_QTY + " TEXT,"
            + LOAD_OUT_ID + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADOUT_COUPON_DETAIL);
        onCreate(db);
    }


    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOADOUT_COUPON_DETAIL);
    }


    public static int insertReturnBottleStock(String itemId,String itemName,String itemCode,String Qty) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {


//            for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
            int itmid = IsStockItemExits(itemId, db);

            if (itmid == 0) {
                values.put(ITEM_ID, itemId);
                values.put(ITEM_CODE, itemCode);
                values.put(ITEM_NAME, itemName);
                values.put(RET_QTY, Qty);
                values.put(BAL_QTY, 0);

                insertNo = (int) db.insert(TABLE_LOADOUT_COUPON_DETAIL, null, values);
            } else {
                int qty = Integer.parseInt(Qty);
                db.execSQL("UPDATE " + TABLE_LOADOUT_COUPON_DETAIL + " SET RET_QTY = RET_QTY+ " + qty + "  WHERE item_id = '" + itemId + "'");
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
    public static int IsStockItemExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_LOADOUT_COUPON_DETAIL + " WHERE " + ITEM_ID + " = ?";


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
//    public static int insertAllDetailsDataLoadOut(ArrayList<EmptyBottleReturnDataModel> model) {
//        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            // Simple check for duplicate item_id
//            db.execSQL("delete from " + TABLE_LOADOUT_COUPON_DETAIL);
//
//            for (int i = 0; i < model.size(); i++) {
//
//                ContentValues values = new ContentValues();
//                values.put(ITEM_ID, model.get(i).getItemCode());
//                values.put(LOAD_OUT_HEADER_ID, model.get(i).getLoad_out_header_id());
//                values.put(RET_QTY, model.get(i).getReturn_qty());
//                values.put(BAL_QTY, model.get(i).getBal_Qty());
//                values.put(ITEM_NAME, model.get(i).getItemname());
//                values.put(SYS_QTY, model.get(i).getReturn_qty_du());
//                insertNo = (int) db.insert(TABLE_LOADOUT_COUPON_DETAIL, null, values);
//            }
//            db.setTransactionSuccessful();
//
//
//        } catch (Exception e) {
//            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
//        } finally {
//            db.endTransaction();
//            db.close();
//        }
//        return insertNo;
//    }
public static int insertAllDetailsDataLoadOut(ArrayList<EmptyBottleReturnDataModel> model) {
    int insertNo = 0;
    final SQLiteDatabase db = open();
    db.beginTransaction();
    try {
        // Simple check for duplicate item_id

        for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
            values.put(ITEM_ID, model.get(i).getItemCode());
            values.put(LOAD_OUT_ID, model.get(i).getLoad_out_header_id()); // Ensure correct column name
            values.put(RET_QTY, model.get(i).getReturn_qty());
            values.put(BAL_QTY, model.get(i).getBal_Qty());
            values.put(ITEM_NAME, model.get(i).getItemname());
            values.put(SYS_QTY, model.get(i).getSys_qty());

            insertNo = (int) db.insert(TABLE_LOADOUT_COUPON_DETAIL, null, values);
        }
        db.setTransactionSuccessful();
    } catch (Exception e) {
        Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + Log.getStackTraceString(e));
    } finally {
        db.endTransaction();
        db.close();
    }
    return insertNo;
}

    public static ArrayList<EmptyBottleReturnDataModel> getAllRetDataLoad() {
        ArrayList<EmptyBottleReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADOUT_COUPON_DETAIL ;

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
                    data.setReturn_qty_du(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                    data.setBal_Qty(cursor.getString(cursor.getColumnIndex(BAL_QTY)));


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

    public static ArrayList<EmptyBottleReturnDataModel> getConfirmData(String pkey) {

        ArrayList<EmptyBottleReturnDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADOUT_COUPON_DETAIL + " WHERE " + LOAD_OUT_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setItemname(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setReturn_qty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setReturn_qty_du(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setBal_Qty(cursor.getString(cursor.getColumnIndex(BAL_QTY)));
                data.setSys_qty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));


              ;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
