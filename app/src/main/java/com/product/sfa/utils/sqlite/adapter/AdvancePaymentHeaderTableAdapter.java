package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;

import java.util.ArrayList;

public class AdvancePaymentHeaderTableAdapter {

    private static final String TAG = "AdvancePaymentHeaderDBAdapter";
    //AdvPaymentHeaderDataModel
    //Table Name
    private static final String TABLE_ADV_PAYMENT_HEADER = "tb_Adv_payment_Header";

    //Columns
    private static final String ID = "id";
    private static final String ADV_PAYMENT_ID = "adv_payment_id";
    private static final String CUS_ID = "cus_ID";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TOTAL_COLLECTED_AMT = "total_collected_amt";
    private static final String BANK_ID = "bank_id";
    private static final String BANK_NAME = "bank_name";
    private static final String PAYMENT_MODE = "payment_mode";
    private static final String CASH_SUB_TYPE = "cash_sub_type";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String CHEQUE_NO = "cheque_no";
    private static final String CHEQUE_DATE = "cheque_date";
    private static final String GEO_CODES = "geo_codes";
    private static final String GEO_NAME = "geo_name";
    private static final String CREATION_MODE = "creation_mode";
    private static final String IMAGE_1 = "image1";
    private static final String IMAGE1_URL = "image1_url";
    private static final String IMAGE1_STATUS = "image1_status";
    private static final String IMAGE_2 = "image2";
    private static final String IMAGE2_URL = "image2_url";
    private static final String IMAGE2_STATUS = "image2_status";
    private static final String COMMENTS = "comments";
    private static final String STATUS = "status";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String CASH_RECEIPT_IMAGE = "cash_receipt_image";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String COLLECTION_DATE = "collection_date";
    private static final String COLLECTION_TIME = "collection_time";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String VOIDKEY1 = "voidGenkey";
    private static final String VOIDPASS = "voidpass";

    private static final String CREATE_ADV_PAYMENT_TABLE = "CREATE TABLE " + TABLE_ADV_PAYMENT_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ADV_PAYMENT_ID + " TEXT NOT NULL UNIQUE,"
            + CUS_ID + " TEXT NOT NULL,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + TOTAL_COLLECTED_AMT + " TEXT NOT NULL,"
            + BANK_ID + " TEXT,"
            + BANK_NAME + " TEXT,"
            + PAYMENT_MODE + " TEXT NOT NULL,"
            + CASH_SUB_TYPE + " TEXT NOT NULL,"
            + CHEQUE_NO + " TEXT,"
            + CHEQUE_DATE + " TEXT,"
            + VOID_FLAG + " TEXT NOT NULL,"
            + VOID_DATE + " TEXT,"
            + GEO_CODES + " TEXT,"
            + GEO_NAME + " TEXT,"
            + CREATION_MODE + " TEXT,"
            + IMAGE_1 + " BLOB,"
            + IMAGE1_URL + " TEXT,"
            + IMAGE1_STATUS + " TEXT,"
            + IMAGE_2 + " BLOB,"
            + IMAGE2_URL + " TEXT,"
            + IMAGE2_STATUS + " TEXT,"
            + COMMENTS + " TEXT,"
            + STATUS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + CASH_RECEIPT_IMAGE + " BLOB,"
            + COLLECTION_DATE + " TEXT,"
            + COLLECTION_TIME + " TEXT,"
            + CREATED_DATE + " TEXT NOT NULL,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + VOIDKEY1 + " TEXT,"
            + VOIDPASS + " TEXT"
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

