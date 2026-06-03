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
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.AppConfigDataModel;

import java.util.ArrayList;

public class AppConfigurationTableAdapter {
    private static final String TAG = "AppConfigurationAdapter";

    //Table Name
    private static final String TABLE_APP_CONFIGURATION = "tb_app_configuration";

    //Columns
    private static final String ID = "id";
    private static final String APC_TYPE = "apc_type";
    private static final String APC_VALUE = "apc_value";
    private static final String APC_CONFIGURATION = "apc_Configuration";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_APP_CONFIGURATION_TABLE = "CREATE TABLE " + TABLE_APP_CONFIGURATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + APC_TYPE + " TEXT,"
            + APC_VALUE + " TEXT,"
            + APC_CONFIGURATION + " TEXT,"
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

        db.execSQL(CREATE_APP_CONFIGURATION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APP_CONFIGURATION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_APP_CONFIGURATION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_APP_CONFIGURATION);
    }


    public static void insertAppConfigData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int apcType = IsApcTypeExist(strings[0], db);
//                if (subcatId == 0) {
//                    values.put(SCT_ID, strings[0]);
//                    values.put(SCT_NAME, strings[1]);
//                    values.put(SCT_CODE, strings[2]);
//                    values.put(SCT_CAT_ID, strings[3]);
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                }
//                else {
                values.put(APC_TYPE, strings[0]);
                values.put(APC_VALUE, strings[1]);
                values.put(APC_CONFIGURATION, strings[2]);
                values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//                }

                if (apcType == 0) {
                    db.insert(TABLE_APP_CONFIGURATION, null, values);
                } else {
                    db.update(TABLE_APP_CONFIGURATION, values, apcType + " = ?", new String[]{strings[0]});
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int IsApcTypeExist(String apcType, SQLiteDatabase db) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_APP_CONFIGURATION + " WHERE " + APC_TYPE + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{apcType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(APC_TYPE)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }


    public static ArrayList<AppConfigDataModel> getAllAppConfigData() {

        ArrayList<AppConfigDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_APP_CONFIGURATION;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AppConfigDataModel data = new AppConfigDataModel();
                data.setApcType(cursor.getString(cursor.getColumnIndex(APC_TYPE)));
                data.setApcValue(cursor.getString(cursor.getColumnIndex(APC_VALUE)));
                data.setApcConfiguration(cursor.getString(cursor.getColumnIndex(APC_CONFIGURATION)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getDecimalCount() {

        String decimalCount = "";
        // Select All Query
        String selectQuery = "SELECT apc_value from " + TABLE_APP_CONFIGURATION + " WHERE apc_type = 'DP'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                decimalCount = cursor.getString(cursor.getColumnIndex(APC_VALUE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return decimalCount;
    }
    public static String getCurrency() {

        String currency = "";
        // Select All Query
        String selectQuery = "SELECT apc_value from " + TABLE_APP_CONFIGURATION + " WHERE apc_type = 'DC'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                currency = cursor.getString(cursor.getColumnIndex(APC_VALUE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return currency;
    }
}
