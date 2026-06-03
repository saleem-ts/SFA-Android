package com.product.sfa.fieldservice.servicejob.servicecharge;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class ServiceChargeTempTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SERVICE_CHARGE_TEMP = "tb_service_charge_temp";

    //Columns
    private static final String ID = "id";
    private static final String SERVICE_NAME = "service_name";
    private static final String SERVICE_ID = "service_id";
    private static final String CUS_ID = "cus_id";
    private static final String REQ_ID = "req_id";
    private static final String PRICE = "price";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String APPROVAL_REMARK = "approval_remark";
    private static final String IS_APPROVAL = "is_approval";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";


    //Create table query
    private static final String CREATE_SERVICE_CHARGE_TEMP_TABLE = "CREATE TABLE " + TABLE_SERVICE_CHARGE_TEMP
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SERVICE_NAME + " TEXT,"
            + SERVICE_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + REQ_ID + " TEXT,"
            + PRICE + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + APPROVAL_REMARK + " TEXT,"
            + IS_APPROVAL + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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
        db.execSQL(CREATE_SERVICE_CHARGE_TEMP_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_CHARGE_TEMP);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SERVICE_CHARGE_TEMP + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_SERVICE_CHARGE_TEMP);
    }

    public static void deleteCurrencyData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SERVICE_CHARGE_TEMP, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllServiceData(ArrayList<ServiceChargeArrayList> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_SERVICE_CHARGE_TEMP, null, null);
            for (int i = 0; i < model.size(); i++) {
//                String[] whereArgs = {model.get(i).getServiceId()};
//                db.delete(TABLE_SERVICE_CHARGE_TEMP, SERVICE_ID + " = ?", whereArgs);
                ContentValues values = new ContentValues();
                values.put(SERVICE_NAME, model.get(i).getServiceName());
                values.put(SERVICE_ID, model.get(i).getServiceId());
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(REQ_ID, model.get(i).getReqId());
                values.put(PRICE, model.get(i).getPrice());
                values.put(APPROVAL_STATUS, model.get(i).getApprovalStatus());
                values.put(APPROVAL_REMARK, model.get(i).getApprovalRemark());
                values.put(IS_APPROVAL, model.get(i).getIsApproval());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_SERVICE_CHARGE_TEMP, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ServiceChargeArrayList> getAllServiceData() {


        ArrayList<ServiceChargeArrayList> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_CHARGE_TEMP;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceChargeArrayList data = new ServiceChargeArrayList();
                data.setServiceId(cursor.getString(cursor.getColumnIndex(SERVICE_ID)));
                data.setServiceName(cursor.getString(cursor.getColumnIndex(SERVICE_NAME)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRICE)));
                data.setApprovalRemark(cursor.getString(cursor.getColumnIndex(APPROVAL_REMARK)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setReqId(cursor.getString(cursor.getColumnIndex(REQ_ID)));


                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return list;
    }
    public static  void deleteServiceChargedetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SERVICE_CHARGE_TEMP,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteServiceChargeRejectData(String serviceName){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            String whereClause = "service_name = ?";
            String[] whereArgs = new String[]{serviceName};
            db.delete(TABLE_SERVICE_CHARGE_TEMP,whereClause,whereArgs);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int getRowCount() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(*) FROM tb_service_charge_temp";

        // Open the database for read
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0); // The count is in the first column (index 0)
            }
            cursor.close();
        }

        db.close();

        return count;
    }
    public static int getRowCountRejected() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(*) FROM tb_service_charge_temp where approval_status = 'R'";

        // Open the database for read
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0); // The count is in the first column (index 0)
            }
            cursor.close();
        }

        db.close();

        return count;
    }
    public static String getSingleIdServiceApproval(String transID,String approvalStatus) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_CHARGE_TEMP + " WHERE " +IS_APPROVAL+ " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{approvalStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String isDataExist(String cusId) {

        String pkey2 = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_CHARGE_TEMP + " WHERE " + CUS_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                pkey2 = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return pkey2;
    }
    public static void updateStatus(String reqId,String itemId,String status,String remark){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(APPROVAL_REMARK,remark);
            values.put(APPROVAL_STATUS,status);
            db.update(TABLE_SERVICE_CHARGE_TEMP,values,REQ_ID + " = '"+ reqId +"' and "+SERVICE_ID + " = '"+itemId+"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}

