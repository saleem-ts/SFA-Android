package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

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

public class ApprovalStatusTableAdapter {
    private static final String TAG = "DBFocAdapters";

    //Table Name
    private static final String TABLE_APPROVAL_STATUS = "tb_approval_status";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String DSP_ID = "dsp_id";
    private static final String LINE_NUMBER = "line_number";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String APPROVAL_REMARK = "approval_remark";
    private static final String CREATED_DATE = "created_date";

    //Create table query
    private static final String CREATE_APPROVAL_STATUS_TABLE = "CREATE TABLE " + TABLE_APPROVAL_STATUS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + DSP_ID + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + APPROVAL_REMARK + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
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
        db.execSQL(CREATE_APPROVAL_STATUS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPROVAL_STATUS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_APPROVAL_STATUS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_APPROVAL_STATUS);
    }

    public static void deleteApprovalTable() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_APPROVAL_STATUS, null, null);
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
            db.delete(TABLE_APPROVAL_STATUS, DSP_ID + " = " + dspId, null);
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
                db.execSQL("delete from " + TABLE_APPROVAL_STATUS + " where dsp_id = " + model.get(i).getDspId() + " and itm_id = " + model.get(i).getItemId());
                values.put(APPROVAL_STATUS, model.get(i).getStatus());
                values.put(APPROVAL_REMARK, model.get(i).getRemark());
                values.put(DSP_ID, model.get(i).getDspId());
                values.put(ITM_ID, model.get(i).getItemId());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_APPROVAL_STATUS, null, values);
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


    public static String getRemark(String dspId, String itemId) {

        String remark = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_remark from tb_approval_status WHERE dsp_id = ? AND itm_id = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId, itemId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                remark = cursor.getString(cursor.getColumnIndex(APPROVAL_REMARK));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return remark;
    }
    public static String getApprovalStatus(String dspId, String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_status from tb_approval_status WHERE dsp_id = " +dspId+" AND itm_id = "+itemId;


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
    public static String getApprovalStatusCount(String dspId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_status from tb_approval_status WHERE dsp_id = " +dspId;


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



}
