package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.outofstk.outofstockdetail.OutOfStockDetailArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockPricingHeaderDataModel;

import java.util.ArrayList;

public class OutOfStockHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_OUTOFSTOCK_HEADER = "tb_OOS_header";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String DPH_ID = "dph_id";
    private static final String ROT_ID = "rot_id";
    private static final String BRAND_ID = "brand_id";
    private static final String UCP_ID = "ucp_id";
    private static final String CREATED_DATE_OOS = "created_date_OOS";
    private static final String COMPLETED_DATE_OOS = "completed_date_OOS";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String MODE = "mode";


    //Create table query
    private static final String CREATE_OUTOFSTOCK_HEADER = "CREATE TABLE " + TABLE_OUTOFSTOCK_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT NOT NULL,"
            + BRAND_ID + " TEXT NOT NULL,"
            + UCP_ID + " TEXT ,"
            + ROT_ID + " TEXT NOT NULL,"
            + DPH_ID + " TEXT NOT NULL,"
            + CREATED_DATE_OOS + " TEXT ,"
            + COMPLETED_DATE_OOS + " TEXT ,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + MODE + " TEXT"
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

        db.execSQL(CREATE_OUTOFSTOCK_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUTOFSTOCK_HEADER);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_OUTOFSTOCK_HEADER);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OUTOFSTOCK_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertOutOfStockHeader(OutOfStockPricingHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsOutOfStockHeaderExits(model.getTransactionID(), model.getBrandId(), db);
            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CUS_ID, model.getCusId());
                values.put(USR_ID, model.getUsrId());
                values.put(BRAND_ID, model.getBrandId());
//                values.put(UCP_ID, model.getUcpId());
                values.put(ROT_ID, model.getRotId());
                values.put(DPH_ID, model.getDphId());
            } else {

            }
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_DATE_OOS, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(MODE, model.getMode());

            if (tranid == 0) {
                pKey = (long) db.insert(TABLE_OUTOFSTOCK_HEADER, null, values);
                Log.d("tras", model.getTransactionID());
            } else {
                db.update(TABLE_OUTOFSTOCK_HEADER, values, TRANSACTION_ID + " = ?", new String[]{model.getTransactionID()});
                pKey = Long.parseLong(model.getTransactionID());
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static long IsOutOfStockHeaderExits(String tranID, String brandName, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_ID + " = ? ";
        // Open database for Read / Write;
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID, brandName});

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
    public static long IsOutOfStockHeader(String tranID, String brandName) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_ID + " = ? ";
        // Open database for Read / Write;
        // Open database for Read / Write
           final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID, brandName});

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

    public static void updateCreatedDate(long pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
//            long date = IsDateExits(transactionId,BrandId,db);
//            if (date == 0) {
            values.put(CREATED_DATE_OOS, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM));
            db.update(TABLE_OUTOFSTOCK_HEADER, values, ID + " = " + pkey, null);
//            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateCompletedDate(long pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
//            long date = IsDateExits(transactionId,BrandId,db);
//            if (date == 0) {
            values.put(COMPLETED_DATE_OOS, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM));
            db.update(TABLE_OUTOFSTOCK_HEADER, values, ID + " = " + pkey, null);
//            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<OutOfStockPricingHeaderDataModel> getAllBrandNotUploaded() {

        ArrayList<OutOfStockPricingHeaderDataModel> brandList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockPricingHeaderDataModel data = new OutOfStockPricingHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setUcpId(cursor.getString(cursor.getColumnIndex(UCP_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRotId(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setBrandId(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                brandList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandList;
    }

    public static ArrayList<OutOfStockPricingHeaderDataModel> getAllBrandData(String id) {

        ArrayList<OutOfStockPricingHeaderDataModel> brandList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockPricingHeaderDataModel data = new OutOfStockPricingHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setUcpId(cursor.getString(cursor.getColumnIndex(UCP_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setRotId(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setBrandId(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE_OOS)));
                data.setCompletedDate(cursor.getString(cursor.getColumnIndex(COMPLETED_DATE_OOS)));
                brandList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandList;
    }

    public static void updateOutOfStockUploadStatus(String id) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_OUTOFSTOCK_HEADER, values, ID + " = " + id, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + TRANSACTION_ID +
                " = ? ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static void deleteOutOfStockHeader(String transId,String BrandId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_OUTOFSTOCK_HEADER,TRANSACTION_ID + " = "+ transId + " and " + BRAND_ID + " = " + BrandId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static long GetPkey(String tranID,String brandId) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER+ " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID,brandId});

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

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_OUTOFSTOCK_HEADER ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<OutOfStockDetailArrayList> getItemData() {

        ArrayList<OutOfStockDetailArrayList> model = new ArrayList<>();
//        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_OUTOFSTOCK_HEADER + " GROUP BY  " + CUS_ID + " ORDER BY " + CREATED_DATE + " DESC";
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_OUTOFSTOCK_HEADER + " WHERE " + COMPLETED_DATE_OOS + " IS NOT NULL ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDetailArrayList data = new OutOfStockDetailArrayList();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setBrdId(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
