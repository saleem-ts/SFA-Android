package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;

import java.util.ArrayList;

public class CompetitorActivitiesTableAdapter {
    private static final String TAG = "logvalue";
    private static final String TABLE_COMPETITOR_ACTIVITIES = "tb_Competitor_Activities";

    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_ID";
    private static final String CUS_ID = "cus_ID";
    private static final String USR_ID = "usr_ID";
    private static final String DPH_ID = "dph_ID";
    private static final String BRAND_ID = "brand_id";
    private static final String BRAND_NAME = "brand_name";
    private static final String BRAND_NAME_ARABIC = "brd_Name_Arabic";

    private static final String COM_ID = "com_ID";
    private static final String COM_NAME = "com_Name";
    private static final String COM_NAME_ARABIC = "com_NameArabic";
    private static final String ACT_ID = "act_ID";
    private static final String ACT_NAME = "act_Name";
    private static final String ACT_NAME_ARABIC = "act_NameArabic";
    private static final String START_DAY = "startDay";
    private static final String END_DAY = "endDay";
    private static final String DESCP = "descp";
    private static final String IMG = "img";
    private static final String SPACE = "space";
    private static final String REMARKS = "remarks";
    private static final String UPLOAD_PATH = "uploadPath";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";





    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + TRANSACTION_ID + " = ?";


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



    private static final String CREATE_ACTIVITES_TABLE = "CREATE TABLE " + TABLE_COMPETITOR_ACTIVITIES
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT NOT NULL,"
            + DPH_ID + " TEXT NOT NULL,"
            + BRAND_ID + " TEXT,"
            + BRAND_NAME + " TEXT,"
            + BRAND_NAME_ARABIC + " TEXT ,"
            + COM_ID + " TEXT,"
            + COM_NAME + " TEXT,"
            + COM_NAME_ARABIC + " TEXT,"
            + ACT_ID + " TEXT,"
            + ACT_NAME + " TEXT,"
            + ACT_NAME_ARABIC + " TEXT ,"
            + START_DAY + " TEXT,"
            + END_DAY + " TEXT,"
            + DESCP + " TEXT,"
            + IMG + " BLOB,"
            + SPACE + " TEXT,"
            + REMARKS + " TEXT ,"
            + UPLOAD_PATH + " TEXT ,"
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

    public static boolean IsCompetActivity(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + TRANSACTION_ID + " = ?";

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

    private static synchronized SQLiteDatabase open() throws SQLException {
        return DBHelper.getWritableDatabase();
    }

    public static void onCreate(SQLiteDatabase db) {
        Log.d(TAG, "onCreate: ");
        db.execSQL(CREATE_ACTIVITES_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COMPETITOR_ACTIVITIES);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForGeneralComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COMPETITOR_ACTIVITIES + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long updatePendingSingleCompetitorActivityData(CompetitorActivitiesDataModel data, long id) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CUS_ID, data.getCusID());
        values.put(USR_ID, data.getUsrID());
        values.put(DPH_ID, data.getDph_ID());
        values.put(COM_ID, data.getCom_ID());
        values.put(COM_NAME, data.getCom_Name());
        values.put(ACT_ID, data.getAct_ID());
        values.put(ACT_NAME, data.getAct_name());
        values.put(START_DAY, data.getStartDay());
        values.put(END_DAY, data.getEndDay());
        values.put(DESCP, data.getDesc());
        //values.put(IMG, data.getImg());
        values.put(SPACE, data.getSpace());
        values.put(REMARKS, data.getRemarks());
        values.put(UPLOAD_PATH, data.getUploadPath());
        values.put(STATUS, "0");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());

        long rowId = db.update(
                TABLE_COMPETITOR_ACTIVITIES,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();

        return rowId;
    }
    public static long insertSingleCompetitorActivityData(CompetitorActivitiesDataModel data) {

        long pKey = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CUS_ID, data.getCusID());
        values.put(TRANSACTION_ID, data.getTransactionID());
        values.put(USR_ID, data.getUsrID());
        values.put(DPH_ID, data.getDph_ID());
        values.put(COM_ID, data.getCom_ID());
        values.put(COM_NAME, data.getCom_Name());
        values.put(COM_NAME_ARABIC, data.getComp_name_arabic());
        values.put(BRAND_ID, data.getBrd_ID());
        values.put(BRAND_NAME, data.getBrd_name());
        values.put(ACT_ID, data.getAct_ID());
        values.put(ACT_NAME, data.getAct_name());
        values.put(ACT_NAME_ARABIC, data.getAct_name_arabic());
        values.put(START_DAY, data.getStartDay());
        values.put(END_DAY, data.getEndDay());
        values.put(DESCP, data.getDesc());
        values.put(SPACE, data.getSpace());
        values.put(REMARKS, data.getRemarks());
        values.put(STATUS, "N");
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        pKey = db.insert(TABLE_COMPETITOR_ACTIVITIES,null,values);
        db.close();

