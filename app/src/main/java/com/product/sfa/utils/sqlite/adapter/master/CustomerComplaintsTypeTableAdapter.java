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

public class CustomerComplaintsTypeTableAdapter {
    private static final String TAG = "ComplaintsTypeMasterDBAdapter";

    //Table Name
    private static final String TABLE_CUSTOMER_COMPLAINTS_TYPE = "tb_Complaints_type";

    //Columns
    private static final String ID = "id";
    private static final String CTYPE_ID = "CTypeID";
    private static final String CTYPE_CODE = "CTypeCode";
    private static final String CTYPE_NAME = "CTypeName";
    private static final String CTYPE_NAME_ARB = "CTypeNameArb";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_COMPLAINTS_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CTYPE_ID + " TEXT,"
            + CTYPE_CODE + " TEXT,"
            + CTYPE_NAME + " TEXT,"
            + CTYPE_NAME_ARB + " TEXT,"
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

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_COMPLAINTS_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_COMPLAINTS_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_COMPLAINTS_TYPE);
    }
    public static void insertComplaintsData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_COMPLAINTS_TYPE,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CTYPE_ID, strings[0]);
                values.put(CTYPE_CODE, strings[1]);
                values.put(CTYPE_NAME, strings[2]);
                values.put(CTYPE_NAME_ARB, strings[3]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_CUSTOMER_COMPLAINTS_TYPE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<CategoryDataModel> getAllAreaType() {

        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_CUSTOMER_COMPLAINTS_TYPE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CTYPE_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(CTYPE_NAME)));
                data.setCatArabicName(cursor.getString(cursor.getColumnIndex(CTYPE_NAME_ARB)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static  String getSingleComplaintName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COMPLAINTS_TYPE + " WHERE " + CTYPE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(CTYPE_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }
    public static  String getSingleComplaintNameAr(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COMPLAINTS_TYPE + " WHERE " + CTYPE_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(CTYPE_NAME_ARB));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

}
