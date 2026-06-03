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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ComplaintsDataModel;

import java.util.ArrayList;

public class ComplaintsTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COMPLAINTS = "tb_Complaints";

    //Columns
    private static final String ID = "id";
    private static final String CMN_ID = "cmn_id";
    private static final String CMN_NAME = "cmn_name";
    private static final String CMN_TYPE = "cmn_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String CMN_ARABIC_NAME = "cmn_ArabicName";

    //Create table query
    private static final String CREATE_COMPLAINTS_TABLE = "CREATE TABLE " + TABLE_COMPLAINTS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CMN_ID + " TEXT,"
            + CMN_NAME + " TEXT,"
            + CMN_TYPE + " TEXT,"
            + CMN_ARABIC_NAME + " TEXT,"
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
        Loggable.d(TAG, "ComplaintsTableAdapter onCreate: ");
        db.execSQL(CREATE_COMPLAINTS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "ComplaintsTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPLAINTS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COMPLAINTS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllComplaints(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_COMPLAINTS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CMN_ID, strings[0]);
                values.put(CMN_NAME, strings[1]);
                values.put(CMN_TYPE, strings[2]);
                values.put(CMN_ARABIC_NAME, strings[3]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_COMPLAINTS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllComplaints exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ComplaintsDataModel> getAllComplaints() {

        ArrayList<ComplaintsDataModel> complaintsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPLAINTS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ComplaintsDataModel data = new ComplaintsDataModel();
                data.setCmnID(cursor.getString(cursor.getColumnIndex(CMN_ID)));
                data.setCmnName(cursor.getString(cursor.getColumnIndex(CMN_NAME)));
                data.setCmnType(cursor.getString(cursor.getColumnIndex(CMN_TYPE)));

                complaintsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return complaintsList;
    }

    public static ArrayList<ComplaintsDataModel> getComplaintByType(String type) {

        ArrayList<ComplaintsDataModel> complaintsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT " + CMN_ID + ", " + CMN_NAME +"," + CMN_ARABIC_NAME + " FROM " + TABLE_COMPLAINTS + " WHERE " + CMN_TYPE + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ComplaintsDataModel data = new ComplaintsDataModel();
                data.setCmnID(cursor.getString(cursor.getColumnIndex(CMN_ID)));
                data.setCmnName(cursor.getString(cursor.getColumnIndex(CMN_NAME)));
                data.setCmnNameArabic(cursor.getString(cursor.getColumnIndex(CMN_ARABIC_NAME)));
                data.setCmnType(type);

                complaintsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return complaintsList;
    }

}
