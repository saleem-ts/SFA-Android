package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class RouteDetailsTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_ROUTE_DETAILS = "tb_RouteDetails";

    //Columns
    private static final String ID = "id";
    private static final String ROUTE_ID = "route_id";
    private static final String ROUTE_NAME = "route_name";
    private static final String ROUTE_CODE = "route_code";


    //Create table query
    private static final String CREATE_ROUTEDETAILS_TABLE = "CREATE TABLE " + TABLE_ROUTE_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ROUTE_ID + " TEXT,"
            + ROUTE_NAME + " TEXT,"
            + ROUTE_CODE + " TEXT"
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
        db.execSQL(CREATE_ROUTEDETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROUTE_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ROUTE_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_ROUTE_DETAILS);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_ROUTE_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllRoute(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_ROUTE_DETAILS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(ROUTE_ID, strings[0]);
                values.put(ROUTE_NAME, strings[2]);
                values.put(ROUTE_CODE, strings[1]);
                db.insert(TABLE_ROUTE_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<TransferOutDataModel> getAllRoute() {

        ArrayList<TransferOutDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_DETAILS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TransferOutDataModel data = new TransferOutDataModel();
                data.setRot_ID(cursor.getString(cursor.getColumnIndex(ROUTE_ID)));
                data.setRot_Name(cursor.getString(cursor.getColumnIndex(ROUTE_NAME)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }



    public static  String getSingleRouteName(String id) {

        String route = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_DETAILS + " WHERE " + ROUTE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                route = cursor.getString(cursor.getColumnIndex(ROUTE_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return route;
    }

    public static  String getSingleRouteCode(String id) {

        String routeCode = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_DETAILS + " WHERE " + ROUTE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                routeCode = cursor.getString(cursor.getColumnIndex(ROUTE_CODE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return routeCode;
    }

}
