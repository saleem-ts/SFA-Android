package com.product.sfa.inventory.loadtransfer;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class ItemApprovalStatusTableAdapter {
    private static final String TAG = "DBFocAdapters";

    //Table Name
    private static final String TABLE_ITEM_APPROVAL_STATUS = "tb_item_approval_status";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String ITM_HQTY = "HQty";
    private static final String ITM_LQTY= "LQty";
    private static final String REQ_ID = "req_id";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String CREATED_DATE = "created_date";
    private static final String HEADER_ID = "HeaderId";

    //Create table query
    private static final String CREATE_APPROVAL_STATUS_TABLE = "CREATE TABLE " + TABLE_ITEM_APPROVAL_STATUS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + ITM_HQTY + " TEXT,"
            + ITM_LQTY + " TEXT,"
            + REQ_ID + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + HEADER_ID + " TEXT"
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
        db.execSQL(CREATE_APPROVAL_STATUS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ITEM_APPROVAL_STATUS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ITEM_APPROVAL_STATUS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_ITEM_APPROVAL_STATUS);
    }
//    public static int IsItemExistsInDbSales(String prdID) {
//
//        int isExits = 0;
//        String selectQuery = "SELECT * FROM " + TABLE_ITEM_APPROVAL_STATUS + " WHERE " + ITM_ID + " = ? " ;
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});
//
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        return isExits;
//    }

    public static int IsItemExistsInDbSales(String prdID) {
        int isExists = 0;
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_APPROVAL_STATUS + " WHERE " + ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            if (cursor.getCount() > 0) {
                isExists = 1; // Set to 1 if any rows are found
            }
            cursor.close();
        }
        return isExists;
    }


    public static void deleteApprovalTable() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_ITEM_APPROVAL_STATUS, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteApprovalTableDspIdBased(String dspId) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_ITEM_APPROVAL_STATUS, REQ_ID + " = " + dspId, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int insertAllApprovalData(ArrayList<ApprovalStatusList> model) {
        final SQLiteDatabase db = open();
        int insertNo = 0;
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
                db.execSQL("delete from " + TABLE_ITEM_APPROVAL_STATUS + " where itm_id = " + model.get(i).getItemId());
                values.put(APPROVAL_STATUS, model.get(i).getStatus());
                values.put(REQ_ID, model.get(i).getReqId());
                values.put(ITM_ID, model.get(i).getItemId());
                values.put(HEADER_ID, model.get(i).getHeaderId());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_ITEM_APPROVAL_STATUS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllApprovalDataVantovan(ArrayList<ApprovalStatusList> model) {
        final SQLiteDatabase db = open();
        int insertNo = 0;
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                // db.execSQL("delete from "+ TABLE_SERIAL +" where item_ID = "+model.get(i).getItemId()+" and serial_number = "  + model.get(i).getBatch_Code());
                db.execSQL("delete from " + TABLE_ITEM_APPROVAL_STATUS + " where itm_id = " + model.get(i).getItemId());
                values.put(APPROVAL_STATUS, model.get(i).getStatus());
                values.put(ITM_HQTY, model.get(i).gethQty());
                values.put(ITM_LQTY, model.get(i).getlQty());
                values.put(ITM_ID, model.get(i).getItemId());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_ITEM_APPROVAL_STATUS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static String getApprovalStatus(String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_status from tb_item_approval_status WHERE  itm_id = "+itemId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                status = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static String getApprovedHQty(String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT HQty from tb_item_approval_status WHERE  itm_id = "+itemId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                status = cursor.getString(cursor.getColumnIndex(ITM_HQTY));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static String getApprovedLQty(String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT LQty from tb_item_approval_status WHERE  itm_id = "+itemId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                status = cursor.getString(cursor.getColumnIndex(ITM_LQTY));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static String getApprovalStatusCount(String dspId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_status from tb_item_approval_status WHERE req_id = " +dspId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                status = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return status;
    }
    public static int IsPriceChangeApproved() {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_APPROVAL_STATUS ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String IsPriceChangeApprovedForSales() {

        String  isExits = "";
        String selectQuery = "SELECT * FROM " + TABLE_ITEM_APPROVAL_STATUS +" where "+APPROVAL_STATUS + " in('A','R')";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = (cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String getHeaderID(String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT HeaderId from tb_item_approval_status WHERE  itm_id = "+itemId;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                status = cursor.getString(cursor.getColumnIndex(HEADER_ID));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return status;
    }
}
