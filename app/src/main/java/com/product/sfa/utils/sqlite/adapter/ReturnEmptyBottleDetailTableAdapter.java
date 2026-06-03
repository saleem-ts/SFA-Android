package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestDetailDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ReturnEmptyBottleDetailTableAdapter {
    private static final String TAG = "DBReturnEmptyBottleDetailTableAdapters";

    //Table Name
    private static final String TABLE_RETURN_BOTTLE_DETAIL_TABLE = "tb_ReturnEmptyBottleDetail";

    //Columns
    private static final String ID = "id";
    private static final String RET_HEADER_ID = "ret_header_id";
    private static final String CUS_ID = "cus_id";
    private static final String ITEM_ID = "item_id";
    private static final String ITEM_CODE = "item_Code";
    private static final String ITEM_NAME = "item_Name";
    private static final String RET_QTY = "ret_qty";

    //Create table query

    private static final String CREATE_RETURN_BOTTLE_HEADER_TABLE= "CREATE TABLE " + TABLE_RETURN_BOTTLE_DETAIL_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + RET_HEADER_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + ITEM_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + ITEM_NAME + " TEXT,"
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
        db.execSQL(CREATE_RETURN_BOTTLE_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BOTTLE_DETAIL_TABLE);
        onCreate(db);
    }


    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_BOTTLE_DETAIL_TABLE);
    }
    public static int insertAllDetailsData(ArrayList<CustomerCouponDatamodel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(RET_HEADER_ID, model.get(i).getHeaderId());
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(ITEM_ID, model.get(i).getPrd_ID());
                values.put(ITEM_CODE, model.get(i).getPrdCode());
                values.put(ITEM_NAME, model.get(i).getPrd_Name());
                values.put(RET_QTY, model.get(i).getQty());
                insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_DETAIL_TABLE, null, values);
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
    public static ArrayList<CustomerCouponDatamodel> getNewItemDetails(String pkey) {

        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_ReturnEmptyBottleDetail  WHERE " + RET_HEADER_ID + " = ? ";
        String selectQuery = "SELECT * FROM tb_ReturnEmptyBottleDetail WHERE " + RET_HEADER_ID + " = ? AND RET_QTY > 0";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(RET_HEADER_ID)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex(ITEM_CODE)));
                data.setQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
