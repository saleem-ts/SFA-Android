package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;

import java.util.ArrayList;

public class CustomerTasksTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_TASK = "tb_Task";

    //Columns
    private static final String ID = "id";
    private static final String CST_ID = "cst_ID";
    private static final String CST_NAME = "cst_Name";
    private static final String CST_CUS_ID = "cst_cus_ID";
    private static final String CST_BRD_ID = "cst_brd_ID";
    private static final String TASK_CREATED_DATE = "task_CreatedDate";
    private static final String DUE_DATE = "DueDate";
    private static final String CST_DESC = "cst_Desc";
    private static final String CST_REFERENCE_IMAGE = "cst_ReferenceImage";
    private static final String CST_MAND_COLUMNS = "cst_MandColumns";
    private static final String CST_NAME_ARABIC = "cst_Name_ar";
    private static final String CST_DESC_AR = "cst_Desc_ar";




    //Create table query
    private static final String CREATE_TASK_TABLE = "CREATE TABLE " + TABLE_TASK
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CST_ID + " TEXT,"
            + CST_NAME + " TEXT,"
            + CST_CUS_ID + " TEXT,"
            + CST_BRD_ID + " TEXT,"
            + TASK_CREATED_DATE + " TEXT,"
            + DUE_DATE + " TEXT,"
            + CST_DESC + " TEXT,"
            + CST_REFERENCE_IMAGE + " TEXT,"
            + CST_MAND_COLUMNS + " TEXT,"
            + CST_NAME_ARABIC + " TEXT,"
            + CST_DESC_AR + " TEXT"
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
        Loggable.d(TAG, "TaskTableAdapter onCreate: ");
        db.execSQL(CREATE_TASK_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "TaskTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TASK);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TASK + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllTask(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_TASK,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CST_ID, strings[0]);
                values.put(CST_CUS_ID, strings[1]);
                values.put(CST_BRD_ID, strings[2]);
                values.put(TASK_CREATED_DATE, strings[3]);
                values.put(DUE_DATE, strings[4]);
                values.put(CST_DESC, strings[5]);
                values.put(CST_REFERENCE_IMAGE, strings[6]);
                values.put(CST_NAME, strings[7]);
                values.put(CST_MAND_COLUMNS, strings[8]);
                values.put(CST_NAME_ARABIC, strings[9]);
                values.put(CST_DESC_AR, strings[10]);
                db.insert(TABLE_TASK, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllBrand exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static ArrayList<CustomerTasksDataModel> getAllTask(String cusID) {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndex(CST_BRD_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(TASK_CREATED_DATE)));
                data.setDueDate(cursor.getString(cursor.getColumnIndex(DUE_DATE)));
                data.setCst_name(cursor.getString(cursor.getColumnIndex(CST_NAME)));
                data.setCst_MandColumns(cursor.getString(cursor.getColumnIndex(CST_MAND_COLUMNS)));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndex(CST_NAME_ARABIC)));
                data.setCst_Desc_ar(cursor.getString(cursor.getColumnIndex(CST_DESC_AR)));
                tasksDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }
    public static ArrayList<CustomerTasksDataModel> getAllMandatoryTask(String cusID) {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ? AND " + CST_MAND_COLUMNS + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                tasksDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }

    public static ArrayList<CustomerTasksDataModel> getAllTaskHistory(String transactionID) {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
       // String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ?";
        String selectQuery =  "select * from tb_Task T " +
                "inner join tb_Customer_Completed_Task CT ON T.cst_ID =  CT.cst_ID Where CT.transaction_id = ? " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndex(CST_BRD_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(TASK_CREATED_DATE)));
                data.setDueDate(cursor.getString(cursor.getColumnIndex(DUE_DATE)));
                data.setCst_name(cursor.getString(cursor.getColumnIndex(CST_NAME)));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndex(CST_NAME_ARABIC)));
                tasksDataModels.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }

    public static ArrayList<CustomerTasksDataModel> getSingleTask(String cstID) {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cstID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndex(CST_BRD_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(TASK_CREATED_DATE)));
                data.setDueDate(cursor.getString(cursor.getColumnIndex(DUE_DATE)));
                data.setCst_Desc(cursor.getString(cursor.getColumnIndex(CST_DESC)));
                data.setCst_ReferenceImage(cursor.getString(cursor.getColumnIndex(CST_REFERENCE_IMAGE)));
                data.setCst_name(cursor.getString(cursor.getColumnIndex(CST_NAME)));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndex(CST_NAME_ARABIC)));
                tasksDataModels.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }
    public static ArrayList<CustomerTasksDataModel> getAllTaskHistoryKPI() {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ?";
        String selectQuery =  "select * from tb_Task T " +
                "inner join tb_Customer_Completed_Task CT ON T.cst_ID =  CT.cst_ID " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndex(CST_BRD_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(TASK_CREATED_DATE)));
                data.setDueDate(cursor.getString(cursor.getColumnIndex(DUE_DATE)));
                data.setCst_name(cursor.getString(cursor.getColumnIndex(CST_NAME)));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndex(CST_NAME_ARABIC)));
                tasksDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }


    public static ArrayList<CustomerTasksDataModel> getAllTaskHistoryForAhHome() {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();
        // Select All Query
        // String selectQuery = "SELECT * FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ?";
        String selectQuery =  "select * from tb_Task T " +
                "inner join tb_Customer_Completed_Task CT ON T.cst_ID =  CT.cst_ID  " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTasksDataModel data = new CustomerTasksDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCst_ID(cursor.getString(cursor.getColumnIndex(CST_ID)));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndex(CST_CUS_ID)));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndex(CST_BRD_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(TASK_CREATED_DATE)));
                data.setDueDate(cursor.getString(cursor.getColumnIndex(DUE_DATE)));
                data.setCst_name(cursor.getString(cursor.getColumnIndex(CST_NAME)));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndex(CST_NAME_ARABIC)));
                tasksDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }
    public static ArrayList<CustomerTasksDataModel> getAllTaskDetail() {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();

        String selectQuery =
                "SELECT " +
                        " T.id AS task_id, " +
                        " T.cst_ID, " +
                        " T.cst_Name, " +
                        " T.cst_Name_ar, " +
                        " T.cst_cus_ID, " +
                        " T.cst_brd_ID, " +
                        " T.task_CreatedDate, " +
                        " T.DueDate, " +
                        " CASE WHEN CT.cst_ID IS NOT NULL THEN 1 ELSE 0 END AS isCompleted " +
                        "FROM tb_Task T " +
                        "LEFT JOIN tb_Customer_Completed_Task CT " +
                        " ON T.cst_ID = CT.cst_ID";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                CustomerTasksDataModel data = new CustomerTasksDataModel();

                data.setId(cursor.getInt(cursor.getColumnIndexOrThrow("task_id")));
                data.setCst_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_ID")));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_cus_ID")));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_brd_ID")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndexOrThrow("task_CreatedDate")));
                data.setDueDate(cursor.getString(cursor.getColumnIndexOrThrow("DueDate")));
                data.setCst_name(cursor.getString(cursor.getColumnIndexOrThrow("cst_Name")));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndexOrThrow("cst_Name_ar")));

                boolean isCompleted =
                        cursor.getInt(cursor.getColumnIndexOrThrow("isCompleted")) == 1;

                data.setChecked(isCompleted);   // IMPORTANT

                tasksDataModels.add(data);

            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }
    public static ArrayList<CustomerTasksDataModel> getAllTaskDetailByCustomer(String customerId) {

        ArrayList<CustomerTasksDataModel> tasksDataModels = new ArrayList<>();

        String selectQuery =
                "SELECT " +
                        " T.id AS task_id, " +
                        " T.cst_ID, " +
                        " T.cst_Name, " +
                        " T.cst_Name_ar, " +
                        " T.cst_cus_ID, " +
                        " T.cst_brd_ID, " +
                        " T.task_CreatedDate, " +
                        " T.DueDate, " +
                        " CASE WHEN CT.cst_ID IS NOT NULL THEN 1 ELSE 0 END AS isCompleted " +
                        "FROM tb_Task T " +
                        "LEFT JOIN tb_Customer_Completed_Task CT " +
                        " ON T.cst_ID = CT.cst_ID " +
                        "WHERE T.cst_cus_ID = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ customerId });

        if (cursor != null && cursor.moveToFirst()) {
            do {
                CustomerTasksDataModel data = new CustomerTasksDataModel();

                data.setId(cursor.getInt(cursor.getColumnIndexOrThrow("task_id")));
                data.setCst_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_ID")));
                data.setCst_cus_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_cus_ID")));
                data.setCst_brd_ID(cursor.getString(cursor.getColumnIndexOrThrow("cst_brd_ID")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndexOrThrow("task_CreatedDate")));
                data.setDueDate(cursor.getString(cursor.getColumnIndexOrThrow("DueDate")));
                data.setCst_name(cursor.getString(cursor.getColumnIndexOrThrow("cst_Name")));
                data.setCst_name_ar(cursor.getString(cursor.getColumnIndexOrThrow("cst_Name_ar")));

                boolean isCompleted =
                        cursor.getInt(cursor.getColumnIndexOrThrow("isCompleted")) == 1;

                data.setChecked(isCompleted);

                tasksDataModels.add(data);

            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return tasksDataModels;
    }

    @SuppressLint("Range")
    public static int GetTotalTaskCount() {
        int count = 0;

        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_TASK;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static int GetTotalCustomerTaskCount(String cusID) {
        int count = 0;

        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_TASK + " WHERE " + CST_CUS_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static int GetCompletedCustomerTaskCount(String cusID) {
        int count = 0;
        String selectQuery = "SELECT COUNT(*) as count1 FROM tb_Task t INNER JOIN tb_Customer_Completed_Task c ON t.cst_ID = c.cst_ID WHERE t.cst_cus_ID = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = null;
        try {
            cursor = db.rawQuery(selectQuery, new String[]{cusID});
            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(cursor.getColumnIndex("count1"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return count;
    }


}
