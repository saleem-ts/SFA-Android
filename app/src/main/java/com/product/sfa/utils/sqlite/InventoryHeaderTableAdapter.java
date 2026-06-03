package com.product.sfa.utils.sqlite;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;

import java.util.ArrayList;

public class InventoryHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVENTORY_HEADER = "tb_inventory_header";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String INVENTORY_NUMBER = "inventory_number";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String REMARKS = "remarks";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String MODE = "mode";
    private static final String BRD_NAME = "brd_name";
    private static final String BRD_ID = "brd_id";
    private static final String LOC_ID = "loc_id";



    //Create table query
    private static final String CREATE_INVENTORY_HEADER = "CREATE TABLE " + TABLE_INVENTORY_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT NOT NULL,"
            + INVENTORY_NUMBER + " TEXT ,"
            + REMARKS + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + MODE + " TEXT,"
            + BRD_NAME + " TEXT,"
            + BRD_ID + " TEXT,"
            + LOC_ID + " TEXT"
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

        db.execSQL(CREATE_INVENTORY_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVENTORY_HEADER);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVENTORY_HEADER);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVENTORY_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertNewInventoryHeader(InventoryHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsInventoryHeaderExits(model.getTransactionID(), db);

            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CUS_ID, model.getCusId());
                values.put(USR_ID, model.getUsrId());
            }
            else {

            }
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(MODE, model.getMode());
            values.put(LOC_ID, model.getLocId());
           values.put(REMARKS, "");

            if (tranid == 0) {

                pKey = (long) db.insert(TABLE_INVENTORY_HEADER, null, values);
            } else {
                db.update(TABLE_INVENTORY_HEADER, values, TRANSACTION_ID + " = ? AND " + LOC_ID + " = ?", new String[]{model.getTransactionID(),model.getLocId()});
                pKey= Long.parseLong(model.getTransactionID());
            }
            db.setTransactionSuccessful();
        } catch(Exception e){
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally{
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

//
//

    public static long IsInventoryHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static long GetInventoryHeaderID(String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }

    public static ArrayList<InventoryHeaderDataModel> getAllInventoryHeaderData(String transactionId) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setInventoryNumber(cursor.getString(cursor.getColumnIndex(INVENTORY_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static float getInventoryCount(String transactionId) {
            float amount = 0;

            String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                    + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

            if (cursor != null && cursor.getColumnCount() != 0) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.close();
            return amount;


    }
    public static ArrayList<InventoryHeaderDataModel> getNotUploadData() {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setInventoryNumber(cursor.getString(cursor.getColumnIndex(INVENTORY_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static  void deleteInventory(int pKey){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVENTORY_HEADER,TRANSACTION_ID + " = "+ pKey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "DeleteInventory exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
//    public static  void deleteCollection(int clrId){
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static  void deleteInventoryHeader(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVENTORY_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateInventoryNumber(long pkey,String inventoryNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(INVENTORY_NUMBER,inventoryNumber);
            db.update(TABLE_INVENTORY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



//    public static void updateUploadStatus(int pkey){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(UPLOAD_STATUS,"Y");
//            db.update(TABLE_INVENTORY_HEADER,values,ID + " = "+ pkey,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
//    public static String getSingleId(String transID) {
//
//        String SalesID = "0";
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID
//                + " = ? " ;
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                SalesID = cursor.getString(cursor.getColumnIndex(ID));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return SalesID;
//    }

    public static long IsInvoiceHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }
    public static void updateInventoryRemarks(long pkey,String collectionNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(REMARKS,collectionNumber);
            db.update(TABLE_INVENTORY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateInventoryRemark exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleId(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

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

    public static String getSingleHeaderId(String transID,String locID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? AND " + LOC_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,locID});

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
    public static ArrayList<InventoryHeaderDataModel> getSingleInvData(String transId,String cusId,String locId) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "Select b.location_id,b.id from tb_inventory_header a inner join tb_inventory_location b on a.id = b.inventory_header_id " +
                "where b.location_id = ? and a.transaction_id = ? and a.cus_id = ?";
//        String selectQuery = "SELECT DISTINCT a.location_id,b.id FROM tb_inventory_header b inner join tb_inventory_product_heder a on b.id = a.loc_header_id " +
//                "inner join tb_inventory_product_detail c ON  c.prd_id = a.prd_id " +
//                "where b.transaction_id = ? and b.cus_id = ? and a.location_id = ? ";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locId,transId,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setLocId(cursor.getString(cursor.getColumnIndex("location_id")));
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<InventoryHeaderDataModel> getSingleInvDataPresent(String transId, String cusId, String locID) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT "+ ID + " FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ? " +
                "AND " + CUS_ID + " = ? AND " + LOC_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId,cusId,locID});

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

    public static int updateStatus(String newStatus, String pkey) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_STATUS, newStatus);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(TABLE_INVENTORY_HEADER, values,
                TRANSACTION_ID + " = ? ",
                new String[]{pkey}
        );
        db.close();
        return status;
    }
    public static void updateUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_INVENTORY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID +
                " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<InventoryHeaderDataModel> getSingleDoneInvData(String transId,String locID) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT "+ ID + " FROM " + TABLE_INVENTORY_HEADER + " WHERE " + TRANSACTION_ID + " = ? " +
                "AND " + LOC_ID + " = ?";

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

    public static ArrayList<InventoryHeaderDataModel> getSingleInvDataForAhHome(String locId) {

        ArrayList<InventoryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "Select b.location_id,b.id from tb_inventory_header a inner join tb_inventory_location b on a.id = b.inventory_header_id " +
                "where b.location_id = ? ";
//        String selectQuery = "SELECT DISTINCT a.location_id,b.id FROM tb_inventory_header b inner join tb_inventory_product_heder a on b.id = a.loc_header_id " +
//                "inner join tb_inventory_product_detail c ON  c.prd_id = a.prd_id " +
//                "where b.transaction_id = ? and b.cus_id = ? and a.location_id = ? ";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{locId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InventoryHeaderDataModel data = new InventoryHeaderDataModel();
                data.setLocId(cursor.getString(cursor.getColumnIndex("location_id")));
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<ProductLocationDataModel> getItemData() {

        ArrayList<ProductLocationDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVENTORY_HEADER + " GROUP BY  " + TRANSACTION_ID + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductLocationDataModel data = new ProductLocationDataModel();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCustomerId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}



