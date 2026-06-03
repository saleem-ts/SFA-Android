package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;

import java.util.ArrayList;

public class OrderARInvoiceImageAndPdfTableAdapter {
    private static final String TAG = "ARCollectionHeaderDBAdapter";

    //Table Name
    private static final String TABLE_ORDER_AR_INVOICE_IMAGE = "tb_OrderArInvoice_Image";

    //Columns
    private static final String ID = "id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String ATTACH_IMAGE= "attach_image";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String ATTACH_TYPE = "attach_type";
    private static final String ERROR_UPLOAD_STATUS = "ERROR_UPLOAD_STATUS";




    //Create table query
    private static final String CREATE_ORDER_AR_INVOICE_IMAGE_TABLE = "CREATE TABLE " + TABLE_ORDER_AR_INVOICE_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLR_COLLECTION_NUMBER + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + ATTACH_IMAGE + " BLOB,"
            + UPLOAD_STATUS + " TEXT,"
            + ATTACH_TYPE + " TEXT,"
            + ERROR_UPLOAD_STATUS + " TEXT"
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

        db.execSQL(CREATE_ORDER_AR_INVOICE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDER_AR_INVOICE_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ORDER_AR_INVOICE_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_ORDER_AR_INVOICE_IMAGE);
    }


    public static long insertNewCollectionHeader(CollectionHeaderDataModel data, String ordNumber) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, ordNumber);
            byte [] decodedByte = Base64.decode(data.getOtherAttachImage(),0);
            values.put(ATTACH_IMAGE, decodedByte);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(ERROR_UPLOAD_STATUS, "N");
            values.put(ATTACH_TYPE, data.getAttachType());
            row = db.insert(TABLE_ORDER_AR_INVOICE_IMAGE, null, values);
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

    public static long insertNewCollectionHeaderDb(SQLiteDatabase dbOuter, CollectionHeaderDataModel data, String ordNumber) {
        final SQLiteDatabase db = dbOuter;
        long row = 0;

            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, ordNumber);
            byte [] decodedByte = Base64.decode(data.getOtherAttachImage(),0);
            values.put(ATTACH_IMAGE, decodedByte);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(ERROR_UPLOAD_STATUS, "N");
            values.put(ATTACH_TYPE, data.getAttachType());
            row = db.insert(TABLE_ORDER_AR_INVOICE_IMAGE, null, values);
            Loggable.d(TAG, "Insert Success : " + row);

        return row;
    }

    public static void updateOrdNumber1(CollectionHeaderDataModel model){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLR_COLLECTION_NUMBER, model.getClr_collection_number());
        db.update(TABLE_ORDER_AR_INVOICE_IMAGE, values,null,null);

        db.close();
    }

    public static ArrayList<CollectionHeaderDataModel> getAllListByAttachImageNotUploaded() {

        ArrayList<CollectionHeaderDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ORDER_AR_INVOICE_IMAGE + " WHERE attach_image is not null and " + UPLOAD_STATUS + " = ? and " + ERROR_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(ATTACH_IMAGE)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
                data.setAttachType(cursor.getString(cursor.getColumnIndex(ATTACH_TYPE)));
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
            values.put(UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_ORDER_AR_INVOICE_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateErrorUploadStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ERROR_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_ORDER_AR_INVOICE_IMAGE,values,ID + " = "+ id,null);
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
        String selectQuery = "SELECT * FROM " + TABLE_ORDER_AR_INVOICE_IMAGE + " WHERE " + UPLOAD_STATUS + " = ?";;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{"Y"});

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

        String selectQuery = "SELECT attach_image FROM " + TABLE_ORDER_AR_INVOICE_IMAGE + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte [] img = null;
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

        String selectQuery = "SELECT attach_image FROM " + TABLE_ORDER_AR_INVOICE_IMAGE + " WHERE "  + CLR_COLLECTION_NUMBER + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pkey});
        byte [] img = null;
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
}
