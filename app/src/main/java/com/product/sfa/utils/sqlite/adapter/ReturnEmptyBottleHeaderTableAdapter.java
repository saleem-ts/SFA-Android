package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ReturnEmptyBottleHeaderTableAdapter {

    private static final String TAG = "DBReturnEmptyBottleHeaderTableAdapters";

    //Table Name
    private static final String TABLE_RETURN_BOTTLE_HEADER_TABLE = "tb_ReturnEmptyBottleHeader";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String CUSTRANS_ID = "custrans_id";
    private static final String DATETIME = "date_time";
    private static final String STATUS = "status";
    private static final String TRANSACTION_ID = "transaction_Id";
    private static final String VOID_FLAG = "void_flag";


    //Create table query

    private static final String CREATE_RETURN_BOTTLE_HEADER_TABLE= "CREATE TABLE " + TABLE_RETURN_BOTTLE_HEADER_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + CUSTRANS_ID + " TEXT,"
            + DATETIME + " TEXT,"
            + STATUS + " TEXT,"
            + VOID_FLAG + " TEXT NOT NULL,"
            + TRANSACTION_ID + " TEXT"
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
        db.execSQL(CREATE_RETURN_BOTTLE_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BOTTLE_HEADER_TABLE);
        onCreate(db);
    }


    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_BOTTLE_HEADER_TABLE);
    }

    public static int insertAllHeaderData(CustomerCouponDatamodel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(CUS_ID, model.getCusId());
            values.put(CUSTRANS_ID, model.getRetTransNumber());
            values.put(DATETIME, model.getDate());
            values.put(TRANSACTION_ID, model.getTransactionId());
            values.put(VOID_FLAG, "0");
            insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_HEADER_TABLE, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<CustomerCouponDatamodel> getAllHeaderDataByID(String cusId,String transId) {

        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_BOTTLE_HEADER_TABLE +  " WHERE " + CUS_ID + " = ?" +" AND " + TRANSACTION_ID + " = ? ORDER BY " + DATETIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setRetTransNumber(cursor.getString(cursor.getColumnIndex(CUSTRANS_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATETIME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    } public static float getCouponinvoicecount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_RETURN_BOTTLE_HEADER_TABLE + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static void updatevoidflagAH(String pkey) {

        SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");

            db.update(
                    TABLE_RETURN_BOTTLE_HEADER_TABLE,
                    values,
                    CUSTRANS_ID + " = ?",
                    new String[]{pkey}
            );

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static boolean isSalesNumberExists(String salesNumber) {

        String query =
                "SELECT 1 FROM " + TABLE_RETURN_BOTTLE_HEADER_TABLE +
                        " WHERE " + CUSTRANS_ID + " = ? LIMIT 1";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{salesNumber});

        boolean exists = cursor.moveToFirst();

        cursor.close();
        db.close();
        return exists;
    }

}
