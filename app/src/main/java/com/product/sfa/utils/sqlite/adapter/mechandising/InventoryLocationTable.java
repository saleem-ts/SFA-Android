package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;

import java.util.ArrayList;

public class InventoryLocationTable {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVENTORY_LOCATION = "tb_inventory_location";

    //Columns
    private static final String ID = "id";
    private static final String LOCATION_ID = "location_id";
    private static final String LOCATION_NAME = "location_name";
    private static final String INVENTORY_HEADER_ID = "inventory_header_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CREATED_DATE = "created_date_time";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";



    //Create table query
    private static final String CREATE_INVENTORY_LOCATION = "CREATE TABLE " + TABLE_INVENTORY_LOCATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LOCATION_ID + " TEXT NOT NULL,"
            + LOCATION_NAME + " TEXT NOT NULL,"
            + INVENTORY_HEADER_ID + " TEXT NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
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

        db.execSQL(CREATE_INVENTORY_LOCATION);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY_LOCATION);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVENTORY_LOCATION);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVENTORY_LOCATION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllInventoryLocation(String headerkey,InventoryHeaderDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_INVENTORY_LOCATION,LOCATION_ID + " = ? ",
//                    new String[]{model.getLocId()});
            long locId = IsInventoryHeaderExits(model.getLocId(),model.getTransactionID(), db);
            if(locId == 0) {

                ContentValues values = new ContentValues();

                values.put(LOCATION_ID, model.getLocId());
                values.put(LOCATION_NAME, model.getLocName());
                values.put(INVENTORY_HEADER_ID, headerkey);
                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_INVENTORY_LOCATION, null, values);
            }


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllInventoryProducts exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static long IsInventoryHeaderExits(String locId,String transId, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_LOCATION + " WHERE " + LOCATION_ID + " = ? AND "  + TRANSACTION_ID + " = ? ";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static String getSingleId(String transId,String locId) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_LOCATION + " WHERE " + TRANSACTION_ID + " = ? AND "  + LOCATION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId,locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }

    public static ArrayList<InventoryProductDataModel> getAllInventoryProducts(String pKey) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INVENTORY_HEADER_ID + " = ?" ;
        String selectQuery = "SELECT lo.id,c.prd_id,c.uom_id,c.exp_date,c.batch_code,lo.location_id,c.quantity FROM tb_inventory_location lo " +
                "inner join tb_inventory_product_detail c ON c.loc_id = lo.location_id " +
                "where lo.inventory_header_id = ? " ;

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});
//        db.delete(TABLE_INVENTORY_PRODUCTS,null,
//               null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex("id")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setUomId(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setExp_date(cursor.getString(cursor.getColumnIndex("exp_date")));
                data.setBatch_code(cursor.getString(cursor.getColumnIndex("batch_code")));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex("location_id")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("quantity")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static ArrayList<InventoryProductDataModel> getAllInventoryProductsHeader(String pKey) {

        ArrayList<InventoryProductDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INV_HEADER_ID + " = ? GROUP BY " + BATCH_CODE;
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_PRODUCTS + " WHERE " + INVENTORY_HEADER_ID + " = ?" ;
        String selectQuery = "SELECT lo.id,b.prd_id,b.uom_id,lo.location_id,b.total_qty FROM tb_inventory_location lo " +
                "inner join tb_inventory_product_heder b ON  b.loc_header_id = lo.id " +
                "where lo.inventory_header_id = ? " ;

        // Open database for Read / Write

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});
//        db.delete(TABLE_INVENTORY_PRODUCTS,null,
//               null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryProductDataModel data = new InventoryProductDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex("id")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setUomId(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setPrd_loc_id(cursor.getString(cursor.getColumnIndex("location_id")));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex("total_qty")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<InventoryHeaderDataModel> getSingleInvDataPresent(String transId, String cusId, String locID) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT L.id FROM " + TABLE_INVENTORY_LOCATION + " L INNER JOIN tb_inventory_header H ON " +
                "H.id = L.inventory_header_id " +
                "WHERE H.transaction_id = ? " +
                "AND H.cus_id = ? AND " + LOCATION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId,cusId,locID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<InventoryHeaderDataModel> getSingleDoneInvData(String transId,String locID) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT "+ ID + " FROM " + TABLE_INVENTORY_LOCATION + " WHERE " + TRANSACTION_ID + " = ? " +
                "AND " + LOCATION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId,locID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String GetTransaction(String tranID) {
        String val = "";
        // Select All Query
        String selectQuery = "SELECT DISTINCT transaction_id FROM " + TABLE_INVENTORY_LOCATION +  " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                val = cursor.getString(cursor.getColumnIndex("transaction_id"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return val;
    }
}
