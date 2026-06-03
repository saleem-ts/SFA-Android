package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TransferInHeaderTableAdapter {
    private static final String TAG = "DBTransInHAdapters";

    //Table Name
    private static final String TABLE_TRANSFER_IN_HEADER = "tb_TransferIn_Header";

    //Columns
    private static final String ID = "id";
    private static final String HEADER_ID = "header_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TRANS_DATE = "trans_date";
    private static final String ROUTE_ID = "route_id";
    private static final String ROUTE_NAME = "route_name";
    private static final String STATUS = "status";



    //Create table query
    private static final String CREATE_TRANSFER_IN_HEADER_TABLE = "CREATE TABLE " + TABLE_TRANSFER_IN_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEADER_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + TRANS_DATE + " TEXT,"
            + ROUTE_ID + " TEXT,"
            + ROUTE_NAME + " TEXT,"
            + STATUS + " TEXT"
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
        db.execSQL(CREATE_TRANSFER_IN_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFER_IN_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TRANSFER_IN_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TRANSFER_IN_HEADER);
    }
    {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TRANSFER_IN_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllTransferInHeaderData(VanTransferDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransferCode());
            values.put(TRANS_DATE, model.getDate());
            values.put(ROUTE_ID, model.getRoute());
            values.put(ROUTE_NAME, model.getRouteName());
            values.put(STATUS, model.getStatus());
            values.put(HEADER_ID, model.getHeaderID());
            insertNo = (int) db.insert(TABLE_TRANSFER_IN_HEADER, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int updateUploadStatusTransferIn(String id, String tstatus) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, tstatus );
        // updating row
        status = db.update(
                TABLE_TRANSFER_IN_HEADER,
                values,
                TRANSACTION_ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFER_IN_HEADER);
        onCreate(db);
    }


    public static String getSingleCheckStatus() {
        String tranin = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFER_IN_HEADER + " WHERE status in('RC','SR')";
       // String selectQuery = "SELECT * FROM " + TABLE_TRANSFER_IN_HEADER + " WHERE status in('IN','RC','SR')";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                tranin = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tranin;
    }


    public static ArrayList<VanTransferDataModel> getAllTransferInAHHeaderData() {

        ArrayList<VanTransferDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFER_IN_HEADER + " WHERE STATUS IN ('RR','RM','SJ','SC')";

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
                data.setRouteName(cursor.getString(cursor.getColumnIndex(ROUTE_NAME)));
                data.setHeaderID(cursor.getString(cursor.getColumnIndex(ROUTE_ID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
