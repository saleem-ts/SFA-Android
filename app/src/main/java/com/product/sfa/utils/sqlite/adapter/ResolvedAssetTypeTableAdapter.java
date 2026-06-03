package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.fieldservice.servicerequest.closedrequest.ClosedRequestModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;

import java.util.ArrayList;

public class ResolvedAssetTypeTableAdapter {

    private static final String TAG = "DBCustomerCoolerSurveyAdapters";
    //Table Name
    private static final String TABLE_RESOLVED_ASSET_TYPE = "tb_resolved_asset_type";

    //Columns
    private static final String ID = "id";
    private static final String ASSET_TYPE_ID = "AssetTypeID";
    private static final String ASSET_TYPE_CODE = "AssetTypeCode";
    private static final String ASSET_TYPE_NAME = "AssetTypeName";



    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_RESOLVED_ASSET_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSET_TYPE_ID + " TEXT,"
            + ASSET_TYPE_CODE + " TEXT,"
            + ASSET_TYPE_NAME + " TEXT"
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
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_RESOLVED_ASSET_TYPE);
    }
    public static void onCreate(SQLiteDatabase db) {
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_SURVEY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RESOLVED_ASSET_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RESOLVED_ASSET_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertResolvedAssets(ClosedRequestModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(ASSET_TYPE_ID, data.getAsset_typeId());
            values.put(ASSET_TYPE_CODE, data.getAsset_typeCode());
            values.put(ASSET_TYPE_NAME, data.getAsset_typeName());
            row = db.insert(TABLE_RESOLVED_ASSET_TYPE, null, values);
            Loggable.d(TAG, "Insert Success : " + row);
            //  }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }


    public static ArrayList<ClosedRequestModel> getAllAssetTypes() {

        ArrayList<ClosedRequestModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT AssetTypeID,AssetTypeCode,AssetTypeName FROM " + TABLE_RESOLVED_ASSET_TYPE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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

