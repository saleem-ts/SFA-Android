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

public class CustomerComplaintsTableAdapter {

    private static final String TAG = "ComplaintsMasterDBAdapter";

    //Table Name
    private static final String TABLE_CUSTOMER_COMPLAINTS = "tb_Complaints_asset";

    //Columns
    private static final String ID = "id";
    private static final String COMPLAINT_ID = "ComplaintID";
    private static final String COMPLAINT_CODE = "ComplaintCode";
    private static final String COMPLAINT_NAME = "ComplaintName";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    private static final String CREATE_AR_COLLECTION_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_COMPLAINTS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COMPLAINT_ID + " TEXT,"
            + COMPLAINT_CODE + " TEXT,"
            + COMPLAINT_NAME + " TEXT,"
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

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_COMPLAINTS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_COMPLAINTS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_COMPLAINTS);
    }
    public static void insertComplaintsData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_COMPLAINTS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(COMPLAINT_ID, strings[0]);
                values.put(COMPLAINT_CODE, strings[1]);
                values.put(COMPLAINT_NAME, strings[2]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_CUSTOMER_COMPLAINTS, null, values);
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
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_CUSTOMER_COMPLAINTS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(COMPLAINT_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(COMPLAINT_NAME)));
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}
