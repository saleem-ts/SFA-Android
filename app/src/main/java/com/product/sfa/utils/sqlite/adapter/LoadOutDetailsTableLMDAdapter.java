package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInDetailsDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;


import java.util.ArrayList;

public class LoadOutDetailsTableLMDAdapter {
    private static final String TAG = "DBLoadDetailsAdapters";

    //Table Name
    private static final String TABLE_LOADOUT_DETAILS = "tb_LoadOut_Details";

    //Columns
    private static final String ID = "id";
    private static final String LOADOUT_HEADER_ID = "loadout_header_id";
    private static final String ITM_ID = "itm_id";
    private static final String DEL_HI_QTY = "del_hi_qty";
    private static final String DEL_LO_QTY = "del_lo_qty";
    private static final String DEL_HI_UOM = "del_hi_uom";
    private static final String DEL_LO_UOM = "del_lo_uom";
    private static final String ADJ_HI_QTY = "adj_hi_qty";
    private static final String ADJ_LO_QTY = "adj_lo_qty";
    private static final String ADJ_HI_UOM = "adj_hi_uom";
    private static final String ADJ_LO_UOM = "adj_lo_uom";
    private static final String LOADOUT_HI_QTY = "loadout_hi_qty";
    private static final String LOADOUT_LO_QTY = "loadout_lo_qty";
    private static final String LOADOUT_HI_UOM = "loadout_hi_uom";
    private static final String LOADOUT_LO_UOM = "loadout_lo_uom";
    private static final String EXCESS_QTY = "excess_Qty";
    private static final String CAT_ID = "cat_Id";
    private static final String SUBCAT_ID = "subcat_Id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_LOADOUT_DETAILS_TABLE = "CREATE TABLE " + TABLE_LOADOUT_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LOADOUT_HEADER_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + DEL_HI_QTY + " TEXT,"
            + DEL_LO_QTY + " TEXT,"
            + DEL_HI_UOM + " TEXT,"
            + DEL_LO_UOM + " TEXT,"
            + ADJ_HI_QTY + " TEXT,"
            + ADJ_LO_QTY + " TEXT,"
            + ADJ_HI_UOM + " TEXT,"
            + ADJ_LO_UOM+ " TEXT,"
            + LOADOUT_HI_QTY + " TEXT,"
            + LOADOUT_LO_QTY + " TEXT,"
            + LOADOUT_HI_UOM + " TEXT,"
            + LOADOUT_LO_UOM + " TEXT,"
            + EXCESS_QTY + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUBCAT_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_LOADOUT_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOADOUT_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOADOUT_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LOADOUT_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOADOUT_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertAllLoadOutItemDetails(ArrayList<LoadInDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(LOADOUT_HEADER_ID, model.get(i).getLoadOut_header_id());
                values.put(ITM_ID, model.get(i).getItemId());
                values.put(DEL_HI_QTY, model.get(i).getDel_hi_qty());
                values.put(DEL_LO_QTY, model.get(i).getDel_lo_qty());
                values.put(DEL_HI_UOM, model.get(i).getDel_hi_uom());
                values.put(DEL_LO_UOM, model.get(i).getDel_lo_uom());
                values.put(ADJ_HI_QTY, model.get(i).getAdj_hi_qty());
                values.put(ADJ_LO_QTY, model.get(i).getAdj_lo_qty());
                values.put(ADJ_HI_UOM, model.get(i).getAdj_hi_uom());
                values.put(ADJ_LO_UOM, model.get(i).getAdj_lo_uom());
                values.put(LOADOUT_HI_QTY, model.get(i).getLoadOut_hi_qty());
                values.put(LOADOUT_LO_QTY, model.get(i).getLoadOut_lo_qty());
                values.put(LOADOUT_HI_UOM, model.get(i).getLoadOut_hi_uom());
                values.put(LOADOUT_LO_UOM, model.get(i).getLoadOut_lo_uom());
                values.put(EXCESS_QTY, model.get(i).getExcessQty());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_LOADOUT_DETAILS, null, values);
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

    public static ArrayList<LoadInDetailsDataModel> getAllLoadDetails(String headerID) {
        ArrayList<LoadInDetailsDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOADOUT_DETAILS +  " WHERE " + LOADOUT_HEADER_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadInDetailsDataModel data = new LoadInDetailsDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setDel_hi_uom(cursor.getString(cursor.getColumnIndex(DEL_HI_UOM)));
                data.setDel_hi_qty(cursor.getString(cursor.getColumnIndex(DEL_HI_QTY)));
                data.setDel_lo_uom(cursor.getString(cursor.getColumnIndex(DEL_LO_UOM)));
                data.setDel_lo_qty(cursor.getString(cursor.getColumnIndex(DEL_LO_QTY)));
                data.setAdj_lo_uom(cursor.getString(cursor.getColumnIndex(ADJ_LO_UOM)));
                data.setAdj_hi_uom(cursor.getString(cursor.getColumnIndex(ADJ_HI_UOM)));
                data.setAdj_hi_qty(cursor.getString(cursor.getColumnIndex(ADJ_HI_QTY)));
                data.setAdj_lo_qty(cursor.getString(cursor.getColumnIndex(ADJ_LO_QTY)));
                data.setLoadOut_hi_uom(cursor.getString(cursor.getColumnIndex(LOADOUT_HI_UOM)));
                data.setLoadOut_hi_qty(cursor.getString(cursor.getColumnIndex(LOADOUT_HI_QTY)));
                data.setLoadOut_lo_uom(cursor.getString(cursor.getColumnIndex(LOADOUT_LO_UOM)));
                data.setLoadOut_lo_qty(cursor.getString(cursor.getColumnIndex(LOADOUT_LO_QTY)));
                data.setExcessQty(cursor.getString(cursor.getColumnIndex(EXCESS_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
