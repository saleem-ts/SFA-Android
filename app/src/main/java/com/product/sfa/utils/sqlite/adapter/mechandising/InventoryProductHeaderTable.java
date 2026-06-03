package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerinventory.InventoryProductArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InventoryProductHeaderTable {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVENTORY_PRODUCT_HEADER = "tb_inventory_product_heder";

    //Columns
    private static final String ID = "id";
    private static final String LOCATION_ID = "location_id";
    private static final String PRD_ID = "prd_id";
    private static final String TOTAL_QTY = "total_qty";
    private static final String CAT_ID = "cat_id";
    private static final String SUB_ID = "sub_id";
    private static final String BRD_ID = "brd_id";
    private static final String UOM_ID = "uom_id";
    private static final String LOC_HEADER_ID = "loc_header_id";
    private static final String TRANSCTION_ID = "transaction_id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";



    //Create table query
    private static final String CREATE_INVENTORY_PRODUCT_HEADER = "CREATE TABLE " + TABLE_INVENTORY_PRODUCT_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LOCATION_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUB_ID + " TEXT,"
            + BRD_ID + " TEXT,"
            + UOM_ID + " TEXT,"
            + LOC_HEADER_ID + " TEXT,"
            + TRANSCTION_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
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

        db.execSQL(CREATE_INVENTORY_PRODUCT_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY_PRODUCT_HEADER);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVENTORY_PRODUCT_HEADER);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVENTORY_PRODUCT_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllInventoryPrdHeaderData(ArrayList<InventoryProductDataModel> model,String headerKey) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {


            for (int i = 0; i < model.size(); i++) {

//                if(Integer.parseInt(model.get(i).getCase_qty()) > 0) {
                    db.delete(TABLE_INVENTORY_PRODUCT_HEADER,PRD_ID + " = ? " + "AND " + UOM_ID + " = ? " + "AND " + LOC_HEADER_ID + " = ? ",
                            new String[]{model.get(i).getPrd_id(),model.get(i).getUomId(),headerKey});
//                }
                if (!((model.get(i).getCase_qty().equals("0")))) {

                    ContentValues values = new ContentValues();
                    values.put(LOCATION_ID, model.get(i).getPrd_loc_id());
                    values.put(TOTAL_QTY, model.get(i).getCase_qty());
                    values.put(PRD_ID, model.get(i).getPrd_id());
                    values.put(CAT_ID, model.get(i).getPrd_cat_ID());
                    values.put(SUB_ID, model.get(i).getPrd_sct_ID());
                    values.put(BRD_ID, model.get(i).getPrd_brd_ID());
                    values.put(UOM_ID, model.get(i).getUomId());
                    values.put(LOC_HEADER_ID, headerKey);
                    values.put(TRANSCTION_ID, model.get(i).getTransactionId());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());

                    db.insert(TABLE_INVENTORY_PRODUCT_HEADER, null, values);
                }
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllInventoryProducts exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static long IsInventoryHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + TRANSCTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSCTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static ArrayList<InventoryProductDataModel> getSingleHeaderId(String locId) {

        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + LOCATION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<InventoryProductDataModel> getSingleInvData(String transId,String locID) {

        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT "+ ID + " FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + TRANSCTION_ID + " = ? " +
                "AND " + LOCATION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId,locID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts2(String prdId,String locId,String uomId,String transId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + PRD_ID + " = ? AND "  + LOCATION_ID + " = ? AND " + UOM_ID + " = ?";
      //  String selectQuery = "select a.prd_id,a.uom_id,a.total_qty from tb_inventory_product_heder a inner join tb_inventory_location b on b.id = a.loc_header_id inner join tb_inventory_header c on c.id = b.inventory_header_id where c.transaction_id = "+transId+" and a.prd_id = "+prdId+" and a.location_id = "+locId+" and a.uom_id = "+uomId+" ";
        String selectQuery = "select a.prd_id,a.uom_id,a.total_qty from tb_inventory_product_heder a  where a.transaction_id = "+transId+" and a.prd_id = "+prdId+" and a.location_id = "+locId+" and a.uom_id = "+uomId+" ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setUomId(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex("total_qty")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryProductDataModel> getSingleHeader(String locId,String prdId,String uomId,String transId) {

        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + LOCATION_ID + " = ? AND " + PRD_ID + " = ? AND " + UOM_ID + " = ? AND " + TRANSCTION_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId,prdId,uomId,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<InventoryProductArrayList> getSingleInventoryHistory(String locId, String transId) {

        ArrayList<InventoryProductArrayList> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + PRD_ID + " = ? AND "  + LOCATION_ID + " = ? AND " + UOM_ID + " = ?";
        //  String selectQuery = "select a.prd_id,a.uom_id,a.total_qty from tb_inventory_product_heder a inner join tb_inventory_location b on b.id = a.loc_header_id inner join tb_inventory_header c on c.id = b.inventory_header_id where c.transaction_id = "+transId+" and a.prd_id = "+prdId+" and a.location_id = "+locId+" and a.uom_id = "+uomId+" ";
        String selectQuery = "select DISTINCT a.prd_id,a.uom_id,a.total_qty,a.cat_id,a.sub_id,a.brd_id from tb_inventory_product_heder a  where a.transaction_id = "+transId+" and a.location_id = "+locId+" ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductArrayList data = new InventoryProductArrayList();
                data.setUomID(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("total_qty")));
                data.setPrdID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setSctID(cursor.getString(cursor.getColumnIndex("sub_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("cat_id")));
                data.setBrdID(cursor.getString(cursor.getColumnIndex("brd_id")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }


    public static ArrayList<InventoryProductArrayList> getSingleInventoryHistoryForAhHome(String locId) {

        ArrayList<InventoryProductArrayList> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_HEADER + " WHERE " + PRD_ID + " = ? AND "  + LOCATION_ID + " = ? AND " + UOM_ID + " = ?";
        //  String selectQuery = "select a.prd_id,a.uom_id,a.total_qty from tb_inventory_product_heder a inner join tb_inventory_location b on b.id = a.loc_header_id inner join tb_inventory_header c on c.id = b.inventory_header_id where c.transaction_id = "+transId+" and a.prd_id = "+prdId+" and a.location_id = "+locId+" and a.uom_id = "+uomId+" ";
        String selectQuery = "select  DISTINCT a.prd_id,a.uom_id,a.total_qty,a.cat_id,a.sub_id,a.brd_id from tb_inventory_product_heder a  where a.location_id = "+locId+" ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductArrayList data = new InventoryProductArrayList();
                data.setUomID(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("total_qty")));
                data.setPrdID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setSctID(cursor.getString(cursor.getColumnIndex("sub_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("cat_id")));
                data.setBrdID(cursor.getString(cursor.getColumnIndex("brd_id")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

}
