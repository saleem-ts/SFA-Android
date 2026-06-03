package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;

import java.util.ArrayList;

public class CustomerSurveyViewListTableAdapter {
    private static final String TAG = "DBCustomerSurveyAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_SURVEY_LIST = "tb_customer_survey_viewList";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_ID";
    private static final String SRM_ID = "srm_ID";
    private static final String SRM_NAME = "srm_Name";
    private static final String STATUS = "status";
    private static final String TIME = "time";
    private static final String DATE = "date";
    private static final String SURVEYNUMBER = "survey_no";



    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_SURVEY_LIST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + SRM_ID + " TEXT,"
            + SRM_NAME + " TEXT,"
            + STATUS + " TEXT,"
            + TIME + " TEXT,"
            + DATE + " TEXT,"
            + SURVEYNUMBER + " TEXT"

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
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_SURVEY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_SURVEY_LIST);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_SURVEY_LIST);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_SURVEY_LIST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static long insertSurveyViewList(ArrayList<CustomerSurveyDataModel> list) {
        int insertNo = 0;
        final SQLiteDatabase db = open();

        try {
            for (int i = 0; i < list.size(); i++) {

                CustomerSurveyDataModel model = list.get(i);

                // Check if SAME srm_ID and SAME cus_ID exist
                Cursor cursor = db.rawQuery(
                        "SELECT id FROM tb_customer_survey_viewList WHERE srm_ID = ? AND cus_ID = ?",
                        new String[]{
                                model.getSrm_ID(),
                                model.getCus_ID()
                        }
                );

                boolean exists = cursor.moveToFirst();
                cursor.close();

                if (!exists) {
                    ContentValues cv = new ContentValues();
                    cv.put("srm_ID", model.getSrm_ID());
                    cv.put("srm_Name", model.getSrm_Name());
                    cv.put("cus_ID", model.getCus_ID());
                    cv.put("survey_no", model.getSurveynumber());

                    long rowId = db.insert("tb_customer_survey_viewList", null, cv);
                    if (rowId != -1) {
                        insertNo++;
                    }
                }
            }
        } catch (Exception e) {
            Log.e("DB_INSERT", "Insert exception: " + e.getMessage());
        } finally {
            db.close();
        }

        return insertNo;
    }


    public static ArrayList<CustomerSurveyDataModel> getAllSurveyViewList(String cusId) {
        ArrayList<CustomerSurveyDataModel> list = new ArrayList<>();
        String query = "SELECT * FROM tb_customer_survey_viewList Where  cus_ID="+cusId+"";
        final SQLiteDatabase db = open(); // your open() method
        Cursor cursor = db.rawQuery(query, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast())  {
                CustomerSurveyDataModel model = new CustomerSurveyDataModel();

                model.setId(cursor.getString(cursor.getColumnIndex("id")));
                model.setSrm_ID(cursor.getString(cursor.getColumnIndex("srm_ID")));
                model.setSrm_Name(cursor.getString(cursor.getColumnIndex("srm_Name")));
                model.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_ID")));
                model.setStatus(cursor.getString(cursor.getColumnIndex("status")));
                model.setSurveynumber(cursor.getString(cursor.getColumnIndex("survey_no")));
                model.setDate(cursor.getString(cursor.getColumnIndex("date")));

                list.add(model);
                cursor.moveToNext();
            } cursor.close();
        }
        db.close();
        return list;
    }
    public static long insertOrUpdateSurveyList(CustomerSurveyHeaderDataModel model) {
        long result = 0;
        SQLiteDatabase db = open();

        try {
            // 1. Check if record already exists
            Cursor cursor = db.rawQuery(
                    "SELECT id FROM " + TABLE_CUSTOMER_SURVEY_LIST +
                            " WHERE " + CUS_ID + "=? AND " + SRM_ID + "=?",
                    new String[]{model.getCusId(), model.getSrm_ID()}
            );

            boolean exists = cursor.moveToFirst();
            cursor.close();

            ContentValues values = new ContentValues();
            values.put(CUS_ID, model.getCusId());
            values.put(SRM_ID, model.getSrm_ID());
            values.put(SURVEYNUMBER, model.getSurveyNumber());
            values.put(DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(STATUS, "Y"); // Always update status to Y

            if (exists) {
                // 2. UPDATE existing row
                result = db.update(
                        TABLE_CUSTOMER_SURVEY_LIST,
                        values,
                        CUS_ID + "=? AND " + SRM_ID + "=?",
                        new String[]{model.getCusId(), model.getSrm_ID()}
                );
            } else {
                // 3. INSERT new row
                result = db.insert(TABLE_CUSTOMER_SURVEY_LIST, null, values);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            db.close();
        }

        return result;
    }

    public static int getSurveyStatusCount(String cusId) {
        int count = 0;
        SQLiteDatabase db = open();  // your existing open() method

        Cursor cursor = null;
        try {
            cursor = db.rawQuery(
                    "SELECT COUNT(*) FROM " + TABLE_CUSTOMER_SURVEY_LIST +
                            " WHERE status = 'Y' AND cus_ID = ?",
                    new String[]{cusId}
            );

            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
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
