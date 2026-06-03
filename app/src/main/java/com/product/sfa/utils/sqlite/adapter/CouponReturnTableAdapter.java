package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class CouponReturnTableAdapter {
    private static final String TAG = "DBCouponReturnTableAdapters";

    //Table Name
    private static final String TABLE_COUPON_RETURN_TABLE = "tb_Coupon_Return";

    //Columns
    private static final String ID = "id";
    private static final String CPM_ID = "cpm_id";
    private static final String SYS_QTY = "sys_qty";
    private static final String ADJ_QTY = "adj_qty";
    private static final String RET_QTY = "ret_qty";

    //Create table query
    private static final String CREATE_COUPON_RETURN_TABLE = "CREATE TABLE " + TABLE_COUPON_RETURN_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPM_ID + " TEXT,"
            + SYS_QTY + " TEXT,"
            + ADJ_QTY + " TEXT,"
            + RET_QTY + " TEXT"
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
        db.execSQL(CREATE_COUPON_RETURN_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_RETURN_TABLE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_RETURN_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COUPON_RETURN_TABLE);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_RETURN_TABLE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertCouponMasterDetails(ArrayList<StockDataModel> model1) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model1.size(); i++) {
                ContentValues values = new ContentValues();

                int itmid = IsStockItemExits(model1.get(i).getItem_id(), db);

                if (itmid == 0) {

                    values.put(CPM_ID, model1.get(i).getItem_id());  //couponid
                    values.put(SYS_QTY, model1.get(i).getQuantity());
                    values.put(ADJ_QTY, model1.get(i).getAdj_qty());
                    values.put(RET_QTY, model1.get(i).getRet_qty());

                    insertNo = (int) db.insert(TABLE_COUPON_RETURN_TABLE, null, values);

                } else {

                    // int qty = Integer.parseInt(model.get(i).getQty());
                    // db.execSQL("UPDATE " + TABLE_COUPON_ITEM_MAPPING + " SET QUANTITY = QUANTITY+ " + qty + "  WHERE ITM_ID = '" + model.get(i).getItem_ID() + "'");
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


    public static int IsStockItemExits(String cpmid, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_COUPON_RETURN_TABLE + " WHERE " + CPM_ID + " = ? ";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CPM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static ArrayList<CouponCollectionDataModel> getAllCouponDetails(String headerID) {
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Coupon_Return ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex(CPM_ID)));
                data.setCpd_HigherQty(cursor.getString(cursor.getColumnIndex(SYS_QTY)));
                data.setCpd_AdjHigherQty(cursor.getString(cursor.getColumnIndex(ADJ_QTY)));
                data.setCpd_FinalHigherQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
