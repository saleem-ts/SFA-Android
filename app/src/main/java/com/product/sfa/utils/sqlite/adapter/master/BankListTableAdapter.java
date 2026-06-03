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

public class BankListTableAdapter {
    private static final String TAG = "BankMasterDBAdapter";

    //Table Name
    private static final String TABLE_BANK = "tb_Bank";

    //Columns
    private static final String ID = "id";
    private static final String BANK_ID = "bank_ID";
    private static final String BANK_NAME = "bank_NAME";
    private static final String BANK_NAME_ARABIC = "bnk_NameArabic";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_BANK
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + BANK_ID + " TEXT,"
            + BANK_NAME + " TEXT,"
            + BANK_NAME_ARABIC + " TEXT,"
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

        db.execSQL(CREATE_AR_COLLECTION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BANK);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BANK + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BANK);
    }
    public static void insertArCollectionData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_BANK,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(BANK_ID, strings[0]);
                values.put(BANK_NAME, strings[1]);
                values.put(BANK_NAME_ARABIC, strings[2]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_BANK, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SpinnerDataModel> getBankListMaster() {

        ArrayList<SpinnerDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BANK;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(BANK_NAME)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<SpinnerDataModel> getBankListMasterArabic() {

        ArrayList<SpinnerDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BANK;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(BANK_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(BANK_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getSingleBankName(String bankID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BANK + " WHERE " + BANK_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{bankID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(BANK_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getSingleBankNameArabic(String bankID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BANK + " WHERE " + BANK_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{bankID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(BANK_NAME_ARABIC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
}
