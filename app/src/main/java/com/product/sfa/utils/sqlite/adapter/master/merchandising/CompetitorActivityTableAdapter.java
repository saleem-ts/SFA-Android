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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityDataModel;

import java.util.ArrayList;

public class CompetitorActivityTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COMPETITOR_ACTIVITY = "tb_Competitor_Activity";

    //Columns
    private static final String ID = "id";
    private static final String CAT_ID = "cat_id";
    private static final String CAT_NAME = "cat_name";
    private static final String CAT_NAME_ARABIC = "cat_NameArabic";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COMPETITOR_ACTIVITY_TABLE = "CREATE TABLE " + TABLE_COMPETITOR_ACTIVITY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CAT_ID + " TEXT,"
            + CAT_NAME + " TEXT,"
            + CAT_NAME_ARABIC + " TEXT,"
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
        Loggable.d(TAG, "CompetitorActivityTableAdapter onCreate: ");
        db.execSQL(CREATE_COMPETITOR_ACTIVITY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CompetitorActivityTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPETITOR_ACTIVITY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COMPETITOR_ACTIVITY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCompetitorActivity(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_COMPETITOR_ACTIVITY,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CAT_ID, strings[0]);
                values.put(CAT_NAME, strings[1]);
                values.put(CAT_NAME_ARABIC, strings[2]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_COMPETITOR_ACTIVITY, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCompetitorActivity exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CompetitorActivityDataModel> getAllCompetitorActivity() {

        ArrayList<CompetitorActivityDataModel> competitorActivityList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITY;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorActivityDataModel data = new CompetitorActivityDataModel();
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setCatName(cursor.getString(cursor.getColumnIndex(CAT_NAME)));
                data.setCatName_arabic(cursor.getString(cursor.getColumnIndex(CAT_NAME_ARABIC)));

                competitorActivityList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return competitorActivityList;
    }
    public static String getSingleActivityName(String ActID) {
        String ActName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITY + " WHERE " + CAT_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ActID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ActName = cursor.getString(cursor.getColumnIndex(CAT_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ActName;
    }
    public static String getSingleActivityNameArabic(String ActID) {
        String ActName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITY + " WHERE " + CAT_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ActID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ActName = cursor.getString(cursor.getColumnIndex(CAT_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ActName;
    }

}