        return pKey;

    }

    public static void updateSingleCompetitorActivityData(CompetitorActivitiesDataModel data,String id) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(COM_ID, data.getCom_ID());
        values.put(COM_NAME, data.getCom_Name());
        values.put(COM_NAME_ARABIC, data.getComp_name_arabic());
        values.put(BRAND_ID, data.getBrd_ID());
        values.put(BRAND_NAME, data.getBrd_name());
        values.put(ACT_ID, data.getAct_ID());
        values.put(ACT_NAME, data.getAct_name());
        values.put(ACT_NAME_ARABIC, data.getAct_name_arabic());
        values.put(START_DAY, data.getStartDay());
        values.put(END_DAY, data.getEndDay());
        values.put(DESCP, data.getDesc());
        values.put(SPACE, data.getSpace());
        values.put(REMARKS, data.getRemarks());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
       //  db.insert(TABLE_COMPETITOR_ACTIVITIES,null,values);
         db.update(TABLE_COMPETITOR_ACTIVITIES,values,ID + " = ?",new String[]{id});
        db.close();



    }


    public static long insertSingleCompetitorActivity(CompetitorActivitiesDataModel data) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CUS_ID, data.getCusID());
        values.put(USR_ID, data.getUsrID());
        values.put(DPH_ID, data.getDph_ID());
        values.put(COM_ID, data.getCom_ID());
        values.put(COM_NAME, data.getCom_Name());
        values.put(ACT_ID, data.getAct_ID());
        values.put(ACT_NAME, data.getAct_name());
        values.put(START_DAY, data.getStartDay());
        values.put(END_DAY, data.getEndDay());
        values.put(DESCP, data.getDesc());
        //values.put(IMG, data.getImg());
        values.put(SPACE, data.getSpace());
        values.put(REMARKS, data.getRemarks());
        values.put(UPLOAD_PATH, data.getUploadPath());
        values.put(STATUS, "N");
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());

        long rowId = db.insert(TABLE_COMPETITOR_ACTIVITIES,null,values);
        db.close();
        return  rowId;
    }

    public static void insertMultipleCompetitorAct(ArrayList<CompetitorActivitiesDataModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(CUS_ID, list.get(i).getCusID());
                values.put(USR_ID, list.get(i).getUsrID());
                values.put(DPH_ID, list.get(i).getDph_ID());
                values.put(COM_ID, list.get(i).getCom_ID());
                values.put(COM_NAME, list.get(i).getCom_Name());
                values.put(ACT_ID, list.get(i).getAct_ID());
                values.put(ACT_NAME, list.get(i).getAct_name());
                values.put(START_DAY, list.get(i).getStartDay());
                values.put(END_DAY, list.get(i).getEndDay());
                values.put(DESCP, list.get(i).getDesc());
                // values.put(IMG, list.get(i).getImg());
                values.put(SPACE, list.get(i).getSpace());
                values.put(REMARKS, list.get(i).getSpace());
                values.put(UPLOAD_PATH, list.get(i).getUploadPath());
                values.put(STATUS, list.get(i).getActStatus());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());


                db.insert(TABLE_COMPETITOR_ACTIVITIES, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleCompAct: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static CompetitorActivitiesDataModel getAllUserData(long Pkey) {
        CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + STATUS + " = ? AND " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N", String.valueOf(Pkey)});

        if (cursor != null) {
            cursor.moveToFirst();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCom_ID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setCom_Name(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setAct_ID(cursor.getString(cursor.getColumnIndex(ACT_ID)));
                data.setAct_name(cursor.getString(cursor.getColumnIndex(ACT_NAME)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(START_DAY)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(END_DAY)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESCP)));
                data.setSpace(cursor.getString(cursor.getColumnIndex(SPACE)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setUploadPath((cursor.getString(cursor.getColumnIndex(UPLOAD_PATH))));
              //  contactList.add(data);
            cursor.close();
        }

        db.close();
        return data;
    }


    public static ArrayList<CompetitorActivitiesDataModel> getAllActivityData(String transactionID) {

        ArrayList<CompetitorActivitiesDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + TRANSACTION_ID + " = ? ORDER BY " + CREATED_DATE + " DESC";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{transactionID});
        if (cursor != null) {

            Loggable.d("getAllActivityData cursor size : "+cursor.getCount());

            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCom_ID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setCom_Name(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setAct_ID(cursor.getString(cursor.getColumnIndex(ACT_ID)));
                data.setAct_name(cursor.getString(cursor.getColumnIndex(ACT_NAME)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(START_DAY)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(END_DAY)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESCP)));
                data.setImg(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setUploadPath((cursor.getString(cursor.getColumnIndex(UPLOAD_PATH))));
                data.setActStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setComp_name_arabic(cursor.getString(cursor.getColumnIndex(COM_NAME_ARABIC)));
                data.setAct_name_arabic(cursor.getString(cursor.getColumnIndex(ACT_NAME_ARABIC)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<CompetitorActivitiesDataModel> getSingleActivityData(String id) {

        ArrayList<CompetitorActivitiesDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
                data.setCom_ID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setCom_Name(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setAct_ID(cursor.getString(cursor.getColumnIndex(ACT_ID)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(START_DAY)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(END_DAY)));
                data.setSpace(cursor.getString(cursor.getColumnIndex(SPACE)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESCP)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setComp_name_arabic(cursor.getString(cursor.getColumnIndex(COM_NAME_ARABIC)));
                data.setAct_name_arabic(cursor.getString(cursor.getColumnIndex(ACT_NAME_ARABIC)));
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

        String countQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }


    public static int updateImageUrl(CompetitorActivitiesDataModel data) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(UPLOAD_PATH, data.getUploadPath());
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_COMPETITOR_ACTIVITIES,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(data.getId())
                }
        );
        db.close();
        return status;
    }

    public static int updateActivityUploadStatus(String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,"Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_COMPETITOR_ACTIVITIES,
                values,
                ID + " = ? ",
                new String[]{id});
        db.close();
        return status;
    }

    public static long insertActivityImage(byte[] image) {
        long status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(IMG, image);
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
//        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//        values.put(MODIFIED_BY, LoginSharedPref.getUserId());
        // updating row
       // status = db.update(TABLE_COMPETITOR_ACTIVITIES, values, ID + " = ? ", new String[]{String.valueOf(id)});
        status = db.insert(TABLE_COMPETITOR_ACTIVITIES,null,values);

        db.close();
        return status;
    }

    public static void deleteOneRecord(String pkey, String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_COMPETITOR_ACTIVITIES,ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{pkey, transId});

        db.close();

    }

    public static ArrayList<CompetitorActivitiesDataModel> getAllNotUploadData() {

        ArrayList<CompetitorActivitiesDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{"N"});
        if (cursor != null) {

            Loggable.d("getAllActivityData cursor size : "+cursor.getCount());

            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCom_ID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setCom_Name(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setAct_ID(cursor.getString(cursor.getColumnIndex(ACT_ID)));
                data.setAct_name(cursor.getString(cursor.getColumnIndex(ACT_NAME)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(START_DAY)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(END_DAY)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESCP)));
                data.setSpace(cursor.getString(cursor.getColumnIndex(SPACE)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setActStatus(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }


    public static boolean CheckIsDataAlreadyInDBorNot(String transactionId) {

        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " WHERE " + TRANSACTION_ID +
                " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor.getCount() <= 0) {
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }

    public static ArrayList<CompetitorActivitiesDataModel> getAllActivityDataForAhHome() {

        ArrayList<CompetitorActivitiesDataModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES + " ORDER BY " + CREATED_DATE + " DESC";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  null);
        if (cursor != null) {

            Loggable.d("getAllActivityData cursor size : "+cursor.getCount());

            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CompetitorActivitiesDataModel data = new CompetitorActivitiesDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrID(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setDph_ID(cursor.getString(cursor.getColumnIndex(DPH_ID)));
                data.setCom_ID(cursor.getString(cursor.getColumnIndex(COM_ID)));
                data.setCom_Name(cursor.getString(cursor.getColumnIndex(COM_NAME)));
                data.setAct_ID(cursor.getString(cursor.getColumnIndex(ACT_ID)));
                data.setAct_name(cursor.getString(cursor.getColumnIndex(ACT_NAME)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(START_DAY)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(END_DAY)));
                data.setDesc(cursor.getString(cursor.getColumnIndex(DESCP)));
                data.setImg(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setUploadPath((cursor.getString(cursor.getColumnIndex(UPLOAD_PATH))));
                data.setActStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setComp_name_arabic(cursor.getString(cursor.getColumnIndex(COM_NAME_ARABIC)));
                data.setAct_name_arabic(cursor.getString(cursor.getColumnIndex(ACT_NAME_ARABIC)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static boolean CheckIsDataAlreadyInDBorNotForAhHome() {

        String selectQuery = "SELECT * FROM " + TABLE_COMPETITOR_ACTIVITIES ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor.getCount() <= 0) {
            cursor.close();
            return false;
        }
        cursor.close();
        return true;
    }
}

