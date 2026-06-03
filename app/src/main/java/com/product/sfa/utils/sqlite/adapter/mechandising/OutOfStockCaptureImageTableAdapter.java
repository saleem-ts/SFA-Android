package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageMerchandizingDataModel;

import java.util.ArrayList;

public class OutOfStockCaptureImageTableAdapter {

        private static final String TAG = "DBAdapters";

        //Table Name
        private static final String TABLE_OUT_OF_STOCK_CAPTUREIMAGE = "tb_out_of_stock_CaptureImage";

        //Columns
        private static final String ID = "id";
        private static final String TRANSACTION_ID = "transaction_id";
        private static final String USER_ID = "user_id";
        private static final String DPH_ID = "dph_id";
        private static final String CUST_ID = "cust_id";
        private static final String BRAND_NAME = "brand_name";
        private static final String LOCATION = "location";
        private static final String REMARK = "remark";
        private static final String INL_ID = "inl_id";
        private static final String BRAND_ID = "brand_id";
        private static final String BRD_HEADER_ID = "brd_header_id";

        //    private static final String IMAGE_DATA = "image_data";
//    private static final String IMAGE_URL = "image_url";
        private static final String FLAG = "flag";
        private static final String UPLOAD_STATUS = "upload_status";
        private static final String SUCCESS_FLAG = "success_flag";
        //    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
        private static final String CREATED_DATE = "created_date";
        private static final String CREATED_BY = "created_by";
        private static final String MODIFIED_DATE = "modified_date";
        private static final String MODIFIED_BY = "modified_by";


    public static boolean IsOutofStockImage(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ?";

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

        //Create table query
        private static final String CREATE_OUT_OF_STOCK_CAPTUREIMAGE_TABLE = "CREATE TABLE " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE
                + "("
                + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + TRANSACTION_ID + " TEXT,"
                + USER_ID + " TEXT,"
                + DPH_ID + " TEXT,"
                + CUST_ID + " TEXT,"
                + BRAND_NAME + " TEXT,"
                + REMARK + " TEXT,"
                + UPLOAD_STATUS + " TEXT,"
                + SUCCESS_FLAG + " TEXT,"
                + LOCATION + " TEXT,"
                + INL_ID + " TEXT,"
                + BRAND_ID + " TEXT,"
                + BRD_HEADER_ID + " TEXT,"
//            + IMAGE_DATA + " BLOB,"
//            + IMAGE_URL + " TEXT,"
                + FLAG + " TEXT,"
//            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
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
            Loggable.d(TAG, "CaptureImageTableAdapter onCreate: ");
            db.execSQL(CREATE_OUT_OF_STOCK_CAPTUREIMAGE_TABLE);
        }

        public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE);
            onCreate(db);
        }

        private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
            db.execSQL("ALTER TABLE " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
        }

        public static void insertAllCaptureImage(CaptureImageMerchandizingDataModel model) {
            final SQLiteDatabase db = open();
            db.beginTransaction();
            try {
                ContentValues values = new ContentValues();
                Log.d("tra",model.getTransactionId());

                values.put(USER_ID, LoginSharedPref.getUsrId());
                values.put(DPH_ID, StartEndDayProcessSharedPref.getUdpId());
                values.put(TRANSACTION_ID, model.getTransactionId());
                values.put(CUST_ID, model.getCustId());
                values.put(BRAND_NAME, model.getBrandName());
                values.put(REMARK, model.getRemark());
                values.put(FLAG, model.getFlag());
                values.put(UPLOAD_STATUS, "N");
                values.put(SUCCESS_FLAG, "Y");
                values.put(LOCATION, model.getLocation());
                values.put(INL_ID, model.getInlId());
                values.put(BRAND_ID, model.getBrandID());
                values.put(BRD_HEADER_ID, model.getBrdHeaderId());
//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_OUT_OF_STOCK_CAPTUREIMAGE, null, values);
                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
            } finally {
                db.endTransaction();
            }
            db.close();
        }

    public static long IsLocationExits(String tranID,String location,String brandName, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + LOCATION + " = ? AND " + BRAND_NAME + " = ? ";
        // Open database for Read / Write;
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID,location,brandName});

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
        public static String getNote(String flag, String transId,String brandName,String location) {

            String note = "";
            // Select All Query
            String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + LOCATION + " = ? ";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId,brandName,location});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    note = cursor.getString(cursor.getColumnIndex(REMARK));
                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return note;
        }

