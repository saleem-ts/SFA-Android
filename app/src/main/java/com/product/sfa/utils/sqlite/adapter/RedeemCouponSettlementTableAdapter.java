package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class RedeemCouponSettlementTableAdapter {
    private static final String TAG = "DBRedeemCouponLeafSettlementTableAdapters";

    //Table Name
    private static final String TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS = "tb_Reddem_Coupon_Leaf_Settlement_table";
    //Columns
    private static final String ID = "id";
    private static final String CBL_ID = "cbl_ID";
    private static final String CBL_CPB_ID = "cbl_cpb_ID";  //book id
    private static final String CBL_CPM_ID = "cbl_cpm_ID";  //coupon id
    private static final String CBL_LEAFNUMBER = "cbl_LeafNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_REDEEMCOUPON_SETTLEMENT_TABLE = "CREATE TABLE " + TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CBL_ID + " TEXT,"
            + CBL_CPB_ID + " TEXT,"
            + CBL_CPM_ID + " TEXT,"
            + CBL_LEAFNUMBER + " TEXT,"
            + STATUS + " TEXT,"
            + IS_CHECKED + " TEXT"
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
        db.execSQL(CREATE_REDEEMCOUPON_SETTLEMENT_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllBookDetails(SerialArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(CBL_ID, model.getCbl_ID());
            values.put(CBL_CPB_ID, model.getCpb_ID());
            values.put(CBL_CPM_ID, model.getCpb_Cpm_ID());
            values.put(CBL_LEAFNUMBER, model.getCbl_BookLeaf());
            values.put(STATUS, model.getStatus());
            values.put(IS_CHECKED, model.getIsChecked());

            insertNo = (int) db.insert(TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllSerialLeaf(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CBL_ID, model.get(i).getCbl_ID());
                values.put(CBL_CPB_ID, model.get(i).getCpb_ID());
                values.put(CBL_CPM_ID, model.get(i).getCpb_Cpm_ID());
                values.put(CBL_LEAFNUMBER, model.get(i).getCbl_BookLeaf());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                insertNo = (int) db.insert(TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS, null, values);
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

    public static ArrayList<SerialArrayList> getAllBookDetailsData() {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_REDEEM_COUPONS_SETTLEMENT_DETAILS + " ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //leafid
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCbl_BookLeaf(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
