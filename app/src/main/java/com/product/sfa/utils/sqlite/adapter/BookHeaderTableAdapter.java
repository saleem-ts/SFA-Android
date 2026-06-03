package com.product.sfa.utils.sqlite.adapter;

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


public class BookHeaderTableAdapter {

    private static final String TAG = "DBBookHeaderTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_DETAILS = "tb_Book_Header";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";//cupon header
    private static final String CPB_CPM_ID = "cpb_cpm_ID";  //coupon id
    private static final String CPB_CPD_ID = "cpb_cpd_ID";  //detail  id
    private static final String BOOK_COUNT = "book_count";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPH_ID + " TEXT,"
            + CPB_CPD_ID + " TEXT,"
            + CPB_CPM_ID + " TEXT,"
            + BOOK_COUNT + " INTEGER"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOK_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BOOK_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BOOK_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BOOK_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int IsStockItemExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " WHERE " + CPH_ID + " = ?";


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

    public static int insertAllSerial(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                String sqlqry="delete from "+ TABLE_BOOK_DETAILS +" where cpb_cph_ID = " + model.get(i).getCpb_Cph_ID() + " and " +
                        " cpb_cpd_ID = " + model.get(i).getCpb_Cpd_ID() + " and cpb_cpm_ID = " + model.get(i).getCpb_Cpm_ID() + "";
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where cph_ID = " + model.get(i).getCpb_Cph_ID() + " and " +
                        " cpb_cpd_ID = " + model.get(i).getCpb_Cpd_ID() + " and cpb_cpm_ID = " + model.get(i).getCpb_Cpm_ID() + "");
                //int itmid = IsStockItemExits(model.get(i).getCpb_Cph_ID(), db);

               // if (itmid == 0) {
                    values.put(CPH_ID, model.get(i).getCpb_Cph_ID());
                    values.put(CPB_CPD_ID, model.get(i).getCpb_Cpd_ID());
                    values.put(CPB_CPM_ID, model.get(i).getCpb_Cpm_ID());
                    values.put(BOOK_COUNT, 1);
                    insertNo = (int) db.insert(TABLE_BOOK_DETAILS, null, values);
                //}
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



}
