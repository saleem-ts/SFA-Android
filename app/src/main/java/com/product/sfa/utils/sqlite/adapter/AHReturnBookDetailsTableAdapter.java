package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class AHReturnBookDetailsTableAdapter {
    private static final String TAG = "DBCouponReturnBookDetailsTableAdapters";

    //Table Name
    private static final String TABLE_AH_COUPON_RETURN_BOOK_DETAILS = "tb_AH_Coupon_Book_Return_Details";
    //Columns
    private static final String ID = "id";
    private static final String CRB_ID = "crb_ID";
    private static final String CRB_CRH_ID = "crb_crh_ID";
    private static final String CRB_CRD_ID = "crb_crd_ID";
    private static final String CRB_BOOK_NUMBER = "crb_BookNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CRB_ID + " TEXT,"
            + CRB_CRH_ID + " TEXT,"
            + CRB_CRD_ID + " TEXT,"
            + CRB_BOOK_NUMBER + " TEXT,"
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
        db.execSQL(CREATE_BOOK_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AH_COUPON_RETURN_BOOK_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AH_COUPON_RETURN_BOOK_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertAllSerial(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (SerialArrayList item : model) {

                db.delete(
                        TABLE_AH_COUPON_RETURN_BOOK_DETAILS,
                        "crb_crh_ID = ? AND crb_crd_ID = ? AND crb_ID = ?",
                        new String[]{item.getCrb_crh_ID(), item.getCrb_crd_ID(), item.getCrb_ID()}
                );

                ContentValues values = new ContentValues();
                values.put(CRB_ID, item.getCrb_ID());
                values.put(CRB_CRD_ID, item.getCrb_crd_ID());
                values.put(CRB_CRH_ID, item.getCrb_crh_ID());
                values.put(CRB_BOOK_NUMBER, item.getCrb_BookNumber());
                values.put(IS_CHECKED, item.getIsChecked());

                insertNo = (int) db.insert(TABLE_AH_COUPON_RETURN_BOOK_DETAILS, null, values);
                if (insertNo == -1) {
                    Log.e("DBInsert", "Insert failed for: " + values.toString());
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e("DBException", "insertAllSerial exception: " + e.getMessage(), e);
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }


//    public static ArrayList<SerialArrayList> getAllBookDetailsDataByID(String crhID) {
//
//        ArrayList<SerialArrayList> model = new ArrayList<>();
////        String selectQuery = "SELECT * FROM " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS + " Where  crb_crd_ID="+crhID+" and Is_Checked='Y'";  //and Is_Checked='Y'
//
//        final SQLiteDatabase db = open();
////        Cursor cursor = db.rawQuery(selectQuery, null);
//        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS +
//                        " WHERE crb_crd_ID=? AND Is_Checked='Y'",
//                new String[]{crhID});
//
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SerialArrayList data = new SerialArrayList();
//                data.setCrb_ID(cursor.getString(cursor.getColumnIndex(CRB_ID)));  //bookid
//                data.setCrb_crd_ID(cursor.getString(cursor.getColumnIndex(CRB_CRD_ID)));   //coupid
//                data.setCrb_crh_ID(cursor.getString(cursor.getColumnIndex(CRB_CRH_ID))); //detail id
//                data.setCrb_BookNumber(cursor.getString(cursor.getColumnIndex(CRB_BOOK_NUMBER)));
//                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
//                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
public static ArrayList<SerialArrayList> getAllBookDetailsDataByID(String crhID) {
    ArrayList<SerialArrayList> model = new ArrayList<>();

//    String query = "SELECT * FROM " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS +
//            " WHERE " + CRB_CRD_ID + " = ? AND " + IS_CHECKED + "= ? ";
    String selectQuery = "SELECT * FROM " + TABLE_AH_COUPON_RETURN_BOOK_DETAILS + " Where  crb_crd_ID="+crhID+" ";  //and Is_Checked='Y'

    final SQLiteDatabase db = open();

//    Cursor cursor = db.rawQuery(query, new String[]{crhID,"Y"});
    Cursor cursor = db.rawQuery(selectQuery, null);


    if (cursor != null ){
        cursor.moveToFirst();
        while(!cursor.isAfterLast()) {
            SerialArrayList data = new SerialArrayList();

            data.setCrb_ID(cursor.getString(cursor.getColumnIndex("crb_ID")));
            data.setCrb_crd_ID(cursor.getString(cursor.getColumnIndex("crb_crd_ID")));
            data.setCrb_crh_ID(cursor.getString(cursor.getColumnIndex("crb_crh_ID")));
            data.setCrb_BookNumber(cursor.getString(cursor.getColumnIndex("crb_BookNumber")));
            data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));

            Log.d("DB_ROW", "Book: " + data.getCrb_BookNumber());

            model.add(data);
            cursor.moveToNext();
        }

        cursor.close();
    }
    db.close();
    return model;
}

}
