package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.newHome.OrderDetailsDataModel;
import com.product.sfa.newHome.TargetWidgetDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class OfflineHomeWidgetTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    //Table Name
    private static final String TABLE_OFFLINE_HOME_WIDGET = "tb_offline_home_widget";

    //Columns
    private static final String ID = "id";
    private static final String TODAYSDELIVERYCOUNT = "TodaysDeliveryCount";
    private static final String PENDINGDELIVERYCOUNT = "PendingDeliveryCount";
    private static final String SCHEDULEETNCOUNT = "ScheduledReturnCount";
    private static final String TOTALSCHEDULEETNCOUNT = "TotalSchRtnCount";
    private static final String TOTALDELIVERYCOUNT = "TotalDelCount";
    private static final String SJACTUALCOUNT = "servicejob_Actual_count";
    private static final String SJTOTALCOUNT = "sjtotalcount";
    private static final String TOTAL_PLANNED_VISIT = "totplannedvisit";
    private static final String PLANNED_VISITED = "visited";
    private static final String TOT_SURVEY_COUNT = "tot_survey_count";
    private static final String COMPLETED_SURVEY_COUNT = "completed_survey_count";
    private static final String TOT_TASK_COUNT = "tot_task_count";
    private static final String COMPLETED_TASK_COUNT = "completed_task_count";
    private static final String QUOTATION_AMT = "QuotationAmount";
    private static final String QUOTATION_COUNT = "QuotationCount";
    private static final String OUTSTANDING_AMT = "outstanding_amt";
    private static final String OVERDUE_AMT = "over_due_amt";
    private static final String TOT_ASSETS = "tot_assets";
    private static final String ASSETS_TRACKED = "assets_tracked";


    //Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_OFFLINE_HOME_WIDGET
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TODAYSDELIVERYCOUNT + " TEXT,"
            + PENDINGDELIVERYCOUNT + " TEXT,"
            + SCHEDULEETNCOUNT + " TEXT,"
            + TOTALSCHEDULEETNCOUNT + " TEXT,"
            + TOTALDELIVERYCOUNT + " TEXT,"
            + SJACTUALCOUNT + " TEXT,"
            + SJTOTALCOUNT + " TEXT,"
            + TOTAL_PLANNED_VISIT + " TEXT,"
            + PLANNED_VISITED + " TEXT,"
            + TOT_SURVEY_COUNT + " TEXT,"
            + COMPLETED_SURVEY_COUNT + " TEXT,"
            + TOT_TASK_COUNT + " TEXT,"
            + COMPLETED_TASK_COUNT + " TEXT,"
            + QUOTATION_AMT + " TEXT,"
            + QUOTATION_COUNT + " TEXT,"
            + OUTSTANDING_AMT + " TEXT,"
            + OVERDUE_AMT + " TEXT,"
            + TOT_ASSETS + " TEXT,"
            + ASSETS_TRACKED + " TEXT"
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
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OFFLINE_HOME_WIDGET);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OFFLINE_HOME_WIDGET + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_OFFLINE_HOME_WIDGET);
    }
    public static int insertAllPlannedVisit(ArrayList<TargetWidgetDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + PLANNED_VISITED + " IS NOT NULL OR " + TOTAL_PLANNED_VISIT + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET, PLANNED_VISITED + " IS NOT NULL OR " + TOTAL_PLANNED_VISIT + " IS NOT NULL", null);
                Log.d(TAG, "Old Service Job record deleted");
            }

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(PLANNED_VISITED, model.get(i).getVisitedCount());
                values.put(TOTAL_PLANNED_VISIT, model.get(i).getTotalPlannedCount());

                insertNo = (int) db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert planned viist exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static ArrayList<TargetWidgetDataModel> getActualPlannedCount() {

        ArrayList<TargetWidgetDataModel> list = new ArrayList<>();

        String selectQuery =
                "SELECT visited, totplannedvisit " +
                        "FROM " + TABLE_OFFLINE_HOME_WIDGET;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {

            while (!cursor.isAfterLast()) {

                String visited = cursor.getString(cursor.getColumnIndex(PLANNED_VISITED));
                String total = cursor.getString(cursor.getColumnIndex(TOTAL_PLANNED_VISIT));
                if (isValid(total) || isValid(visited)) {

                    TargetWidgetDataModel model = new TargetWidgetDataModel();
                    model.setTotalPlannedCount(total);
                    model.setVisitedCount(visited);

                    list.add(model);

                    break;
                }

                cursor.moveToNext();
            }

            cursor.close();
        }

        db.close();
        return list;
    }

    private static boolean isValid(String v) {
        return v != null && !v.equalsIgnoreCase("NULL") && !v.isEmpty();
    }


    public static void insertOrUpdateServiceJobCounts(int actualCount, int totalCount) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if there’s already a record with SJ counts
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + SJACTUALCOUNT + " IS NOT NULL OR " + SJTOTALCOUNT + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET, SJACTUALCOUNT + " IS NOT NULL OR " + SJTOTALCOUNT + " IS NOT NULL", null);
                Log.d(TAG, "Old Service Job record deleted");
            }

            // Insert new record
            ContentValues values = new ContentValues();
            values.put(SJACTUALCOUNT, String.valueOf(actualCount));
            values.put(SJTOTALCOUNT, String.valueOf(totalCount));
            db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);

            db.setTransactionSuccessful();
            Log.d(TAG, "Inserted new SJ counts: Actual=" + actualCount + ", Total=" + totalCount);
        } catch (Exception e) {
            Log.e(TAG, "Error inserting/updating SJ counts: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    public static int[] getServiceJobCounts() {
        int[] counts = new int[2]; // [0] = actualCount, [1] = totalCount
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT " + SJACTUALCOUNT + ", " + SJTOTALCOUNT +
                            " FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + SJACTUALCOUNT + " IS NOT NULL OR " + SJTOTALCOUNT + " IS NOT NULL " +
                            " ORDER BY id DESC LIMIT 1", null);

            if (cursor != null && cursor.moveToFirst()) {
                String actual = cursor.getString(0);
                String total = cursor.getString(1);

                counts[0] = actual != null ? Integer.parseInt(actual) : 0;
                counts[1] = total != null ? Integer.parseInt(total) : 0;
            }
        } catch (Exception e) {
            Log.e(TAG, "Error retrieving Service Job counts: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return counts;
    }
    public static void insertOrUpdateSurveyAndTaskCounts(int totSurvey, int comSurvey, int totTask, int comTask) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if there’s already a record with SJ counts
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + TOT_SURVEY_COUNT + " IS NOT NULL OR " + COMPLETED_SURVEY_COUNT + " IS NOT NULL OR " + TOT_TASK_COUNT + " IS NOT NULL OR " + COMPLETED_TASK_COUNT + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET, TOT_SURVEY_COUNT + " IS NOT NULL OR " + COMPLETED_SURVEY_COUNT + " IS NOT NULL OR " + TOT_TASK_COUNT+ " IS NOT NULL OR " + COMPLETED_TASK_COUNT+" IS NOT NULL", null);
                Log.d(TAG, "Old survey and task record deleted");
            }

            // Insert new record
            ContentValues values = new ContentValues();
            values.put(TOT_SURVEY_COUNT, String.valueOf(totSurvey));
            values.put(COMPLETED_SURVEY_COUNT, String.valueOf(comSurvey));
            values.put(TOT_TASK_COUNT, String.valueOf(totTask));
            values.put(COMPLETED_TASK_COUNT, String.valueOf(comTask));
            db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(TAG, "Error inserting/updating survey and task counts: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    public static void insertOrUpdateAssetTrackedCounts(int totAssets, int tracked) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if there’s already a record with SJ counts
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + TOT_ASSETS + " IS NOT NULL OR " + ASSETS_TRACKED + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET, TOT_ASSETS + " IS NOT NULL OR " + ASSETS_TRACKED + " IS NOT NULL ", null);
                Log.d(TAG, "Old asset tracked records deleted");
            }

            // Insert new record
            ContentValues values = new ContentValues();
            values.put(TOT_ASSETS, String.valueOf(totAssets));
            values.put(ASSETS_TRACKED, String.valueOf(tracked));

            db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(TAG, "Error inserting/updating asset tracking :  " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    @SuppressLint("Range")
    public static String GetTotalSurveyCount() {

        String count = "0";
        // Select All Query
        String selectQuery = "SELECT tot_survey_count  FROM " + TABLE_OFFLINE_HOME_WIDGET;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(TOT_SURVEY_COUNT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static String GetCompletedSurveyCount() {

        String count = "0";
        // Select All Query
        String selectQuery = "SELECT completed_survey_count  FROM " + TABLE_OFFLINE_HOME_WIDGET;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(COMPLETED_SURVEY_COUNT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }


                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static String GetTotalAssetsCount() {

        String count = "0";
        // Select All Query
        String selectQuery = "SELECT tot_assets  FROM " + TABLE_OFFLINE_HOME_WIDGET;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);



        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(TOT_ASSETS));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static String GetAssetsTrackedCount() {

        String count = "0";
        // Select All Query
        String selectQuery = "SELECT assets_tracked  FROM " + TABLE_OFFLINE_HOME_WIDGET;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(ASSETS_TRACKED));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }


                cursor.moveToNext();
            }
            cursor.close();
        }


        db.close();
        return count;
    }
    public static int insertAllSalesOrder(ArrayList<OrderDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if there’s already a record with SJ counts
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + QUOTATION_AMT + " IS NOT NULL OR " + QUOTATION_COUNT + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET, QUOTATION_AMT + " IS NOT NULL OR " + QUOTATION_COUNT + " IS NOT NULL", null);
                Log.d(TAG, "Old Service Job record deleted");
            }

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(QUOTATION_AMT, model.get(i).getQuotationAmount());
                values.put(QUOTATION_COUNT, model.get(i).getQuotationCount());

                insertNo = (int) db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert planned viist exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllOverdue(ArrayList<TargetWidgetDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

                // Check if there’s already a record with SJ counts
                Cursor cursor = db.rawQuery(
                        "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                                " WHERE " + OUTSTANDING_AMT + " IS NOT NULL OR " + OVERDUE_AMT + " IS NOT NULL",
                        null);
                cursor.moveToFirst();
                int count = cursor.getInt(0);
                cursor.close();

                // Delete the old record if exists
                if (count > 0) {
                    db.delete(TABLE_OFFLINE_HOME_WIDGET, OUTSTANDING_AMT + " IS NOT NULL OR " + OVERDUE_AMT + " IS NOT NULL", null);
                    Log.d(TAG, "Old Service Job record deleted");
                }

                for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(OUTSTANDING_AMT, model.get(i).getOutstanding_amt());
                values.put(OVERDUE_AMT, model.get(i).getOver_due_amt());

                insertNo = (int) db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert over due  exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static String GetQuotationCount() {

        String count = "0";

        String selectQuery = "SELECT QuotationCount FROM " + TABLE_OFFLINE_HOME_WIDGET;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(QUOTATION_COUNT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static String GetSalesOrderQuotationAmount() {

        String count = "0";

        String selectQuery = "SELECT QuotationAmount FROM " + TABLE_OFFLINE_HOME_WIDGET;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(QUOTATION_AMT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static int[] getDeliverycountCounts() {
        int[] counts = new int[5];
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT " + TODAYSDELIVERYCOUNT + ", "
                            + PENDINGDELIVERYCOUNT + ", "
                            + SCHEDULEETNCOUNT + ", "
                            + TOTALSCHEDULEETNCOUNT + ", "
                            + TOTALDELIVERYCOUNT +
                            " FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " ORDER BY id DESC LIMIT 1", null);

            if (cursor != null && cursor.moveToFirst()) {

                counts[0] = cursor.isNull(0) ? 0 : cursor.getInt(0); // TODAYSDELIVERYCOUNT
                counts[1] = cursor.isNull(1) ? 0 : cursor.getInt(1); // PENDINGDELIVERYCOUNT
                counts[2] = cursor.isNull(2) ? 0 : cursor.getInt(2); // SCHEDULEETNCOUNT
                counts[3] = cursor.isNull(3) ? 0 : cursor.getInt(3); // TOTALSCHEDULEETNCOUNT
                counts[4] = cursor.isNull(4) ? 0 : cursor.getInt(4); // TOTALDELIVERYCOUNT
            }
        } catch (Exception e) {
            Log.e(TAG, "Error retrieving Delivery counts: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

            return counts;
        }

    @SuppressLint("Range")
    public static String GetOverDueAmount() {

        String count = "0";

        String selectQuery = "SELECT over_due_amt FROM " + TABLE_OFFLINE_HOME_WIDGET;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(OVERDUE_AMT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }

    @SuppressLint("Range")
    public static String GetOutstandingAmt() {

        String count = "0";

        String selectQuery = "SELECT outstanding_amt FROM " + TABLE_OFFLINE_HOME_WIDGET;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(OUTSTANDING_AMT));

                if (value != null && !value.equalsIgnoreCase("NULL") && !value.equals("0")) {
                    count = value;   // TAKE FIRST NON-NULL NON-ZERO
                    break;           // STOP LOOP
                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count;
    }
    public static void insertOrUpdateDeliveryCounts(int todaysdelivery, int pendingdelivery,
                                                    int schedulecount, int schedulertntotal, int totaldelivery) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {

            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_OFFLINE_HOME_WIDGET +
                            " WHERE " + TODAYSDELIVERYCOUNT + " IS NOT NULL" +
                            " OR " + PENDINGDELIVERYCOUNT + " IS NOT NULL" +
                            " OR " + SCHEDULEETNCOUNT + " IS NOT NULL" +
                            " OR " + TOTALSCHEDULEETNCOUNT + " IS NOT NULL" +
                            " OR " + TOTALDELIVERYCOUNT + " IS NOT NULL",
                    null
            );

            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            if (count > 0) {
                db.delete(TABLE_OFFLINE_HOME_WIDGET,
                        TODAYSDELIVERYCOUNT + " IS NOT NULL" +
                                " OR " + PENDINGDELIVERYCOUNT + " IS NOT NULL" +
                                " OR " + SCHEDULEETNCOUNT + " IS NOT NULL" +
                                " OR " + TOTALSCHEDULEETNCOUNT + " IS NOT NULL" +
                                " OR " + TOTALDELIVERYCOUNT + " IS NOT NULL",
                        null);
            }

            ContentValues values = new ContentValues();
            values.put(TODAYSDELIVERYCOUNT, todaysdelivery);
            values.put(PENDINGDELIVERYCOUNT, pendingdelivery);
            values.put(SCHEDULEETNCOUNT, schedulecount);
            values.put(TOTALSCHEDULEETNCOUNT, schedulertntotal);
            values.put(TOTALDELIVERYCOUNT, totaldelivery);

            db.insert(TABLE_OFFLINE_HOME_WIDGET, null, values);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Log.e(TAG, "Error inserting/updating delivery counts: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
}