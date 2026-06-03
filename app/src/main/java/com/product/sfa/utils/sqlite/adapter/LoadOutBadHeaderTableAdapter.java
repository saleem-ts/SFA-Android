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
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;


public class LoadOutBadHeaderTableAdapter {

    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_LOAD_OUT_BAD_HEADER = "tb_Load_Out_Bad_Header";

    //Columns
    private static final String ID = "id";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String FLAG = "flag";
    private static final String LOAD_TYPE = "load_type";
    private static final String HEADER_ID = "header_id";
    private static final String COMMENTS = "comments";
    private static final String SIGNATURE_IMG = "signature_img";
    //Create table query
    private static final String CREATE_LOAD_OUT_BAD_HEADER_TABLE = "CREATE TABLE " + TABLE_LOAD_OUT_BAD_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + HEADER_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + FLAG + " TEXT,"
            + LOAD_TYPE + " TEXT,"
            + SIGNATURE_IMG + " TEXT,"
            + COMMENTS + " TEXT"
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
        db.execSQL(CREATE_LOAD_OUT_BAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LOAD_OUT_BAD_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LOAD_OUT_BAD_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_LOAD_OUT_BAD_HEADER);
    }

    public static void deleteStockItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LOAD_OUT_BAD_HEADER, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllLoadOutBadHeaderDetails(String flag,String type,String headerId,String sig,String comm) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(HEADER_ID,headerId);
            values.put(COMMENTS, comm);
            values.put(SIGNATURE_IMG, sig);
            values.put(DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(FLAG, flag);
            values.put(LOAD_TYPE, type);
            insertNo = (int) db.insert(TABLE_LOAD_OUT_BAD_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllLoadOutBadHeaderDetails(SQLiteDatabase db,String flag,String type,String headerId,String sig,String comm) {
        int insertNo = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {

            ContentValues values = new ContentValues();
            values.put(HEADER_ID,headerId);
            values.put(COMMENTS, comm);
            values.put(SIGNATURE_IMG, sig);
            values.put(DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(FLAG, flag);
            values.put(LOAD_TYPE, type);
            insertNo = (int) db.insert(TABLE_LOAD_OUT_BAD_HEADER, null, values);

//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
        return insertNo;
    }

    public static ArrayList<LoadOutBadHeaderDataModel> getAllLoadOutBadHeaderData() {

        ArrayList<LoadOutBadHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER+ " WHERE " + LOAD_TYPE + "= 'LO' ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutBadHeaderDataModel data = new LoadOutBadHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getStatus() {

        String RtnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + FLAG
                + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                RtnID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return RtnID;
    }

    public static String getStatus(SQLiteDatabase db) {

        String RtnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + FLAG
                + " = ?" ;
        // Open database for Read / Write
       // final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                RtnID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return RtnID;
    }

    /*
    public static int IsStockItemExits(String itmId,String loadID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_LOAD_HEADER + " WHERE " + ITM_ID + " = ?" +
                " AND " + LOAD_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,loadID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static ArrayList<ReturnItemsDataModel> getAllReturnItems(String cusID) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
                "  AND  ( " + DLD_FINAL_CASE_QTY + " != ?" + " or " + DLD_FINAL_PIECE_QTY + " != ?" +")";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,"0","0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnItemsDataModel data = new ReturnItemsDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDln_ID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDln_DeliveryNumber(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setDld_itm_ID(cursor.getString(cursor.getColumnIndex(DLD_ITM_ID)));
                data.setDld_FInalCaseQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY)));
                data.setDld_FInalPieceQty(cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTotalCaseReturns(cursor.getString(cursor.getColumnIndex(TOTAL_CASE_RETURNS)));
                data.setTotalPieceReturns(cursor.getString(cursor.getColumnIndex(TOTAL_PIECE_RETURNS)));
                data.setRtd_dln_ID(cursor.getString(cursor.getColumnIndex(RTD_DLN_ID)));
                data.setRtd_itm_ID(cursor.getString(cursor.getColumnIndex(RTD_ITM_ID)));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }


    public static ArrayList<SpinnerDataModel> getDeliveryNumber(String cusID, String itmID) {
        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getSingleDeliveryNumber(String dlnId, String itmID) {
        String dlnName = "";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnId,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }

    public static String getFinalQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getFinalPieceQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getOrderID(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(ORD_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static String getModeType(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(MODE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static void updateQty(String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DLD_FINAL_CASE_QTY, caseqty);
        contentValues.put(DLD_FINAL_PIECE_QTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_DELIVERY_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        db.close();

    }

         */
    public static LoadOutBadHeaderDataModel getPDFAllLoadOutHeaderData(String pkey) {

        LoadOutBadHeaderDataModel data = new LoadOutBadHeaderDataModel();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
                data.setCreate_date_time(DateTimeUtils.parseTwoDateFormats(model));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

    public static int getBadTransferCount() {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) TOTAL FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + LOAD_TYPE + "= 'LT' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
    public static ArrayList<LoadOutBadHeaderDataModel> getAllLoadTransferBadHeaderData() {

        ArrayList<LoadOutBadHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + LOAD_TYPE + "= 'LT' ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutBadHeaderDataModel data = new LoadOutBadHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<LoadOutHeaderDataModel> getAllLoadTransferBadHeaderDataNew() {

        ArrayList<LoadOutHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LOAD_OUT_BAD_HEADER + " WHERE " + LOAD_TYPE + "= 'LT' ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadOutHeaderDataModel data = new LoadOutHeaderDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(HEADER_ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
