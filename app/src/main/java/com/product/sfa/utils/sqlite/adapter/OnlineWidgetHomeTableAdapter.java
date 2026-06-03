package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.newHome.OrderDetailsDataModel;
import com.product.sfa.newHome.TargetWidgetDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class OnlineWidgetHomeTableAdapter {
    private static final String TAG = "OnlineWidgetHomeTableAdapter";

    private static final String ONLINE_WIDGET_HOME_TABLE = "tb_Online_widget_Home";

    private static final String ID = "id";
    private static final String TODAY_TARGET = "TodayTarget";
    private static final String TODAY_ACHIEVED = "TodayAchieved";
    private static final String MORE_VISITS_NEEDED = "MoreVisitsNeeded";

    private static final String MONTH = "Month";
    private static final String WORKING_DAYS = "WorkingDays";
    private static final String WORKED_DAYS = "WorkedDays";
    private static final String TARGET_AMOUNT = "TargetAmount";
    private static final String ACHIEVED_AMOUNT = "AchievedAmount";
    private static final String MONTHLY_GAP_AMOUNT = "MonthlyGapAmount";
    private static final String ACHIEVED_PERCENT = "AchievedPercent";
    private static final String GAP_PERCENT = "GapPercent";
    private static final String ASSET_RTN_COUNT = "AstRtnCount";
    private static final String ASSET_DE_COUNT = "AstDelCount";
    private static final String DISPATCHORDERCOUNT = "DispatchOrderCount";
    private static final String DEL_PENDINGORDERCOUNT = "DelPendingORCount";

    private static final String CREATE_ONLINE_WIDGET_HOME_TABLE = "CREATE TABLE " + ONLINE_WIDGET_HOME_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TODAY_TARGET + " TEXT,"
            + TODAY_ACHIEVED + " TEXT,"
            + MORE_VISITS_NEEDED + " TEXT,"
            + MONTH + " TEXT,"
            + WORKING_DAYS + " TEXT,"
            + WORKED_DAYS + " TEXT,"
            + TARGET_AMOUNT + " TEXT,"
            + ACHIEVED_AMOUNT + " TEXT,"
            + MONTHLY_GAP_AMOUNT + " TEXT,"
            + ACHIEVED_PERCENT + " TEXT,"
            + ASSET_RTN_COUNT + " TEXT,"
            + ASSET_DE_COUNT + " TEXT,"
            + GAP_PERCENT + " TEXT,"
            + DISPATCHORDERCOUNT + " TEXT,"
            + DEL_PENDINGORDERCOUNT + " TEXT"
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

        db.execSQL(CREATE_ONLINE_WIDGET_HOME_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + ONLINE_WIDGET_HOME_TABLE);
        onCreate(db);
    }
    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + ONLINE_WIDGET_HOME_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ ONLINE_WIDGET_HOME_TABLE);
    }
    public static int insertAllTodaysTarget(ArrayList<TargetWidgetDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(TODAY_TARGET, model.get(i).getTodayTarget());
                values.put(TODAY_ACHIEVED, model.get(i).getTodayAchieved());
                values.put(MORE_VISITS_NEEDED, model.get(i).getMoreVisitsNeeded());

                insertNo = (int) db.insert(ONLINE_WIDGET_HOME_TABLE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert todays target exception: " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static ArrayList<TargetWidgetDataModel> getSingleValidTodaysTarget() {

        ArrayList<TargetWidgetDataModel> list = new ArrayList<>();

        String selectQuery =
                "SELECT TodayTarget, TodayAchieved, MoreVisitsNeeded " +
                        "FROM " + ONLINE_WIDGET_HOME_TABLE;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {

            while (!cursor.isAfterLast()) {

                String target = cursor.getString(cursor.getColumnIndex(TODAY_TARGET));
                String achieved = cursor.getString(cursor.getColumnIndex(TODAY_ACHIEVED));
                String visits = cursor.getString(cursor.getColumnIndex(MORE_VISITS_NEEDED));
                if (isValid(target) || isValid(achieved) || isValid(visits)) {

                    TargetWidgetDataModel model = new TargetWidgetDataModel();
                    model.setTodayTarget(target);
                    model.setTodayAchieved(achieved);
                    model.setMoreVisitsNeeded(visits);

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


    public static int insertAllMonthlyTarget(ArrayList<TargetWidgetDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(MONTH, model.get(i).getMonth());
                values.put(WORKING_DAYS, model.get(i).getWorkingDays());
                values.put(WORKED_DAYS, model.get(i).getWorkedDays());
                values.put(TARGET_AMOUNT, model.get(i).getTargetAmount());
                values.put(ACHIEVED_AMOUNT, model.get(i).getAchievedAmount());
                values.put(MONTHLY_GAP_AMOUNT, model.get(i).getMonthlyGapAmount());
                values.put(ACHIEVED_PERCENT, model.get(i).getAchievedPercent());
                values.put(GAP_PERCENT, model.get(i).getGapPercent());

                insertNo = (int) db.insert(ONLINE_WIDGET_HOME_TABLE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert monthly target exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("LongLogTag")
    public static void insertOrUpdateAsset(int actualCount, int totalCount) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Check if there’s already a record with SJ counts
            Cursor cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + ONLINE_WIDGET_HOME_TABLE +
                            " WHERE " + ASSET_RTN_COUNT + " IS NOT NULL OR " + ASSET_DE_COUNT + " IS NOT NULL",
                    null);
            cursor.moveToFirst();
            int count = cursor.getInt(0);
            cursor.close();

            // Delete the old record if exists
            if (count > 0) {
                db.delete(ONLINE_WIDGET_HOME_TABLE, ASSET_RTN_COUNT + " IS NOT NULL OR " + ASSET_DE_COUNT + " IS NOT NULL", null);
                Log.d(TAG, "Old Service Job record deleted");
            }

            // Insert new record
            ContentValues values = new ContentValues();
            values.put(ASSET_RTN_COUNT, String.valueOf(actualCount));
            values.put(ASSET_DE_COUNT, String.valueOf(totalCount));
            db.insert(ONLINE_WIDGET_HOME_TABLE, null, values);

            db.setTransactionSuccessful();
            Log.d(TAG, "Inserted new SJ counts: Actual=" + actualCount + ", Total=" + totalCount);
        } catch (Exception e) {
            Log.e(TAG, "Error inserting/updating SJ counts: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    @SuppressLint("LongLogTag")
    public static int[] getAstCounts() {
        int[] counts = new int[2]; // [0] = actualCount, [1] = totalCount
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT " + ASSET_RTN_COUNT + ", " + ASSET_DE_COUNT +
                            " FROM " + ONLINE_WIDGET_HOME_TABLE +
                            " WHERE " + ASSET_RTN_COUNT + " IS NOT NULL OR " + ASSET_DE_COUNT + " IS NOT NULL " +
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

    @SuppressLint("Range")
    public static ArrayList<TargetWidgetDataModel> getSingleValidMonthlyTarget() {

        ArrayList<TargetWidgetDataModel> list = new ArrayList<>();

        String selectQuery =
                "SELECT Month, WorkingDays, WorkedDays,TargetAmount,AchievedAmount,MonthlyGapAmount,GapPercent " +
                        "FROM " + ONLINE_WIDGET_HOME_TABLE;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {

            while (!cursor.isAfterLast()) {

                String mnth = cursor.getString(cursor.getColumnIndex(MONTH));
                String working_days = cursor.getString(cursor.getColumnIndex(WORKING_DAYS));
                String worked_days = cursor.getString(cursor.getColumnIndex(WORKED_DAYS));
                String target_amount = cursor.getString(cursor.getColumnIndex(TARGET_AMOUNT));
                String achieved_amount = cursor.getString(cursor.getColumnIndex(ACHIEVED_AMOUNT));
                String monthly_gap_amount = cursor.getString(cursor.getColumnIndex(MONTHLY_GAP_AMOUNT));
                String gap_percent = cursor.getString(cursor.getColumnIndex(GAP_PERCENT));
                if (isValid(mnth) || isValid(working_days) || isValid(worked_days)|| isValid(target_amount)|| isValid(achieved_amount)|| isValid(monthly_gap_amount)|| isValid(gap_percent)) {

                    TargetWidgetDataModel model = new TargetWidgetDataModel();
                    model.setMonth(mnth);
                    model.setWorkingDays(working_days);
                    model.setWorkedDays(worked_days);
                    model.setTargetAmount(target_amount);
                    model.setAchievedAmount(achieved_amount);
                    model.setMonthlyGapAmount(monthly_gap_amount);
                    model.setGapPercent(gap_percent);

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
    public static int insertAllOrderDetailsCount(ArrayList<OrderDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(DISPATCHORDERCOUNT, model.get(i).getDispatchOrderCount());
                values.put(DEL_PENDINGORDERCOUNT, model.get(i).getDelPendingORCount());

                insertNo = (int) db.insert(ONLINE_WIDGET_HOME_TABLE, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insert monthly target exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    @SuppressLint("Range")
    public static String GetDispatchOrderCount() {

        String count = "0";

        String selectQuery = "SELECT DispatchOrderCount FROM " + ONLINE_WIDGET_HOME_TABLE;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(DISPATCHORDERCOUNT));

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
    public static String GetDelPendingOrderCount() {

        String count = "0";

        String selectQuery = "SELECT DelPendingORCount FROM " + ONLINE_WIDGET_HOME_TABLE;

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                String value = cursor.getString(cursor.getColumnIndex(DEL_PENDINGORDERCOUNT));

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



}
