package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.filter.FilterByStatusArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import java.util.ArrayList;

public class CompetitorBrandTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COMPETITOR_BRAND = "tb_CompetitorBrand";

    //Columns
    private static final String ID = "id";
    private static final String COM_BRD_ID = "com_brd_ID";
    private static final String COM_ID = "com_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COM_BRAND_TABLE = "CREATE TABLE " + TABLE_COMPETITOR_BRAND
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COM_BRD_ID + " TEXT,"
            + COM_ID + " TEXT,"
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
        Loggable.d(TAG, "BrandTableAdapter onCreate: ");
        db.execSQL(CREATE_COM_BRAND_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "BrandTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPETITOR_BRAND);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COMPETITOR_BRAND + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllComBrand(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_COMPETITOR_BRAND,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(COM_BRD_ID, strings[1]);
                values.put(COM_ID, strings[0]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_COMPETITOR_BRAND, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBrand exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getSingleBrandName(String brdID) {

        String brd = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_BRAND + " WHERE " + COM_BRD_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brd = cursor.getString(cursor.getColumnIndex(COM_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brd;
    }

    public static ArrayList<BrandDataModel> getAllBrands() {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_BRAND;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(COM_BRD_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(COM_ID)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }
    public static ArrayList<FilterByStatusArrayList> getAllBrand4Filter() {

        ArrayList<FilterByStatusArrayList> brandDataModels = new ArrayList<>();
        // Select All Query
      //  String selectQuery = "SELECT  " + BRD_ID + "," + BRD_NAME +" FROM " + TABLE_BRAND;
        String selectQuery = "SELECT brd_ID,brd_Name FROM " + TABLE_COMPETITOR_BRAND;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FilterByStatusArrayList list = new FilterByStatusArrayList();
                list.setSelect(false);
                list.setChangeValue(false);
                list.setId(cursor.getString(cursor.getColumnIndex(COM_BRD_ID)));
                list.setName(cursor.getString(cursor.getColumnIndex(COM_ID)));
                brandDataModels.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }

    public static String getBrandNameFromID(String brandID){
       String brandName = "";
        // Select All Query
        String selectQuery = "SELECT "+ COM_ID +" FROM " + TABLE_COMPETITOR_BRAND + " WHERE " + COM_BRD_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandName = (cursor.getString(cursor.getColumnIndex(COM_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandName;
    }

    public static String getBrandIDFromName(String brandName){
        String brandID = "";
        // Select All Query
        String selectQuery = "SELECT "+ COM_ID +" FROM " + TABLE_COMPETITOR_BRAND + " WHERE " + COM_ID + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandID = (cursor.getString(cursor.getColumnIndex(COM_BRD_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandID;
    }
}
