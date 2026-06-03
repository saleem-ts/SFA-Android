package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;

import java.util.ArrayList;

public class CustomerCoolerUpdateTableAdapter {

    private static final String TAG = "DBAdapters";


    //Table Name
    private static final String TABLE_COOLER_UPDATE = "tb_coolerUpdate";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String USER_ID = "user_id";
    private static final String DPH_ID = "dph_id";
    private static final String CUST_ID = "cust_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String CLM_ID = "clm_id";
    private static final String IS_UPDATE = "is_update";
    private static final String ASSET_MASTER_ID = "asset_master_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";




    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_COOLER_UPDATE + " WHERE " + TRANSACTION_ID + " = ?";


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


    //Create table query
    private static final String CREATE_COOLER_UPDATE_TABLE = "CREATE TABLE " + TABLE_COOLER_UPDATE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + USER_ID + " TEXT ,"
            + DPH_ID + " TEXT ,"
            + CUST_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + CLM_ID + " TEXT NOT NULL,"
            + IS_UPDATE + " TEXT ,"
            + ASSET_MASTER_ID + " TEXT ,"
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
        Loggable.d(TAG, "CustomCoolerUpdateTableAdapter onCreate: ");
        db.execSQL(CREATE_COOLER_UPDATE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CustomCoolerUpdateTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COOLER_UPDATE);
        onCreate(db);
    }



    public static boolean IsAssetTrack(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_COOLER_UPDATE + " WHERE " + TRANSACTION_ID + " = ?";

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

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COOLER_UPDATE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }


    public static long insertCoolerUpdate(String dphID, String custID, String clmID, String temp, String remark, String clnID, byte[] image) {
        final SQLiteDatabase db = open();
        long id = -1;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(DPH_ID, dphID);
            values.put(CUST_ID, custID);
            values.put(IMAGE_DATA, image);
            values.put(CLM_ID, clmID);
            values.put(IS_UPDATE, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            id = db.insert(TABLE_COOLER_UPDATE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCoolerUpdate exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return id;
    }
    public static long insertCoolerUpdate(CustomCoolerUpdateDataModel model) {
        final SQLiteDatabase db = open();
        long id = -1;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(USER_ID, LoginSharedPref.getUsrId());
            values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
            values.put(CUST_ID, model.getCustId());
            values.put(TRANSACTION_ID, model.getTransId());
            values.put(IMAGE_DATA, model.getImage());
            values.put(CLM_ID, model.getClmID());
            values.put(ASSET_MASTER_ID, model.getAssetMasterId());
            values.put(IS_UPDATE, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            id = db.insert(TABLE_COOLER_UPDATE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCoolerUpdate exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return id;
    }


    public static long updateImage(byte[] image, long pKey) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA, image);
            id = db.update(TABLE_COOLER_UPDATE, values, ID + " = " + pKey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return id;
    }



    public static long updateStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_UPDATE, "Y");
            id = db.update(TABLE_COOLER_UPDATE, values,
                    ID + " = " + ids, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }


    public static ArrayList<CustomCoolerUpdateDataModel> getUpdatedList(String transactionID,String coolerID) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + CLM_ID + " = ? AND " + TRANSACTION_ID +" = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{coolerID,transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<CustomCoolerUpdateDataModel> getUpdatedImage(String pKey) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<CustomCoolerUpdateDataModel> getAllCoolerUpdatedData(String transactionID,String coolerID) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + TRANSACTION_ID + " = ? " + " AND " + CLM_ID  + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,coolerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<CustomCoolerUpdateDataModel> getActionHistoryCoolerUpdatedData(String transactionID) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + TRANSACTION_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static void deleteOneRecord(String clmID, String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_COOLER_UPDATE,CLM_ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{clmID, transId});

        db.close();

    }


    public static ArrayList<CustomCoolerUpdateDataModel> getNotUploadList() {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + IS_UPDATE + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setTransId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + TRANSACTION_ID +
                " = ?"  ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CustomCoolerUpdateDataModel> getAllCoolerUpdatedDataForAhHome(String coolerID) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + CLM_ID  + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{coolerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<CustomCoolerUpdateDataModel> getUpdatedListForAhHome(String coolerID) {

        ArrayList<CustomCoolerUpdateDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE + " WHERE " + CLM_ID + " = ?  "  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{coolerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomCoolerUpdateDataModel data = new CustomCoolerUpdateDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static boolean CheckIsDataAlreadyInDBorNot() {

        String selectQuery = "SELECT * FROM " + TABLE_COOLER_UPDATE   ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    @SuppressLint("Range")
    public static int GetTrackedAssetsCount() {
        int count = 0;

        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_COOLER_UPDATE;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }


}