//        public static void deleteOneRecord(String flag, String transId) {
//
//            // Open database for Read / Write
//            final SQLiteDatabase db = open();
//
//            db.delete(TABLE_OUT_OF_STOCK_CAPTUREIMAGE,FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
//                    new String[]{flag, transId});
//
//            db.close();
//
//        }
    public static void deleteOneRecord(String flag, String transId,String accessPoint,String brandName) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_OUT_OF_STOCK_CAPTUREIMAGE,FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? AND " + LOCATION + " = ? AND " + BRAND_NAME + " = ? ",
                new String[]{flag, transId,accessPoint,brandName});

        db.close();

    }

        public static ArrayList<CaptureImageMerchandizingDataModel> getListByNotUpoladed() {

            ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
            // Select All Query
            String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + UPLOAD_STATUS + " = ?";

            // Open database for Read / Write
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery,new String[]{"N"});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
                    data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                    data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                    data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
                    data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                    data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                    data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                    data.setFlag(cursor.getString(cursor.getColumnIndex(FLAG)));
                    imageCaptureList.add(data);

                    cursor.moveToNext();
                }
                cursor.close();
            }

            db.close();
            return imageCaptureList;
        }
    public static String getSingleExitStatusInitial(String brandName,String cusId) {

        String exit_status= "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName,cusId,"InitialImg"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                exit_status = cursor.getString(cursor.getColumnIndex(SUCCESS_FLAG));
            }
            cursor.close();
        }

        db.close();
        return exit_status;
    }
    public static String getSingleExitStatusFinal(String brandName,String cusId) {

        String exit_status= "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName,cusId,"FinalImg"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                exit_status = cursor.getString(cursor.getColumnIndex(SUCCESS_FLAG));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return exit_status;
    }
    public static float getImageCountInitial(String transactionId,String brandName,String cusId,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,"InitialImg",accessPoint});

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
    public static int getImageAHCountInitial(String transactionId,String brandName,String cusId,String accessPoint) {
        int amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,"InitialImg",accessPoint});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static float getImageCountInitialHistory(String transactionId,String cusId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID  + " = ? AND " + CUST_ID + " = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,cusId});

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
    public static float getImageCountInitialTick(String transactionId,String brandName) {
        float amount = 0;

        String sumQuery = "SELECT COUNT( DISTINCT location ) TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND "  + FLAG  + " = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,"InitialImg"});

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
    public static float getImageCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? ";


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
//public static float getImageCountInitial(String brandName,String cusId,String accessPoint) {
//    float amount = 0;
//
//    String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
//            + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";
//
//
//    final SQLiteDatabase db = open();
//    Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,cusId,"InitialImg",accessPoint});
//
//    if (cursor != null && cursor.getColumnCount() != 0) {
//        cursor.moveToFirst();
//        while (!cursor.isAfterLast()) {
//            amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
//            cursor.moveToNext();
//        }
//        cursor.close();
//    }
//    db.close();
//    return amount;
//
//
//}
    public static float getImageCountFinal(String transactionId,String brandName,String cusId,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,"FinalImg",accessPoint});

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
    public static int getImageAhCountFinal(String transactionId,String brandName,String cusId,String accessPoint) {
        int amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,cusId,"FinalImg",accessPoint});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static float getImageCountFinalHistory(String transactionId,String cusId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + CUST_ID  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,cusId});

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
    public static float getImageCountFinalTick(String transactionId,String brandName) {
        float amount = 0;

        String sumQuery = "SELECT COUNT( DISTINCT location ) TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND "  + FLAG  + " = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId,brandName,"FinalImg"});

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
    public static long GetInitialImgID(String tranID,String brandId) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE+ " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID,brandId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(BRD_HEADER_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }
//public static float getImageCountFinal(String brandName,String cusId,String accessPoint) {
//    float amount = 0;
//
//    String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
//            + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + BRAND_NAME + " = ? AND " + CUST_ID + " = ? AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";
//
//
//    final SQLiteDatabase db = open();
//    Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,cusId,"FinalImg",accessPoint});
//
//    if (cursor != null && cursor.getColumnCount() != 0) {
//        cursor.moveToFirst();
//        while (!cursor.isAfterLast()) {
//            amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
//            cursor.moveToNext();
//        }
//        cursor.close();
//    }
//    db.close();
//    return amount;
//
//
//}

//    public static ArrayList<CaptureImageMerchandizingDataModel> getListByImageCaptureTime(String imageCaptureTime,String transID) {
//
//        ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureTime,transID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                imageCaptureList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }

//    public static ArrayList<CaptureImageMerchandizingDataModel> getListforUploadAll(String imageCaptureTime,String custID) {
//
//        ArrayList<CaptureImageMerchandizingDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CAPTUREIMAGE + " WHERE " + FLAG + " = ? " + " AND " + CUST_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureTime,custID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CaptureImageMerchandizingDataModel data = new CaptureImageMerchandizingDataModel();
//
//                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
//                data.setUserId(cursor.getString(cursor.getColumnIndex(USER_ID)));
//                data.setCustId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
//                data.setDphId(cursor.getString(cursor.getColumnIndex(DPH_ID)));
//                imageCaptureList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }

        public static void updateUploadStatus(String uploadStatus,String pkey){

            final SQLiteDatabase db = open();
            db.beginTransaction();

            try {
                ContentValues values = new ContentValues();
                values.put(UPLOAD_STATUS,uploadStatus);
                db.update(TABLE_OUT_OF_STOCK_CAPTUREIMAGE,values,ID + " = "+ pkey,null);
                db.setTransactionSuccessful();
            } catch (Exception e) {
                Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
            } finally {
                db.endTransaction();
            }
            db.close();
        }


        public static boolean CheckIsDataAlreadyInDBorNot(String transactionId,String flag) {

            String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID +
                    " = ? AND " + FLAG + " = ?";
            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId,flag});

            if(cursor.getCount() <= 0){
                cursor.close();
                return false;
            }
            cursor.close();
            return true;
        }
    public static long IsTransactionExist(String tranID, String brandName) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + TRANSACTION_ID + " = ? and " + BRAND_NAME + " = ?";
        // Open database for Read / Write
           final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID,brandName});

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
    public static String getNoteForAhHome(String flag,String brandName,String location) {

        String note = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE " + FLAG + " = ?   AND " + BRAND_NAME + " = ? AND " + LOCATION + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,brandName,location});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                note = cursor.getString(cursor.getColumnIndex(REMARK));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return note;
    }

    public static float getImageCountFinalForAhHome(String brandName,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE "  + BRAND_NAME + " = ? AND "  + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,"FinalImg",accessPoint});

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


    public static float getImageCountInitialForAhHome(String brandName,String accessPoint) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE "  + BRAND_NAME + " = ?  AND " + FLAG  + " = ? AND " + LOCATION  + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,"InitialImg",accessPoint});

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


    public static float getImageCountInitialTickForAhHome(String brandName) {
        float amount = 0;

        String sumQuery = "SELECT COUNT( DISTINCT location ) TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE "  + BRAND_NAME + " = ? AND "  + FLAG  + " = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,"InitialImg"});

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


    public static float getImageCountFinalTickForAhHome(String brandName) {
        float amount = 0;

        String sumQuery = "SELECT COUNT( DISTINCT location ) TOTAL" + " FROM "
                + TABLE_OUT_OF_STOCK_CAPTUREIMAGE + " WHERE "  + BRAND_NAME + " = ? AND "  + FLAG  + " = ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{brandName,"FinalImg"});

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

    public static long deleteItem(String transactionId,String brandName,String cusId,String accessPoint) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_OUT_OF_STOCK_CAPTUREIMAGE, TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUST_ID + " = ?AND " + LOCATION + " = ?",
                new String[]{transactionId, brandName, cusId,accessPoint});
        db.close();
        return row;
    }

}
