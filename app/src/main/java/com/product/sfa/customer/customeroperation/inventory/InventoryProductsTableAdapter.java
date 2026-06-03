package com.product.sfa.customer.customeroperation.inventory;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InventoryProductsTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVENTORY_PRODUCTS = "tb_Inventory_Products";

    //Columns
    private static final String ID = "id";
    private static final String INV_HEADER_ID = "inv_header_id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_NAME = "prd_name";
    private static final String PRD_CAT_ID = "prd_cat_ID";
    private static final String PRD_CAT_NAME = "prd_cat_name";
    private static final String PRD_SCT_ID = "prd_sct_ID";
    private static final String PRD_SCT_NAME = "prd_sct_name";
    private static final String PRD_BRD_ID = "prd_brd_ID";
    private static final String PRD_BRD_NAME = "prd_brd_name";
    private static final String EXP_DATE = "exp_date";
    private static final String BATCH_CODE = "batch_code";
    private static final String PRD_LOC_NAME = "prd_loc_name";
    private static final String PRD_LOC_ID = "prd_loc_Id";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECES_QTY = "pieces_qty";
    private static final String UOM_ID = "uom_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_INVENTORY_PRODUCTS_TABLE = "CREATE TABLE " + TABLE_INVENTORY_PRODUCTS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + INV_HEADER_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_CAT_ID + " TEXT,"
            + PRD_CAT_NAME + " TEXT,"
            + PRD_SCT_ID + " TEXT,"
            + PRD_SCT_NAME + " TEXT,"
            + PRD_BRD_ID + " TEXT,"
            + PRD_BRD_NAME + " TEXT,"
            + EXP_DATE + " TEXT,"
            + BATCH_CODE + " TEXT,"
            + PRD_LOC_NAME + " TEXT,"
            + PRD_LOC_ID + " TEXT,"
            + CASE_QTY + " TEXT,"
            + PIECES_QTY + " TEXT,"
            + UOM_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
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
        Loggable.d(TAG, "CustomerProductsTableAdapter onCreate: ");
        db.execSQL(CREATE_INVENTORY_PRODUCTS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CustomerProductsTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY_PRODUCTS);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVENTORY_PRODUCTS);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVENTORY_PRODUCTS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCustomerProducts(ArrayList<InventoryProductDataModel> model,String headerKey,String uomId,String prdId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_INVENTORY_PRODUCTS,PRD_ID + " = "+ model.get(0).getPrd_id(),null);
            db.delete(TABLE_INVENTORY_PRODUCTS,PRD_ID + " = ? " + "AND " + UOM_ID + " = ? " + "AND " + INV_HEADER_ID + " = ? ",
                    new String[]{prdId,uomId,headerKey});
            for (int i = 0; i < model.size(); i++) {
//                if (!((model.get(i).getCase_qty().equals("0")) & (model.get(i).getPieces_qty().equals("0")))) {
                if (!((model.get(i).getCase_qty().equals("0")))) {

                    ContentValues values = new ContentValues();
//                int itemId = IsItemExits(model.get(i).getPrd_id(),headerKey, db);
//                if (itemId == 0) {
                    values.put(INV_HEADER_ID, headerKey);
                    values.put(PRD_ID, model.get(i).getPrd_id());
                    values.put(PRD_NAME, model.get(i).getPrd_name());
                    values.put(PRD_CODE, model.get(i).getPrd_code());
                    values.put(PRD_CAT_ID, model.get(i).getPrd_cat_ID());
                    values.put(PRD_CAT_NAME, model.get(i).getPrd_cat_name());
                    values.put(PRD_SCT_ID, model.get(i).getPrd_sct_ID());
                    values.put(PRD_SCT_NAME, model.get(i).getPrd_sct_name());
                    values.put(PRD_BRD_ID, model.get(i).getPrd_brd_ID());
                    values.put(PRD_BRD_NAME, model.get(i).getPrd_brd_name());
                    values.put(EXP_DATE, model.get(i).getExp_date());
                    values.put(BATCH_CODE, model.get(i).getBatch_code());
                    values.put(PRD_LOC_NAME, model.get(i).getPrd_loc_name());
                    values.put(PRD_LOC_ID, model.get(i).getPrd_loc_id());
                    values.put(CASE_QTY, model.get(i).getCase_qty());
                    values.put(UOM_ID, model.get(i).getUomId());
//                    values.put(PIECES_QTY, model.get(i).getPieces_qty());
                    values.put(STATUS, "N");
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                }
//                else{
//                    values.put(EXP_DATE, model.get(i).getExp_date());
//                    values.put(BATCH_CODE, model.get(i).getBatch_code());
//                    values.put(CASE_QTY, model.get(i).getCase_qty());
//                    values.put(PIECES_QTY, model.get(i).getPieces_qty());
//                    values.put(STATUS, "N");
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                }
//                if (itemId == 0) {
//                    db.insert(TABLE_INVENTORY_PRODUCTS, null, values);
//                }else{
//                    db.update(TABLE_INVENTORY_PRODUCTS,values,PRD_ID + " = ? AND "+ INV_HEADER_ID + " = ?"
//                            ,new String[]{model.get(i).prd_id,headerKey});
//                }
//                    db.delete(TABLE_INVENTORY_PRODUCTS,PRD_ID + " = "+ model.get(0).getPrd_id() + " and " + UOM_ID + " = "+ model.get(0).getUomId(),null);

                    db.insert(TABLE_INVENTORY_PRODUCTS, null, values);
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



    public static ArrayList<InventoryProductDataModel> getAllInventoryProducts(String pKey) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? GROUP BY " + BATCH_CODE;
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ?" ;

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});
//        db.delete(TABLE_INVENTORY_PRODUCTS,null,
//               null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(PRD_LOC_ID)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
//                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));
                data.setPrd_cat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setUomId(cursor.getString(cursor.getColumnIndex(UOM_ID)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryProductDataModel> getAllInventoryProductsNotUploaded() {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + STATUS + " = ? ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(INV_HEADER_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
//                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
//                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_brd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
//                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts(String pKey,String prdId,String locId,String uoMId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? AND "  + UOM_ID + " = ? ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey,prdId,locId,uoMId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(INV_HEADER_ID)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(PRD_LOC_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setUomId(cursor.getString(cursor.getColumnIndex(UOM_ID)));
//                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts4Json(String pkey) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE "  + INV_HEADER_ID +
                " = ? ";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(INV_HEADER_ID)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(PRD_LOC_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
//    public static  void deleteInventory(int clrId){
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        int itemId = IsItemExits(strings[6], strings[0], db);
//        try {
//            db.delete(TABLE_INVENTORY_PRODUCTS,INV_HEADER_ID + " = "+ clrId,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static int IsItemExits(String itmId,String headerKey ,SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS+ " WHERE " + PRD_ID + " = ?" +
                " AND " + INV_HEADER_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,headerKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static void deleteOneRecord(String pkey) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVENTORY_PRODUCTS,ID + " = ?",
                new String[]{pkey});

        db.close();

    }

    public static int updateStatus(String newStatus, String pkey) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, newStatus);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(TABLE_INVENTORY_PRODUCTS, values,
                INV_HEADER_ID + " = ? ",
                new String[]{pkey}
        );
        db.close();
        return status;
    }

    public static ArrayList<InventoryProductDataModel> getFilterCustomerProducts(String Query) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + Query;
