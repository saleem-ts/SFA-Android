package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;

import java.util.ArrayList;

public class SalesOrderHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_COLLECTION_HEADER = "tb_Sales_Order_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String CUS_ID = "cus_id";
    private static final String OTY_ID = "oty_id";
    private static final String CLR_ID = "clr_id";
    private static final String ORD_ROOM_NO = "ord_room_no";
    private static final String ORD_COLL_REMARKS = "ord_coll_remarks";
    private static final String ROT_ID = "rot_id";
    private static final String USR_ID = "usr_id";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String COLLECTION_DATE = "collection_date";
    private static final String COLLECTION_TIME = "collection_time";
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String SUBTOTAL = "sub_total";
    private static final String VAT = "vat";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String EXPECTED_DATE = "expected_date";
    private static final String TOTAL_AMOUNT = "total_amount";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String KEY1 = "Genkey";
    private static final String PASS = "pass";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";
    private static final String STATUS = "status";
    private static final String TYPE = "type";
    private static final String LPO_NUMBER = "lpo_number";
    private static final String MUST_SELL_APPROVAL_ID = "mstApprlId";
    private static final String OOA_ID = "ooa_id";
    private static final String PCH_ID = "pch_ID";
    private static final String MSA_ID = "msa_id";


    //Create table query
    private static final String CREATE_NEW_COLLECTION_HEADER_TABLE = "CREATE TABLE " + TABLE_NEW_COLLECTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CLR_COLLECTION_NUMBER + " TEXT,"
            + CUS_ID + " TEXT,"
            + OTY_ID + " TEXT,"
            + CLR_ID + " TEXT,"
            + ORD_ROOM_NO + " TEXT,"
            + ORD_COLL_REMARKS + " TEXT,"
            + VAT + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + EXPECTED_DATE + " TEXT,"
            + VOID_FLAG + " TEXT,"
            + VOID_DATE + " TEXT,"
            + SUBTOTAL + " TEXT,"
            + TOTAL_AMOUNT + " TEXT,"
            + ROT_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + COLLECTION_DATE + " TEXT,"
            + COLLECTION_TIME + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + MODE + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + TYPE + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + MUST_SELL_APPROVAL_ID + " TEXT,"
            + PCH_ID + " TEXT DEFAULT '',"
            + MSA_ID + " TEXT DEFAULT '',"
            + OOA_ID + " TEXT"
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

        db.execSQL(CREATE_NEW_COLLECTION_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_COLLECTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_COLLECTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertNewCollectionHeader(SalesOrderHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsSalesHeaderExits(model.getTransaction_id(), db);
            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTransaction_id());
                //values.put(CLR_COLLECTION_NUMBER, model.getClr_collection_number());
                values.put(CUS_ID, model.getCus_id());
                values.put(PAYMENT_TYPE,model.getPayment_type());
                values.put(OTY_ID, "");
                //values.put(ORD_ROOM_NO, model.getOrd_room_no());
                values.put(ORD_COLL_REMARKS, "");//model.getOrd_coll_remarks()
                //values.put(CLR_ID, model.getClr_id());
                values.put(ROT_ID, LoginSharedPref.getRouteId());
                values.put(USR_ID, LoginSharedPref.getUsrId());

                values.put(VOID_FLAG, "0");
                values.put(GEO_CODE,"");// model.getGeoCode());
                values.put(GEO_NAME, "");//model.getGeoName());
                values.put(VAT, "0.00");
                values.put(EXPECTED_DATE, "");
                values.put(SUBTOTAL, "0.00");
                values.put(TOTAL_AMOUNT, "0.00");
                values.put(KEY1, "");
                values.put(PASS, "");
                values.put(CREDITLIMITKEY1, "");
                values.put(CREDITLIMITPASS, "");
                values.put(OVERRIDETYPE, "");
                values.put(TYPE,model.getType());
                values.put(LPO_NUMBER, "");
                values.put(MSA_ID,model.getMsa_id());

            }
            else {
                values.put(MODE, model.getMode());
                values.put(VAT, model.getVat());
                values.put(SUBTOTAL,model.getSubTotal());
                values.put(TOTAL_AMOUNT, model.getTotalAmount());
                values.put(GEO_CODE, model.getGeoCode());
                values.put(GEO_NAME, model.getGeoName());
                values.put(PAYMENT_TYPE,model.getPayment_type());
                //values.put(KEY1, model.getKey());
                //values.put(PASS, model.getPass());
                //values.put(OVERRIDETYPE, model.getOverridetype());
            }
                values.put(MUST_SELL_APPROVAL_ID, model.getMustSellId());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
                values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
                values.put(UPLOAD_STATUS, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(TYPE,model.getType());
                values.put(OOA_ID,model.getOoa_id());
                values.put(MSA_ID,model.getMsa_id());


            if (tranid == 0) {

                pKey = (Long) db.insert(TABLE_NEW_COLLECTION_HEADER, null, values);
            } else {
                db.update(TABLE_NEW_COLLECTION_HEADER, values, TRANSACTION_ID + " = ?", new String[]{model.getTransaction_id()});
                pKey= Long.parseLong(model.getTransaction_id());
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

    public static long IsSalesHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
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

    public  static boolean IsOrderHeader(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk=false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }

    public static void updateSalesNumber(long pkey,String collectionNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER,collectionNumber);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static long GetSalesHeaderID(String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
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
    public static long GetSalesHeaderIDDb(SQLiteDatabase dbOuter,String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isTranExits;
    }

    public static long GetSalesHeaderID() {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }



    public static ArrayList<SalesOrderHeaderDataModel> getAllCollectionHeaderData(String transactionId) {

        ArrayList<SalesOrderHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderHeaderDataModel data = new SalesOrderHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setMustSellId(cursor.getString(cursor.getColumnIndex(MUST_SELL_APPROVAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesOrderHeaderDataModel> getNotUploadData() {

        ArrayList<SalesOrderHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + UPLOAD_STATUS + " = ?" +" AND " + VOID_FLAG + " ='0'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderHeaderDataModel data = new SalesOrderHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int updateUploadStatus(int pkey){
  int noOfRowUpdate = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            noOfRowUpdate = db.update(TABLE_NEW_COLLECTION_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return noOfRowUpdate;
    }

    public static void updateCollectionNumber(long pkey,String collectionNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER,collectionNumber);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateCreditlimitOverrideData(String key,String pass,String overridetype,String ooaid){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CREDITLIMITKEY1,key);
            values.put(CREDITLIMITPASS,pass);
            values.put(OVERRIDETYPE,overridetype);
            values.put(OOA_ID,ooaid);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateCreditDaysOverrideData(String key,String pass,String overridetype,String ooa_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(KEY1,key);
            values.put(PASS,pass);
            values.put(OVERRIDETYPE,overridetype);
            values.put(OOA_ID,ooa_id);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateRemarks(long pkey,String Remarks){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ORD_COLL_REMARKS,Remarks);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateRemarksDb(SQLiteDatabase dbOuter, long pkey,String Remarks){

        final SQLiteDatabase db = dbOuter;

            ContentValues values = new ContentValues();
            values.put(ORD_COLL_REMARKS,Remarks);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);

        
    }
    public static void updateLpo(long pkey,String lpoNumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(LPO_NUMBER,lpoNumber);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void updateLpoDb(SQLiteDatabase dbOuter, long pkey,String lpoNumber){

        final SQLiteDatabase db = dbOuter;

            ContentValues values = new ContentValues();
            values.put(LPO_NUMBER,lpoNumber);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);

        
    }

    public static void updateDeliveryDate(long pkey,String DelDate){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(EXPECTED_DATE,DelDate);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void updateDeliveryDateDb(SQLiteDatabase dbOuter, long pkey,String DelDate){

        final SQLiteDatabase db = dbOuter;
            ContentValues values = new ContentValues();
            values.put(EXPECTED_DATE,DelDate);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,TRANSACTION_ID + " = "+ pkey,null);

        
    }
    public static ArrayList<SalesOrderHeaderDataModel> getPendingCollectionHeaderData(String transactionId,String uploadStatus) {

        ArrayList<SalesOrderHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId,uploadStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderHeaderDataModel data = new SalesOrderHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(ORD_ROOM_NO)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static  void deleteCollection(int pKey){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_COLLECTION_HEADER,TRANSACTION_ID + " = "+ pKey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  void deletetrxnhdr(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_COLLECTION_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static  void deletetrxnhdr(SQLiteDatabase dbOuter){
        final SQLiteDatabase db = dbOuter;

            db.delete(TABLE_NEW_COLLECTION_HEADER,null,null);

        
    }


    public static void updatevoidflag(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG,"1");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_COLLECTION_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateHeaderAmount(double vat,double subtotal,double total){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VAT,vat);
            values.put(SUBTOTAL,subtotal);
            values.put(TOTAL_AMOUNT,total);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static CollectionHeaderDataModel getPDFSingleCollectionHeaderData(String pID) {

        CollectionHeaderDataModel data = new CollectionHeaderDataModel();
        String selectQuery = "SELECT clr_collection_number,created_date_time,mode FROM "
                + TABLE_NEW_COLLECTION_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A);
                data.setCreate_date_time(DateTimeUtils.parseTwoDateFormats(model));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

    public static ArrayList<SalesOrderHeaderDataModel> getAllSalesOrderHeaderData(String transactionId) {

        ArrayList<SalesOrderHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderHeaderDataModel data = new SalesOrderHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUser_id(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoid_date(cursor.getString(cursor.getColumnIndex(VOID_DATE)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setRot_ID(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCreated_by(cursor.getString(cursor.getColumnIndex(CREATED_BY)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setMustSellId(cursor.getString(cursor.getColumnIndex(MUST_SELL_APPROVAL_ID)));
                data.setOoa_id(cursor.getString(cursor.getColumnIndex(OOA_ID)));
                data.setPch_ID(cursor.getString(cursor.getColumnIndex(PCH_ID)));
                data.setMsa_id(cursor.getString(cursor.getColumnIndex(MSA_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesOrderHeaderDataModel> getAllSalesOrderHeaderDataDb(SQLiteDatabase dbOuter,String transactionId) {

        ArrayList<SalesOrderHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderHeaderDataModel data = new SalesOrderHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUser_id(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setTotalAmount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setSubTotal(cursor.getString(cursor.getColumnIndex(SUBTOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoid_date(cursor.getString(cursor.getColumnIndex(VOID_DATE)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                data.setExpectedDate(cursor.getString(cursor.getColumnIndex(EXPECTED_DATE)));
                data.setRot_ID(cursor.getString(cursor.getColumnIndex(ROT_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setUpdate_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCreate_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setCreated_by(cursor.getString(cursor.getColumnIndex(CREATED_BY)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setMustSellId(cursor.getString(cursor.getColumnIndex(MUST_SELL_APPROVAL_ID)));
                data.setOoa_id(cursor.getString(cursor.getColumnIndex(OOA_ID)));
                data.setPch_ID(cursor.getString(cursor.getColumnIndex(PCH_ID)));
                data.setMsa_id(cursor.getString(cursor.getColumnIndex(MUST_SELL_APPROVAL_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        return model;
    }
    public static String getOrderNumber() {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getOrderNumberDb(SQLiteDatabase dbOuter) {
        String name = "";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_HEADER ;
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                name = cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return name;
    }
    public static String getOrderNumberForQualification(String transactionId) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT "+ CLR_COLLECTION_NUMBER + " FROM " + TABLE_NEW_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static void updateMSA_ID(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(MSA_ID,id);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatePCH_ID(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(PCH_ID,id);
            db.update(TABLE_NEW_COLLECTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

}
