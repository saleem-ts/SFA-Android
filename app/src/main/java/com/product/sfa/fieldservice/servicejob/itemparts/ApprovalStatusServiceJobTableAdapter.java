package com.product.sfa.fieldservice.servicejob.itemparts;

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

public class ApprovalStatusServiceJobTableAdapter {
    private static final String TAG = "DBFocAdapters";

    //Table Name
    private static final String TABLE_APPROVAL_SERVICE_JOB_STATUS = "tb_approval_service_job_status";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String REQ_ID = "req_id";
    private static final String JOB_ID = "job_id";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String APPROVAL_REMARK = "approval_remark";
    private static final String TRANS_TYPE = "trans_type";
    private static final String CREATED_DATE = "created_date";

    //Create table query
    private static final String CREATE_APPROVAL_SERVICE_JOB_STATUS_TABLE = "CREATE TABLE " + TABLE_APPROVAL_SERVICE_JOB_STATUS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + REQ_ID + " TEXT,"
            + JOB_ID + " TEXT,"
            + APPROVAL_REMARK + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + TRANS_TYPE + " TEXT,"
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
        db.execSQL(CREATE_APPROVAL_SERVICE_JOB_STATUS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_APPROVAL_SERVICE_JOB_STATUS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_APPROVAL_SERVICE_JOB_STATUS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_APPROVAL_SERVICE_JOB_STATUS);
    }

    public static void deleteApprovalTable() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_APPROVAL_SERVICE_JOB_STATUS, null, null);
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
            db.delete(TABLE_APPROVAL_SERVICE_JOB_STATUS, REQ_ID + " = " + dspId, null);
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
                db.execSQL("delete from " + TABLE_APPROVAL_SERVICE_JOB_STATUS + " where req_id = " + model.get(i).getReqId() + " and itm_id = " + model.get(i).getItemId());
                values.put(APPROVAL_STATUS, model.get(i).getStatus());
                values.put(APPROVAL_REMARK, model.get(i).getRemark());
                values.put(REQ_ID, model.get(i).getReqId());
                values.put(ITM_ID, model.get(i).getItemId());
                values.put(JOB_ID, model.get(i).getJobId());
                values.put(TRANS_TYPE, model.get(i).getTransType());

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_APPROVAL_SERVICE_JOB_STATUS, null, values);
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
        String selectQuery = "SELECT approval_remark from tb_approval_service_job_status WHERE req_id = ? AND itm_id = ?";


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
    public static String getApprovalStatus(String reqId, String itemId) {

        String status = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT approval_status from tb_approval_service_job_status WHERE req_id = " +reqId+" AND itm_id = "+itemId;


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
    public static int getApprovalStatusCount(String reqID) {

        String status = "0";
        int count = 0;
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT tb_approval_service_job_status from tb_approval_status WHERE req_id = " +reqID + "and approval_status = 'R'";
        String countQuery = "SELECT COUNT(*) FROM tb_approval_service_job_status WHERE req_id = " +reqID + " and approval_status = 'R'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
               // status = cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS));
                count = cursor.getInt(0);
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static  void deleteServiceChargeRejectData(String itemId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            String whereClause = "itm_id = ?";
            String[] whereArgs = new String[]{itemId};
            db.delete(TABLE_APPROVAL_SERVICE_JOB_STATUS,whereClause,whereArgs);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



}
