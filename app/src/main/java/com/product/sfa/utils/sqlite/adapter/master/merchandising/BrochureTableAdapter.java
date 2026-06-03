package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.filter.FilterByStatusArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrochureDataModel;

import java.util.ArrayList;

public class BrochureTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_BROCHURE = "tb_Brochure";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String BRO_NAME = "bro_Name";
    private static final String BRO_PATH = "bro_path";
    private static final String BRO_NAME_ARABIC = "cbr_NameArabic";


    //Create table query
    private static final String CREATE_BROCHURE_TABLE = "CREATE TABLE " + TABLE_BROCHURE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + BRO_NAME + " TEXT,"
            + BRO_NAME_ARABIC + " TEXT,"
            + BRO_PATH + " TEXT"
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
        db.execSQL(CREATE_BROCHURE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "BrandTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BROCHURE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BROCHURE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllBrochure(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_BROCHURE,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(BRO_NAME, strings[1]);
                values.put(BRO_PATH, strings[2]);
                values.put(BRO_NAME_ARABIC, strings[3]);
                db.insert(TABLE_BROCHURE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBrand exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static ArrayList<BrochureDataModel> getAllBrochure(String cusID) {

        ArrayList<BrochureDataModel> brochureDataModels = new ArrayList<>();
        // Select All Query
       String selectQuery = "SELECT * FROM " + TABLE_BROCHURE + " WHERE " + CUS_ID +  " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrochureDataModel data = new BrochureDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setBro_name(cursor.getString(cursor.getColumnIndex(BRO_NAME)));
                data.setBro_path(cursor.getString(cursor.getColumnIndex(BRO_PATH)));
                data.setBro_name_arabic(cursor.getString(cursor.getColumnIndex(BRO_NAME_ARABIC)));
                brochureDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brochureDataModels;
    }


    public static ArrayList<FilterByStatusArrayList> getAllBrand4Filter() {

        ArrayList<FilterByStatusArrayList> brandDataModels = new ArrayList<>();
        // Select All Query
      //  String selectQuery = "SELECT  " + BRD_ID + "," + BRD_NAME +" FROM " + TABLE_BRAND;
        String selectQuery = "SELECT brd_ID,brd_Name FROM " + TABLE_BROCHURE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FilterByStatusArrayList list = new FilterByStatusArrayList();
                list.setSelect(false);
                list.setChangeValue(false);
                list.setId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setName(cursor.getString(cursor.getColumnIndex(BRO_NAME)));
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
        String selectQuery = "SELECT "+ BRO_NAME +" FROM " + TABLE_BROCHURE + " WHERE " + CUS_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandName = (cursor.getString(cursor.getColumnIndex(BRO_NAME)));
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
        String selectQuery = "SELECT "+ CUS_ID +" FROM " + TABLE_BROCHURE + " WHERE " + BRO_NAME + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandID = (cursor.getString(cursor.getColumnIndex(CUS_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandID;
    }
}
