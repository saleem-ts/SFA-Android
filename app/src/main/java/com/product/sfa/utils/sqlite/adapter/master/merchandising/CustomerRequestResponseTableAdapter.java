package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

public class CustomerRequestResponseTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_REQUEST_RESPONSE = "tb_Customer_Request_Response_Table";

    //Columns
    private static final String ID = "id";
    private static final String REQ_CODE = "req_Code";
    private static final String REQ_DESC = "req_Description";
    private static final String REQ_TYPE = "req_RequestType";
    private static final String REQ_RESPONSE_TYPE = "req_ResponseType";
    private static final String REQ_RESPONSE_TYPE_AR = "req_ResponseTypeAR";
    private static final String RESPONSE_IMG = "rei_Image";
    private static final String STATUS = "Status";
    private static final String STATUS_ARABIC = "StatusAr";
    private static final String CUS_ID = "cust_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    //Create table query
    private static final String CREATE_AREA_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_REQUEST_RESPONSE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + REQ_CODE + " TEXT,"
            + REQ_DESC + " TEXT,"
            + REQ_TYPE + " TEXT,"
            + REQ_RESPONSE_TYPE + " TEXT,"
            + REQ_RESPONSE_TYPE_AR + " TEXT,"
            + RESPONSE_IMG + " TEXT,"
            + STATUS + " TEXT,"
            + STATUS_ARABIC + " TEXT,"
            + CUS_ID + " TEXT,"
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
        db.execSQL(CREATE_AREA_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_REQUEST_RESPONSE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_REQUEST_RESPONSE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_REQUEST_RESPONSE);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUSTOMER_REQUEST_RESPONSE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllResponseTypeData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_REQUEST_RESPONSE, null, null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(REQ_CODE, strings[0]);
                values.put(REQ_DESC, strings[1]);
                values.put(REQ_TYPE, strings[2]);
                values.put(REQ_RESPONSE_TYPE, strings[3]);
                values.put(REQ_RESPONSE_TYPE_AR, strings[10]);
                values.put(RESPONSE_IMG, strings[4]);
                values.put(STATUS, strings[5]);
                values.put(STATUS_ARABIC, strings[11]);
                values.put(CUS_ID, strings[6]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_CUSTOMER_REQUEST_RESPONSE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert Request type exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}


