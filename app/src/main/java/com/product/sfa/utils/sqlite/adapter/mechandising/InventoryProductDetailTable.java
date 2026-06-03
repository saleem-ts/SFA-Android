package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InventoryProductDetailTable {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVENTORY_PRODUCT_DETAIL = "tb_inventory_product_detail";

    //Columns
    private static final String ID = "id";
    private static final String PRD_HEADER_ID = "prd_header_id";
    private static final String EXP_DATE = "exp_date";
    private static final String BATCH_CODE = "batch_code";
    private static final String QUANTITY = "quantity";
    private static final String PRD_ID = "prd_id";
    private static final String UOM_ID = "uom_id";
    private static final String LOC_ID = "loc_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";



    //Create table query
    private static final String CREATE_INVENTORY_PRODUCT_DETAIL = "CREATE TABLE " + TABLE_INVENTORY_PRODUCT_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_HEADER_ID + " TEXT,"
            + EXP_DATE + " TEXT,"
            + BATCH_CODE + " TEXT,"
            + QUANTITY + " TEXT,"
            + PRD_ID + " TEXT,"
            + UOM_ID + " TEXT,"
            + LOC_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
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

        db.execSQL(CREATE_INVENTORY_PRODUCT_DETAIL);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY_PRODUCT_DETAIL);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVENTORY_PRODUCT_DETAIL);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVENTORY_PRODUCT_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllInventoryPrdDetail(ArrayList<InventoryProductDataModel> model,String transId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            Log.d("prid",model.get(0).getPrd_id());
//            db.delete(TABLE_INVENTORY_PRODUCT_DETAIL,PRD_ID + " = " + model.get(0).getPrd_id() +" AND " + UOM_ID + " = " + model.get(0).getUomId() + "AND " + LOC_ID + " = " + "AND " + TRANSACTION_ID + " = ? ",

                    db.delete(TABLE_INVENTORY_PRODUCT_DETAIL,PRD_ID + " = ? " + "AND " + UOM_ID + " = ? " + "AND " + LOC_ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                    new String[]{model.get(0).getPrd_id(),model.get(0).getUomId(),model.get(0).getPrd_loc_id(),transId});

            for (int i = 0; i < model.size(); i++) {
                if (!((model.get(i).getCase_qty().equals("0")))) {
                    ContentValues values = new ContentValues();
//                    values.put(PRD_HEADER_ID, headerKey);
                    values.put(EXP_DATE, model.get(i).getExp_date());
                    values.put(BATCH_CODE, model.get(i).getBatch_code());
                    values.put(QUANTITY, model.get(i).getCase_qty());
                    values.put(PRD_ID, model.get(i).getPrd_id());
                    values.put(UOM_ID, model.get(i).getUomId());
                    values.put(LOC_ID, model.get(i).getPrd_loc_id());
                    values.put(TRANSACTION_ID, transId);
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());

                    db.insert(TABLE_INVENTORY_PRODUCT_DETAIL, null, values);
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

    public static void deleteAllInventoryPrdDetail(ArrayList<InventoryProductDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                db.delete(TABLE_INVENTORY_PRODUCT_DETAIL,PRD_ID + " = ? " + "AND " + UOM_ID + " = ? " + "AND " + LOC_ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                        new String[]{model.get(i).getPrd_id(),model.get(i).getUomId(),model.get(i).getTransactionId()});
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllInventoryProducts exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<InventoryProductDataModel> getSingleInventoryProducts(String transId,String prdId,String locId,String uoMId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL + " WHERE " + PRD_ID + " = ? AND "  + LOC_ID + " = ? AND "  + UOM_ID + " = ? ";
        String selectQuery = "select d.prd_id,d.uom_id,d.quantity,d.exp_date,d.batch_code,d.loc_id from tb_inventory_product_detail d where d.transaction_id = "+transId+" and d.prd_id = "+prdId+" and d.loc_id = "+locId+" and d.uom_id = "+uoMId+" ";
//                " inner join tb_inventory_product_detail d on d.prd_id = a.prd_id " +
//                " inner join tb_inventory_location b on b.id = a.loc_header_id " +
//                "inner join tb_inventory_header c on c.id = b.inventory_header_id


        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(PRD_HEADER_ID)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(LOC_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(QUANTITY)));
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

    public static ArrayList<InventoryProductDataModel> getSingleHeaderId(String locId) {

        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL + " WHERE " + LOC_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));

                model.add(data);


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<InventoryProductDataModel> getSingleInventoryProductsPresent(String prdId,String locId,String uoMId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL + " WHERE " + PRD_ID + " = ? AND "  + LOC_ID + " = ? AND "  + UOM_ID + " = ? ";
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL +  " d inner join tb_inventory_product_heder h on h.prd_id = d.prd_id and h.location_id = d.loc_id WHERE h.loc_header_id = ? AND h.prd_id = ? AND h.location_id = ?  AND h.uom_id= ? ";


        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,locId,uoMId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setUomId(cursor.getString(cursor.getColumnIndex(UOM_ID)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(LOC_ID)));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }


    public static ArrayList<InventoryProductDataModel> getSingleInvData(String prdId,String locId,String uomId) {

        ArrayList<InventoryProductDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT "+ ID + " FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ? " +
//                "AND " + CUS_ID + " = ? AND " + LOC_ID + " = ?";
//        String selectQuery = "SELECT DISTINCT a.prd_loc_Id,b.id FROM tb_Inventory_Products a inner join tb_inventory_header b on b.id = a.inv_header_id where transaction_id = ? and cus_id = ? and a.prd_loc_Id = ? ";
//        String selectQuery = "SELECT DISTINCT a.location_id,b.id FROM tb_inventory_header b inner join tb_inventory_product_heder a on b.id = a.loc_header_id " +
//                "inner join tb_inventory_product_detail c ON  c.prd_id = a.prd_id " +
//                "where b.transaction_id = ? and b.cus_id = ? and a.location_id = ? ";
        String selectQuery = "SELECT DISTINCT c.loc_id,b.id FROM tb_inventory_location lo " +
                "inner join tb_inventory_product_heder b ON  b.loc_header_id = lo.id " +
                "inner join tb_inventory_product_detail c ON c.prd_id = b.prd_id " +
                "where c.prd_id = ? and c.loc_id = ? and c.uom_id = ? ";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,locId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex("loc_id")));
                data.setId(cursor.getInt(cursor.getColumnIndex("id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteOneRecord(String prdId, String locId,String uomId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVENTORY_PRODUCT_DETAIL,PRD_ID + " = ? " + "AND " + LOC_ID + " = ? " + "AND " + UOM_ID + " = ? ",
                new String[]{prdId, locId,uomId});

        db.close();

    }

//    public static  void deletedetail(String locId){
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.delete(TABLE_INVENTORY_PRODUCT_DETAIL,LOC_ID + " = ? ",new String[]{locId});
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
    public static long deleteItem(String locId,String prdId,String uomId,String transId) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_INVENTORY_PRODUCT_DETAIL, LOC_ID + " = ? AND " + PRD_ID + " = ? AND " + UOM_ID + " = ? AND " + TRANSACTION_ID + " = ?",
                new String[]{locId, prdId, uomId ,transId});
        db.close();
        return row;
    }

    public static int GetTotalPrdDetailQty(String prdId,String locId,String uomId,String transId) {
        int amt = 0;
        // Select All Query
//        String selectQuery = "SELECT c.prd_id,SUM(c.quantity) as quantity FROM tb_inventory_location lo " +
//                "inner join tb_inventory_product_heder b ON  b.loc_header_id = lo.id " +
//                "inner join tb_inventory_product_detail c ON c.prd_id = b.prd_id and c.uom_id = b.uom_id and c.loc_id = b.location_id and c.transaction_id = b.transaction_id " +
//                "where c.prd_id = ? and c.loc_id = ? and c.uom_id = ? and c.transaction_id = ? group by c.prd_id";
        String selectQuery = "SELECT c.prd_id,SUM(c.quantity) as quantity FROM "+
                " tb_inventory_product_detail c " +
                "where c.prd_id = ? and c.loc_id = ? and c.uom_id = ? and c.transaction_id = ? group by c.prd_id";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,locId,uomId,transId});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt = cursor.getInt(cursor.getColumnIndex("quantity"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return amt;
    }

    public static int getSingleData(String locId,String prdId,String uomId,String transId) {

        int qty = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL + " WHERE " + LOC_ID + " = ? AND " + PRD_ID + " = ? AND " + UOM_ID + " = ? AND " + TRANSACTION_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId,prdId,uomId,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                qty = cursor.getInt(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static ArrayList<InventoryProductDataModel> getSingleInventoryProductsForAhHome(String prdId,String locId,String uoMId) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCT_DETAIL + " WHERE " + PRD_ID + " = ? AND "  + LOC_ID + " = ? AND "  + UOM_ID + " = ? ";
        String selectQuery = "select d.prd_id,d.uom_id,d.quantity,d.exp_date,d.batch_code,d.loc_id from tb_inventory_product_detail d where  d.prd_id = "+prdId+" and d.loc_id = "+locId+" and d.uom_id = "+uoMId+" ";
//                " inner join tb_inventory_product_detail d on d.prd_id = a.prd_id " +
//                " inner join tb_inventory_location b on b.id = a.loc_header_id " +
//                "inner join tb_inventory_header c on c.id = b.inventory_header_id


        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null );

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setInv_header_id(cursor.getString(cursor.getColumnIndex(PRD_HEADER_ID)));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex(LOC_ID)));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setExp_date(cursor.getString(cursor.getColumnIndex(EXP_DATE)));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex(BATCH_CODE)));
                data.setCase_qty(cursor.getString(cursor.getColumnIndex(QUANTITY)));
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





}
