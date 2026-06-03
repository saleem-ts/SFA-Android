package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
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

public class InvReconfirmationNewItemAdapter {private static final String TAG = "DBTransOutDAdapters";

    //Table Name
    private static final String TABLE_INVRECONFIRMATION_NEW_ITEM = "tb_InvReconfirmation_new_item";

    //Columns
    private static final String ID = "id";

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
    private static final String SPEC = "spec";
    private static final String NEWLY_ADDED = "newlyAdded";
    private static final String EXCESS_SHORTAGE = "excess_Shortage";
    private static final String CREATED_DATE = "created_date";
    private static  final String WEIGHING_ITEM = "weighing_item";


    //Create table query
    private static final String CREATE_INVRECONFIRMATION_DETAILS_TABLE = "CREATE TABLE " + TABLE_INVRECONFIRMATION_NEW_ITEM
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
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
            + SPEC + " TEXT,"
            + NEWLY_ADDED + " TEXT,"
            + EXCESS_SHORTAGE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVRECONFIRMATION_NEW_ITEM);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVRECONFIRMATION_NEW_ITEM + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVRECONFIRMATION_NEW_ITEM);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVRECONFIRMATION_NEW_ITEM,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteStockItemsData(SQLiteDatabase db){


            db.delete(TABLE_INVRECONFIRMATION_NEW_ITEM,null,null);


    }



    public static int insertAllDetailsData(String prd_ID,String catId,String SubCatId,String Excess,String newlyAdded,String CurrStkHUomQty,String CurrStkHUom,String CurrStkLUomQty,String CurrStkLUom,String Spec,String weighingItem) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

                ContentValues values = new ContentValues();
                values.put(ITM_ID, prd_ID);
                values.put(CAT_ID, catId);
                values.put(SUBCAT_ID, SubCatId);
                values.put(CURR_LO_QTY, CurrStkLUomQty);
                values.put(CURR_HI_QTY, CurrStkHUomQty);
                values.put(CURR_HI_UOM, CurrStkHUom);
                values.put(CURR_LO_UOM, CurrStkLUom);
                values.put(SPEC,Spec);

                values.put(PHY_HI_QTY, "0");
                values.put(PHY_HI_UOM, "0");
                values.put(PHY_LO_QTY, "0");
                values.put(PHY_LO_UOM, "0");

                values.put(DESC_HI_QTY, "0");
                values.put(DESC_HI_UOM, "0");
                values.put(DESC_LO_UOM, "0");
                values.put(DESC_LO_QTY, "0");
