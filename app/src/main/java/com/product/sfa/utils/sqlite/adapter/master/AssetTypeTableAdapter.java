package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;

import java.util.ArrayList;

public class AssetTypeTableAdapter {

    private static final String TAG = "DBCustomerCoolerSurveyAdapters";
    //Table Name
    private static final String TABLE_ASSET_TYPE = "tb_asset_type";

    //Columns
    private static final String ID = "id";
    private static final String ASSET_TYPE_ID = "AssetTypeID";
    private static final String ASSET_TYPE_CODE = "AssetTypeCode";
    private static final String ASSET_TYPE_NAME = "AssetTypeName";
    private static final String CUS_ID = "cusID";
    private static final String CUS_CODE = "cusCode";
    private static final String CUS_NAME = "cusName";
    private static final String ASSET_TYPE_NAME_ARB = "AssetTypeNameArb";


    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_ASSET_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSET_TYPE_ID + " TEXT,"
            + ASSET_TYPE_CODE + " TEXT,"
            + ASSET_TYPE_NAME + " TEXT,"
            + CUS_ID + " TEXT,"
            + CUS_CODE + " TEXT,"
            + CUS_NAME + " TEXT,"
            + ASSET_TYPE_NAME_ARB + " TEXT"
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
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_SURVEY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSET_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ASSET_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllAssetType(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_ASSET_TYPE, null, null);
            //  db.execSQL("DELETE FROM "+ TABLE_CUSTOMER);
            for (String[] strings : response) {

                ContentValues values = new ContentValues();
                values.put(ASSET_TYPE_ID, strings[0]);
                values.put(ASSET_TYPE_CODE, strings[1]);
                values.put(ASSET_TYPE_NAME, strings[2]);
                values.put(CUS_ID, strings[3]);
                values.put(CUS_CODE, strings[4]);
                values.put(CUS_NAME, strings[5]);
                values.put(ASSET_TYPE_NAME_ARB, strings[6]);
                db.insert(TABLE_ASSET_TYPE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    @SuppressLint("Range")
    public static ArrayList<CategoryDataModel> getAllAreaType(String cus_id) {

        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_ASSET_TYPE + " WHERE " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_NAME)));
                data.setCatArabicName(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_NAME_ARB)));
                data.setCode(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<CategoryDataModel> getAllAreaTypeNew(String cus_id, String transactionId) {
        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT " + ASSET_TYPE_ID + " AS id, " + ASSET_TYPE_NAME + " AS name FROM tb_asset_type " +
//                " UNION " +
//                "SELECT ast_id AS id, AssetTypeName AS name FROM tb_Asset_Details WHERE ast_id IN (SELECT ast_id FROM " + TABLE_ASSET_TYPE + " WHERE " + CUS_ID + " = ? AND ast_id IS NOT NULL)";

//        String selectQuery = "SELECT " + ASSET_TYPE_ID + " AS id, " + ASSET_TYPE_NAME + " AS name FROM tb_asset_type " +
//                " UNION " +
//                "SELECT ast_id AS id, AssetTypeName AS name FROM tb_Asset_Details WHERE ast_id IN (SELECT ast_id FROM " + TABLE_ASSET_TYPE + " WHERE " + CUS_ID + " = ? AND ast_id IS NOT NULL" +
//                " AND transaction_id = ?)";

        String selectQuery = "SELECT name, id " +
                "FROM (SELECT AssetTypeName AS name, AssetTypeID AS id " +
                "    FROM tb_asset_type " +
                "    WHERE cusID = ? " +
                "    UNION " +
                "    SELECT AssetTypeName AS name, ast_id AS id " +
                "    FROM tb_Asset_Details " +
                "    WHERE transaction_id = ? " +
                ") AS combined_data";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex("id")));
                data.setName(cursor.getString(cursor.getColumnIndex("name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<CategoryDataModel> getAllAreaTypeAddNewAsset() {

        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_ASSET_TYPE ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_NAME)));
                data.setCode(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

//    public static String getAssetTypeName(String ascId) {
//
//        String assetTypeName="0";
//        // Select All Query
////        String selectQuery = "SELECT AssetTypeName from tb_asset_type WHERE AssetTypeID = ? " ;
//        // Select All Query
//        String selectQuery = "SELECT COALESCE(b.AssetTypeName, c.AssetTypeName) AS AssetTypeName " +
//                "FROM tb_asset_type b " +
//                "LEFT JOIN tb_Asset_Details c ON b.AssetTypeID = c.ast_id " +
//                "WHERE b.AssetTypeID = ? OR c.ast_id = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{ascId, ascId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                assetTypeName = cursor.getString(cursor.getColumnIndex("AssetTypeName"));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return assetTypeName;
//    }
     @SuppressLint("Range")
     public static String getAssetTypeName(String ascId) {

    String assetTypeName = "0";
    // Select All Query
    String selectQuery = "SELECT AssetTypeName " +
            "FROM tb_asset_type " +
            "WHERE AssetTypeID = ? " +
            "UNION " +
            "SELECT AssetTypeName " +
            "FROM tb_Asset_Details " +
            "WHERE ast_id = ?";

    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{ascId, ascId});

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            assetTypeName = cursor.getString(cursor.getColumnIndex("AssetTypeName"));
            cursor.moveToNext();
        }
        cursor.close();
    }

    db.close();
    return assetTypeName;
   }
    @SuppressLint("Range")
    public static String getAssetTypeNameAddReq() {

        String assetTypeName="0";
        // Select All Query
        String selectQuery = "SELECT AssetTypeName from tb_asset_type" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                assetTypeName = cursor.getString(cursor.getColumnIndex(ASSET_TYPE_NAME));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return assetTypeName;
    }



    @SuppressLint("Range")
    public static ArrayList<ClosedRequestModel> getAllAreaTypeForCloedReqs(String cus_id) {

        ArrayList<ClosedRequestModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_ASSET_TYPE + " WHERE " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ClosedRequestModel data = new ClosedRequestModel();
                data.setAsset_typeId(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_ID)));
                data.setAsset_typeName(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_NAME)));
                data.setAsset_typeCode(cursor.getString(cursor.getColumnIndex(ASSET_TYPE_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
