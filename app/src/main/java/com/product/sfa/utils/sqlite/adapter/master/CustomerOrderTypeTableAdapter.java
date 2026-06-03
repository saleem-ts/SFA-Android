package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class CustomerOrderTypeTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_ORDER_TYPE = "tb_Customer_Order_Type";

    //Columns
    private static final String ID = "id";
    private static final String OTY_NAME = "oty_name";
    private static final String OTY_ID = "oty_id";
    private static final String OTY_SHORT_NAME = "oty_short_name";
    private static final String CUS_ID = "cus_id";
    private static final String IS_ROOM_NUMBER_ENABLE = "is_room_number_enable";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";

    //Create table query
    private static final String CREATE_CUSTOMER_ORDER_TYPE_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_ORDER_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + OTY_NAME + " TEXT,"
            + OTY_ID + " TEXT,"
            + OTY_SHORT_NAME + " TEXT,"
            + CUS_ID + " TEXT,"
            + IS_ROOM_NUMBER_ENABLE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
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

        db.execSQL(CREATE_CUSTOMER_ORDER_TYPE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_ORDER_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_ORDER_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_ORDER_TYPE);
    }
    public static void insertAllcustOrderType(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();

                int orderTypeId = IsOrderTypeExits(strings[2],strings[0], db);
                if(orderTypeId == 0){
                    values.put(OTY_ID, strings[2]);
                    values.put(CUS_ID, strings[0]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }else{
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }

                values.put(OTY_NAME, strings[1]);
                values.put(OTY_SHORT_NAME, strings[3]);
                values.put(IS_ROOM_NUMBER_ENABLE, strings[4]);
                if(orderTypeId == 0){
                    db.insert(TABLE_CUSTOMER_ORDER_TYPE, null, values);
                }else{
                   db.update(TABLE_CUSTOMER_ORDER_TYPE,values,OTY_ID + " = ? AND "+ CUS_ID + " = ?",new String[]{strings[2],strings[0]});
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCompetitorActivity exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SpinnerDataModel> getAllSpinnerData(String cusID) {

        ArrayList<SpinnerDataModel> spinnerDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ORDER_TYPE + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(OTY_NAME)));
                spinnerDataModels.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return spinnerDataModels;
    }

    public static String getOrderTypeName(String cusID, String otyID) {
        String otyName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ORDER_TYPE + " WHERE " + CUS_ID + " = ?" +
                " AND " + OTY_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, otyID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                otyName = cursor.getString(cursor.getColumnIndex(OTY_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return otyName;
    }

    public static int IsOrderTypeExits(String otyId,String cusId, SQLiteDatabase db) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ORDER_TYPE + " WHERE " + OTY_ID + " = ?" +
                " AND " + CUS_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{otyId,cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(OTY_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }


        return isExits;
    }

    public static String isRoomNumberEnable(String cusID, String otyID) {
        String isEnable = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ORDER_TYPE + " WHERE " + CUS_ID + " = ?" +
                " AND " + OTY_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, otyID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isEnable = cursor.getString(cursor.getColumnIndex(IS_ROOM_NUMBER_ENABLE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isEnable;
    }

    public static String getShortName(String cusID, String otyID) {
        String name = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ORDER_TYPE + " WHERE " + CUS_ID + " = ?" +
                " AND " + OTY_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, otyID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                name = cursor.getString(cursor.getColumnIndex(OTY_SHORT_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

}
