package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.HelperFragment1;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StartdayModel;

import java.util.ArrayList;


public class StartDayTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_REASON = "tb_StartDay";

    //Columns
    private static final String ID = "id";
    private static final String USER_ID = "user_id";
    private static final String ROT_ID = "rot_id";
    private static final String PASSWORD = "password";
    private static final String VERSION = "version";
    private static final String ROUTINECHECK = "routinecheck";
    private static final String GEOCODE = "geocode";
    private static final String ODOMETER = "odometer";
    private static final String STARTDATETIME = "startdatetime";
    private static final String HELPER1ID = "Helper1ID";
    private static final String HELPER2ID = "Helper2ID";
    private static final String HELPER1NAME = "Helper1Name";
    private static final String HELPER2NAME = "Helper2Name";
    private static final String VEHICLE_NUMBER = "VehicleNumber";
    private static final String VEHICLE_ID = "VehicleID";


    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_REASON
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + USER_ID + " STRING,"
            + ROT_ID + " STRING,"
            + PASSWORD + " STRING,"
            + VERSION + " STRING,"
            + ROUTINECHECK + " STRING,"
            + GEOCODE + " STRING,"
            + ODOMETER + " STRING,"
            + STARTDATETIME + " STRING,"
            + HELPER1ID + " STRING,"
            + HELPER2ID + " STRING,"
            + HELPER1NAME + " STRING,"
            + HELPER2NAME + " STRING,"
            + VEHICLE_ID + " STRING,"
            + VEHICLE_NUMBER + " STRING"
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
        db.execSQL(CREATE_REASON_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REASON);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REASON + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_REASON);
    }

    public static void deletetartdayData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REASON,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getstartdatetime()
    {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT  startdatetime  FROM " + TABLE_REASON +  "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //qty = cursor.getString(0);
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex("startdatetime")));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MM_YYYY);
                qty=DateTimeUtils.parseTwoDateFormats(model);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static long insertStartday(StartdayModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();


               values.put(USER_ID, LoginSharedPref.getUsrId());
               values.put(ROT_ID, LoginSharedPref.getRouteId());
                values.put(PASSWORD, model.getPassword());
                values.put(VERSION, model.getVersion());
                values.put(ROUTINECHECK,model.getRoutinecheck());
                values.put(GEOCODE,model.getGeocode());
                values.put(ODOMETER, model.getOdometer());
                values.put(VEHICLE_ID, model.getVehicleID());
                values.put(VEHICLE_NUMBER, model.getVehicleNumber());
                values.put(HELPER1ID, model.getHelper1ID());
                values.put(HELPER1NAME, model.getHelper2Name());
                values.put(HELPER2ID, model.getHelper2ID());
                values.put(HELPER1NAME, model.getHelper2Name());
                values.put(STARTDATETIME,DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                pKey = (Long) db.insert(TABLE_REASON, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static ArrayList<StartdayModel> getstartdaydata() {

        ArrayList<StartdayModel> StartdayModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StartdayModel data = new StartdayModel();
                data.setPassword(cursor.getString(cursor.getColumnIndex(PASSWORD)));
                data.setVersion(cursor.getString(cursor.getColumnIndex(VERSION)));
                data.setGeocode(cursor.getString(cursor.getColumnIndex(GEOCODE)));
                data.setRoutinecheck(cursor.getString(cursor.getColumnIndex(ROUTINECHECK)));
                data.setOdometer(cursor.getString(cursor.getColumnIndex(ODOMETER)));
                data.setHelper1ID(cursor.getString(cursor.getColumnIndex(HELPER1ID)));
                data.setHelper2ID(cursor.getString(cursor.getColumnIndex(HELPER2ID)));
                data.setVehicleID(cursor.getString(cursor.getColumnIndex(VEHICLE_ID)));
                data.setHelper1Name(cursor.getString(cursor.getColumnIndex(HELPER1NAME)));
                data.setHelper2Name(cursor.getString(cursor.getColumnIndex(HELPER2NAME)));
                StartdayModels.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return StartdayModels;
    }







}
