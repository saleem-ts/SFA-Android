package com.product.sfa.utils.sqlite;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.utils.Loggable;

import java.util.ArrayList;

public class ReturnEmptyBottleApprovalTableAdapter {
    private static final String TAG = "DBReturnEmptyBottleDetailTableAdapters";

    //Table Name
    private static final String TABLE_RETURN_BOTTLE_APPROVAL_TABLE = "tb_ReturnEmptyBottleApproval";

    //Columns
    private static final String ID = "id";
    private static final String RET_HEADER_ID = "ret_header_id";
    private static final String CUS_ID = "cus_id";
    private static final String ITEM_ID = "item_id";
    private static final String ITEM_CODE = "item_Code";
    private static final String ITEM_NAME = "item_Name";
    private static final String RET_QTY = "ret_qty";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String APPROVAL_REASON = "approval_reason";
    private static final String RB_QTY = "rb_Qty";
    private static final String PRD_SECURITY_DEPOSIT_AMOUNT = "prd_SecurityDepositAmount";
    private static final String CES_INV_ID = "ces_Inv_ID";
    private static final String INV_INVOICE_ID = "inv_InvoiceID";

    //Create table query

    private static final String CREATE_RETURN_BOTTLE_APPROVAL_TABLE= "CREATE TABLE " + TABLE_RETURN_BOTTLE_APPROVAL_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + RET_HEADER_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + ITEM_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + RET_QTY + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + APPROVAL_REASON + " TEXT,"
            + RB_QTY + " TEXT,"
            + PRD_SECURITY_DEPOSIT_AMOUNT + " TEXT,"
            + CES_INV_ID + " TEXT,"
            + INV_INVOICE_ID + " TEXT"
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
        db.execSQL(CREATE_RETURN_BOTTLE_APPROVAL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RETURN_BOTTLE_APPROVAL_TABLE);
        onCreate(db);
    }


    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RETURN_BOTTLE_APPROVAL_TABLE);
    }
    public static int insertAllDetailsData(ArrayList<CustomerCouponDatamodel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(ITEM_ID, model.get(i).getPrd_ID());
                values.put(ITEM_CODE, model.get(i).getPrdCode());
                values.put(ITEM_NAME, model.get(i).getPrd_Name());
                values.put(RET_QTY, model.get(i).getQty());
                values.put(RB_QTY, model.get(i).getRbCount());
                values.put(PRD_SECURITY_DEPOSIT_AMOUNT, model.get(i).getDepositValue());
                values.put(CES_INV_ID, model.get(i).getCes_Inv_ID());
                values.put(INV_INVOICE_ID, model.get(i).getInv_InvoiceID());
                values.put(APPROVAL_REASON, "");
                values.put(APPROVAL_STATUS, "");
                insertNo = (int) db.insert(TABLE_RETURN_BOTTLE_APPROVAL_TABLE, null, values);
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
    public static ArrayList<CustomerCouponDatamodel> getItemDetails() {

        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_ReturnEmptyBottleApproval ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(ITEM_NAME)));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex(ITEM_CODE)));
                data.setQty(cursor.getString(cursor.getColumnIndex(RET_QTY)));
                data.setRbCount(cursor.getString(cursor.getColumnIndex(RB_QTY)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(APPROVAL_REASON)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setPrd_SecurityDepositAmount(cursor.getString(cursor.getColumnIndex(PRD_SECURITY_DEPOSIT_AMOUNT)));
                data.setCes_Inv_ID(cursor.getString(cursor.getColumnIndex(CES_INV_ID)));
                data.setInv_InvoiceID(cursor.getString(cursor.getColumnIndex(INV_INVOICE_ID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void deleteApprovalTable() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RETURN_BOTTLE_APPROVAL_TABLE, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteApprovalTable1() {
        SQLiteDatabase db = null;
        try {
            db = open(); // Assuming `open()` is your method to open DB
            db.beginTransaction();

            // Deletes all rows from the table
            db.delete(TABLE_RETURN_BOTTLE_APPROVAL_TABLE, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteApprovalTable exception: " + e.getMessage());
        } finally {
            if (db != null) {
                db.endTransaction();
                db.close();
            }
        }
    }

    public static void updateQtyWithReason(String itemId,String approvalStatus,String reasonId) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(APPROVAL_REASON, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_RETURN_BOTTLE_APPROVAL_TABLE, values, ITEM_ID + " = ? ", new String[]{itemId});
        db.close();
        //return status;
    }

    public static void update_Total_qty(String itemId,String approvalStatus,String reasonId,String qty) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(APPROVAL_REASON, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        values.put(RET_QTY, qty);
        // updating row

        db.update(TABLE_RETURN_BOTTLE_APPROVAL_TABLE, values, ITEM_ID + " = ? ", new String[]{itemId});
        db.close();
    }


}
