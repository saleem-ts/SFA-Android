package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import java.util.ArrayList;

public class ArPrintingStatusTableAdapter {
    private static final String TAG = "DBArPrintingStatus";

    //Table Name
    private static final String TABLE_AR_PRINTING_STATUS = "tb_Ar_Printing_Status";

    //Columns
    private static final String ID = "id";
    private static final String AR_ID = "ar_id";
    private static final String AR_NUMBER = "ar_number";
    private static final String OLD_DUPLICATE_STATUS = "old_duplicate_status";
    private static final String NEW_DUPLICATE_STATUS = "new_duplicate_status";
    private static final String CREATED_DATE_TIME = "create_date_time";
    private static final String PRINTER_NAME = "printer_name";
    private static final String ORIGINAL_DUPLICATE_STATUS = "original_duplicate_status";


    //Create table query
    private static final String CREATE_AR_PRINTING_STATUS_TABLE = "CREATE TABLE " + TABLE_AR_PRINTING_STATUS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + AR_ID + " TEXT,"
            + AR_NUMBER + " TEXT,"
            + OLD_DUPLICATE_STATUS + " TEXT,"
            + NEW_DUPLICATE_STATUS + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + PRINTER_NAME + " TEXT,"
            + ORIGINAL_DUPLICATE_STATUS + " TEXT"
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
        db.execSQL(CREATE_AR_PRINTING_STATUS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_AR_PRINTING_STATUS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_AR_PRINTING_STATUS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_AR_PRINTING_STATUS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_AR_PRINTING_STATUS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllPrintingData(ArrayList<ARCollectionHeaderDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(AR_ID, model.get(i).getArh_ID());
                values.put(AR_NUMBER, model.get(i).getArCollectionID());
                values.put(OLD_DUPLICATE_STATUS, model.get(i).getOldDuplicateStatus());
                values.put(NEW_DUPLICATE_STATUS, model.get(i).getNewDuplicateStatus());
                values.put(CREATED_DATE_TIME, model.get(i).getCreatedDateTime());
                values.put(PRINTER_NAME, model.get(i).getPrinterName());
                values.put(ORIGINAL_DUPLICATE_STATUS, model.get(i).getOrgDupStatus());
                insertNo = (int) db.insert(TABLE_AR_PRINTING_STATUS, null, values);
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<ARCollectionHeaderDataModel> getPrintStatusDetails(String pkey) {

        ArrayList<ARCollectionHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_AR_PRINTING_STATUS + " WHERE " + AR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ARCollectionHeaderDataModel data = new ARCollectionHeaderDataModel();
                data.setArh_ID(cursor.getString(cursor.getColumnIndex(AR_ID)));
                data.setArCollectionID(cursor.getString(cursor.getColumnIndex(AR_NUMBER)));
                data.setOrgDupStatus(cursor.getString(cursor.getColumnIndex(ORIGINAL_DUPLICATE_STATUS)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setPrinterName(cursor.getString(cursor.getColumnIndex(PRINTER_NAME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
