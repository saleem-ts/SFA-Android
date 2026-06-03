package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import com.product.sfa.merchandisingothers.customerActivity.CustomerTaskDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CustomerActivityTableAdapter {
    private static final String TAG = "DBCustomerActivityAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_ACTIVITY = "tb_customer_activity";

    //Columns
    private static final String ID = "id";
    private static final String CAH_ID = "cah_ID";
    private static final String CAH_CODE = "cah_Code";
    private static final String CAH_NAME = "cah_Name";
    private static final String CAH_DESCRIPTION = "cah_Description";
    private static final String CAH_STARTDATE = "cah_StartDate";
    private static final String CAH_ENDDATE = "cah_EndDate";
    private static final String STATUS = "Status";
    private static final String CAD_ID = "cad_ID";
    private static final String CAD_CODE = "cad_Code";
    private static final String CAD_NAME = "cad_Name";
    private static final String CAD_DESCRIPTION = "cad_Description";
    private static final String CAD_DUEDATE = "cad_DueDate";
    private static final String CAD_REFERENCEIMAGE = "cad_ReferenceImage";
    private static final String CAD_SORTORDER = "cad_SortOrder";
    private static final String DETAIL_COUNT = "detail_Count";
    private static final String CAH_CUS_ID = "cah_cus_id";
    private static final String CAD_TYPE = "cad_Type";
    private static final String REMARKS = "remarks";
    private static final String IMAGE_URL = "image_url";
    private static final String MASTERD_FLAG = "masterd_flag";
    private static final String CAH_ARABICNAME = "cah_ArabicName";
    private static final String CAD_ARABICNAME = "cad_ArabicName";
    private static final String CAD_TYPEARABIC = "cad_TypeArabic";



    //Create table query
    private static final String CREATE_CUSTOMER_ACTIVITY = "CREATE TABLE " + TABLE_CUSTOMER_ACTIVITY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CAH_ID + " TEXT,"
            + CAH_CODE + " TEXT,"
            + CAH_NAME + " TEXT,"
            + CAH_DESCRIPTION + " TEXT,"
            + CAH_STARTDATE + " TEXT,"
            + CAH_ENDDATE + " TEXT,"
            + STATUS + " TEXT,"
            + CAD_ID + " TEXT,"
            + CAD_CODE + " TEXT,"
            + CAD_NAME + " TEXT,"
            + CAD_DESCRIPTION + " TEXT,"
            + CAD_DUEDATE + " TEXT,"
            + CAD_REFERENCEIMAGE + " TEXT,"
            + CAD_SORTORDER + " TEXT,"
            + DETAIL_COUNT + " TEXT,"
            + CAH_CUS_ID + " TEXT,"
            + CAD_TYPE + " TEXT,"
            + REMARKS + " TEXT,"
            + IMAGE_URL + " TEXT,"
            + MASTERD_FLAG + " TEXT,"
            + CAH_ARABICNAME + " TEXT,"
            + CAD_ARABICNAME + " TEXT,"
            + CAD_TYPEARABIC + " TEXT"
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
        db.execSQL(CREATE_CUSTOMER_ACTIVITY);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_ACTIVITY);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_ACTIVITY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUSTOMER_ACTIVITY);
    }


