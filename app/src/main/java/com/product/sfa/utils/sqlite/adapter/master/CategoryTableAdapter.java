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
import com.product.sfa.utils.sqlite.model.CategoryDataModel;

import java.util.ArrayList;

public class CategoryTableAdapter {
    private static final String TAG = "CategoryAdapter";

    //Table Name
    private static final String TABLE_CATEGORY = "tb_category";

    //Columns
    private static final String ID = "id";
    private static final String CAT_ID = "cat_id";
    private static final String CAT_CODE = "cat_code";
    private static final String CAT_NAME = "cat_name";
    private static final String CAT_NAME_ARABIC = "cat_NameArabic";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_CATEGORY_TABLE = "CREATE TABLE " + TABLE_CATEGORY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CAT_ID + " TEXT,"
            + CAT_CODE + " TEXT,"
            + CAT_NAME + " TEXT,"
            + CAT_NAME_ARABIC + " TEXT,"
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

        db.execSQL(CREATE_CATEGORY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CATEGORY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CATEGORY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CATEGORY);
    }

    public static void deleteCategoryData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CATEGORY,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertCategoryData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int catId = IsCategoryExits(strings[0], db);
                if (catId == 0) {
                    values.put(CAT_ID, strings[0]);
                    values.put(CAT_CODE, strings[1]);
                    values.put(CAT_NAME, strings[2]);
                    values.put(CAT_NAME_ARABIC, strings[3]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }

                if (catId == 0) {
                    db.insert(TABLE_CATEGORY, null, values);
                } else {
                    db.update(TABLE_CATEGORY, values, catId + " = ?", new String[]{strings[1]});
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
    public static int IsCategoryExits(String catID, SQLiteDatabase db) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORY + " WHERE " + CAT_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CAT_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }


    public static ArrayList<CategoryDataModel>getAllCategoryItems() {

        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORY;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(CAT_NAME)));
                data.setCatArabicName(cursor.getString(cursor.getColumnIndex(CAT_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getSingleCategoryName(String catID) {

        String catName = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORY + " WHERE " + CAT_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                catName = cursor.getString(cursor.getColumnIndex(CAT_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return catName;
    }
    public static String getCatIDFromName(String catName) {

        String catID = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORY + " WHERE " + CAT_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                catID = cursor.getString(cursor.getColumnIndex(CAT_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return catID;
    }
    public static String getCatNameFromID(String catID){
        String catName = "";
        // Select All Query
        String selectQuery = "SELECT "+ CAT_CODE +" FROM " + TABLE_CATEGORY + " WHERE " + CAT_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                catName = (cursor.getString(cursor.getColumnIndex(CAT_CODE)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return catName;
    }

    public static ArrayList<CategoryDataModel> getAllCategory() {

        ArrayList<CategoryDataModel> categoryDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CATEGORY;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(CAT_NAME)));
                categoryDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return categoryDataModels;
    }

    public static String getCatNameArabicFromID(String catID){
        String catName = "";
        // Select All Query
        String selectQuery = "SELECT "+ CAT_NAME_ARABIC +" FROM " + TABLE_CATEGORY + " WHERE " + CAT_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                catName = (cursor.getString(cursor.getColumnIndex(CAT_NAME_ARABIC)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return catName;
    }

}

