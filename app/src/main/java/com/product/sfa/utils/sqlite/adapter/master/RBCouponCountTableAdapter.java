package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class RBCouponCountTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_RB_COUPON_COUNT = "tb_RB_Coupon_Count";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "CusId";
    private static final String PRD_ID = "PrdId";
    private static final String TOT_SALE_QTY = "Tot_Sale_Qty";
    private static final String TOT_RTN_QTY = "Tot_Rtn_Qty";
    private static final String NET_SALE_QTY = "Net_Sale_Qty";

    //Create table query
    private static final String CREATE_RB_COUPON_COUNT_TABLE = "CREATE TABLE " + TABLE_RB_COUPON_COUNT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + TOT_SALE_QTY + " TEXT,"
            + TOT_RTN_QTY + " TEXT,"
            + NET_SALE_QTY + " TEXT"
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
        db.execSQL(CREATE_RB_COUPON_COUNT_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RB_COUPON_COUNT);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RB_COUPON_COUNT + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RB_COUPON_COUNT);
    }

    public static void deleteReturnItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RB_COUPON_COUNT, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_RB_COUPON_COUNT,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CUS_ID, object.get("CusId") == null || object.get("CusId").isJsonNull() ? "" : object.get("CusId").getAsString());
                    values.put(PRD_ID, object.get("PrdId") == null || object.get("PrdId").isJsonNull() ? "" : object.get("PrdId").getAsString());
                    values.put(TOT_SALE_QTY, object.get("TotalSalesQty") == null || object.get("TotalSalesQty").isJsonNull() ? "" : object.get("TotalSalesQty").getAsString());
                    values.put(TOT_RTN_QTY, object.get("TotalReturnQty") == null || object.get("TotalReturnQty").isJsonNull() ? "" : object.get("TotalReturnQty").getAsString());
                    values.put(NET_SALE_QTY, object.get("NetSalesQty") == null || object.get("NetSalesQty").isJsonNull() ? "" : object.get("NetSalesQty").getAsString());
                    db.insert(TABLE_RB_COUPON_COUNT, null, values);

                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void update_Total_qty(String itemId,String cusId,String qty) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();

        values.put(NET_SALE_QTY, qty);

        db.update(TABLE_RB_COUPON_COUNT, values, PRD_ID + " = ? AND " + CUS_ID + " = ?  " , new String[]{itemId,cusId});

        db.close();
    }


//    public static ArrayList<CustomerCouponDatamodel> GetAllPromotions(String cusID) {
//
//        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_RB_COUPON_COUNT +  " WHERE  " + CUS_ID + " = ? ";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
//                data.setPrmId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setPrmNumber(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setPrmDescription(cursor.getString(cursor.getColumnIndex(TOT_SALE_QTY)));
//                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(TOT_RTN_QTY)));
//                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(NET_SALE_QTY)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }

}
