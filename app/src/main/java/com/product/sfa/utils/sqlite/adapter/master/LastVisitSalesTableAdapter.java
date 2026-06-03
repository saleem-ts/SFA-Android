package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.LastVisitSalesModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import java.util.ArrayList;

public class LastVisitSalesTableAdapter {
    private static final String TAG = "RecentSalesAdapter";

    //Table Name
    private static final String TABLE_RECENT_SALES = "tb_last_visit_sales";

    //Columns
    private static final String ID = "id";
    private static final String SAL_NUMBER = "sal_Number";
    private static final String SAL_ID = "sal_ID";
    private static final String DATE= "date";
    private static final String PRD_ID= "prd_ID";
    private static final String HUOM= "HUOM";
    private static final String HUOM_ID= "HUOM_ID";
    private static final String HQTY= "HQty";
    private static final String LUOM= "LUOM";
    private static final String LUOM_ID= "LUOM_ID";
    private static final String LQTY= "LQty";
    private static final String TOTAL_QTY= "TotalQty";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_RECENT_SALES_TABLE = "CREATE TABLE " + TABLE_RECENT_SALES
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SAL_ID + " TEXT,"
            + SAL_NUMBER + " TEXT,"
            + DATE + " TEXT,"
            + PRD_ID + " TEXT,"
            + HUOM + " TEXT,"
            + HUOM_ID + " TEXT,"
            + HQTY + " TEXT,"
            + LUOM + " TEXT,"
            + LUOM_ID + " TEXT,"
            + LQTY + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_RECENT_SALES_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECENT_SALES);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RECENT_SALES + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RECENT_SALES);
    }

    public static void insertRecentSalesData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_SALES,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(SAL_ID, strings[0]);
                values.put(SAL_NUMBER, strings[1]);
                values.put(DATE, strings[2]);
                values.put(PRD_ID, strings[3]);
                values.put(HUOM, strings[4]);
                values.put(HUOM_ID, strings[5]);
                values.put(HQTY, strings[6]);
                //int intValue3 = (int) Double.parseDouble(strings[6]);
                //values.put(HQTY, String.valueOf(intValue3));
                values.put(LUOM, strings[7]);
                values.put(LUOM_ID, strings[8]);
                values.put(LQTY, strings[9]);
                //int intValue2 = (int) Double.parseDouble(strings[9]);
                //values.put(LQTY, String.valueOf(intValue2));
                values.put(TOTAL_QTY, strings[10]);
                //int intValue1 = (int) Double.parseDouble(strings[10]);
                //values.put(TOTAL_QTY, String.valueOf(intValue1));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_SALES, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<LastVisitSalesModel> getLastVisitSalesData(String customerID) {

        ArrayList<LastVisitSalesModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
//        String selectQuery = "SELECT id,sal_cus_ID,sal_txn_ID,sal_ID,sld_date,sld_time,date,'PV' as typee from tb_recent_sales where sal_cus_ID= "+ customerID +"  GROUP BY  sal_ID "+
//                "union "+
//                 "select ih.id,ih.cus_id as sal_cus_ID,ih.sales_number as sal_txn_ID,ih.id as sal_ID,ih.transaction_date as sld_date,ih.transaction_time as sld_time,ih.created_date as date,'CR' as typee from tb_invoiceheader ih inner join tb_invoicedetail id " +
//                "on ih.id=id.cld_clr_id   where ih.void_flag=0 and id.trans_type='SL' and ih.cus_id="+ customerID +" GROUP BY  ih.id order by date desc"; Cmnted By ARYA (only online data is need to show)
        String selectQuery = "SELECT * from tb_last_visit_sales where sal_cus_ID= "+ customerID +"  ";// +
Log.d("select",selectQuery);
Log.d("select",customerID);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LastVisitSalesModel data = new LastVisitSalesModel();
                data.setId(cursor.getString(cursor.getColumnIndex("id")));
                data.setSalID(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSalNumber(cursor.getString(cursor.getColumnIndex("sal_Number")));
                data.setDate(cursor.getString(cursor.getColumnIndex("date")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_ID")));
                data.setHuom(cursor.getString(cursor.getColumnIndex("HUOM")));
                data.setHuom_id(cursor.getString(cursor.getColumnIndex("HUOM_ID")));
                data.setHqty(cursor.getString(cursor.getColumnIndex("HQty")));
                data.setLuom(cursor.getString(cursor.getColumnIndex("LUOM")));
                data.setLuom_id(cursor.getString(cursor.getColumnIndex("LUOM_ID")));
                data.setLqty(cursor.getString(cursor.getColumnIndex("LQty")));
                data.setTotal_qty(cursor.getString(cursor.getColumnIndex("TotalQty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
