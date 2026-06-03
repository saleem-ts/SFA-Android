package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class InvReconfirmationHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INVRECONFIRMATION_HEADER = "tb_InvReconfirmation_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TRANS_DATE = "trans_date";
    private static final String TRANS_TIME = "trans_time";
    private static final String CREATED_DATE = "create_date";


    //Create table query
    private static final String CREATE_INVRECONFIRMATION_HEADER_TABLE = "CREATE TABLE " + TABLE_INVRECONFIRMATION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + TRANS_DATE + " TEXT,"
            + TRANS_TIME + " TEXT,"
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
        db.execSQL(CREATE_INVRECONFIRMATION_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVRECONFIRMATION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVRECONFIRMATION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVRECONFIRMATION_HEADER);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVRECONFIRMATION_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllHeaderData(InvReconfirmDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransferCode());
            values.put(TRANS_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY));
            values.put(TRANS_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INVRECONFIRMATION_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllHeaderData(SQLiteDatabase db,InvReconfirmDataModel model) {
        int insertNo = 0;



            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransferCode());
            values.put(TRANS_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY));
            values.put(TRANS_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            insertNo = (int) db.insert(TABLE_INVRECONFIRMATION_HEADER, null, values);



        return insertNo;
    }

    public static String getSingleId(String transId) {

        String tranOutID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVRECONFIRMATION_HEADER + " WHERE " + TRANSACTION_ID + " = ? ";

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

    public static ArrayList<InvReconfirmDataModel> getAllHeaderData() {

        ArrayList<InvReconfirmDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVRECONFIRMATION_HEADER + " ORDER BY create_date desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InvReconfirmDataModel data = new InvReconfirmDataModel();
                data.setTransferCode(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANS_DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANS_TIME)));
                data.setHeaderId(cursor.getString(cursor.getColumnIndex(ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