//        String selectQuery = "SELECT DISTINCT " + PRD_ID + "," + PRD_NAME + "," + CUST_ID + "," +
//                PRD_BRD_ID + "," + PRD_CAT_ID + "," + PRD_SCT_ID + "," + PRD_CODE + " FROM " +
//                TABLE_INVENTORY_PRODUCTS + " WHERE " + Query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<String> getAllInventoryProductsID(String pkey,String locId) {

        ArrayList<String> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT prd_id FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_LOC_ID +  " = ?"  +
                " group by prd_id";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey,locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                list.add(cursor.getString(cursor.getColumnIndex(PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<InventoryProductDataModel> getAllProducts4OutOfStock(String customerId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT P.prd_id,P.prd_name,P.cust_id,P.prd_brd_ID,P.prd_cat_ID,P.prd_sct_ID,P.prd_code,C.cat_Code,SC.sct_Code,B.brd_name " +
                        "from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id " +
                        "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID " +
                        "inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where cust_id = ? " +
                        "group by P.prd_id,P.prd_name,P.prd_cat_ID,P.prd_sct_ID,P.prd_brd_ID,P.prd_code,P.cust_id";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_brd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex("brd_Name")));
                data.setPrd_cat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex("cat_Code")));
                data.setPrd_sct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSub_code(cursor.getString(cursor.getColumnIndex("sct_Code")));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex("sct_Code")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
//    public static long getInventorysHeaderID(String tranID) {
//
//        long isTranExits = 0;
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + TRANSACTION_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return isTranExits;
//    }

