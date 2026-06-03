package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import java.util.ArrayList;

public class CurrencyTableAdapter {


    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CURRENCY = "tb_currency";

    //Columns
    private static final String ID = "id";
    private static final String CURRENCY_CODE = "currencyCode";
    private static final String CURRENCY_NAME = "curencyName";
    private static final String COMPANY_CODE = "companyCode";
    private static final String COUNTRY_CODE = "countryCode";
    private static final String CONVERSION_VALUE = "conversionValue";
    private static final String DECIMAL_PLACES = "decimalPlaces";
    private static final String LOWER_DENO = "lowerDeno";
    private static final String UPPER_DENO = "upperDeno";
    private static final String IMAGE = "image";
    private static final String COUNTRY_NAME = "countryName";
    private static final String COMPANY_NAME = "companyName";
    private static final String STATUS = "Status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_CURRENCY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CURRENCY_CODE + " TEXT,"
            + CURRENCY_NAME + " TEXT,"
            + COMPANY_CODE + " TEXT,"
            + CONVERSION_VALUE + " TEXT,"
            + DECIMAL_PLACES + " TEXT,"
            + LOWER_DENO + " TEXT,"
            + UPPER_DENO + " TEXT,"
            + IMAGE + " TEXT,"
            + COUNTRY_NAME + " TEXT,"
            + COMPANY_NAME + " TEXT,"
            + STATUS + " TEXT,"
            + COUNTRY_CODE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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
        db.execSQL(CREATE_REASON_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CURRENCY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CURRENCY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CURRENCY);
    }

    public static void deleteCurrencyData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CURRENCY, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllReason(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            db.delete(TABLE_CURRENCY, null, null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CURRENCY_CODE, strings[0]);
                values.put(CURRENCY_NAME, strings[1]);
                values.put(COMPANY_CODE, strings[2]);
                values.put(COUNTRY_CODE, strings[3]);
                values.put(CONVERSION_VALUE, strings[4]);
                values.put(DECIMAL_PLACES, strings[5]);
                values.put(LOWER_DENO, strings[6]);
                values.put(UPPER_DENO, strings[7]);
                values.put(IMAGE, strings[8]);
                values.put(COUNTRY_NAME, strings[9]);
                values.put(COMPANY_NAME, strings[10]);
                values.put(STATUS, strings[11]);
                db.insert(TABLE_CURRENCY, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getConversionValue(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CONVERSION_VALUE + " FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CONVERSION_VALUE));
            cursor.close();
        }
        db.close();
        return name;
    }
    public static String getConversionValue(SQLiteDatabase db, String customerID) {
        String name = "";
        String selectQuery = "SELECT " + CONVERSION_VALUE + " FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(CONVERSION_VALUE));
            cursor.close();
        }
        // db.close();
        return name;
    }
    public static String getlowerDeno(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + LOWER_DENO + " FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(LOWER_DENO));
            cursor.close();
        }
        db.close();
        return name;
    }
    public static String getUpperDeno(String customerID) {
        String name = "";
        String selectQuery = "SELECT " + UPPER_DENO + " FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(UPPER_DENO));
            cursor.close();
        }
        db.close();
        return name;
    }
    public static String getDecimalPlaces(String currencyCode){
        String name = "";
        String selectQuery = "SELECT " + DECIMAL_PLACES + " FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{currencyCode});
        if (cursor != null) {
            cursor.moveToFirst();
            name = cursor.getString(cursor.getColumnIndex(DECIMAL_PLACES));
            cursor.close();
        }
        db.close();
        return name;
    }
    public static CurrencyModel getSingleCurrencyDetails(String cusID) {

        CurrencyModel model = new CurrencyModel();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CURRENCY + " WHERE " + CURRENCY_CODE   + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setCurrencyCode(cursor.getString(cursor.getColumnIndex(CURRENCY_CODE)));
                model.setConversionValue(cursor.getString(cursor.getColumnIndex(CONVERSION_VALUE)));
                model.setDecimalPlaces(cursor.getString(cursor.getColumnIndex(DECIMAL_PLACES)));
                model.setLowerDeno(cursor.getString(cursor.getColumnIndex(LOWER_DENO)));
                model.setUpperDeno(cursor.getString(cursor.getColumnIndex(UPPER_DENO)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CurrencyModel> getAllCurrrency() {

        ArrayList<CurrencyModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CURRENCY ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CurrencyModel data = new CurrencyModel();
                data.setCurrencyCode(cursor.getString(cursor.getColumnIndex(CURRENCY_CODE)));
                data.setConversionValue(cursor.getString(cursor.getColumnIndex(CONVERSION_VALUE)));
                data.setDecimalPlaces(cursor.getString(cursor.getColumnIndex(DECIMAL_PLACES)));
                data.setLowerDeno(cursor.getString(cursor.getColumnIndex(LOWER_DENO)));
                data.setUpperDeno(cursor.getString(cursor.getColumnIndex(UPPER_DENO)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }

}
