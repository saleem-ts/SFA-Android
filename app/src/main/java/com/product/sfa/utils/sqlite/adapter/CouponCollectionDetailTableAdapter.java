package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CouponCollectionDetailModel;
import com.product.sfa.utils.sqlite.model.CouponCollectionHeaderModel;

import java.util.ArrayList;


public class CouponCollectionDetailTableAdapter {

    private static final String TAG = "DBCouponCollectionDetailAdapters";

    //Table Name
    private static final String TABLE_COUPON_COLLECTION_DETAIL = "tb_Coupon_Collection_Detail";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";
    private static final String CPD_ID = "cpd_ID";
    private static final String CPD_CPH_ID = "cpd_cph_ID";
    private static final String CPD_CPM_ID = "cpd_cpm_ID";
    private static final String CPM_CODE = "cpm_Code";
    private static final String CPM_NAME = "cpm_Name";
    private static final String CPD_HIGHERQTY = "cpd_HigherQty";
    private static final String CPD_ADJHIGHERQTY = "cpd_AdjHigherQty";
    private static final String CPD_FINALHIGHERQTY = "cpd_FinalHigherQty";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COUPON_COLLECTION_DETAIL_TABLE = "CREATE TABLE " + TABLE_COUPON_COLLECTION_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPH_ID + " TEXT,"
            + CPD_ID + " TEXT,"
            + CPD_CPH_ID + " TEXT,"
            + CPD_CPM_ID + " TEXT,"
            + CPM_CODE + " TEXT,"
            + CPM_NAME + " TEXT,"
            + CPD_HIGHERQTY + " TEXT,"
            + CPD_ADJHIGHERQTY + " TEXT,"
            + CPD_FINALHIGHERQTY + " TEXT,"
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
        db.execSQL(CREATE_COUPON_COLLECTION_DETAIL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_COLLECTION_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_COLLECTION_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COUPON_COLLECTION_DETAIL);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_COLLECTION_DETAIL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllCouponCollectionDetails(ArrayList<CouponCollectionDetailModel> detailModelList) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < detailModelList.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CPH_ID, detailModelList.get(i).getCph_ID());
                values.put(CPD_ID, detailModelList.get(i).getCpd_ID());
                values.put(CPD_CPH_ID, detailModelList.get(i).getCpd_Cph_ID());
                values.put(CPD_CPM_ID, detailModelList.get(i).getCpd_Cpm_ID());
                values.put(CPM_CODE, detailModelList.get(i).getCpm_Code());
                values.put(CPM_NAME, detailModelList.get(i).getCpm_Name());
                values.put(CPD_HIGHERQTY, detailModelList.get(i).getCpd_HigherQty());
                values.put(CPD_ADJHIGHERQTY, detailModelList.get(i).getCpd_AdjHigherQty());
                values.put(CPD_FINALHIGHERQTY, detailModelList.get(i).getCpd_FinalHigherQty());
                values.put(STATUS, detailModelList.get(i).getStatus());


                insertNo = (int) db.insert(TABLE_COUPON_COLLECTION_DETAIL, null, values);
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
    public static ArrayList<CouponCollectionDataModel> getAllCouponCollectionDetailData() {

        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_DETAIL + " ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
                data.setCpd_ID(cursor.getString(cursor.getColumnIndex(CPD_ID)));
                data.setCpd_Cph_ID(cursor.getString(cursor.getColumnIndex(CPD_CPH_ID)));
                data.setCpd_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPD_CPM_ID)));
                data.setCpm_Code(cursor.getString(cursor.getColumnIndex(CPM_CODE)));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex(CPM_NAME)));
                data.setCpd_HigherQty(cursor.getString(cursor.getColumnIndex(CPD_HIGHERQTY)));
                data.setCpd_AdjHigherQty(cursor.getString(cursor.getColumnIndex(CPD_ADJHIGHERQTY)));
                data.setCpd_FinalHigherQty(cursor.getString(cursor.getColumnIndex(CPD_FINALHIGHERQTY)));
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
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_DETAIL + " WHERE " + CPH_ID + " = ? ";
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
        String selectQuery = "SELECT * FROM " + TABLE_COUPON_COLLECTION_DETAIL + " WHERE " + CPH_ID + " = ? and " + STATUS + " = ?";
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
    // insertion after clearing app cache and manual download

    public static int insertCouponCollectionDetails(ArrayList<CouponCollectionDataModel> detailModelList) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < detailModelList.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CPH_ID, detailModelList.get(i).getCph_ID());
                values.put(CPD_ID, detailModelList.get(i).getCpd_ID());
                values.put(CPD_CPH_ID, detailModelList.get(i).getCpd_Cph_ID());
                values.put(CPD_CPM_ID, detailModelList.get(i).getCpd_Cpm_ID());
                values.put(CPM_CODE, detailModelList.get(i).getCpm_Code());
                values.put(CPM_NAME, detailModelList.get(i).getCpm_Name());
                values.put(CPD_HIGHERQTY, detailModelList.get(i).getCpd_HigherQty());
                values.put(CPD_ADJHIGHERQTY, detailModelList.get(i).getCpd_AdjHigherQty());
                values.put(CPD_FINALHIGHERQTY, detailModelList.get(i).getCpd_FinalHigherQty());
                values.put(STATUS, detailModelList.get(i).getStatus());

                insertNo = (int) db.insert(TABLE_COUPON_COLLECTION_DETAIL, null, values);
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
