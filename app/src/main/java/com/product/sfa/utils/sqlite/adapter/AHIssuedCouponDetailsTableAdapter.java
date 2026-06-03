package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class AHIssuedCouponDetailsTableAdapter {
    private static final String TAG = "DBBookLoadinDetailsTableAdapters";

    //Table Name
    private static final String TABLE_AH_ISSUED_COUPON_DETAILS = "tb_AH_Issued_Coupon_Details";
    //Columns
    private static final String ID = "id";
    private static final String CID_CIH_ID = "cid_cih_ID";
    private static final String CPM_CODE = "cpm_code";
    private static final String CPB_BOOKNUMBER = "cpb_BookNumber";
    private static final String CPM_NO_OF_LEAF = "cpm_NoOfLeaf";



    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_AH_ISSUED_COUPON_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CID_CIH_ID + " TEXT,"
            + CPM_CODE + " TEXT,"
            + CPB_BOOKNUMBER + " TEXT,"
            + CPM_NO_OF_LEAF + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AH_ISSUED_COUPON_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AH_ISSUED_COUPON_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AH_ISSUED_COUPON_DETAILS);
    }
    public static void deleteStockItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AH_ISSUED_COUPON_DETAILS, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertBookDetails(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                String sql = "DELETE FROM " + TABLE_AH_ISSUED_COUPON_DETAILS + " WHERE cid_cih_ID = ? AND cpb_BookNumber = ? AND cpm_code = ?";
                db.execSQL(sql, new Object[]{model.get(i).getCpb_Cph_ID(), model.get(i).getCpb_BookNumber(), model.get(i).getCpm_Code()});

                values.put(CID_CIH_ID, model.get(i).getCpb_Cph_ID());
                values.put(CPB_BOOKNUMBER, model.get(i).getCpb_BookNumber());
                values.put(CPM_CODE, model.get(i).getCpm_Code());
                values.put(CPM_NO_OF_LEAF, model.get(i).getCpm_NoOfLeaf());

                insertNo = (int) db.insert(TABLE_AH_ISSUED_COUPON_DETAILS, null, values);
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

    @SuppressLint("Range")
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByID(String cpdId,String cpmCode) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_AH_ISSUED_COUPON_DETAILS + " Where  cid_cih_ID="+cpdId+" and cpm_code="+cpmCode ;
        String selectQuery = "SELECT * FROM " + TABLE_AH_ISSUED_COUPON_DETAILS +" WHERE " + CID_CIH_ID  + " = ? and " + CPM_CODE + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpdId,cpmCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
//                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));  //bookid
//                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));   //coupid
//                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CPB_CPD_ID))); //detail id
                data.setCpm_NoOfLeaf(cursor.getString(cursor.getColumnIndex(CPM_NO_OF_LEAF)));
                data.setCpm_Code(cursor.getString(cursor.getColumnIndex(CPM_CODE)));
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CID_CIH_ID)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