        db.execSQL(CREATE_ADV_PAYMENT_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ADV_PAYMENT_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ADV_PAYMENT_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertArCollectionHeaderData(AdvPaymentHeaderDataModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(ADV_PAYMENT_ID, data.getAdvPaymentID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(TOTAL_COLLECTED_AMT, data.getTotalCollectedAmount());
            values.put(BANK_ID, data.getBankID());
            values.put(BANK_NAME, data.getBankName());
            values.put(PAYMENT_MODE, data.getPaymentMode());
            values.put(CASH_SUB_TYPE, data.getCashSubType());
            values.put(VOID_FLAG, "0");
            values.put(CHEQUE_NO, data.getChequeNo());
            values.put(CHEQUE_DATE, data.getChequeDate());
            values.put(GEO_CODES, data.getGeoCodes());
            values.put(GEO_NAME, data.getGeoName());
            values.put(CREATION_MODE, data.getCreationMode());
            byte[] decodedByte1 = Base64.decode(data.getImage1(), 0);
            //Bitmap bitmap = BitmapFactory.decodeByteArray(decodedByte1, 0, decodedByte1.length);
            values.put(IMAGE_1, decodedByte1);
            values.put(IMAGE1_STATUS, Variables.STATUS_DB_INSERTED);
            byte[] decodedByte2 = Base64.decode(data.getImage2(), 0);
            values.put(IMAGE_2, decodedByte2);
            values.put(COMMENTS, data.getComment());
            values.put(IMAGE2_STATUS, Variables.STATUS_DB_INSERTED);
            values.put(STATUS, Variables.STATUS_DB_INSERTED);
            values.put(SIGNATURE_IMG, data.getSignature());
            byte [] decodedByte3 = Base64.decode(data.getCashReceiptImage(),0);
            values.put(CASH_RECEIPT_IMAGE, decodedByte3);
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            row = db.insert(TABLE_ADV_PAYMENT_HEADER, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }


    public static long advPayementUpdateStatus(long id, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }
    public static float getAdvancePaymentCount() {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ADV_PAYMENT_HEADER + " WHERE " + STATUS + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{"0"});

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
    public static long arCollectionImage1UpdateStatus(long id, String status, String url) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE1_STATUS, status);
        values.put(IMAGE1_URL, url);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }

    public static long arCollectionImage2UpdateStatus(long id, String status, String url) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE2_STATUS, status);
        values.put(IMAGE2_URL, url);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }

    public static ArrayList<AdvPaymentHeaderDataModel> getAdvPaymentHeaderData(String status) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + STATUS + " = ?" + " ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                DateTimeModel dateModel = new DateTimeModel();
                String date = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                dateModel.setValue(date);
                dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                String dateNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                data.setCreatedDate(dateNewFormat);
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));

                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                //data.setVoidDate(cursor.getString(cursor.getColumnIndex(VOID_DATE)));
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
//                String imgBase64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE)), Base64.DEFAULT);
//                data.setImage1(imgBase64);

                String imgBase65 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE)), Base64.DEFAULT);
                data.setCashReceiptImage(imgBase65);
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getArCollectionChequeImage1(String status) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();//+ CUS_ID + " = ?" + " AND "
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + IMAGE1_STATUS + " = ? AND " + IMAGE_1 + " IS NOT NULL";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static boolean IsArHeader(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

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

    public static long updateImage1UrlAndStatus(Integer id, String url, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE1_STATUS, status);
        values.put(IMAGE1_URL, url);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }


    public static ArrayList<ARCollectionHeaderDataModel> getArCollectionChequeImage2(String status, String cusID) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT " + IMAGE_2 + ", " + IMAGE2_STATUS + ", " + IMAGE2_URL + " FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, status});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img1Base64);
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static long updateImage2UrlAndStatus(Integer id, String url, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE2_STATUS, status);
        values.put(IMAGE2_URL, url);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
        return rowId;
    }

    public static ArrayList<AdvPaymentHeaderDataModel> getAllAdvPaymentHeaderData(String transactionId) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + TRANSACTION_ID + " = ?  ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }



    public static ArrayList<AdvPaymentHeaderDataModel> getAllAdvPaymentHeaderData(String transactionId, String cusID) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + CUS_ID + " = ?  ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId, cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    //    public static ArrayList<ARCollectionHeaderDataModel> getAllCashData() {
