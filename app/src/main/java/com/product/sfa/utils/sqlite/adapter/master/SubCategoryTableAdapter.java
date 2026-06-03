package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class SubCategoryTableAdapter {
    private static final String TAG = "SubCategoryAdapter";

    //Table Name
    private static final String TABLE_SUB_CATEGORY = "tb_sub_category";

    //Columns
    private static final String ID = "id";
    private static final String SCT_ID = "sct_id";
    private static final String SCT_NAME = "sct_name";
    private static final String SCT_NAME_ARABIC = "sct_NameArabic";
    private static final String SCT_CODE = "sct_code";
    private static final String SCT_CAT_ID = "sct_cat_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_SUB_CATEGORY_TABLE = "CREATE TABLE " + TABLE_SUB_CATEGORY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SCT_ID + " TEXT,"
            + SCT_NAME + " TEXT,"
            + SCT_NAME_ARABIC + " TEXT,"
            + SCT_CODE + " TEXT,"
            + SCT_CAT_ID + " TEXT,"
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

        db.execSQL(CREATE_SUB_CATEGORY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SUB_CATEGORY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SUB_CATEGORY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_SUB_CATEGORY);
    }

    public static void deleteSubCategoryData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SUB_CATEGORY,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertSubCategoryData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int subcatId = IsSubCategoryExits(strings[0], db);
//                if (subcatId == 0) {
//                    values.put(SCT_ID, strings[0]);
//                    values.put(SCT_NAME, strings[1]);
//                    values.put(SCT_CODE, strings[2]);
//                    values.put(SCT_CAT_ID, strings[3]);
//                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                }
//                else {
                    values.put(SCT_ID, strings[0]);
                    values.put(SCT_NAME, strings[1]);
                    values.put(SCT_CODE, strings[2]);
                    values.put(SCT_CAT_ID, strings[3]);
                    values.put(SCT_NAME_ARABIC, strings[4]);
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//                }

                if (subcatId == 0) {
                    db.insert(TABLE_SUB_CATEGORY, null, values);
                } else {
                    db.update(TABLE_SUB_CATEGORY, values, subcatId + " = ?", new String[]{strings[0]});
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

    public static int IsSubCategoryExits(String subcatID, SQLiteDatabase db) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subcatID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(SCT_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }


    public static ArrayList<SubCategoryDataModel> getAllSubCategoryItems() {

        ArrayList<SubCategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SubCategoryDataModel data = new SubCategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(SCT_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(SCT_NAME)));
                data.setSctCode(cursor.getString(cursor.getColumnIndex(SCT_CODE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(SCT_CAT_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static String getSingleSubCategoryName(String subId,String catId) {

        String subName = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_ID + " = ? AND " + SCT_CAT_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subId,catId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                subName = cursor.getString(cursor.getColumnIndex(SCT_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subName;
    }
    public static String getSubCatIDFromName(String subName) {

        String subId = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subName});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                subId = cursor.getString(cursor.getColumnIndex(SCT_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subId;
    }
    public static String getSingleSubCategoryName(String subId) {

        String subName = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{subId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                subName = cursor.getString(cursor.getColumnIndex(SCT_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subName;
    }
    public static ArrayList<SubCategoryDataModel> getAllSubCatWithCatID(String catID) {

        ArrayList<SubCategoryDataModel> subCategoryDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_CAT_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SubCategoryDataModel data = new SubCategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(SCT_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(SCT_NAME)));
                data.setSctCode(cursor.getString(cursor.getColumnIndex(SCT_CODE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(SCT_CAT_ID)));
                data.setSubArabicName(cursor.getString(cursor.getColumnIndex(SCT_NAME_ARABIC)));
                subCategoryDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subCategoryDataModels;
    }
    public static ArrayList<FilterBySubCategoryArrayList> getAllSubCatWithCatID4Filter(String catID) {

        ArrayList<FilterBySubCategoryArrayList> subCategoryDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT "+SCT_CODE+", "+SCT_ID+", "
                +SCT_CAT_ID+" FROM "
                + TABLE_SUB_CATEGORY + " WHERE " + SCT_CAT_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FilterBySubCategoryArrayList data = new FilterBySubCategoryArrayList();
                data.setName(cursor.getString(cursor.getColumnIndex(SCT_NAME)));
                data.setId(cursor.getString(cursor.getColumnIndex(SCT_ID)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(SCT_CAT_ID)));
                data.setSelect(false);
                data.setChangeValue(false);

                subCategoryDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subCategoryDataModels;
    }


    public static String getSubCatNameFromID(String catID){
        String subCatName = "";
        // Select All Query
        String selectQuery = "SELECT "+ SCT_CODE +" FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                subCatName = (cursor.getString(cursor.getColumnIndex(SCT_CODE)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return subCatName;
    }

    public static String getSubCatNameArabicFromID(String catID){
        String subCatName = "";
        // Select All Query
        String selectQuery = "SELECT "+ SCT_NAME_ARABIC +" FROM " + TABLE_SUB_CATEGORY + " WHERE " + SCT_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{catID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                subCatName = (cursor.getString(cursor.getColumnIndex(SCT_NAME_ARABIC)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return subCatName;
    }


}