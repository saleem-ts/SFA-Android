package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandisingothers.feedback.generalFeedback.CaptureImagefeedbackArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class FeedbackImageTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_FEEDBACK_IMAGE = "tb_Feedback_Image";
    //Columns
    private static final String ID = "id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String NAME = "name";
    private static final String MOBILE = "mobile";
    private static final String REMARKS = "remarks";
    private static final String UNIQUE_ID = "unique_id";
    private static final String TRANSACTION_ID = "transaction_id";

    //Create table query
    private static final String CREATE_FEEDBACK_IMAGE_TABLE = "CREATE TABLE " + TABLE_FEEDBACK_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + IMAGE_DATA + " BLOB,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + NAME + " TEXT,"
            + MOBILE + " TEXT,"
            + REMARKS + " TEXT,"
            + UNIQUE_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT"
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
        Loggable.d(TAG, "CaptureImageTableAdapter onCreate: ");
        db.execSQL(CREATE_FEEDBACK_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACK_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FEEDBACK_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_FEEDBACK_IMAGE);
    }

    public static void insertAllCaptureImage(CaptureImagefeedbackArrayList model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            db.delete(TABLE_FEEDBACK_IMAGE, null, null);

            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,model.getImage());
            values.put(NAME,model.getName());
            values.put(MOBILE,model.getPhone());
            values.put(REMARKS,model.getRemarks());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            db.insert(TABLE_FEEDBACK_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertNewCollectionHeader(CaptureImagefeedbackArrayList data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int row = 0;
        try {
            ContentValues values = new ContentValues();
//            db.delete(TABLE_FEEDBACK_IMAGE,null,null);
            values.put(IMAGE_DATA,data.getImage());
            values.put(NAME,data.getName());
            values.put(MOBILE,data.getPhone());
            values.put(REMARKS,data.getRemarks());
            values.put(UNIQUE_ID,data.getUnique_id());
            values.put(TRANSACTION_ID,data.getTransactionId());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
//            db.insert(TABLE_FEEDBACK_IMAGE, null, values);
            row = (int) db.insert(TABLE_FEEDBACK_IMAGE, null, values);

            Loggable.d(TAG, "Insert Success : " + row);
            //  }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }


    public static ArrayList<CaptureImagefeedbackArrayList> getAllListByImageNotUploaded() {

        ArrayList<CaptureImagefeedbackArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_FEEDBACK_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImagefeedbackArrayList data = new CaptureImagefeedbackArrayList();
                data.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setName(cursor.getString(cursor.getColumnIndex(NAME)));
                data.setPhone(cursor.getString(cursor.getColumnIndex(MOBILE)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setUnique_id(cursor.getString(cursor.getColumnIndex(UNIQUE_ID)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void updateUploadStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_FEEDBACK_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void delete() {
        final SQLiteDatabase db = open();
        db.delete(TABLE_FEEDBACK_IMAGE,null,null);
        db.close();
        //return status;
    }
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_FEEDBACK_IMAGE + " WHERE " + TRANSACTION_ID + " = ?";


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
    public static boolean getGeneralFeedback(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_FEEDBACK_IMAGE + " WHERE " + TRANSACTION_ID + " = ?";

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
}
