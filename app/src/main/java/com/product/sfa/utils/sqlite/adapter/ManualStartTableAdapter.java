package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ManualStartModel;

import java.util.ArrayList;

public class ManualStartTableAdapter {

    private static final String TAG = "ManualStartTableAdapter";

    //Table Name
    private static final String TABLE_MANUAL_START = "tb_manual_start";

    //Columns
    private static final String ID = "id";
    private static final String USER_ID = "user_id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String START_ID = "start_id";
    private static final String CUS_ID = "cus_id";
    private static final String REASON_ID = "reason_id";
    private static final String CREATED_DATE = "createdDate";



    private static final String CREATE_MANUAL_START_TABLE = "CREATE TABLE " + TABLE_MANUAL_START
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + USER_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + START_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + REASON_ID + " TEXT,"
            + CREATED_DATE + " TEXT"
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

        db.execSQL(CREATE_MANUAL_START_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MANUAL_START);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_MANUAL_START_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertManualStartReasonData(ManualStartModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            ContentValues values = new ContentValues();
            values.put(USER_ID, data.getUserID());
            values.put(CUS_ID, data.getCusID());
            values.put(TRANSACTION_ID, data.getTransactionID());
            values.put(REASON_ID, data.getReasonID());
            values.put(START_ID,data.getStartID());
            values.put(ID,data.getId());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //  values.put(GEO_MODIFIED_DATE, data.getBankName());
            row = db.insert(TABLE_MANUAL_START, null, values);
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

    public static ArrayList<ManualStartModel> getManualStartReasons(String startID, String usrID) {
        ArrayList<ManualStartModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_MANUAL_START + " WHERE " + USER_ID + " = ? AND "+ START_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{usrID, startID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ManualStartModel data = new ManualStartModel();
                data.setId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUserID(cursor.getString(cursor.getColumnIndex(USER_ID)));
                data.setReasonID(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setStartID(cursor.getString(cursor.getColumnIndex(START_ID)));
                // data.setIsMock(cursor.get(cursor.getColumnIndex(GEO_IS_MOCK)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
