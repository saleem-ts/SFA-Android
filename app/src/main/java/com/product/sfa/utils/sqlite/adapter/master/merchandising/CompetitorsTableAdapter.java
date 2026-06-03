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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorsDataModel;

import java.util.ArrayList;

public class CompetitorsTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COMPETITORS = "tb_Competitors";

    //Columns
    private static final String ID = "id";
    private static final String COM_ID = "com_id";
    private static final String COM_NAME = "com_name";
    private static final String COM_NAME_ARABIC = "com_NameArabic";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COMPETITORS_TABLE = "CREATE TABLE " + TABLE_COMPETITORS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COM_ID + " TEXT,"
            + COM_NAME + " TEXT,"
            + COM_NAME_ARABIC + " TEXT,"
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
        Loggable.d(TAG, "CompetitorsTableAdapter onCreate: ");
        db.execSQL(CREATE_COMPETITORS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CompetitorsTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPETITORS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COMPETITORS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCompetitors(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_COMPETITORS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(COM_ID, strings[0]);
                values.put(COM_NAME, strings[1]);
                values.put(COM_NAME_ARABIC, strings[2]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_COMPETITORS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCompetitors exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CompetitorsDataModel> getAllCompetitors(String brandID) {

        ArrayList<CompetitorsDataModel> competitorsList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT A.com_id,A.com_name,A.com_NameArabic FROM tb_Competitors A " +
                "inner join tb_CompetitorBrand B on A.com_id = B.com_id where B.com_brd_ID = ?" +
                "group by A.com_id,A.com_name";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorsDataModel data = new CompetitorsDataModel();
                data.setComID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setComName(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setComName_arabic(cursor.getString(cursor.getColumnIndex(COM_NAME_ARABIC)));

                competitorsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return competitorsList;
    }
    public static String getSingleCompName(String cmpID) {
        String compName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITORS + " WHERE " + COM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cmpID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                compName = cursor.getString(cursor.getColumnIndex(COM_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return compName;
    }
    public static String getSingleCompNameArabic(String cmpID) {
        String compName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITORS + " WHERE " + COM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cmpID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                compName = cursor.getString(cursor.getColumnIndex(COM_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return compName;
    }



}
