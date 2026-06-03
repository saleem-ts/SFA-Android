package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class FeedbackPdfAndImageTableAdapter {

    private static final String TAG = "ARCollectionHeaderDBAdapter";

    //Table Name
    private static final String TABLE_FEEDBACK_PDF_IMG = "tb_Feedback_pdf_img";

    //Columns
    private static final String ID = "id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String ATTACH_IMAGE = "attach_image";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String ATTACH_TYPE = "attach_type";
    private static final String ERROR_UPLOAD_STATUS = "ERROR_UPLOAD_STATUS";
    private static final String MESSAGE = "MESSAGE";


    //Create table query
    private static final String CREATE_FEEDBACK_PDF_IMG_TABLE = "CREATE TABLE " + TABLE_FEEDBACK_PDF_IMG
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLR_COLLECTION_NUMBER + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + ATTACH_IMAGE + " BLOB,"
            + UPLOAD_STATUS + " TEXT,"
            + ATTACH_TYPE + " TEXT,"
            + ERROR_UPLOAD_STATUS + " TEXT,"
            + MESSAGE + " TEXT"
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

        db.execSQL(CREATE_FEEDBACK_PDF_IMG_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FEEDBACK_PDF_IMG);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FEEDBACK_PDF_IMG + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_FEEDBACK_PDF_IMG);
    }


    public static int insertNewCollectionHeader(FeedbackDataModel data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        int row = 0;
        try {
            ContentValues values = new ContentValues();
            byte[] decodedByte = Base64.decode(data.getAttachImage(), 0);
            values.put(ATTACH_IMAGE, decodedByte);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(ERROR_UPLOAD_STATUS, "N");
            values.put(ATTACH_TYPE, data.getType());
            values.put(MESSAGE, data.getIns_message());
            values.put(CLR_COLLECTION_NUMBER, data.getImgUrl());
            row = (int) db.insert(TABLE_FEEDBACK_PDF_IMG, null, values);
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

    public static void updateOrdNumber1(FeedbackDataModel model) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
//        values.put(CLR_COLLECTION_NUMBER, model.getClr_collection_number());
        db.update(TABLE_FEEDBACK_PDF_IMG, values, null, null);

        db.close();
    }



    public static void updateUploadStatus(String uploadStatus, int id) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, uploadStatus);
            db.update(TABLE_FEEDBACK_PDF_IMG, values, ID + " = " + id, null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateErrorUploadStatus(String uploadStatus, int id) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ERROR_UPLOAD_STATUS, uploadStatus);
            db.update(TABLE_FEEDBACK_PDF_IMG, values, ID + " = " + id, null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getOrderNumber() {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_FEEDBACK_PDF_IMG + " WHERE " + UPLOAD_STATUS + " = ?";
        ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                name = cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static byte[] getAttachment(int Pkey) {

        String selectQuery = "SELECT attach_image FROM " + TABLE_FEEDBACK_PDF_IMG + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(ATTACH_IMAGE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static byte[] getAttachmentInvoice(String Pkey) {

        String selectQuery = "SELECT attach_image FROM " + TABLE_FEEDBACK_PDF_IMG + " WHERE " + CLR_COLLECTION_NUMBER + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pkey});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(ATTACH_IMAGE));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static ArrayList<FeedbackDataModel> getAllListByAttachImageNotUploaded() {

        ArrayList<FeedbackDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_FEEDBACK_PDF_IMG + " WHERE " + UPLOAD_STATUS + " = ? and " + ERROR_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FeedbackDataModel data = new FeedbackDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(ATTACH_IMAGE)));
                data.setType(cursor.getString(cursor.getColumnIndex(ATTACH_TYPE)));
                data.setIns_message(cursor.getString(cursor.getColumnIndex(MESSAGE)));
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static void delete() {
        final SQLiteDatabase db = open();
        db.delete(TABLE_FEEDBACK_PDF_IMG,null,null);
        db.close();
        //return status;
    }
}
