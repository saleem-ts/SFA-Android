package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;
import java.util.HashMap;

public class ItemsUOMTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_ITEM_UOM = "tb_ItemUOM";

    //Columns
    private static final String ID = "id";
    private static final String UOM_ID = "uom_id";
    private static final String UOM_NAME = "uom_name";
    private static final String UOM_NAME_ARABIC = "uom_NameArabic";


    //Create table query
    private static final String CREATE_BRAND_TABLE = "CREATE TABLE " + TABLE_ITEM_UOM
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + UOM_ID + " TEXT,"
            + UOM_NAME + " TEXT,"
            + UOM_NAME_ARABIC + " TEXT"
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
        db.execSQL(CREATE_BRAND_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEM_UOM);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ITEM_UOM + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_ITEM_UOM);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_ITEM_UOM,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllBrand(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_ITEM_UOM,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(UOM_ID, strings[0]);
                values.put(UOM_NAME, strings[1]);
                values.put(UOM_NAME_ARABIC, strings[2]);
                db.insert(TABLE_ITEM_UOM, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<SpinnerDataModel> getAllBrand() {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_UOM;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(UOM_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(UOM_NAME)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


    @SuppressLint("Range")
    public static  String getSingleUomName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(UOM_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }


    @SuppressLint("Range")
    public static  String getSingleUomIDFromName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_NAME + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(UOM_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

    @SuppressLint("Range")
    public static String getSingleBrandName(String brdID) {

        String brd = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brd = cursor.getString(cursor.getColumnIndex(UOM_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brd;
    }


    @SuppressLint("Range")
    public static String getUomNameFromID(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_NAME +" FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_ID + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(UOM_NAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }
    @SuppressLint("Range")
    public static String getUomIDFromName(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_ID +" FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_NAME + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(UOM_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }
    @SuppressLint("Range")
    public static String getUomIDFromName(SQLiteDatabase db,String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_ID +" FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_NAME + " = ?";
        ;

        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(UOM_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return uomName;
    }
    @SuppressLint("Range")
    public static int IsUomExistsInDb(String uomID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{uomID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(UOM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    @SuppressLint("Range")
    public static String getUomIDFromCode(String uomCode){
        String uomID = "";
        // Select All Query
        String selectQuery = "SELECT "+ UOM_ID +" FROM " + TABLE_ITEM_UOM + " WHERE " + UOM_NAME + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomCode});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomID = (cursor.getString(cursor.getColumnIndex(UOM_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomID;
    }

    public static HashMap<String, String> getAllUOMNames() {
        HashMap<String, String> uomMap = new HashMap<>();
        SQLiteDatabase db =open();

        String query = "SELECT * FROM " + TABLE_ITEM_UOM; // Modify table name if needed
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String uomID = cursor.getString(cursor.getColumnIndex(UOM_ID));  // First column (UOMID)
                String uomName = cursor.getString(cursor.getColumnIndex(UOM_NAME)); // Second column (UOMName)
                uomMap.put(uomID, uomName); // Store in HashMap
            }
            cursor.close();
        }
        return uomMap;
    }

}
