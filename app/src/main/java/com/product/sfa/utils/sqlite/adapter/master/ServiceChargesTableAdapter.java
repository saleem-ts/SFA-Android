package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceSpinnerList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ServiceChargesTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SERVICECHARGE = "tb_servicecharge";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_NAME = "prd_name";
    private static final String PRD_CODE = "prd_code";
    private static final String RCS_ISVAT = "rcs_isVat";
    private static final String VATPERC = "vat_perc";
    private static final String FSC_ID = "fsc_ID";
    private static final String FSC_CODE = "fsc_Code";
    private static final String FSC_NAME = "fsc_Name";
    private static final String STATUS = "status";
    private static final String  PRD_NAME_AR= "prd_name_ar";
    private static final String FSC_NAME_AR = "fsc_Name_ar";

    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_SERVICECHARGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_CODE + " TEXT,"
            + RCS_ISVAT + " TEXT,"
            + VATPERC + " TEXT,"
            + FSC_ID + " TEXT,"
            + FSC_CODE + " TEXT,"
            + FSC_NAME + " TEXT,"
            + STATUS + " TEXT,"
            + PRD_NAME_AR + " TEXT,"
            + FSC_NAME_AR + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICECHARGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SERVICECHARGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_SERVICECHARGE);
    }

    public static void deleteCurrencyData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SERVICECHARGE, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllfieldServicecharges(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_SERVICECHARGE, null, null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(FSC_ID, strings[0]);
                values.put(PRD_ID, strings[1]);
                values.put(PRD_CODE, strings[2]);
                values.put(PRD_NAME, strings[3]);
                values.put(FSC_CODE, strings[4]);
                values.put(FSC_NAME, strings[5]);
                values.put(VATPERC, strings[6]);
                values.put(STATUS, strings[7]);
                values.put(PRD_NAME_AR, strings[8]);
                values.put(FSC_NAME_AR, strings[9]);
                db.insert(TABLE_SERVICECHARGE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

        public static ArrayList<SpinnerDataModelUOM> getAllServiceData() {


            ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICECHARGE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(FSC_ID)));
                data.setUomName(cursor.getString(cursor.getColumnIndex(FSC_NAME)));
                data.setName(cursor.getString(cursor.getColumnIndex(FSC_NAME_AR)));


                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return list;
    }
    public static String getServiceName(String serviceId) {

        String fscName = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT fsc_Name from tb_servicecharge WHERE fsc_ID = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{serviceId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                fscName = cursor.getString(cursor.getColumnIndex(FSC_NAME));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return fscName;
    }


}
