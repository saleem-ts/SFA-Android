package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import java.util.ArrayList;

public class ARCollectionHeaderTableAdapter {

    private static final String TAG = "ARCollectionHeaderDBAdapter";

    //Table Name
    private static final String TABLE_AR_COLLECTION_HEADER = "tb_AR_Collection_Header";

    //Columns
    private static final String ID = "id";
    private static final String AR_COLLECTION_ID = "ar_collection_id";
    private static final String CUS_ID = "cus_ID";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TOTAL_COLLECTED_AMT = "total_collected_amt";
    private static final String TOTAL_BALANCE_AMT = "total_balance_amt";
    private static final String BANK_ID = "bank_id";
    private static final String BANK_NAME = "bank_name";
    private static final String PAYMENT_MODE = "payment_mode";
    private static final String CASH_SUB_TYPE = "cash_sub_type";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String CHEQUE_NO = "cheque_no";
    private static final String CHEQUE_DATE = "cheque_date";
    private static final String CASH_RECEIPT_IMAGE = "cash_receipt_image";
    private static final String CASH_RECEIPT_IMAGE_2 = "cash_receipt_image2";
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
    private static final String CREATED_DATE = "created_date";
    private static final String COLLECTION_DATE = "collection_date";
    private static final String COLLECTION_TIME = "collection_time";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String VOIDKEY1 = "voidGenkey";
    private static final String VOIDPASS = "voidpass";
    private static final String DUPL_STATUS = "dupl_status";
    private static final String SELECTED_CURRENCY = "selected_currency";
    private static final String BASE_AMOUNT = "base_amount";
    private static final String CONVERSION_FACTOR = "conversion_factor";

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_AR_COLLECTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + AR_COLLECTION_ID + " TEXT  NOT NULL UNIQUE,"
            + CUS_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + TOTAL_BALANCE_AMT + " TEXT NOT NULL,"
            + TOTAL_COLLECTED_AMT + " TEXT NOT NULL,"
            + BANK_ID + " TEXT,"
            + BANK_NAME + " TEXT,"
            + PAYMENT_MODE + " TEXT NOT NULL,"
            + CASH_SUB_TYPE + " TEXT NOT NULL,"
            + CHEQUE_NO + " TEXT,"
            + CHEQUE_DATE + " TEXT,"
            + CASH_RECEIPT_IMAGE + " BLOB,"
            + CASH_RECEIPT_IMAGE_2 + " BLOB,"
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
            + COLLECTION_DATE + " TEXT,"
            + COLLECTION_TIME + " TEXT,"
            + CREATED_DATE + " TEXT NOT NULL,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + VOIDKEY1 + " TEXT,"
            + VOIDPASS + " TEXT,"
            + DUPL_STATUS + " TEXT,"
            + SELECTED_CURRENCY + " TEXT,"
            + CONVERSION_FACTOR + " TEXT,"
            + BASE_AMOUNT + " TEXT"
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

