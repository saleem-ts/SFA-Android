package com.product.sfa;

import android.annotation.SuppressLint;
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

public class PHPMasterDataTableAdapterCustomer {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_PHP_MASTER_CUSTOMER = "tb_Master_PHP_customer";

    //Columns
    private static final String ID = "id";
    private static final String PHP_TAG = "php_tag";
    private static final String PHP_IS_CALLED = "php_is_called";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";

    //Create table query
    private static final String CREATE_MASTER_PHP_TABLE_CUSTOMER = "CREATE TABLE " + TABLE_PHP_MASTER_CUSTOMER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PHP_TAG + " TEXT,"
            + PHP_IS_CALLED + " TEXT,"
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
        Loggable.d(TAG, "PHPMasterDataTableAdapter onCreate: ");
        db.execSQL(CREATE_MASTER_PHP_TABLE_CUSTOMER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "PHPMasterDataTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PHP_MASTER_CUSTOMER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PHP_MASTER_CUSTOMER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PHP_MASTER_CUSTOMER);
    }
    public static void insertMissingMasterPHP(String[] masterPHPTag) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String tag : masterPHPTag) {


                if (isMasterPHPTagPresent(tag, db)) {
                    break;
                }

                ContentValues values = new ContentValues();
                values.put(PHP_TAG, tag);
                values.put(PHP_IS_CALLED, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                db.insert(TABLE_PHP_MASTER_CUSTOMER, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertMissingMasterPHP exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int updateTagOfMasterTable(String tag, String isCalled) {
        int status;
        final SQLiteDatabase db = open();

        ContentValues values = new ContentValues();
        values.put(PHP_IS_CALLED, isCalled);

        // updating row
        status = db.update(
                TABLE_PHP_MASTER_CUSTOMER,
                values,
                PHP_TAG + " = ?",
                new String[]{
                        String.valueOf(tag)
                }
        );

        db.close();
        return status;
    }

//    public static CustomerLoginData getUserData(int id) {
//        final SQLiteDatabase db = open();
//
//        Cursor cursor = db.query(
//                TABLE_ROUTE_CUSTOMER,
//                new String[]{ID, CUSTOMER_NAME, CUSTOMER_ADDRESS},
//                ID + "=?",
//                new String[]{String.valueOf(id)},
//                null,
//                null,
//                null,
//                null
//        );
//
//        CustomerLoginData data = new CustomerLoginData();
//        if (cursor != null) {
//            cursor.moveToFirst();
//
//            data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
//            data.setUSER_ID(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
//            data.setUSER_NAME(cursor.getString(cursor.getColumnIndex(CUSTOMER_ADDRESS)));
//
//            cursor.close();
//        }
//
//        db.close();
//        return data;
//    }

//    public static ArrayList<RouteCustomerData> getAllRouteCustomers() {
//
//        ArrayList<RouteCustomerData> contactList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_PHP_MASTER;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                RouteCustomerData data = new RouteCustomerData();
//                data.setCustomerId(cursor.getString(cursor.getColumnIndex(CUSTOMER_ID)));
//                data.setCustomerName(cursor.getString(cursor.getColumnIndex(CUSTOMER_NAME)));
//                data.setCustomerCode(cursor.getString(cursor.getColumnIndex(CUSTOMER_CODE)));
//
//                contactList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return contactList;
//    }

    public static void deleteAllMasterData() {
        final SQLiteDatabase db = open();
        db.delete(
                TABLE_PHP_MASTER_CUSTOMER,
                null,
                null
        );
        db.close();
    }

    public static int getTableCount() {

        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_PHP_MASTER_CUSTOMER;

        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        db.close();

        return count;
    }

    public static int getNotCalledPHPCount() {

        int count;
        final SQLiteDatabase db = open();

        String countQuery = "select cast(count(*) as int) as COUNT from " + TABLE_PHP_MASTER_CUSTOMER +
                " where " + PHP_IS_CALLED + " = 'N'";

        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

//        db.close();

        return count;
    }

    @SuppressLint("Range")
    public static boolean isMasterPHPTagPresent(String tag, SQLiteDatabase db) {
        boolean isPresent = false;

        try {

            String query = "SELECT CAST(COUNT(*) AS INT) AS COUNT FROM " + TABLE_PHP_MASTER_CUSTOMER + " WHERE " + PHP_TAG + " = ?";
            Cursor cursor = db.rawQuery(query, new String[]{tag});
            cursor.moveToFirst();
            isPresent = cursor.getInt(cursor.getColumnIndex("COUNT")) > 0;
            cursor.close();

        } catch (SQLException e) {
            Loggable.d("isMasterPHPTagPresent exception : " + e);
        }

        return isPresent;
    }

    public static String getFirstNotCalledPHP() {

        String phpTag;
        final SQLiteDatabase db = open();

        String countQuery = "select " + PHP_TAG + " from " + TABLE_PHP_MASTER_CUSTOMER +
                " where " + PHP_IS_CALLED + " = 'N' order by id LIMIT 1";

        Cursor cursor = db.rawQuery(countQuery, null);
        cursor.moveToFirst();
        phpTag = cursor.getString(cursor.getColumnIndex(PHP_TAG));

        cursor.close();
        db.close();

        return phpTag;
    }

    public static String[] getNotCalledMasterPHPList() {

        String[] masterPHPList;
        final SQLiteDatabase db = open();

        String countQuery = "select " + PHP_TAG + " from " + TABLE_PHP_MASTER_CUSTOMER +
                " where " + PHP_IS_CALLED + " = 'N'";

        Cursor cursor = db.rawQuery(countQuery, null);
        cursor.moveToFirst();
        masterPHPList = new String[cursor.getCount()];
        while (!cursor.isAfterLast()){
            masterPHPList[cursor.getPosition()] = cursor.getString(cursor.getColumnIndex(PHP_TAG));
            cursor.moveToNext();
        }

        cursor.close();
        db.close();

        return masterPHPList;
    }

}

