package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TransferOutHeaderTableAdapter {
    private static final String TAG = "DBTransOutHAdapters";

    //Table Name
    private static final String TABLE_TRANSFEROUT_HEADER = "tb_TransferOut_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TRANS_DATE = "trans_date";
    private static final String ROUTE_ID = "route_id";
    private static final String STATUS = "status";
    private static final String CREATED_DATE = "create_date";


    //Create table query
    private static final String CREATE_TRANSFEROUT_HEADER_TABLE = "CREATE TABLE " + TABLE_TRANSFEROUT_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + TRANS_DATE + " TEXT,"
            + ROUTE_ID + " TEXT,"
            + STATUS + " TEXT,"
            + CREATED_DATE + " TEXT"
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
        db.execSQL(CREATE_TRANSFEROUT_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFEROUT_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TRANSFEROUT_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TRANSFEROUT_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TRANSFEROUT_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllTransferOutHeaderData(VanTransferDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransferCode());
            values.put(TRANS_DATE, model.getDate());
            values.put(ROUTE_ID, model.getRouteId());
            values.put(STATUS, model.getStatus());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_TRANSFEROUT_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllTransferOutHeaderData(SQLiteDatabase db,VanTransferDataModel model) {
        int insertNo = 0;


            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransferCode());
            values.put(TRANS_DATE, model.getDate());
            values.put(ROUTE_ID, model.getRouteId());
            values.put(STATUS, model.getStatus());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_TRANSFEROUT_HEADER, null, values);


        return insertNo;
    }

    public static String getSingleId(String transId) {

        String tranOutID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " WHERE " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                tranOutID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tranOutID;
    }

    public static ArrayList<VanTransferDataModel> getAllTransferOutHeaderData() {

        ArrayList<VanTransferDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " ORDER BY create_date desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                VanTransferDataModel data = new VanTransferDataModel();
                data.setTransferCode(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANS_DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setRouteId(cursor.getString(cursor.getColumnIndex(ROUTE_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<VanTransferDataModel> getAllTransferOutAHHeaderData() {

        ArrayList<VanTransferDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + "  WHERE STATUS IN ('RR','RM','SJ','SC') ORDER BY create_date desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                VanTransferDataModel data = new VanTransferDataModel();
                data.setTransferCode(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANS_DATE)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setRouteId(cursor.getString(cursor.getColumnIndex(ROUTE_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String[] getSingleTransactionId() {
        String[] strArry = {"0","0"};

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " WHERE status<>'RM'";
//        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " WHERE status!='C'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                strArry[0] = cursor.getString(cursor.getColumnIndex(TRANSACTION_ID));
                strArry[1] = cursor.getString(cursor.getColumnIndex(STATUS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return strArry;
    }
    public static String getStatus(String transId) {

        String status = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " WHERE " + TRANSACTION_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                status = cursor.getString(cursor.getColumnIndex(STATUS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return status;
    }

    public static void updateStatus(String newStatus,String transId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(STATUS,newStatus);
            db.update(TABLE_TRANSFEROUT_HEADER,values,TRANSACTION_ID + " = "+ transId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateInventoryRemark exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static long updateTranOutStatus(String transID, String status) {
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(STATUS, status);
//        long rowId = db.update(
//                TABLE_TRANSFEROUT_HEADER,
//                values,
//                TRANSACTION_ID + " = ? ",
//                new String[]{
//                        String.valueOf(transID)
//                }
//        );
//        db.close();
//        return rowId;
//    }

    public static void updateTranOutStatus(String status,String transID){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,status);
        db.update(TABLE_TRANSFEROUT_HEADER,values,TRANSACTION_ID +" = ?",new String[]{transID});
        db.close();
    }

    public static String getSingleCheckStatus() {
        String tranout = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_HEADER + " WHERE status in('IN','RC','SR')";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                tranout = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tranout;
    }


}
