package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ScheduledReturnDetailTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SCHEDULED_RETURN_DETAIL = "tb_scheduled_return_detail";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String H_UOM = "h_uom";
    private static final String H_QTY = "h_qty";
    private static final String L_UOM = "l_uom";
    private static final String L_QTY = "l_qty";
    private static final String ITEM_NAME= "item_name";
    private static final String PRD_CODE= "prd_code";
    private static final String ITEM_DESC= "item_desc";
    private static final String CAT_ID= "cat_id";
    private static final String SUB_CAT_ID= "sub_cat_id";
    private static final String BRD_ID= "brd_id";
    private static final String ITEM_NAME_ARABIC= "prd_NameArabic";
    private static final String ITEM_NAME_ARABIC_DESC= "prd_LongDescArabic";
    private static final String ITEM_IMG= "prd_Image";
    private static final String INV_NUMBER= "InvoiceNumber";
    private static final String INV_ID= "inv_ID";
    private static final String REQUEST_NUMBER= "RequestNumber";
    private static final String CUS_ID= "cus_id";
    private static final String SPEC= "spec";
    private static final String RRD_ID= "rrd_ID";
    private static final String RRD_RRH_ID= "rrd_rrh_ID";
    private static final String SLD_SAL_ID = "sld_sal_ID";
    private static final String TRANS_TYPE = "trans_type";
    private static final String WEIGHING = "weighing";

    //Create table query
    private static final String CREATE_SCHEDULED_RETURN__DETAIL_TABLE = "CREATE TABLE " + TABLE_SCHEDULED_RETURN_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + H_UOM + " TEXT,"
            + L_UOM + " TEXT,"
            + H_QTY + " TEXT,"
            + L_QTY + " TEXT,"
            + ITEM_NAME+ " TEXT,"
            + PRD_CODE+ " TEXT,"
            + ITEM_DESC+ " TEXT,"
            + CAT_ID+ " TEXT,"
            + SUB_CAT_ID+ " TEXT,"
            + BRD_ID+ " TEXT,"
            + ITEM_NAME_ARABIC + " TEXT,"
            + ITEM_NAME_ARABIC_DESC + " TEXT,"
            + ITEM_IMG + " BLOB,"
            + INV_NUMBER + " TEXT,"
            + INV_ID + " TEXT,"
            + REQUEST_NUMBER + " TEXT,"
            + CUS_ID + " TEXT,"
            + SPEC + " TEXT,"
            + RRD_ID + " TEXT,"
            + SLD_SAL_ID + " TEXT,"
            + RRD_RRH_ID + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + WEIGHING + " TEXT"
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
        db.execSQL(CREATE_SCHEDULED_RETURN__DETAIL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SCHEDULED_RETURN_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SCHEDULED_RETURN_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SCHEDULED_RETURN_DETAIL);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SCHEDULED_RETURN_DETAIL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



//   public static ArrayList<ReturnDataModel> getAllReturnDetails(String requestNumber, String cusId) {
//
//        ArrayList<ReturnDataModel> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_DETAIL + ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{requestNumber,cusId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ReturnDataModel data = new ReturnDataModel();
//                data.setItemId(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setReq_h_qty(cursor.getString(cursor.getColumnIndex(H_QTY)));
//                data.setReq_h_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM)));
//                data.setReq_l_qty(cursor.getString(cursor.getColumnIndex(L_QTY)));
//                data.setReq_l_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }


    public static ArrayList<ReturnDataModel> getAllReturnDetails(String requestNumber,String cusId) {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_DETAIL+ " WHERE " + REQUEST_NUMBER + " = ? and "+CUS_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_DETAIL
                + " WHERE " + REQUEST_NUMBER + " = ? AND " + CUS_ID + " = ?"
                + " AND (" + H_QTY + " > 0 OR " + L_QTY + " > 0)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{requestNumber,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setReq_h_qty(cursor.getString(cursor.getColumnIndex(H_QTY)));
                data.setReq_h_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setReq_l_qty(cursor.getString(cursor.getColumnIndex(L_QTY)));
                data.setReq_l_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setReq_l_uom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setRet_id(cursor.getString(cursor.getColumnIndex(REQUEST_NUMBER)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SLD_SAL_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getReqHQty(String invNumber,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_DETAIL +  " WHERE " + INV_NUMBER + " = ?" +" AND " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String getReqLQty(String invNumber,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SCHEDULED_RETURN_DETAIL +  " WHERE " + INV_NUMBER + " = ?" +" AND " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{invNumber,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static void updateHqty(String qty,String itemId,String invNumber) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, qty);
        // updating row

        db.update(TABLE_SCHEDULED_RETURN_DETAIL, values,  PRD_ID + " = ? and " + INV_NUMBER + " = ?", new String[]{itemId,invNumber});
        db.close();
        //return status;
    }
    public static void updateLqty(String qty,String itemId,String invNumber) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(L_QTY, qty);
        // updating row

        db.update(TABLE_SCHEDULED_RETURN_DETAIL, values,  PRD_ID + " = ? and " + INV_NUMBER + " = ?", new String[]{itemId,invNumber});
        db.close();
        //return status;
    }
    //Lmd changes by Roshni
    public static ArrayList<String> getAllItemId() {

        ArrayList<String> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT prd_id FROM " + TABLE_SCHEDULED_RETURN_DETAIL;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //String data = new String();
                model.add(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