//        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " = ?";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{"CASH"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
//                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
//                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
//                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
//                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
//                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
//                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
//                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
//                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
//                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
//                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
//                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
//                data.setImage1(img1Base64);
//                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
//                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
//                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
//                data.setImage2(img2Base64);
//                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
//                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
//                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
//                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
//
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        db.close();
//        return model;
//    }
    public static ArrayList<AdvPaymentHeaderDataModel> getAllChequeData(String paymentMode, String transactionId) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + PAYMENT_MODE + " = ? AND " + TRANSACTION_ID + " = ? ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{paymentMode, transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static long updateARCollectionID(long pKey, String apID) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ADV_PAYMENT_ID, apID);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_ADV_PAYMENT_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(pKey)
                }
        );
        db.close();
        return rowId;
    }

    public static void deleteArCollection(int Pkey) {
        final SQLiteDatabase db = open();
        db.delete(TABLE_ADV_PAYMENT_HEADER, ID + " = " + Pkey, null);
        db.close();
    }

    public static byte[] getSingleImage(int Pkey) {

        String selectQuery = "SELECT image1 FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(IMAGE_1));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static byte[] getCashImage(int Pkey) {

        String selectQuery = "SELECT cash_receipt_image FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static void updatevoidflag(int pkey,String Genkey,String pass) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_ADV_PAYMENT_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ARCollectionHeaderDataModel getPDFSingleArCollectionHeaderData(String pKey) {
        ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                model.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A);
                data.setCreatedDate(DateTimeUtils.parseTwoDateFormats(model));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return data;
    }


    public static int getCountWithCondition(String pkey, String cusID) {

        String selectQuery = "SELECT id FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + ID + " > ? AND " + CUS_ID + " = ? AND " +
                VOID_FLAG + " = ?";

        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey, cusID,"0"});
        if (cursor != null && cursor.getColumnCount() != 0) {
            count = cursor.getCount();
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static void updatevoidflagAH(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(CREATION_MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_ADV_PAYMENT_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static float getCollectedSum(String paymentMode) {
        float amount = 0;
        if (paymentMode.length() == 0) {
            String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_ADV_PAYMENT_HEADER;


            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(sumQuery, null);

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
        } else {
            String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM "
                    + TABLE_ADV_PAYMENT_HEADER + " WHERE " + PAYMENT_MODE + " = ?";


            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(sumQuery, new String[]{paymentMode});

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

    }

    public static float getDoneCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ADV_PAYMENT_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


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

    public static int getChequeTypeCount(String paymentMode) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_ADV_PAYMENT_HEADER +
                " Where " + PAYMENT_MODE + " = ?  and void_flag=0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{paymentMode});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static int getPaymentTypeCountWithType(String subType) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_ADV_PAYMENT_HEADER +
                " Where " + CASH_SUB_TYPE + " = ? and void_flag=0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{subType});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static int getTotalCount() {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_ADV_PAYMENT_HEADER +" where void_flag=0" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static float getArTotalChequeAmount(String paymentMode) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + PAYMENT_MODE + " = ? and void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{paymentMode});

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
    public static float getArTotalCashAmountWithType(String cashType) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + CASH_SUB_TYPE + " = ? and void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{cashType});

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

    public static float getArTotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_ADV_PAYMENT_HEADER +" where void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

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

    public static ArrayList<AdvPaymentHeaderDataModel> getAllAdvPaymentKpiData(String cashType) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE  cash_sub_type IN ("+ cashType +") and   void_flag=0 ORDER BY created_date desc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(COLLECTION_DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<AdvPaymentHeaderDataModel> getAllAdvancePaymentHeaderDataForAhHome() {

        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " ORDER BY " + CREATED_DATE + " DESC";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<AdvPaymentHeaderDataModel> getAllChequeDataForAhHome(String paymentMode) {
        ArrayList<AdvPaymentHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ADV_PAYMENT_HEADER + " WHERE " + PAYMENT_MODE + " = ?   ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{paymentMode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AdvPaymentHeaderDataModel data = new AdvPaymentHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAdvPaymentID(cursor.getString(cursor.getColumnIndex(ADV_PAYMENT_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPaymentModeSub(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}

