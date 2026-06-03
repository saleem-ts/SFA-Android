package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class CollectionHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COLLECTION_HEADER = "tb_Collection_Header";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String CLR_ID = "clr_id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String CLR_OTY_ID = "clr_oty_id";
    private static final String CLR_ROOM_NO = "clr_room_no";
    private static final String ORD_COLL_REMARKS = "ord_coll_remarks";
    private static final String CREATED_DATE_FROM_WEB = "created_date_from_web";
    private static final String CREATED_TIME_FROM_WEB = "created_time_from_web";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String ISUPDATED = "is_update";
    private static final String ORDER_ID = "order_id";


    //Create table query
    private static final String CREATE_COLLECTION_HEADER_TABLE = "CREATE TABLE " + TABLE_COLLECTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + CLR_ID + " TEXT,"
            + CLR_COLLECTION_NUMBER + " TEXT,"
            + CLR_OTY_ID + " TEXT,"
            + CLR_ROOM_NO + " TEXT,"
            + ORDER_ID + " TEXT,"
            + ORD_COLL_REMARKS + " TEXT,"
            + CREATED_DATE_FROM_WEB + " TEXT,"
            + CREATED_TIME_FROM_WEB + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + ISUPDATED + " TEXT,"
            + STATUS + " TEXT"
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

        db.execSQL(CREATE_COLLECTION_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COLLECTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COLLECTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_COLLECTION_HEADER);
    }

    public static void insertAllCollectionHeader(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(CLR_ID, strings[1]);
                values.put(CLR_COLLECTION_NUMBER, strings[2]);
                values.put(CLR_OTY_ID, strings[5]);
                values.put(CLR_ROOM_NO, strings[6]);
                values.put(ORD_COLL_REMARKS, strings[7]);
                values.put(CREATED_DATE_FROM_WEB, strings[2]);
                values.put(CREATED_TIME_FROM_WEB, strings[3]);
                values.put(ORDER_ID, strings[0]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(ISUPDATED, "N");
                String clrId = getSingleCollectionHeaderData(strings[1],db);
                if (clrId.equals("0")) {
                    db.insert(TABLE_COLLECTION_HEADER, null, values);
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CollectionHeaderDataModel> getAllCollectionHeaderData(String cusId) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ?" +
                " AND " + ISUPDATED + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId, "N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(CLR_OTY_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(CLR_OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(CLR_ROOM_NO)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE_FROM_WEB)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(CREATED_TIME_FROM_WEB)));
                data.setOrd_coll_remarks(cursor.getString(cursor.getColumnIndex(ORD_COLL_REMARKS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int updateIsUpdateStatus(String clrId,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(ISUPDATED,status);
        updated = db.update(TABLE_COLLECTION_HEADER, contentValues, CLR_ID + " = ?",
                new String[]{clrId});
//        db.delete(TABLE_COLLECTION_HEADER,ID + " = ? ",new String[]{});
        db.close();
        return updated;
    }

    public static String getSingleCollectionHeaderData(String clrid,SQLiteDatabase db) {

        String id = "0";
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_HEADER + " WHERE " + CLR_ID + " = ?";

      //  final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {


                id = cursor.getString(cursor.getColumnIndex(CLR_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

      //  db.close();
        return id;
    }

//    public static String getHeaderID(String clrid) {
//
//        String collectionNumber = "";
//        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_HEADER + " WHERE " + CLR_ID + " = ?";
//        final SQLiteDatabase db = open();
//
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrid});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//
//                collectionNumber = cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//          db.close();
//        return collectionNumber;
//    }
    public static ArrayList<CollectionHeaderDataModel> getPendingCollectionHeaderData(String cusId,String isUpdated) {

        ArrayList<CollectionHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_HEADER + " WHERE " + CUS_ID + " = ?" +
                " AND " + ISUPDATED + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId,isUpdated});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(CLR_OTY_ID)));
                data.setClr_id(cursor.getString(cursor.getColumnIndex(CLR_ID)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setOrd_room_no(cursor.getString(cursor.getColumnIndex(CLR_ROOM_NO)));
                data.setCollection_date(cursor.getString(cursor.getColumnIndex(CREATED_DATE_FROM_WEB)));
                data.setCollection_time(cursor.getString(cursor.getColumnIndex(CREATED_TIME_FROM_WEB)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