//    public static void insertAllCustomerActivity(String[][] response) {
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        try {
//            db.delete(TABLE_CUSTOMER_ACTIVITY, null, null);
//
//            for (String[] strings : response) {
//                    ContentValues values = new ContentValues();
//                    values.put(CAH_ID, strings[0]);
//                    values.put(CAH_CODE, strings[1]);
//                    values.put(CAH_NAME, strings[2]);
//                    values.put(CAH_DESCRIPTION, strings[3]);
//                    values.put(CAH_STARTDATE, strings[4]);
//                    values.put(CAH_ENDDATE, strings[5]);
//                    values.put(STATUS, strings[6]);
//                    values.put(CAD_ID, strings[7]);
//                    values.put(CAD_CODE, strings[8]);
//                    values.put(CAD_NAME, strings[9]);
//                    values.put(CAD_DESCRIPTION, strings[10]);
//                    values.put(CAD_DUEDATE, strings[11]);
//                    values.put(CAD_REFERENCEIMAGE, strings[12]);
//                    values.put(CAD_SORTORDER, strings[13]);
//                    values.put(DETAIL_COUNT, strings[14]);
//                    values.put(CAH_CUS_ID, strings[15]);
//                    values.put(CAD_TYPE, strings[16]);
//                    db.insert(TABLE_CUSTOMER_ACTIVITY, null, values);
//
//            }
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static void insertAllCustomerActivity(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values1 = new ContentValues();
            values1.put(MASTERD_FLAG, "N");
            db.update(TABLE_CUSTOMER_ACTIVITY, values1, null, null);


            for (String[] strings : response) {
                long tskDetailId = IsIdExits(strings[0], strings[7], strings[15], db);
                if (tskDetailId == 0) {
                    ContentValues values = new ContentValues();
                    values.put(CAH_ID, strings[0]);
                    values.put(CAH_CODE, strings[1]);
                    values.put(CAH_NAME, strings[2]);
                    values.put(CAH_DESCRIPTION, strings[3]);
                    values.put(CAH_STARTDATE, strings[4]);
                    values.put(CAH_ENDDATE, strings[5]);
                    values.put(STATUS, strings[6]);
                    values.put(CAD_ID, strings[7]);
                    values.put(CAD_CODE, strings[8]);
                    values.put(CAD_NAME, strings[9]);
                    values.put(CAD_DESCRIPTION, strings[10]);
                    values.put(CAD_DUEDATE, strings[11]);
                    values.put(CAD_REFERENCEIMAGE, strings[12]);
                    values.put(CAD_SORTORDER, strings[13]);
                    values.put(DETAIL_COUNT, strings[14]);
                    values.put(CAH_CUS_ID, strings[15]);
                    values.put(CAD_TYPE, strings[16]);
                    values.put(IMAGE_URL, strings[17]);
                    values.put(REMARKS, strings[18]);
                    values.put(MASTERD_FLAG, "Y");
                    values.put(CAH_ARABICNAME, strings[19]);
                    values.put(CAD_ARABICNAME, strings[20]);
                    values.put(CAD_TYPEARABIC, strings[21]);
                    db.insert(TABLE_CUSTOMER_ACTIVITY, null, values);

                    saveDoneResponse(strings,db);
                } else {
                    ContentValues values2 = new ContentValues();
                    values2.put(MASTERD_FLAG, "Y");
                    db.update(TABLE_CUSTOMER_ACTIVITY, values2, CAH_ID + " = ? AND " + CAD_ID + " = ? AND " + CAH_CUS_ID + " = ?", new String[]{strings[0], strings[7], strings[15]});
                }
            }
            db.delete(TABLE_CUSTOMER_ACTIVITY, MASTERD_FLAG + " = ?", new String[]{"N"});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void saveDoneResponse(String[] strings, SQLiteDatabase db) {

        if (strings[18] != null) {
            if (strings[18].length() > 0) {
                ContentValues detailsValues = new ContentValues();
                detailsValues.put("header_ID", strings[0]);
                detailsValues.put("cad_ID", strings[7]);
                detailsValues.put("remarks", strings[18]);
                detailsValues.put("upload_status", "Y");
                detailsValues.put("cus_id", strings[15]);
                db.insert("tb_cusActivity_detail", null, detailsValues);
                if (strings[17] != null) {
                    if (strings[17].length() > 0) {
                        List<String> img = Arrays.asList(strings[17].split("\\s*,\\s*"));
                        for (int i = 0; i < img.size() ; i++) {
//                            Picasso.get().load(img.get(i)).into(getTarget(img.get(i),strings,db));
                            ContentValues imageValues = new ContentValues();
                            imageValues.put("task_detail_id",strings[7]);
                            imageValues.put("cus_id",strings[15]);
                            imageValues.put("image_url",img.get(i));
                            imageValues.put("is_image_upload_status","Y");
                            db.insert("tb_Image_cusActivity", null, imageValues);

                        }
                    }
                }
            }else{
                if (strings[17] != null) {
                    if (strings[17].length() > 0) {
                        List<String> img = Arrays.asList(strings[17].split("\\s*,\\s*"));
                        for (int i = 0; i < img.size() ; i++) {
//                            Picasso.get().load(img.get(i)).into(getTarget(img.get(i),strings,db));
                            ContentValues imageValues = new ContentValues();
                            imageValues.put("task_detail_id",strings[7]);
                            imageValues.put("cus_id",strings[15]);
                            imageValues.put("image_url",img.get(i));
                            imageValues.put("is_image_upload_status","Y");
                            db.insert("tb_Image_cusActivity", null, imageValues);
                        }


                    }
                }
            }
        }else {
            if (strings[17] != null) {
                if (strings[17].length() > 0) {
                    List<String> img = Arrays.asList(strings[17].split("\\s*,\\s*"));
                    for (int i = 0; i < img.size() ; i++) {
//                        Picasso.get().load(img.get(i)).into(getTarget(img.get(i),strings,db));
                        ContentValues imageValues = new ContentValues();
                        imageValues.put("task_detail_id",strings[7]);
                        imageValues.put("cus_id",strings[15]);
                        imageValues.put("image_url",img.get(i));
                        imageValues.put("is_image_upload_status","Y");
                        db.insert("tb_Image_cusActivity", null, imageValues);
                    }


                }
            }
        }
    }

    private static Target getTarget(String url, String[] strings, SQLiteDatabase db) {
        Target target = new Target() {
            @Override
            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {

                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();

                ContentValues values = new ContentValues();
                values.put("task_detail_id",strings[7]);
                values.put("cus_id",strings[15]);
                values.put("image_data",byteArray);
                values.put("image_url",url);
                values.put("is_image_upload_status","Y");
                db.insert("tb_Image_cusActivity", null, values);
            }

            @Override
            public void onBitmapFailed(Exception e, Drawable errorDrawable) {
                String ex = e.getLocalizedMessage();
            }

            @Override
            public void onPrepareLoad(Drawable placeHolderDrawable) {
                String  y = "0";
            }
        };
        return  target;
    }


    public static long IsIdExits(String tskId, String tskDetailId, String cusId, SQLiteDatabase db) {

        long isIdExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ACTIVITY + " WHERE " + CAH_ID + " = ? AND " + CAD_ID + " = ? AND " + CAH_CUS_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tskId, tskDetailId, cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isIdExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isIdExits;
    }

    public static ArrayList<CustomerTaskDataModel> getCusActivityHeaderData(String customerId) {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT DISTINCT " + CAH_ID + "," + CAH_CODE + "," + CAH_CUS_ID + "," + CAH_NAME + "," + CAH_ARABICNAME + "," + DETAIL_COUNT + "," +
                STATUS + "," + CAH_STARTDATE + "," + CAH_ENDDATE + "," + CAH_DESCRIPTION + " FROM "
                + TABLE_CUSTOMER_ACTIVITY + " WHERE " + CAH_CUS_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setTaskId(cursor.getString(cursor.getColumnIndex(CAH_ID)));
                list.setTaskCode(cursor.getString(cursor.getColumnIndex(CAH_CODE)));
                list.setTaskName(cursor.getString(cursor.getColumnIndex(CAH_NAME)));
                list.setTaskNameArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICNAME)));
                list.setCheckpointCount(cursor.getString(cursor.getColumnIndex(DETAIL_COUNT)));
                list.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setStartDate(cursor.getString(cursor.getColumnIndex(CAH_STARTDATE)));
                list.setEndDate(cursor.getString(cursor.getColumnIndex(CAH_ENDDATE)));
                list.setTaskDesc(cursor.getString(cursor.getColumnIndex(CAH_DESCRIPTION)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CAH_CUS_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerTaskDataModel> getCusActivityHeaderDetailData(String customerId, String cahId) {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT DISTINCT " + CAH_CUS_ID + "," + CAD_DUEDATE + "," +
                STATUS + "," + CAH_ID + "," + CAD_ID + "," + CAH_NAME + "," +  CAH_ARABICNAME + "," + CAH_CODE + "," + CAH_DESCRIPTION + "," + DETAIL_COUNT + "," + CAH_STARTDATE + "," + CAH_ENDDATE + "," + CAD_NAME + "," +  CAD_ARABICNAME + "," + CAD_CODE + "," + CAD_TYPE + "," +  CAD_TYPEARABIC + "," + CAD_DESCRIPTION + " FROM "
                + TABLE_CUSTOMER_ACTIVITY + " WHERE " + CAH_CUS_ID + " = ? AND " + CAH_ID + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId, cahId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setTaskId(cursor.getString(cursor.getColumnIndex(CAH_ID)));
                list.setTaskDetailId(cursor.getString(cursor.getColumnIndex(CAD_ID)));
                list.setDueDate(cursor.getString(cursor.getColumnIndex(CAD_DUEDATE)));
                list.setCheckpointCount(cursor.getString(cursor.getColumnIndex(DETAIL_COUNT)));
                list.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setTaskDetailDesc(cursor.getString(cursor.getColumnIndex(CAD_DESCRIPTION)));
                list.setTaskDetailName(cursor.getString(cursor.getColumnIndex(CAD_NAME)));
                list.setTaskDetailNameArabic(cursor.getString(cursor.getColumnIndex(CAD_ARABICNAME)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CAH_CUS_ID)));
                list.setTaskType(cursor.getString(cursor.getColumnIndex(CAD_TYPE)));
                list.setTaskTypeArabic(cursor.getString(cursor.getColumnIndex(CAD_TYPEARABIC)));
                list.setStartDate(cursor.getString(cursor.getColumnIndex(CAH_STARTDATE)));
                list.setEndDate(cursor.getString(cursor.getColumnIndex(CAH_ENDDATE)));
                list.setTaskName(cursor.getString(cursor.getColumnIndex(CAH_NAME)));
                list.setTaskNameArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICNAME)));
                list.setTaskDesc(cursor.getString(cursor.getColumnIndex(CAH_DESCRIPTION)));
                list.setTaskCode(cursor.getString(cursor.getColumnIndex(CAH_CODE)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getCusActivityImage(String tskId, String detailId) {
        String url = "";

        // Select All Query
        String selectQuery = "SELECT DISTINCT " + CAD_REFERENCEIMAGE + " FROM "
                + TABLE_CUSTOMER_ACTIVITY + " WHERE " + CAH_ID + " = ? AND " + CAD_ID + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tskId, detailId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                url = cursor.getString(cursor.getColumnIndex(CAD_REFERENCEIMAGE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return url;
    }
    public static int getcusActivtyCount(){
        int count = 0;

        String sumQuery = "select count(Distinct cah_ID) TOTAL from  tb_customer_activity";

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
    public static ArrayList<CustomerTaskDataModel> getCusActivityHeaderDataKPI() {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT DISTINCT " + CAH_ID + "," + CAH_CODE + "," + CAH_CUS_ID + "," + CAH_NAME + "," + CAH_ARABICNAME + "," + DETAIL_COUNT + "," +
                STATUS + "," + CAH_STARTDATE + "," + CAH_ENDDATE + "," + CAH_DESCRIPTION + " FROM "
                + TABLE_CUSTOMER_ACTIVITY;
//        String selectQuery = "select Distinct ca.cah_ID,ca.cah_Code,ca.cah_cus_id,ca.cah_Name,ca.cah_ArabicName,ca.detail_Count,ca.cah_ArabicDesc,ca.Status,ca.cah_StartDate,ca.cah_EndDate,ca.cah_Description,cd.transaction_id from tb_customer_activity ca "+
//                              "inner join tb_cusActivity_detail cd on cd.header_ID = ca.cah_ID";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setTaskId(cursor.getString(cursor.getColumnIndex(CAH_ID)));
                list.setTaskCode(cursor.getString(cursor.getColumnIndex(CAH_CODE)));
                list.setTaskName(cursor.getString(cursor.getColumnIndex(CAH_NAME)));
                list.setTaskNameArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICNAME)));
                list.setCheckpointCount(cursor.getString(cursor.getColumnIndex(DETAIL_COUNT)));
                list.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setStartDate(cursor.getString(cursor.getColumnIndex(CAH_STARTDATE)));
                list.setEndDate(cursor.getString(cursor.getColumnIndex(CAH_ENDDATE)));
                list.setTaskDesc(cursor.getString(cursor.getColumnIndex(CAH_DESCRIPTION)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CAH_CUS_ID)));
//                list.setTaskDescArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICDESC)));
                list.setTaskDescArabic(cursor.getString(cursor.getColumnIndex(CAH_CUS_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }




    public static ArrayList<CustomerTaskDataModel> getCusActivityHeaderDetailDataForAhHome( String cahId) {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT DISTINCT "  + CAD_DUEDATE + "," +
                STATUS + "," + CAH_ID + "," + CAD_ID + "," + CAH_NAME + "," +  CAH_ARABICNAME + "," + CAH_CODE + "," + CAH_DESCRIPTION + "," + DETAIL_COUNT + "," + CAH_STARTDATE + "," + CAH_ENDDATE + "," + CAD_NAME + "," +  CAD_ARABICNAME + "," + CAD_CODE + "," + CAD_TYPE + "," +  CAD_TYPEARABIC + "," + CAD_DESCRIPTION + " FROM "
                + TABLE_CUSTOMER_ACTIVITY + " WHERE "  + CAH_ID + "= ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{ cahId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setTaskId(cursor.getString(cursor.getColumnIndex(CAH_ID)));
                list.setTaskDetailId(cursor.getString(cursor.getColumnIndex(CAD_ID)));
                list.setDueDate(cursor.getString(cursor.getColumnIndex(CAD_DUEDATE)));
                list.setCheckpointCount(cursor.getString(cursor.getColumnIndex(DETAIL_COUNT)));
                list.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setTaskDetailDesc(cursor.getString(cursor.getColumnIndex(CAD_DESCRIPTION)));
                list.setTaskDetailName(cursor.getString(cursor.getColumnIndex(CAD_NAME)));
                list.setTaskDetailNameArabic(cursor.getString(cursor.getColumnIndex(CAD_ARABICNAME)));
                list.setTaskType(cursor.getString(cursor.getColumnIndex(CAD_TYPE)));
                list.setTaskTypeArabic(cursor.getString(cursor.getColumnIndex(CAD_TYPEARABIC)));
                list.setStartDate(cursor.getString(cursor.getColumnIndex(CAH_STARTDATE)));
                list.setEndDate(cursor.getString(cursor.getColumnIndex(CAH_ENDDATE)));
                list.setTaskName(cursor.getString(cursor.getColumnIndex(CAH_NAME)));
                list.setTaskNameArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICNAME)));
                list.setTaskDesc(cursor.getString(cursor.getColumnIndex(CAH_DESCRIPTION)));
                list.setTaskCode(cursor.getString(cursor.getColumnIndex(CAH_CODE)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerTaskDataModel> getCusActivityHeaderDataForAhHome() {
        ArrayList<CustomerTaskDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT DISTINCT " + CAH_ID + "," + CAH_CODE + "," + CAH_CUS_ID + "," + CAH_NAME + "," + CAH_ARABICNAME + "," + DETAIL_COUNT + "," +
                STATUS + "," + CAH_STARTDATE + "," + CAH_ENDDATE + "," + CAH_DESCRIPTION + " FROM "
                + TABLE_CUSTOMER_ACTIVITY ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerTaskDataModel list = new CustomerTaskDataModel();
                list.setTaskId(cursor.getString(cursor.getColumnIndex(CAH_ID)));
                list.setTaskCode(cursor.getString(cursor.getColumnIndex(CAH_CODE)));
                list.setTaskName(cursor.getString(cursor.getColumnIndex(CAH_NAME)));
                list.setTaskNameArabic(cursor.getString(cursor.getColumnIndex(CAH_ARABICNAME)));
                list.setCheckpointCount(cursor.getString(cursor.getColumnIndex(DETAIL_COUNT)));
                list.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                list.setStartDate(cursor.getString(cursor.getColumnIndex(CAH_STARTDATE)));
                list.setEndDate(cursor.getString(cursor.getColumnIndex(CAH_ENDDATE)));
                list.setTaskDesc(cursor.getString(cursor.getColumnIndex(CAH_DESCRIPTION)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CAH_CUS_ID)));

                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getTaskId(String cusId) {

        String TaskId = "";

        String selectQuery = "SELECT cah_ID FROM " + TABLE_CUSTOMER_ACTIVITY + " WHERE " + CAH_CUS_ID +" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TaskId = cursor.getString(cursor.getColumnIndex("cah_ID"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return TaskId;
    }

}
