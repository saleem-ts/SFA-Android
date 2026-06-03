package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandisingothers.customerfoc.CustomerFocDatamodel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class AHFocReqPrdDetailsTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_AHFOC_REQUEST = "tb_focreq_prd_details";

    //Columns
    private static final String ID = "id";
    private static final String HEADER_ID = "header_id";
    private static final String CUS_ID = "cus_id";
    private static final String CLD_ITM_NAME = "cld_itm_id";
    private static final String ITM_CODE = "itm_code";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String L_UOM_QTY = "l_uom_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String STATUS = "status";
    private static final String CLD_ITM_NAME_AR = "cld_itm_id_ar";

    //Create table query
    private static final String CREATE_TEMP_ORDER_REQUEST = "CREATE TABLE " + TABLE_AHFOC_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADER_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + CLD_ITM_NAME + " TEXT,"
            + ITM_CODE + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + L_UOM_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + STATUS + " TEXT,"
            + CLD_ITM_NAME_AR + " TEXT"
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

        db.execSQL(CREATE_TEMP_ORDER_REQUEST);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AHFOC_REQUEST);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AHFOC_REQUEST);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AHFOC_REQUEST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllTempOrderRequest(ArrayList<CustomerFocDatamodel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                // Define header_id and item_id for the current record
                String headerId = model.get(i).getHeaderId();
                String itemId = model.get(i).getPrdCode();

                // Delete the existing record if it matches the header_id and item_id
                db.delete(TABLE_AHFOC_REQUEST, HEADER_ID + "=? AND " + ITM_CODE + "=?", new String[]{headerId, itemId});

                ContentValues values = new ContentValues();
                values.put(HEADER_ID, model.get(i).getHeaderId());
                values.put(CUS_ID, model.get(i).getCus_Id());
                values.put(CLD_ITM_NAME, model.get(i).getItm_name());
                values.put(CLD_ITM_NAME_AR, model.get(i).getItm_nameArabic());
                values.put(ITM_CODE, model.get(i).getPrdCode());
                values.put(H_UOM_QTY, model.get(i).getCaseQty());
                values.put(L_UOM_QTY, model.get(i).getPieceQty());
                values.put(H_UOM_ID, model.get(i).getSelectedHigherUom());
                values.put(L_UOM_ID, model.get(i).getSelectedLowerUom());
                values.put(STATUS, "Y");

                db.insert(TABLE_AHFOC_REQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTempOrderRequestTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AHFOC_REQUEST,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<CustomerFocDatamodel> getNewCollectionDetailsToSave(String Id) {

        ArrayList<CustomerFocDatamodel> model = new ArrayList<>();
        final SQLiteDatabase db = open();
        String selectQuery = "SELECT * FROM " + TABLE_AHFOC_REQUEST + " WHERE " + HEADER_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{Id});
        // Open database for Read / Write


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerFocDatamodel data = new CustomerFocDatamodel();
                data.setItm_name(cursor.getString(cursor.getColumnIndex(CLD_ITM_NAME)));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex(ITM_CODE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setItm_nameArabic(cursor.getString(cursor.getColumnIndex(CLD_ITM_NAME_AR)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
