package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;

import java.util.ArrayList;

public class CompletedTaskTableAdapter {

    private static final String TAG = "logValue";

    private static final String TABLE_CUSTOMER_CMPL_TASK = "tb_Customer_Completed_Task";


    // Column names for General Complaints
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CST_BRAND_NAME = "cst_brand_name";
    private static final String CST_ID = "cst_ID";
    private static final String IMAGE_DATA = "imageData";
    private static final String CAPTURE_TIME = "captureTime";
    private static final String REMARK = "remark";
    private static final String IS_UPLOAD = "is_upload";



    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;



    }


    public static boolean IsTasks(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk = false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk = true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }

    // Create Table query
    private static final String CREATE_CML_TASK_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_CMPL_TASK
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CST_BRAND_NAME + " TEXT NOT NULL,"
            + CST_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + CAPTURE_TIME + " TEXT NOT NULL,"
            + REMARK + " TEXT,"
            + IS_UPLOAD + " TEXT"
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

        db.execSQL(CREATE_CML_TASK_TABLE);

    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_CMPL_TASK);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_CMPL_TASK + " ADD COLUMN " + columnName + " " + columnType + ";");
    }





    public static long insertCompletedTask(CompleteTasksDataModel model) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TRANSACTION_ID, model.getTransaction_id());
        values.put(CST_BRAND_NAME, model.getCst_cus_ID());
        values.put(CST_ID, model.getCst_ID());
        values.put(IMAGE_DATA, model.getImage());
        values.put(CAPTURE_TIME, model.getCaptureTime());
        values.put(REMARK, model.getRemark());
        values.put(IS_UPLOAD, "N");

         long insertID = db.insert(TABLE_CUSTOMER_CMPL_TASK, null, values);


        db.close();
        return insertID;
    }

    public static ArrayList<CompleteTasksDataModel> getSingleTask(String transactionID,String cstID) {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE " + TRANSACTION_ID + " = ? AND " + CST_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID,cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }
    public static ArrayList<CompleteTasksDataModel> getCompletedTaskDetail(String cstID) {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE "  + CST_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }
    public static ArrayList<CompleteTasksDataModel> getaskDetail(String cstID) {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE " + CST_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static long updateSingleTask(CompleteTasksDataModel data) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMAGE_DATA, data.getImage());
        values.put(CAPTURE_TIME, data.getCaptureTime());
        values.put(REMARK, data.getRemark());
        long updID = db.update(TABLE_CUSTOMER_CMPL_TASK, values, TRANSACTION_ID + " = ? AND " + CST_ID + " = ?",
                new String[]{data.getTransaction_id(),data.getCst_ID()});

        db.close();
        return updID;
    }

    public static ArrayList<CompleteTasksDataModel> getAllNotUploadTask() {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE " + IS_UPLOAD + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static long updateTaskUploadStatus(int id) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IS_UPLOAD, "Y");
        long updID = db.update(TABLE_CUSTOMER_CMPL_TASK, values, ID + " = ?",
                new String[]{String.valueOf(id)});

        db.close();
        return updID;
    }




    public static void insertMultipleGeneralComplaints(ArrayList<CustomerGeneralComplaintDBModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(CST_BRAND_NAME, list.get(i).getGenComp_Cus_ID());
                values.put(CST_ID, list.get(i).getGenComp_Cus_Name());
                values.put(IMAGE_DATA, list.get(i).getGenComp_Cus_Mob());
                values.put(CAPTURE_TIME, list.get(i).getGenComp_Usr_ID());
                values.put(REMARK, list.get(i).getGenComp_Dph_ID());
                values.put(IS_UPLOAD, list.get(i).getGetComp_Comp_ID());

                db.insert(TABLE_CUSTOMER_CMPL_TASK, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleGeneralComp: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<CustomerGeneralComplaintDBModel> getSingleUserData(String Pkey,String transactionId) {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + ID + " = ? AND "
                + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pkey,transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(IMAGE_DATA)));
                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(IS_UPLOAD)));


                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }




    public static int getUserDataCount() {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }

    public static int deleteBlankRows(String pkey) {

        int status = -1;
        final SQLiteDatabase db = open();
//        db.execSQL("DELETE FROM " + TABLE_CUSTOMER_GENERAL_COMPLAINTS + " WHERE " + STATUS + "=''");
        String whereClause = ID + " = ?";
        String[] whereArgs = new String[] { pkey };
       status = db.delete(TABLE_CUSTOMER_CMPL_TASK,whereClause,whereArgs);
        db.close();
        return status;
    }

    public static ArrayList<CustomerGeneralComplaintDBModel> getAllNullRow() {

        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + CST_BRAND_NAME + " IS " + " NULL ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static void deleteOneRecord(String pkey, String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_CMPL_TASK,ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{pkey, transId});

        db.close();

    }

//    public static ArrayList<CustomerGeneralComplaintDBModel> getAllGenComplaintNotUploaded() {
//
//        ArrayList<CustomerGeneralComplaintDBModel> contactList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + STATUS + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CustomerGeneralComplaintDBModel data = new CustomerGeneralComplaintDBModel();
//                data.setID(cursor.getString(cursor.getColumnIndex(ID)));
//                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                data.setGenComp_Cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
//                data.setGenComp_Cus_Name(cursor.getString(cursor.getColumnIndex(CST_ID)));
//                data.setGenComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(IMAGE_DATA)));
//                data.setGenComp_Usr_ID(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
//                data.setGenComp_Dph_ID(cursor.getString(cursor.getColumnIndex(REMARK)));
//                data.setGenComp_Comp_ID(cursor.getString(cursor.getColumnIndex(IS_UPLOAD)));
//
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

    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{transactionId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CompleteTasksDataModel> getSingleTaskForAhHome(String cstID) {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE "  + CST_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }


    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
    public static int getTaskCount(){
        int count = 0;

        String sumQuery = "select count(id) TOTAL from  tb_Customer_Completed_Task ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }
    public static ArrayList<CompleteTasksDataModel> getSingleTaskKPI(String cstID) {

        ArrayList<CompleteTasksDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_CMPL_TASK +
                " WHERE " + CST_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompleteTasksDataModel data = new CompleteTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_BRAND_NAME)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCaptureTime(cursor.getString(cursor.getColumnIndex(CAPTURE_TIME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }
    @SuppressLint("Range")
    public static int GetCompletedTaskCount() {
        int count = 0;

        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_CUSTOMER_CMPL_TASK;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }
}