        db.execSQL(CREATE_AR_COLLECTION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR_COLLECTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AR_COLLECTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertArCollectionHeaderData(ARCollectionHeaderDataModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(AR_COLLECTION_ID, data.getArCollectionID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(TOTAL_BALANCE_AMT, data.getTotalBalanceAmount());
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
            values.put(IMAGE_1, decodedByte1); //cheque image1
            values.put(IMAGE1_STATUS, Variables.STATUS_DB_INSERTED);
            byte[] decodedByte2 = Base64.decode(data.getImage2(), 0);
            values.put(IMAGE_2, decodedByte2); //cheque image2
            values.put(COMMENTS, data.getComment());
            values.put(IMAGE2_STATUS, Variables.STATUS_DB_INSERTED);
            values.put(STATUS, Variables.STATUS_DB_INSERTED);
            values.put(SIGNATURE_IMG, data.getSignature());//signature
            byte [] decodedByte3 = Base64.decode(data.getCashReceiptImage(),0);
            values.put(CASH_RECEIPT_IMAGE, decodedByte3);  //Pos,hc,op image1
            byte [] decodedByte4 = Base64.decode(data.getCashReceiptImage2(),0);
            values.put(CASH_RECEIPT_IMAGE_2, decodedByte4);  //pos,hc,op image2
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(DUPL_STATUS,"N");
            values.put(SELECTED_CURRENCY,data.getSelectedCurrency());
            values.put(CONVERSION_FACTOR,data.getConversionFactor());
            values.put(BASE_AMOUNT,data.getBaseAmt());
            row = db.insert(TABLE_AR_COLLECTION_HEADER, null, values);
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

  public static long insertArCollectionHeaderData(SQLiteDatabase db,ARCollectionHeaderDataModel data) {

        long row = 0;

            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(CUS_ID, data.getCusID());
            values.put(AR_COLLECTION_ID, data.getArCollectionID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(TOTAL_BALANCE_AMT, data.getTotalBalanceAmount());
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
            values.put(IMAGE_1, decodedByte1); //cheque image1
            values.put(IMAGE1_STATUS, Variables.STATUS_DB_INSERTED);
            byte[] decodedByte2 = Base64.decode(data.getImage2(), 0);
            values.put(IMAGE_2, decodedByte2); //cheque image2
            values.put(COMMENTS, data.getComment());
            values.put(IMAGE2_STATUS, Variables.STATUS_DB_INSERTED);
            values.put(STATUS, Variables.STATUS_DB_INSERTED);
            values.put(SIGNATURE_IMG, data.getSignature());//signature
            byte [] decodedByte3 = Base64.decode(data.getCashReceiptImage(),0);
            values.put(CASH_RECEIPT_IMAGE, decodedByte3);  //Pos,hc,op image1
            byte [] decodedByte4 = Base64.decode(data.getCashReceiptImage2(),0);
            values.put(CASH_RECEIPT_IMAGE_2, decodedByte4);  //pos,hc,op image2
            values.put(COLLECTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(COLLECTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(DUPL_STATUS,"N");
            values.put(SELECTED_CURRENCY,data.getSelectedCurrency());
            values.put(CONVERSION_FACTOR,data.getConversionFactor());
            values.put(BASE_AMOUNT,data.getBaseAmt());
            row = db.insert(TABLE_AR_COLLECTION_HEADER, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }

        return row;
    }


    public static void updateDuplicateStatus(String pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_AR_COLLECTION_HEADER + " SET DUPL_STATUS = 'Y'  WHERE ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getDuplicateStatus(String pkey) {
        String count = "N";


        String sumQuery = "Select ifnull(dupl_status,'N') as dupl_status from tb_AR_Collection_Header where id="+pkey+"";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getString(cursor.getColumnIndex("dupl_status"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static long arCollectionUpdateStatus(long id, String status) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, status);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }

    public static long arCollectionImage1UpdateStatus(long id, String status, String url) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE1_STATUS, status);
        values.put(IMAGE1_URL, url);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION_HEADER,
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
                TABLE_AR_COLLECTION_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getArCollectionHeaderData(String status) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + STATUS + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{status});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);  //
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
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                //data.setCashReceiptImage(cursor.getString(cursor.getColumnIndex(CASH_RECEIPT_IMAGE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                String imgBase64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE)), Base64.DEFAULT);
                data.setCashReceiptImage(imgBase64);
                String imgBase64_2 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE_2)), Base64.DEFAULT);
                data.setCashReceiptImage2(imgBase64_2);
               // data.setCashReceiptImage(cursor.getString(cursor.getColumnIndex(CASH_RECEIPT_IMAGE)));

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
                data.setSelectedCurrency(cursor.getString(cursor.getColumnIndex(SELECTED_CURRENCY)));
                data.setConversionFactor(cursor.getString(cursor.getColumnIndex(CONVERSION_FACTOR)));
                data.setBaseAmt(cursor.getString(cursor.getColumnIndex(BASE_AMOUNT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static float getARCount(String transactionId) {
            float amount = 0;

            String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                    + TABLE_AR_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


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
    public static ArrayList<ARCollectionHeaderDataModel> getArCollectionChequeImage1(String status) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();//+ CUS_ID + " = ?" + " AND "
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + IMAGE1_STATUS + " = ? AND " + IMAGE_1 + " IS NOT NULL";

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

        String selectQuery = "SELECT 1 FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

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
                TABLE_AR_COLLECTION_HEADER,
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
        String selectQuery = "SELECT " + IMAGE_2 + ", " + IMAGE2_STATUS + ", " + IMAGE2_URL + " FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ?" + " AND " + STATUS + " = ?";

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
                TABLE_AR_COLLECTION_HEADER,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
        return rowId;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getAllArCollectionHeaderData(String transactionId) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ? ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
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
                data.setPaymentModeSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getAllArCollectionHeaderData(String transactionId, String cusID) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + TRANSACTION_ID + " = ? AND " + CUS_ID + " = ?   ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId, cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                data.setGeoCodes(cursor.getString(cursor.getColumnIndex(GEO_CODES)));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_1)), Base64.DEFAULT);
                data.setImage1(img1Base64);
                data.setImage1Status(cursor.getString(cursor.getColumnIndex(IMAGE1_STATUS)));
                data.setImage1URL(cursor.getString(cursor.getColumnIndex(IMAGE1_URL)));
                String img2Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_2)), Base64.DEFAULT);
                data.setImage2(img2Base64);
                //data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setImage2Status(cursor.getString(cursor.getColumnIndex(IMAGE2_STATUS)));
                data.setImage2URL(cursor.getString(cursor.getColumnIndex(IMAGE2_URL)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setComment(cursor.getString(cursor.getColumnIndex(COMMENTS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setSelectedCurrency(cursor.getString(cursor.getColumnIndex(SELECTED_CURRENCY)));
                data.setBaseAmt(cursor.getString(cursor.getColumnIndex(BASE_AMOUNT)));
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
    public static ArrayList<ARCollectionHeaderDataModel> getAllChequeData(String paymentMode, String transactionId) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " = ? AND " + TRANSACTION_ID + " = ? ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{paymentMode, transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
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
                data.setPaymentModeSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static long updateARCollectionID(long pKey, String arID) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(AR_COLLECTION_ID, arID);
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        long rowId = db.update(
                TABLE_AR_COLLECTION_HEADER,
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
        db.delete(TABLE_AR_COLLECTION_HEADER, ID + " = " + Pkey, null);
        db.close();
    }

    public static String getCollectedCashAmount(int Pkey) {

        String selectQuery = "SELECT TOTAL_COLLECTED_AMT FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " in( 'CASH','C') AND " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String amount = "0";
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }

    public static String getPaymentModeFormCollectionHeader(int Pkey) {

        String selectQuery = "SELECT PAYMENT_MODE FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE  " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String amount = "0";
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex(PAYMENT_MODE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }

    public static void updatevoidflag(int pkey,String GenKey,String pass) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, GenKey);
            values.put(VOIDPASS, pass);
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_AR_COLLECTION_HEADER, values, ID + " = " + pkey, null);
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
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pKey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex(PAYMENT_MODE)));
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
                data.setTime(cursor.getString(cursor.getColumnIndex(COLLECTION_TIME)));
                data.setCreatedDate(DateTimeUtils.parseTwoDateFormats(model));
                data.setCreationMode(cursor.getString(cursor.getColumnIndex(CREATION_MODE)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex(CHEQUE_NO)));
                //data.setChequeDate(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                if(!cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)).equals("")) {
                    DateTimeModel model1 = new DateTimeModel();
                    model1.setValue(cursor.getString(cursor.getColumnIndex(CHEQUE_DATE)));
                    model1.setFromFormat(DateTimeModel.YYYYMMDD);
                    model1.setToFormat(DateTimeModel.DD_MM_YYYY_2);
                    data.setChequeDate(DateTimeUtils.parseTwoDateFormats(model1));
                }
                else
                {
                    data.setChequeDate("");
                }
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return data;
    }


    public static int getCountWithCondition(String pkey, String cusID) {

        String selectQuery = "SELECT id FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + ID + " > ? AND " + CUS_ID + " = ? AND " +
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

    public static int getCountWithConditionForLast(String createddate, String cusID) {

        String selectQuery = "Select created_date from (" +
                "select id,transaction_id,created_date,'AR' as 'type' from tb_AR_Collection_Header where cus_id='"+cusID+"' and void_flag=0 " +
                "union select id,transaction_id,created_date,'Adv' as 'type' from tb_Adv_payment_Header where cus_id='"+cusID+"' and void_flag=0 " +
                "union select id,transaction_id,created_date,'Sales' as 'type' from tb_InvoiceHeader where cus_id='"+cusID+"' and void_flag=0 ) " +
                "where created_date>'"+createddate+"'  order by created_date desc";

        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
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

public static int getCountWithConditionForLastDb(SQLiteDatabase dbOuter, String createddate, String cusID) {

        String selectQuery = "Select created_date from (" +
                "select id,transaction_id,created_date,'AR' as 'type' from tb_AR_Collection_Header where cus_id='"+cusID+"' and void_flag=0 " +
                "union select id,transaction_id,created_date,'Adv' as 'type' from tb_Adv_payment_Header where cus_id='"+cusID+"' and void_flag=0 " +
                "union select id,transaction_id,created_date,'Sales' as 'type' from tb_InvoiceHeader where cus_id='"+cusID+"' and void_flag=0 ) " +
                "where created_date>'"+createddate+"'  order by created_date desc";

        int count = 0;
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null && cursor.getColumnCount() != 0) {
            count = cursor.getCount();
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cursor.moveToNext();
            }
            cursor.close();
        }
        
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
            db.update(TABLE_AR_COLLECTION_HEADER, values, ID + " = " + pkey, null);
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
            String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER;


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
                    + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " = ?";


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
    public static byte[] getChequeImage1(int Pkey) {

        String selectQuery = "SELECT image1 FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE "  + ID + " = ?";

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
    public static byte[] getChequeImage2(int Pkey) {

        String selectQuery = "SELECT image2 FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(IMAGE_2));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static String getSignatureImage(int Pkey) {
        String selectQuery = "SELECT signature_img FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static byte[] getImageReceipt(int Pkey) {
        String selectQuery = "SELECT cash_receipt_image FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE "  + ID + " = ?";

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

    public static byte[] getImageReceipt2(int Pkey) {

        String selectQuery = "SELECT cash_receipt_image2 FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(CASH_RECEIPT_IMAGE_2));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static int getChequeTypeCount(String paymentMode) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_AR_COLLECTION_HEADER +
                " Where " + PAYMENT_MODE + " = ? and void_flag=0";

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


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_AR_COLLECTION_HEADER +
                " Where " + CASH_SUB_TYPE + " = ?  and void_flag=0";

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


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_AR_COLLECTION_HEADER +" where void_flag=0";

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

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " = ? and void_flag=0";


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

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CASH_SUB_TYPE + " = ? and void_flag=0";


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
    public static float getArKPITotalCashAmountWithType(String cashType) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + BASE_AMOUNT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CASH_SUB_TYPE + " = ? and void_flag=0";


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

    public static float getArKPIBASETotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + BASE_AMOUNT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER+" where void_flag=0";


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
    }public static float getArTotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_COLLECTED_AMT + ") TOTAL" + " FROM " + TABLE_AR_COLLECTION_HEADER+" where void_flag=0";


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

    public static ArrayList<ARCollectionHeaderDataModel> getAllArCollectionKpiData(String cashType) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE cash_sub_type IN ("+ cashType +")  and void_flag=0 ORDER BY created_date desc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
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
                data.setPaymentModeSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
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
    public static ArrayList<ARCollectionHeaderDataModel> getAllCollectionChequeDetailsKpiData() {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "select  A.* from "+
        " (select cheque_no,bank_name,ifnull(total_collected_amt,0) as amount,cheque_date,'AR' as type from tb_AR_Collection_Header where cash_sub_type='CH' and void_flag=0 " +
        " union select cheque_no,bank_name,ifnull(total_collected_amt,0) as amount,cheque_date,'AP' as Type from tb_Adv_payment_Header where cash_sub_type='CH'"+
        " and void_flag=0)A order by  cheque_date asc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setBankName(cursor.getString(cursor.getColumnIndex("bank_name")));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex("amount")));
                data.setChequeNo(cursor.getString(cursor.getColumnIndex("cheque_no")));
                data.setChequeDate(cursor.getString(cursor.getColumnIndex("cheque_date")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static int getTotalChequeCount() {
        int count = 0;


        String sumQuery = "select  count(*) as chqcount from " +
        " (select cheque_no,bank_name,ifnull(total_collected_amt,0) as amount,cheque_date,'AR' as type from tb_AR_Collection_Header where cash_sub_type='CH' and void_flag=0 "+
        " union select cheque_no,bank_name,ifnull(total_collected_amt,0) as amount,cheque_date,'AP' as Type from tb_Adv_payment_Header where cash_sub_type='CH' " +
        " and void_flag=0)A ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("chqcount"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static float getTotalChequeAmount() {
        float amount = 0;

        String sumQuery = "select  sum(cast(amount as double)) as totalchqamt from " +
        " (select cheque_no,bank_name,cast(ifnull(total_collected_amt,0) as double) as amount,cheque_date,'AR' as type from tb_AR_Collection_Header where cash_sub_type='CH' and void_flag=0 " +
        " union select cheque_no,bank_name,cast(ifnull(total_collected_amt,0) as double) as amount,cheque_date,'AP' as Type from tb_Adv_payment_Header where cash_sub_type='CH' " +
        " and void_flag=0)A ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("totalchqamt"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static ArrayList<ARCollectionHeaderDataModel> getAllChequeDataforAhHome(String paymentMode) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + PAYMENT_MODE + " = ?   ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{paymentMode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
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
                data.setPaymentModeSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setBaseAmt(cursor.getString(cursor.getColumnIndex(BASE_AMOUNT)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<ARCollectionHeaderDataModel> getAllArCollectionHeaderDataForAhHome() {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_COLLECTION_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setBankID(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setBankName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex(TOTAL_BALANCE_AMT)));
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
                data.setPaymentModeSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setBaseAmt(cursor.getString(cursor.getColumnIndex(BASE_AMOUNT)));
                data.setBaseAmt(cursor.getString(cursor.getColumnIndex(BASE_AMOUNT)));
                data.setSelectedCurrency(cursor.getString(cursor.getColumnIndex(SELECTED_CURRENCY)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<ARCollectionHeaderDataModel> getPrintingStatusDatas(String pkey) {

        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT id,sales_number,dupl_status FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setArh_ID(cursor.getString(cursor.getColumnIndex("id")));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setNewDuplicateStatus(cursor.getString(cursor.getColumnIndex("dupl_status")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getArRecDetail() {

        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT total_collected_amt,cash_sub_type FROM tb_AR_Collection_Header where void_flag=0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setCashSubType(cursor.getString(cursor.getColumnIndex(CASH_SUB_TYPE)));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex(TOTAL_COLLECTED_AMT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static boolean getARDataForCusListIcon(String transactionId) {
        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ? ORDER BY " + CREATED_DATE + " DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});
        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }

        db.close();
        return true;
    }

    public static String isdataexist() {
        String isdataexist = "0";

        String countQuery = "SELECT '1'  as 'data' FROM tb_AR_Collection_Header";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static String getlastsequencenumber() {
        String isdataexist = "0";

        String countQuery = "SELECT cast(SUBSTR(ar_collection_id, -6) as integer)  as 'data' FROM tb_AR_Collection_Header " +
                "WHERE id = (SELECT MAX(id) FROM tb_AR_Collection_Header) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }



    public static String isdataexistwithcustomer(String inv_id) {
        String isdataexist = "0";

        //String countQuery = "SELECT '1'  as 'data' FROM tb_AR_Collection_Detail where   inv_number='"+inv_id+"' ";

        String countQuery = "SELECT '1'  as 'data' FROM tb_AR_Collection_Detail where CAST(allocated_amt AS REAL)>0 and   inv_number='"+inv_id+"'" ;
                     final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static String getHoldAmountCount(String Customerid) {
        String isdataexist = "0";

        // String countQuery = "SELECT count(*) as count FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE cash_sub_type not in('HC') and " + CUS_ID + " = ?  ";
        String countQuery = "select COUNT(distinct inv_number) as count from tb_AR_Collection_Header h inner join tb_AR_Collection_Detail d on d.header_id=h.id "+
                " where h.cus_id='"+Customerid+"' and h.casH_sub_type not in('HC') and  CAST(allocated_amt AS REAL) != 0.00 ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("count"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static String getHoldAmountValue(String Customerid) {
        String isdataexist = "0.00";

        String countQuery = "SELECT ifnull(SUM(CAST(total_collected_amt AS REAL)),0.00) AS total_sum  FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE cash_sub_type not in('HC') and " + CUS_ID + " = ?  ";


//        select sum(allocated_amt) as amount from tb_AR_Collection_Header h inner join tb_AR_Collection_Detail d on d.header_id=h.id
//        where h.cus_id=8742 and h.casH_sub_type not in('HC')

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, new String[]{Customerid});

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("total_sum"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getHoldAmountDetails(String Customerid) {

        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        //String selectQuery= "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ?  ORDER BY " + CREATED_DATE + " DESC";
        String selectQuery= " select inv_number,h.cash_sub_type,inv_date,allocated_amt from tb_AR_Collection_Header h inner join tb_AR_Collection_Detail d on d.header_id=h.id "+
                " where h.cus_id='"+Customerid+"' and h.casH_sub_type not in('HC') and  CAST(allocated_amt AS REAL) != 0.00 order by d.created_date desc ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex("inv_number")));
                data.setPaymentMode(cursor.getString(cursor.getColumnIndex("cash_sub_type")));
                data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex("allocated_amt")));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex("allocated_amt")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("inv_number")));
                data.setDate(cursor.getString(cursor.getColumnIndex("inv_date")));
                data.setCashSubType(cursor.getString(cursor.getColumnIndex("cash_sub_type")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getHoldAmountDetailsNew(String Customerid) {

        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        //String selectQuery= "SELECT * FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ?  ORDER BY " + CREATED_DATE + " DESC";
        //String selectQuery= "SELECT * FROM tb_AR_Collection_Master WHERE cus_ID='"+ Customerid +"' and pdc_amount<>0  ";//ORDER BY  DateSortColumn DESC

        String selectQuery = "select A.* from(" +
//                "SELECT * FROM tb_AR_Collection_Master  "+
//                " WHERE cus_ID='"+ Customerid +"' AND " + STATUS + " = '0' UNION  "  +
                " SELECT * FROM tb_AR_Collection_Master  "+
                " WHERE cus_ID='"+ Customerid +"'  AND CAST(pdc_amount AS REAL) != 0.00 ) A  "  +
                " ORDER BY  DateSortColumn ASC";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex("inv_InvoiceID")));
                //data.setPaymentMode(cursor.getString(cursor.getColumnIndex("")));
                //data.setTotalBalanceAmount(cursor.getString(cursor.getColumnIndex("pdc_amount")));
                data.setTotalCollectedAmount(cursor.getString(cursor.getColumnIndex("pdc_amount")));
                //data.setTransactionID(cursor.getString(cursor.getColumnIndex("")));
                data.setDate(cursor.getString(cursor.getColumnIndex("Date")));
                //data.setCashSubType(cursor.getString(cursor.getColumnIndex("")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getHoldAmountValueNew(String Customerid) {
        String isdataexist = "0.00";

        //String countQuery = "SELECT ifnull(SUM(CAST(pdc_amount AS REAL)),0.00) AS total_sum  FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE cash_sub_type not in('HC') and " + CUS_ID + " = ?  ";


        String selectQuery = "select ifnull(SUM(CAST(pdc_amount AS REAL)),0.00) AS total_sum from(" +
//                "SELECT * FROM tb_AR_Collection_Master  "+
//                " WHERE cus_ID='"+ Customerid +"' AND " + STATUS + " = '0' UNION  "  +
                " SELECT * FROM tb_AR_Collection_Master  "+
                " WHERE cus_ID='"+ Customerid +"'  AND CAST(pdc_amount AS REAL) != 0.00 ) A  "  +
                " ";
//        select sum(allocated_amt) as amount from tb_AR_Collection_Header h inner join tb_AR_Collection_Detail d on d.header_id=h.id
//        where h.cus_id=8742 and h.casH_sub_type not in('HC')

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("total_sum"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static String getHoldAmountCountNew(String Customerid) {
        String isdataexist = "0";

        // String countQuery = "SELECT ifnull(count((inv_InvoiceID AS REAL)),0) AS total_sum  FROM " + TABLE_AR_COLLECTION_HEADER + " WHERE cash_sub_type not in('HC') and " + CUS_ID + " = ?  ";


        String selectQuery = "select ifnull(count(*),0) AS total_sum from(" +
//                "SELECT * FROM tb_AR_Collection_Master  "+
//                " WHERE cus_ID='"+ Customerid +"' AND " + STATUS + " = '0' UNION  "  +
                " SELECT * FROM tb_AR_Collection_Master  "+
                " WHERE cus_ID='"+ Customerid +"'  AND CAST(pdc_amount AS REAL) != 0.00 ) A  "  +
                " ";
//        select sum(allocated_amt) as amount from tb_AR_Collection_Header h inner join tb_AR_Collection_Detail d on d.header_id=h.id
//        where h.cus_id=8742 and h.casH_sub_type not in('HC')

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("total_sum"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static double getTotalBaseAmountByCustomer(String customerId) {

        double total = 0.0;

        String query = "SELECT SUM(CAST(" + BASE_AMOUNT + " AS REAL)) " +
                "FROM " + TABLE_AR_COLLECTION_HEADER +
                " WHERE " + CUS_ID + " = ?";

        SQLiteDatabase db = open(); // your method to get writable db
        Cursor cursor = db.rawQuery(query, new String[]{customerId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                total = cursor.isNull(0) ? 0.0 : cursor.getDouble(0);
            }
            cursor.close();
        }

        db.close();
        return total;
    }

}
