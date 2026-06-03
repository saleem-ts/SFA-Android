package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerfoc.CustomerFocDatamodel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class CustomerSalesQtyTempTableAdapter {

    private static final String TAG = "DBCustomerSalesQtyTempTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_QTY_DETAILS = "tb_Book_Sales_Temp_Qty";
    //Columns
    private static final String ID = "id";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String CLD_ITM_ID = "cld_itm_id";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_QTY_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_ITM_ID + " TEXT,"
            + H_UOM_QTY + " TEXT"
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
        db.execSQL(CREATE_BOOK_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOK_QTY_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BOOK_QTY_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BOOK_QTY_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BOOK_QTY_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllBookDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_BOOK_QTY_DETAILS +" where cld_itm_id = "+model.get(i).getCld_itm_id());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getSelectedHigherUom());

                db.insert(TABLE_BOOK_QTY_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

    }


}