//                values.put(TRANS_OUT_QTY, "0");
//                values.put(PHY_QTY, "0");
                values.put(EXCESS_SHORTAGE,Excess);
                values.put(NEWLY_ADDED,newlyAdded);
                values.put(WEIGHING_ITEM,weighingItem);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_INVRECONFIRMATION_NEW_ITEM, null, values);
            //}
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
    public static ArrayList<InvReconfirmDataModel> getAllInvReconfirmationDetails( ) {
        ArrayList<InvReconfirmDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT inv.*,i.prd_code,i.prd_name,i.prd_NameArabic FROM " + TABLE_INVRECONFIRMATION_NEW_ITEM +  " inv  inner join tb_Route_Items i on i.prd_id=inv.itm_id" ;
        String selectQuery = "SELECT inv.*, i.prd_code, i.prd_name, i.prd_NameArabic " +
                "FROM " + TABLE_INVRECONFIRMATION_NEW_ITEM + " inv " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = inv.itm_id " +
                "WHERE inv.CURR_HI_QTY > 0 OR inv.CURR_LO_QTY > 0 OR inv.PHY_HI_QTY > 0 OR inv.PHY_LO_QTY > 0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                InvReconfirmDataModel data = new InvReconfirmDataModel();
                data.setItmId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));

                data.setCurrStkHUom(cursor.getString(cursor.getColumnIndex(CURR_HI_UOM)));
                data.setCurrStkLUom(cursor.getString(cursor.getColumnIndex(CURR_LO_UOM)));
                data.setCurrStkHUomQty(cursor.getString(cursor.getColumnIndex(CURR_HI_QTY)));
                data.setCurrStkLUomQty(cursor.getString(cursor.getColumnIndex(CURR_LO_QTY)));

                data.setPhyHQty(cursor.getString(cursor.getColumnIndex(PHY_HI_QTY)));
                data.setPhyHUom(cursor.getString(cursor.getColumnIndex(PHY_HI_UOM)));
                data.setPhyLQty(cursor.getString(cursor.getColumnIndex(PHY_LO_QTY)));
                data.setPhyLUom(cursor.getString(cursor.getColumnIndex(PHY_LO_UOM)));

                data.setDescHQty(cursor.getString(cursor.getColumnIndex(DESC_HI_QTY)));
                data.setDescHUom(cursor.getString(cursor.getColumnIndex(DESC_HI_UOM)));
                data.setDescLQty(cursor.getString(cursor.getColumnIndex(DESC_LO_QTY)));
                data.setDescLUom(cursor.getString(cursor.getColumnIndex(DESC_LO_UOM)));
                data.setNewlyAdded(cursor.getString(cursor.getColumnIndex(NEWLY_ADDED)));
                data.setExcessOrShortage(cursor.getString(cursor.getColumnIndex(EXCESS_SHORTAGE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void updateQtyByReconfirmatn(String itm_id,String phyHUom, String phyLUom, String phyHQty, String phyLQty, String descHUom, String descLUom, String descHQty, String descLQty, String catId, String SubCatId,String spec,String excess){
        int insertNo =0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            int num = IsNumberExits(itm_id, db);

            if(num == 0) {
                ContentValues values = new ContentValues();
                values.put(ITM_ID, itm_id);
                values.put(CAT_ID, catId);
                values.put(SUBCAT_ID, SubCatId);
                values.put(CURR_LO_QTY, "0");
                values.put(CURR_HI_QTY, "0");
                values.put(CURR_HI_UOM, "0");
                values.put(CURR_LO_UOM, "0");
                values.put(SPEC, spec);


                values.put(PHY_HI_QTY, phyHQty);
                values.put(PHY_HI_UOM, phyHUom);
                values.put(PHY_LO_QTY, phyLQty);
                values.put(PHY_LO_UOM, phyLUom);

                values.put(DESC_HI_QTY, descHQty);
                values.put(DESC_HI_UOM, descHUom);
                values.put(DESC_LO_UOM, descLUom);
                values.put(DESC_LO_QTY, descLQty);
                values.put(EXCESS_SHORTAGE,"E");
                values.put(NEWLY_ADDED,"N");
//                values.put(TRANS_OUT_QTY,"0");
//                values.put(PHY_QTY,"0");
                insertNo = (int) db.insert( TABLE_INVRECONFIRMATION_NEW_ITEM , null, values);
            }else {
                ContentValues values = new ContentValues();

                values.put(PHY_HI_QTY, phyHQty);
                values.put(PHY_HI_UOM, phyHUom);
                values.put(PHY_LO_QTY, phyLQty);
                values.put(PHY_LO_UOM, phyLUom);

                values.put(DESC_HI_QTY, descHQty);
                values.put(DESC_HI_UOM, descHUom);
                values.put(DESC_LO_UOM, descLUom);
                values.put(DESC_LO_QTY, descLQty);
                values.put(EXCESS_SHORTAGE,excess);
//                values.put(TRANS_OUT_QTY,transOutQty);
//                values.put(PHY_QTY,phyQty);

                db.update(TABLE_INVRECONFIRMATION_NEW_ITEM, values, ITM_ID + " = ? ", new String[]{itm_id});

            //    db.execSQL("UPDATE " + TABLE_INVRECONFIRMATION_NEW_ITEM + " SET PHY_HI_QTY = " + phyHQty + " AND PHY_LO_QTY = " + phyLQty + " AND PHY_HI_UOM = " + phyHUom + " AND PHY_LO_UOM = " + phyLUom + " AND DESC_HI_QTY = " + descHQty + " AND DESC_LO_QTY = " + descLQty + " AND DESC_HI_UOM = " + descHUom + " AND DESC_LO_UOM = " + descLUom + "   WHERE ITM_ID = '" + itm_id + "'");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateQtyByReconfirmatnDb(String itm_id,String phyHUom, String phyLUom, String phyHQty, String phyLQty, String descHUom, String descLUom, String descHQty, String descLQty, String catId, String SubCatId,String spec,String excess,String weighingItem){
        int insertNo =0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            int num = IsNumberExits(itm_id, db);

            if(num == 0) {
                ContentValues values = new ContentValues();
                values.put(ITM_ID, itm_id);
                values.put(CAT_ID, catId);
                values.put(SUBCAT_ID, SubCatId);
                values.put(CURR_LO_QTY, "0");
                values.put(CURR_HI_QTY, "0");
                values.put(CURR_HI_UOM, "0");
                values.put(CURR_LO_UOM, "0");
                values.put(SPEC, spec);


                values.put(PHY_HI_QTY, phyHQty);
                values.put(PHY_HI_UOM, phyHUom);
                values.put(PHY_LO_QTY, phyLQty);
                values.put(PHY_LO_UOM, phyLUom);

                values.put(DESC_HI_QTY, descHQty);
                values.put(DESC_HI_UOM, descHUom);
                values.put(DESC_LO_UOM, descLUom);
                values.put(DESC_LO_QTY, descLQty);
                values.put(EXCESS_SHORTAGE,"E");
                values.put(NEWLY_ADDED,"N");
                values.put(WEIGHING_ITEM,weighingItem);

                insertNo = (int) db.insert( TABLE_INVRECONFIRMATION_NEW_ITEM , null, values);
            }else {
                ContentValues values = new ContentValues();

                values.put(PHY_HI_QTY, phyHQty);
                values.put(PHY_HI_UOM, phyHUom);
                values.put(PHY_LO_QTY, phyLQty);
                values.put(PHY_LO_UOM, phyLUom);

                values.put(DESC_HI_QTY, descHQty);
                values.put(DESC_HI_UOM, descHUom);
                values.put(DESC_LO_UOM, descLUom);
                values.put(DESC_LO_QTY, descLQty);
                values.put(EXCESS_SHORTAGE,excess);
                values.put(WEIGHING_ITEM,weighingItem);

                db.update(TABLE_INVRECONFIRMATION_NEW_ITEM, values, ITM_ID + " = ? ", new String[]{itm_id});

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int IsNumberExits(String itmId,  SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_INVRECONFIRMATION_NEW_ITEM + " WHERE " + ITM_ID + " = ?" ;

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }


}