//    public static ArrayList<CustomerProductsDataModel> getAllCustomerProducts2(String customerId) {
//
//        ArrayList<CustomerProductsDataModel> customerProductsList = new ArrayList<>();
//        // Select All Query
////        String selectQuery = "SELECT " + PRD_ID + "," + PRD_NAME + "," + CUST_ID + "," +
////                PRD_BRD_ID + "," + PRD_CAT_ID  + "," + PRD_SCT_ID + "," + PRD_CODE +  " FROM " +
////                TABLE_CUSTOMER_PRODUCTS + " WHERE " + CUST_ID + " = ? group by  " +
////                "prd_id,prd_name,prd_cat_ID,prd_sct_ID,prd_brd_ID,prd_code,cust_id";
//
//        String selectQuery =
//                "SELECT P.prd_id,P.prd_name,P.cust_id,P.prd_brd_ID,P.prd_cat_ID,P.prd_sct_ID,P.prd_code,C.cat_Code,SC.sct_Code,B.brd_name " +
//                        "from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id " +
//                        "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID " +
//                        "inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where cust_id = ? " +
//                        "group by P.prd_id,P.prd_name,P.prd_cat_ID,P.prd_sct_ID,P.prd_brd_ID,P.prd_code,P.cust_id";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerProductsDataModel data = new CustomerProductsDataModel();
//                data.setPrdID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setPrdName(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
//                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
//                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//                data.setPrd_Code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
//                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_Code")));
//                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_Code")));
//                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brd_Name")));
//
//                //   "SELECT prd_id,prd_name,cust_id,prd_brd_ID,prd_cat_ID,prd_sct_ID,prd_code,C.cat_Code,SC.sct_Code,B.brd_name from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where cust_id = ? group by prd_id,prd_name,prd_cat_ID,prd_sct_ID,prd_brd_ID,prd_code,cust_id"
//
//                customerProductsList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return customerProductsList;
//    }
    public static ArrayList<OutOfStockDBModel> getFilterCustomerProducts2(String Query) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT P.prd_id,P.prd_name,P.cust_id,P.prd_brd_ID,P.prd_cat_ID,P.prd_sct_ID,P.prd_code,C.cat_Code,SC.sct_Code,B.brd_name " +
                        "from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id " +
                        "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID " +
                        "inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where " + Query +
                        " group by P.prd_id,P.prd_name,P.prd_cat_ID,P.prd_sct_ID,P.prd_brd_ID,P.prd_code,P.cust_id";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brd_Name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_Code")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_Code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_Code")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryProductDataModel> getAllHistoryDetails() {
        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM "+  TABLE_INVENTORY_PRODUCTS;
        String selectQuery = "SELECT * FROM tb_Inventory_Products a inner join tb_inventory_header b on b.id = a.inv_header_id where upload_status = 'Y'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(PRD_LOC_ID)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieces_qty(cursor.getString(cursor.getColumnIndex(PIECES_QTY)));
                data.setPrd_cat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

//    public static ArrayList<CustomerProductsDataModel> getSingleCustomerProducts(String productID) {
//
//        ArrayList<CustomerProductsDataModel> customerProductsList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + PRD_ID + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{productID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerProductsDataModel data = new CustomerProductsDataModel();
//                data.setPrdID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setPrdName(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                data.setBrandID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
//                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
//                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
//                data.setSctID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//
//
//                customerProductsList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return customerProductsList;
//    }

    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts1(String pKey,String prdId,String brdId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_BRD_ID + " = ?";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey,prdId,brdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(INV_HEADER_ID)));
                data.setPrd_brd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_cat_name(cursor.getString(cursor.getColumnIndex(PRD_CAT_NAME)));
                data.setPrd_sct_name(cursor.getString(cursor.getColumnIndex(PRD_SCT_NAME)));
                data.setPrd_brd_name(cursor.getString(cursor.getColumnIndex(PRD_BRD_NAME)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setPrd_loc_name(cursor.getString(cursor.getColumnIndex(PRD_LOC_NAME)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts2(String pKey,String prdId,String locId,String uomId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? GROUP BY " + BATCH_CODE;
        String selectQuery = "SELECT uom_id,SUM(case_qty) AS case_qty FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? AND " + PRD_ID + " = ? AND "  + PRD_LOC_ID + " = ? AND " + UOM_ID + " = ? GROUP BY uom_id";

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey,prdId,locId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setUomId(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }


}
