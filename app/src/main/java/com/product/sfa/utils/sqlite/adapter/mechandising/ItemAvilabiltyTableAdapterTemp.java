package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;

import java.util.ArrayList;

public class ItemAvilabiltyTableAdapterTemp {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_ITEM_AVAILABILITY_TEMP = "tb_item_availability_temp";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String PRD_ID = "prd_id";
    private static final String IS_AVAILABLE = "is_available";
    private static final String RSN_ID = "rsn_id";
    private static final String RSN_NAME = "rsn_Name";
    private static final String REMARK = "remark";
    private static final String CUS_ID = "cus_id";
    private static final String IS_UPLOAD = "is_upload";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STOCK_COUNT = "stock";

    //Create table query
    private static final String CREATE_ITEM_AVAILABILITY_TABLE = "CREATE TABLE " + TABLE_ITEM_AVAILABILITY_TEMP
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + PRD_ID + " TEXT NOT NULL,"
            + IS_AVAILABLE + " TEXT NOT NULL,"
            + RSN_ID + " TEXT ,"
            + RSN_NAME + " TEXT,"
            + REMARK + " TEXT ,"
            + CUS_ID + " TEXT NOT NULL,"
            + IS_UPLOAD + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STOCK_COUNT + " TEXT"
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

        db.execSQL(CREATE_ITEM_AVAILABILITY_TABLE);
    }


    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + TRANSACTION_ID + " = ?";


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

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEM_AVAILABILITY_TEMP);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ITEM_AVAILABILITY_TEMP + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllData(com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IS_AVAILABLE, model.getIs_available());
            values.put(RSN_ID, model.getRsn_id());
            values.put(TRANSACTION_ID,model.getTransaction_id());
            values.put(PRD_ID,model.getPrd_id());
            values.put(RSN_NAME,model.getRsn_Name());
            values.put(REMARK,model.getRemark());
            values.put(CUS_ID,model.getCus_id());
            values.put(IS_UPLOAD,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STOCK_COUNT,model.getStock());
            db.insert(TABLE_ITEM_AVAILABILITY_TEMP, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllItemAvailability exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void UpdateData(String itemID,String isAvailable,String reasonId,String etDesc,String transID,String cusID) {
        int status = -1;
        final SQLiteDatabase db = open();


        ContentValues values = new ContentValues();
        long tskDetailId = IsIdExits(itemID, db);

        if (tskDetailId == 0) {


            values.put(IS_AVAILABLE, isAvailable);
            values.put(RSN_ID, reasonId);
            values.put(TRANSACTION_ID,transID);
            values.put(PRD_ID,itemID);
            values.put(REMARK,etDesc);
            values.put(CUS_ID,cusID);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_ITEM_AVAILABILITY_TEMP, null, values);

            db.close();}
        else {

            values.put(IS_AVAILABLE, isAvailable);
            values.put(RSN_ID, reasonId);
            values.put(REMARK, etDesc);
            // updating row
        /*status = db.update(
                TABLE_TRANSFER_IN_DETAIL,
                values,
                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
                new String[]{id});*/
            db.update(TABLE_ITEM_AVAILABILITY_TEMP, values, PRD_ID + " = ?  ", new String[]{itemID});
            db.close();
        }

    }
    public static void insertStock(String itemID,String isAvailable,String stockCountText,String transID,String cusID) {
        final SQLiteDatabase db = open();

        ContentValues values = new ContentValues();
        long tskDetailId = IsIdExits(itemID, db);

        if (tskDetailId == 0) {


            values.put(IS_AVAILABLE, isAvailable);
            values.put(TRANSACTION_ID,transID);
            values.put(PRD_ID,itemID);
            values.put(STOCK_COUNT,stockCountText);
            values.put(CUS_ID,cusID);
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_ITEM_AVAILABILITY_TEMP, null, values);

            db.close();}
        else {

            values.put(IS_AVAILABLE, isAvailable);
            values.put(STOCK_COUNT,stockCountText);

            db.update(TABLE_ITEM_AVAILABILITY_TEMP, values, PRD_ID + " = ?  ", new String[]{itemID});
            db.close();
        }

    }

    public static void UpdateDataAllYes(String itemID,String isAvailable,String transID,String cusID,String stock) {
        int status = -1;
        final SQLiteDatabase db = open();


        ContentValues values = new ContentValues();
        long tskDetailId = IsIdExits(itemID, db);
try {
    if (tskDetailId == 0) {


        values.put(IS_AVAILABLE, isAvailable);
        values.put(TRANSACTION_ID, transID);
        values.put(PRD_ID, itemID);
        values.put(CUS_ID, cusID);
        values.put(STOCK_COUNT, stock);
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        db.insert(TABLE_ITEM_AVAILABILITY_TEMP, null, values);

        db.close();
    } else {

        values.put(IS_AVAILABLE, isAvailable);
        values.put(STOCK_COUNT, stock);
        // updating row
        /*status = db.update(
                TABLE_TRANSFER_IN_DETAIL,
                values,
                TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ? ",
                new String[]{id});*/
        db.update(TABLE_ITEM_AVAILABILITY_TEMP, values, PRD_ID + " = ?  ", new String[]{itemID});
        db.close();
    }
}
catch (Exception e){
    Log.d(TAG, e.toString());
}
    }


    public static long IsIdExits( String reqCode,  SQLiteDatabase db) {

        long isIdExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? " ;
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isIdExits;
    }
    public static int IsIdExits( String reqCode,String transId) {

        int isIdExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isIdExits;
    }
    public static String IsIdExitsAvail( String reqCode,String transId) {

        String isIdExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = (cursor.getString(cursor.getColumnIndex(IS_AVAILABLE)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isIdExits;
    }
    public static String IsIdExitsDesc( String reqCode,String transId) {

        String isIdExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = (cursor.getString(cursor.getColumnIndex(REMARK)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isIdExits;
    }
    public static String IsIdExitsStock( String reqCode,String transId) {

        String isIdExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = (cursor.getString(cursor.getColumnIndex(STOCK_COUNT)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isIdExits;
    }
    public static String IsIdExitsReason( String reqCode,String transId) {

        String isIdExits = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP  + " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " = ?" ;
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqCode,transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = (cursor.getString(cursor.getColumnIndex(RSN_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isIdExits;
    }

        public static boolean IsItemAvail (String transactionID){

            String selectQuery = "SELECT 1 FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + TRANSACTION_ID + " = ?";

            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
            boolean chk = false;
            if (cursor != null && cursor.getColumnCount() != 0) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    chk = true;
                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.close();
            return chk;
        }
        public static ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> getData (String prd_id){

            ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> model = new ArrayList<>();
            // Select All Query
            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE "  + TRANSACTION_ID + " = ?";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{prd_id});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel data = new com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel();
                    data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                    data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                    data.setIs_available(cursor.getString(cursor.getColumnIndex(IS_AVAILABLE)));
                    data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRsn_Name(cursor.getString(cursor.getColumnIndex(RSN_NAME)));
                    data.setStock(cursor.getString(cursor.getColumnIndex(STOCK_COUNT)));
                    model.add(data);

                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return model;
        }

        public static ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> getAllDataNotUploaded
        () {

            ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> dataModels = new ArrayList<>();
            // Select All Query
            String selectQuery = "SELECT DISTINCT transaction_id,cus_id FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + IS_UPLOAD + " = ?";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel data = new com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel();
                    data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                    data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                    dataModels.add(data);

                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return dataModels;
        }


        public static boolean CheckIsDataAlreadyInDBorNot (String transactionId){

            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + TRANSACTION_ID + " = ?";
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

            if (cursor.getCount() <= 0) {
                cursor.close();
                return false;
            }
            cursor.close();
            return true;
        }


        public static void deleteRecord (String transID){

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            db.delete(TABLE_ITEM_AVAILABILITY_TEMP, TRANSACTION_ID + " = ?", new String[]{transID});
            db.close();

        }


        public static ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> getAllData
        (String transID){

            ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> model = new ArrayList<>();
            // Select All Query
            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + TRANSACTION_ID + " = ?";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel data = new com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel();
                    data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                    data.setIs_available(cursor.getString(cursor.getColumnIndex(IS_AVAILABLE)));
                    data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRsn_Name(cursor.getString(cursor.getColumnIndex(RSN_NAME)));
                    data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                    data.setStock(cursor.getString(cursor.getColumnIndex(STOCK_COUNT)));
                    model.add(data);

                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return model;
        }


        public static int updateStatus (String transactionId){
            int status = -1;
            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(IS_UPLOAD, "Y");
            values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
            // updating row
            status = db.update(
                    TABLE_ITEM_AVAILABILITY_TEMP,
                    values,
                    TRANSACTION_ID + " = ? ",
                    new String[]{
                            String.valueOf(transactionId)
                    }
            );
            db.close();
            return status;
        }
        public static ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> getDataForAhHome
        (String prd_id){

            ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> model = new ArrayList<>();
            // Select All Query
            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " WHERE " + PRD_ID + " = ? ";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{prd_id});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel data = new com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel();
                    data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                    data.setIs_available(cursor.getString(cursor.getColumnIndex(IS_AVAILABLE)));
                    data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRsn_Name(cursor.getString(cursor.getColumnIndex(RSN_NAME)));
                    data.setStock(cursor.getString(cursor.getColumnIndex(STOCK_COUNT)));
                    model.add(data);

                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return model;
        }

        public static boolean CheckIsDataAlreadyInDBorNotForAhHome () {

            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP;
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, null);

            if (cursor.getCount() <= 0) {
                cursor.close();
                return false;
            }
            cursor.close();
            return true;
        }


        public static ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> getItemData
        () {

            ArrayList<com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel> model = new ArrayList<>();
            String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP + " GROUP BY  " + TRANSACTION_ID + " ORDER BY " + CREATED_DATE + " DESC";

            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, null);

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel data = new ItemAvailabilityDataModel();
                    data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                    data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                    data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                    model.add(data);
                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return model;
        }

    public static ArrayList<ItemAvailabilityDataModel> getalldata(String itemId,String transid) {
        ArrayList<ItemAvailabilityDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_AVAILABILITY_TEMP +
                " WHERE " + PRD_ID + " = ? AND " + TRANSACTION_ID + " > 0";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itemId});
            Loggable.d(TAG, "Query executed: " + selectQuery);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    ItemAvailabilityDataModel data = new ItemAvailabilityDataModel();
                    data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRsn_Name(cursor.getString(cursor.getColumnIndex(RSN_NAME)));

                    // Add any additional fields as needed

                    model.add(data);
                } while (cursor.moveToNext());
            } else {
                Loggable.d(TAG, "No data found for itemId: " + itemId);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getAllBatchDataLoad exception : " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return model;
    }
    }
