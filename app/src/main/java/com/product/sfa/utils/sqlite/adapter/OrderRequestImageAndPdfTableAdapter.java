package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.tejpratapsingh.pdfcreator.utils.FileManager;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class OrderRequestImageAndPdfTableAdapter {
    private static final String TAG = "ARCollectionHeaderDBAdapter";

    //Table Name
    private static final String TABLE_ORDERREQUEST_IMAGE_HEADER = "tb_OrderRequest_Image";

    //Columns
    private static final String ID = "id";
    private static final String CLR_COLLECTION_NUMBER = "clr_collection_number";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String IMAGE_PO = "image_po";
    private static final String ERROR_UPLOAD_STATUS = "error_upload_status";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CREATED_DATE_TIME = "created_date_time";




    //Create table query
    private static final String CREATE_ORDERREQUEST_IMAGE_TABLE = "CREATE TABLE " + TABLE_ORDERREQUEST_IMAGE_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLR_COLLECTION_NUMBER + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + ERROR_UPLOAD_STATUS + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + IMAGE_PO + " BLOB,"
            + UPLOAD_STATUS + " TEXT"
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

        db.execSQL(CREATE_ORDERREQUEST_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ORDERREQUEST_IMAGE_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ORDERREQUEST_IMAGE_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_ORDERREQUEST_IMAGE_HEADER);
    }


    public static long insertNewCollectionHeader(CollectionHeaderDataModel data,String ordNumber,String transactionId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, ordNumber);
            values.put(TRANSACTION_ID, transactionId);
            byte [] decodedByte3 = Base64.decode(data.getAttachImagePo(),0);
            values.put(IMAGE_PO, decodedByte3);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(ERROR_UPLOAD_STATUS, "N");
            row = db.insert(TABLE_ORDERREQUEST_IMAGE_HEADER, null, values);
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

    public static long insertNewCollectionHeaderDb(SQLiteDatabase dbOuter, CollectionHeaderDataModel data,String ordNumber,String transactionId) {
        final SQLiteDatabase db = dbOuter;
        long row = 0;

            ContentValues values = new ContentValues();
            values.put(CLR_COLLECTION_NUMBER, ordNumber);
            values.put(TRANSACTION_ID, transactionId);
            byte [] decodedByte3 = Base64.decode(data.getAttachImagePo(),0);
            values.put(IMAGE_PO, decodedByte3);
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(UPLOAD_STATUS, "N");
            values.put(ERROR_UPLOAD_STATUS, "N");
            row = db.insert(TABLE_ORDERREQUEST_IMAGE_HEADER, null, values);
            Loggable.d(TAG, "Insert Success : " + row);

        return row;
    }

    public static ArrayList<CollectionHeaderDataModel> getAllListByImageNotUploaded() {

        ArrayList<CollectionHeaderDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ORDERREQUEST_IMAGE_HEADER + " WHERE image_po is not null and " + UPLOAD_STATUS + " = ? and " + ERROR_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionHeaderDataModel data = new CollectionHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_PO)));
                data.setClr_collection_number(cursor.getString(cursor.getColumnIndex(CLR_COLLECTION_NUMBER)));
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
            db.update(TABLE_ORDERREQUEST_IMAGE_HEADER,values,ID + " = "+ id,null);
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
            db.update(TABLE_ORDERREQUEST_IMAGE_HEADER,values,ID + " = "+ id,null);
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
        String selectQuery = "SELECT * FROM " + TABLE_ORDERREQUEST_IMAGE_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";;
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

}
