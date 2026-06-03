package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CouponCollectionHeaderModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;

import java.util.ArrayList;


public class CouponCollectionHeaderTableAdapter {

    private static final String TAG = "DBCouponCollectionHeaderAdapters";

    //Table Name
    private static final String TABLE_COUPON_COLLECTION_HEADER = "tb_Coupon_Collection_Header";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";
    private static final String CPH_NUMBER = "cph_Number";
    private static final String CPH_ROT_ID = "cph_rot_ID";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COUPON_COLLECTION_HEADER_TABLE = "CREATE TABLE " + TABLE_COUPON_COLLECTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPH_ID + " TEXT,"
            + CPH_NUMBER + " TEXT,"
            + CPH_ROT_ID + " TEXT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + STATUS + " TEXT"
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
        db.execSQL(CREATE_COUPON_COLLECTION_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_COLLECTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_COLLECTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COUPON_COLLECTION_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_COLLECTION_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllCouponCollectionHeaderDetails(ArrayList<CouponCollectionHeaderModel> headerModelList) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < headerModelList.size(); i++) {
                ContentValues values = new ContentValues();

//                int cphid = IsCouponHeaderExits(headerModelList.get(i).getCph_ID(),db);
//                if (cphid == 0) {
                    values.put(CPH_ID, headerModelList.get(i).getCph_ID());
                    values.put(CPH_NUMBER, headerModelList.get(i).getCph_Number());
                    values.put(CPH_ROT_ID, headerModelList.get(i).getCph_rot_ID());
                    values.put(DATE, headerModelList.get(i).getDate());
                    values.put(TIME, headerModelList.get(i).getTime());
                    values.put(STATUS, headerModelList.get(i).getStatus());


                    insertNo = (int) db.insert(TABLE_COUPON_COLLECTION_HEADER, null, values);
//                }else{
//                    String status = headerModelList.get(i).getStatus();
//                    db.execSQL("UPDATE " + TABLE_COUPON_COLLECTION_HEADER + " SET STATUS = " + status + "  WHERE CPH_ID = '" + headerModelList.get(i).getCph_ID() + "'");
//                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int IsCouponHeaderExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_HEADER+ " WHERE " + CPH_ID + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CPH_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static ArrayList<CouponCollectionDataModel> getAllCouponCollectionHeaderData() {

        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_HEADER + " ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
                data.setCph_Number(cursor.getString(cursor.getColumnIndex(CPH_NUMBER)));
                data.setCph_rot_ID(cursor.getString(cursor.getColumnIndex(CPH_ROT_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int IsCouponAlreadyAdded(String lihID) {

        int isCouponExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_HEADER + " WHERE " + CPH_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{lihID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCouponExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CPH_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCouponExits;
    }

    public static int IsCouponExits(String lihID) {

        int isCouponExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_HEADER + " WHERE " + CPH_ID + " = ? and " + STATUS + " = ?";
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{lihID,"LD"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCouponExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CPH_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        return isCouponExits;
    }

    // insertion after clearing app data and manual download
    public static int insertCouponCollectionHeader(ArrayList<CouponCollectionDataModel> headerModelList) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < headerModelList.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(CPH_ID, headerModelList.get(i).getCph_ID());
                values.put(CPH_NUMBER, headerModelList.get(i).getCph_Number());
                values.put(CPH_ROT_ID, headerModelList.get(i).getCph_rot_ID());
                values.put(DATE, headerModelList.get(i).getDate());
                values.put(TIME, headerModelList.get(i).getTime());
                values.put(STATUS, headerModelList.get(i).getStatus());

                insertNo = (int) db.insert(TABLE_COUPON_COLLECTION_HEADER, null, values);

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

}
