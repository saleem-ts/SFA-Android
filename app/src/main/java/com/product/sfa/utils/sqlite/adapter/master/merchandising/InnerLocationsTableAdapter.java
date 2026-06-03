package com.product.sfa.utils.sqlite.adapter.master.merchandising;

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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.InnerLocDataModel;

import java.util.ArrayList;

public class InnerLocationsTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_INNER_LOCATION = "tb_inner_location";

    //Columns
    private static final String ID = "id";
    private static final String INL_ID = "inl_ID";
    private static final String INL_NAME = "inl_Name";
    private static final String INL_ISMANDATORY = "inl_IsMandatory";
    private static final String INL_TYPE = "inl_type";
    private static final String INL_NAME_ARABIC = "inl_NameArabic";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_INNER_LOCATION = "CREATE TABLE " + TABLE_INNER_LOCATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + INL_ID + " TEXT,"
            + INL_NAME + " TEXT,"
            + INL_ISMANDATORY + " TEXT,"
            + INL_TYPE + " TEXT,"
            + INL_NAME_ARABIC + " TEXT,"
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
        Loggable.d(TAG, "BrandTableAdapter onCreate: ");
        db.execSQL(CREATE_INNER_LOCATION);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "BrandTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INNER_LOCATION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INNER_LOCATION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllLocation(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_INNER_LOCATION,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(INL_ID, strings[0]);
                values.put(INL_NAME, strings[1]);
                values.put(INL_ISMANDATORY, strings[2]);
                values.put(INL_TYPE, strings[3]);
                values.put(INL_NAME_ARABIC, strings[4]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_INNER_LOCATION, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBrand exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<InnerLocDataModel> getAllLocation(String type) {

        ArrayList<InnerLocDataModel> spinnerDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+ID+", "+INL_NAME+" FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InnerLocDataModel data = new InnerLocDataModel();
                data.setInlID(String.valueOf(cursor.getInt(cursor.getColumnIndex(ID))));
                data.setInlName(cursor.getString(cursor.getColumnIndex(INL_NAME)));
                spinnerDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return spinnerDataModels;
    }
    public static ArrayList<InnerLocDataModel> getAllLocationArabic(String type) {

        ArrayList<InnerLocDataModel> spinnerDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+ID+", "+INL_NAME_ARABIC+" FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InnerLocDataModel data = new InnerLocDataModel();
                data.setInlID(String.valueOf(cursor.getInt(cursor.getColumnIndex(ID))));
                data.setInlName(cursor.getString(cursor.getColumnIndex(INL_NAME_ARABIC)));
                spinnerDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return spinnerDataModels;
    }

    public static String getLocationId(String locName) {

        String inlID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_NAME
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                inlID = cursor.getString(cursor.getColumnIndex(INL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return inlID;
    }

    public static String getLocationIdForArabic(String locName) {

        String inlID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_NAME_ARABIC
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                inlID = cursor.getString(cursor.getColumnIndex(INL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return inlID;
    }
    public static String getMandatoryFlag(String locName) {

        String inlFlag = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_NAME
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                inlFlag = cursor.getString(cursor.getColumnIndex(INL_ISMANDATORY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return inlFlag;
    }

    public static String getMandatoryFlagForArabic(String locName) {

        String inlFlag = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INNER_LOCATION + " WHERE " + INL_NAME_ARABIC
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{locName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                inlFlag = cursor.getString(cursor.getColumnIndex(INL_ISMANDATORY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return inlFlag;
    }


    public static float getLocationCount() {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_INNER_LOCATION ;


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static ArrayList<InnerLocDataModel> getAllAccessPoints() {

        ArrayList<InnerLocDataModel> spinnerDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+ID+", "+INL_NAME+" FROM " + TABLE_INNER_LOCATION;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                InnerLocDataModel data = new InnerLocDataModel();
                data.setInlID(String.valueOf(cursor.getInt(cursor.getColumnIndex(ID))));
                data.setInlName(cursor.getString(cursor.getColumnIndex(INL_NAME)));
                spinnerDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return spinnerDataModels;
    }
}
