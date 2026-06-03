package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvReconfirmationDetailTableAdapter {
    private static final String TAG = "DBTransOutDAdapters";

    //Table Name
    private static final String TABLE_INVRECONFIRMATION_DETAILS = "tb_InvReconfirmation_Details";

    //Columns
    private static final String ID = "id";
    private static final String INVR_HEADER_ID = "invr_header_id";
    private static final String ITM_ID = "itm_id";
    private static final String CURR_HI_QTY = "curr_hi_qty";
    private static final String CURR_LO_QTY = "curr_lo_qty";
    private static final String CURR_HI_UOM = "curr_hi_uom";
    private static final String CURR_LO_UOM = "curr_lo_uom";
    private static final String PHY_HI_QTY = "phy_hi_qty";
    private static final String PHY_LO_QTY = "phy_lo_qty";
    private static final String PHY_HI_UOM = "phy_hi_uom";
    private static final String PHY_LO_UOM = "phy_lo_uom";
    private static final String DESC_HI_QTY = "desc_hi_qty";
    private static final String DESC_LO_QTY = "desc_lo_qty";
    private static final String DESC_HI_UOM = "desc_hi_uom";
    private static final String DESC_LO_UOM = "desc_lo_uom";
    private static final String CAT_ID = "cat_Id";
    private static final String SUBCAT_ID = "subcat_Id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String EXCESS_OR_SHORTAGE = "excessOrShortage";
    private static final String NEWLY_ADDED = "newlyAdded";
    private static final String TOTAL_EXC_SHR = "total_exc_shr";
    private static final String WEIGHING_ITEM = "weighing_item";

    private static final String CREATED_DATE = "created_date";


    //Create table query
    private static final String CREATE_INVRECONFIRMATION_DETAILS_TABLE = "CREATE TABLE " + TABLE_INVRECONFIRMATION_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + INVR_HEADER_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + CURR_HI_QTY + " TEXT,"
            + CURR_LO_QTY + " TEXT,"
            + CURR_HI_UOM + " TEXT,"
            + CURR_LO_UOM + " TEXT,"
            + PHY_HI_QTY + " TEXT,"
            + PHY_LO_QTY + " TEXT,"
            + PHY_HI_UOM + " TEXT,"
            + PHY_LO_UOM + " TEXT,"
            + DESC_HI_QTY + " TEXT,"
            + DESC_LO_QTY + " TEXT,"
            + DESC_HI_UOM + " TEXT,"
            + DESC_LO_UOM + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUBCAT_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + EXCESS_OR_SHORTAGE + " TEXT,"
            + NEWLY_ADDED + " TEXT,"
            + TOTAL_EXC_SHR + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + CREATED_DATE + " TEXT"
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
        db.execSQL(CREATE_INVRECONFIRMATION_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVRECONFIRMATION_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVRECONFIRMATION_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVRECONFIRMATION_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVRECONFIRMATION_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertAllDetailsData(ArrayList<InvReconfirmDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(INVR_HEADER_ID, model.get(i).getTrnOut_header_id());
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(PHY_HI_QTY, model.get(i).getPhyHQty());
                values.put(PHY_LO_QTY, model.get(i).getPhyLQty());
                values.put(PHY_HI_UOM, model.get(i).getPhyHUom());
                values.put(PHY_LO_UOM, model.get(i).getPhyLUom());
                values.put(DESC_HI_QTY, model.get(i).getDescHQty());
                values.put(DESC_LO_QTY, model.get(i).getDescLQty());
                values.put(DESC_HI_UOM, model.get(i).getDescHUom());
                values.put(DESC_LO_UOM, model.get(i).getDescLUom());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, model.get(i).getTransferCode());
                values.put(NEWLY_ADDED, model.get(i).getNewlyAdded());
                values.put(TOTAL_EXC_SHR, model.get(i).getTotalDesc());
                values.put(EXCESS_OR_SHORTAGE, model.get(i).getExcessOrShortage());
                values.put(WEIGHING_ITEM,model.get(i).getWeighing_item());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_INVRECONFIRMATION_DETAILS, null, values);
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
    public static int insertAllDetailsData(SQLiteDatabase db,ArrayList<InvReconfirmDataModel> model) {
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(INVR_HEADER_ID, model.get(i).getTrnOut_header_id());
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(PHY_HI_QTY, model.get(i).getPhyHQty());
                values.put(PHY_LO_QTY, model.get(i).getPhyLQty());
                values.put(PHY_HI_UOM, model.get(i).getPhyHUom());
                values.put(PHY_LO_UOM, model.get(i).getPhyLUom());
                values.put(DESC_HI_QTY, model.get(i).getDescHQty());
                values.put(DESC_LO_QTY, model.get(i).getDescLQty());
                values.put(DESC_HI_UOM, model.get(i).getDescHUom());
                values.put(DESC_LO_UOM, model.get(i).getDescLUom());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, model.get(i).getTransferCode());
                values.put(NEWLY_ADDED, model.get(i).getNewlyAdded());
                values.put(TOTAL_EXC_SHR, model.get(i).getTotalDesc());
                values.put(EXCESS_OR_SHORTAGE, model.get(i).getExcessOrShortage());
                values.put(WEIGHING_ITEM,model.get(i).getWeighing_item());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_INVRECONFIRMATION_DETAILS, null, values);
            }

        return insertNo;
    }

    public static ArrayList<InvReconfirmDataModel> getAllInvReconfirmationDetails(String headerID) {
        ArrayList<InvReconfirmDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVRECONFIRMATION_DETAILS +  " WHERE " + INVR_HEADER_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InvReconfirmDataModel data = new InvReconfirmDataModel();
                data.setItmId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCurrStkHUomQty(cursor.getString(cursor.getColumnIndex(CURR_HI_QTY)));
                data.setCurrStkHUom(cursor.getString(cursor.getColumnIndex(CURR_HI_UOM)));
                data.setCurrStkLUomQty(cursor.getString(cursor.getColumnIndex(CURR_LO_QTY)));
                data.setCurrStkLUom(cursor.getString(cursor.getColumnIndex(CURR_LO_UOM)));
                data.setPhyHQty(cursor.getString(cursor.getColumnIndex(PHY_HI_QTY)));
                data.setPhyHUom(cursor.getString(cursor.getColumnIndex(PHY_HI_UOM)));
                data.setPhyLQty(cursor.getString(cursor.getColumnIndex(PHY_LO_QTY)));
                data.setPhyLUom(cursor.getString(cursor.getColumnIndex(PHY_LO_UOM)));
                data.setDescHQty(cursor.getString(cursor.getColumnIndex(DESC_HI_QTY)));
                data.setDescHUom(cursor.getString(cursor.getColumnIndex(DESC_HI_UOM)));
                data.setDescLQty(cursor.getString(cursor.getColumnIndex(DESC_LO_QTY)));
                data.setDescLUom(cursor.getString(cursor.getColumnIndex(DESC_LO_UOM)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));
                data.setNewlyAdded(cursor.getString(cursor.getColumnIndex(NEWLY_ADDED)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
