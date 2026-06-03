package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.FocDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;


public class DeliveryStatusTableAdapter {

    private static final String TAG = "DBFocAdapters";

    //Table Name
    private static final String TABLE_FOC = "tb_deliveryStatus";

    //Columns
    private static final String ID = "id";
    private static final String DEL_ID = "del_ID";
    private static final String SEL_PROMO_STATUS = "sal_PromoStatus";
    private static final String SEL_DEL_STATUS = "sal_DelStatus";
    private static final String SAL_BALANCE_DEL_COUNT = "sal_BalanceDelCount";
    private static final String SAL_FG_DEL_COUNT = "sal_fg_Del_Count";
    private static final String SAL_FG_PD_DEL_COUNT = "sal_fg_PD_Del_Count";// sves Invoice Number
    //Create table query
    private static final String CREATE_FOC_TABLE = "CREATE TABLE " + TABLE_FOC
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + DEL_ID + " TEXT,"
            + SEL_PROMO_STATUS + " TEXT,"
            + SEL_DEL_STATUS + " TEXT,"
            + SAL_FG_DEL_COUNT + " TEXT,"
            + SAL_FG_PD_DEL_COUNT + " TEXT,"
            + SAL_BALANCE_DEL_COUNT + " TEXT"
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
        db.execSQL(CREATE_FOC_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOC);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FOC + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_FOC);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_FOC,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete tb_foc data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void insert(String delID,String promoStatus,String delStatus,String fgcount,String salNum) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_FOC, SAL_FG_PD_DEL_COUNT + " = ?", new String[]{salNum});

                ContentValues values = new ContentValues();
                int itemId = IsFocItemExits(delID, db);

                    values.put(DEL_ID, delID);
                    values.put(SEL_PROMO_STATUS, promoStatus);
                    values.put(SEL_DEL_STATUS, delStatus);
                    values.put(SAL_FG_DEL_COUNT, fgcount);
                    values.put(SAL_FG_PD_DEL_COUNT, salNum);
                    if(promoStatus.equals("N"))
                        values.put(SAL_BALANCE_DEL_COUNT,0);


                if (itemId == 0) {
                    db.insert(TABLE_FOC, null, values);
                }else{
                    // Update based on DEL_ID
                    db.update(TABLE_FOC, values, DEL_ID + " = ?", new String[]{delID});

                }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateFgQty(String delID,String balQty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            int itemId = IsFocItemExits(delID, db);

            values.put(DEL_ID, delID);
            values.put(SAL_BALANCE_DEL_COUNT, balQty);


            if (itemId == 0) {
                db.insert(TABLE_FOC, null, values);
            }else{
                // Update based on DEL_ID
                db.update(TABLE_FOC, values, DEL_ID + " = ?", new String[]{delID});

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateFgQtyZQ(String delID,String balQty) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            int itemId = IsFocItemExits(delID, db);

            values.put(DEL_ID, delID);
            values.put(SEL_DEL_STATUS, "PD_FG_ZeroQty");
            values.put(SAL_BALANCE_DEL_COUNT, balQty);


            if (itemId == 0) {
                db.insert(TABLE_FOC, null, values);
            }else{
                // Update based on DEL_ID
                db.update(TABLE_FOC, values, DEL_ID + " = ?", new String[]{delID});

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateFgQtyFQ(String delID) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            int itemId = IsFocItemExits(delID, db);

            values.put(DEL_ID, delID);
            values.put(SEL_DEL_STATUS, "PD_FG_FullQty");



            if (itemId == 0) {
                db.insert(TABLE_FOC, null, values);
            }else{
                // Update based on DEL_ID
                db.update(TABLE_FOC, values, DEL_ID + " = ?", new String[]{delID});

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateFgQtyPD(String delID,String balQty,String reCalcFG) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            int itemId = IsFocItemExits(delID, db);

            values.put(DEL_ID, delID);
            values.put(SAL_BALANCE_DEL_COUNT, balQty);
            values.put(SAL_FG_PD_DEL_COUNT, reCalcFG);


            if (itemId == 0) {
                db.insert(TABLE_FOC, null, values);
            }else{
                // Update based on DEL_ID
                db.update(TABLE_FOC, values, DEL_ID + " = ?", new String[]{delID});

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int IsFocItemExits(String itmId , SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_FOC + " WHERE " + DEL_ID + " = ?" ;
                //" AND " + CUSTOMER_CODE + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(DEL_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
//

    public static ArrayList<SalesHeaderDataModel> getNotUploadData(String salNum) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_FOC + " WHERE " + SAL_FG_PD_DEL_COUNT + " = ?" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salNum});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setSal_PromoStatus(cursor.getString(cursor.getColumnIndex(SEL_PROMO_STATUS)));
                data.setSal_DelStatus(cursor.getString(cursor.getColumnIndex(SEL_DEL_STATUS)));
                data.setSal_BalanceDelCount(cursor.getString(cursor.getColumnIndex(SAL_BALANCE_DEL_COUNT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
