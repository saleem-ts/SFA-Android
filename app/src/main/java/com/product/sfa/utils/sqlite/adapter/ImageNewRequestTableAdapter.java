package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ImageNewRequestTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_IMAGE = "tb_Image_New_Request";
    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String REQ_CODE = "Req_Code";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String REQ_TRANS_ID = "req_trans_id";


    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            +  REQ_CODE+ " TEXT,"
            +  CUS_ID+ " TEXT,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + FLAG + " TEXT,"
            + REQ_TRANS_ID + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT"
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
        Loggable.d(TAG, "ImageNewRequestTableAdapter onCreate: ");
        db.execSQL(CREATE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "ImageNewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGE);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_IMAGE);
    }

    public static ArrayList<ImageDataModel> getListOfImage() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));

                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ImageDataModel> getListOfImage1(String reqID, String flag) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        //  String selectQuery = "SELECT * FROM " + TABLE_IMAGE   + " WHERE " + REQ_CODE + " = ?" + FLAG + " = ?";

        String selectQuery = "SELECT * FROM tb_Image_New_Request WHERE Req_Code = ? and flag  = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqID,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static ArrayList<ImageDataModel> getListOfImage2(String reqID, String flag) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        //  String selectQuery = "SELECT * FROM " + TABLE_IMAGE   + " WHERE " + REQ_CODE + " = ?" + FLAG + " = ?";

        String selectQuery = "SELECT * FROM tb_Image_New_Request WHERE Req_Code = ? and flag  = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqID,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void insertAllCaptureImage(ImageDataModel model,String HeaderId) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(CUS_ID,model.getCusId());
            values.put(REQ_CODE,HeaderId);
            values.put(IMAGE_DATA,model.getImage());
            values.put(REQ_TRANS_ID,model.getReqTransID());
            values.put(FLAG,"REQ");
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            db.insert(TABLE_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getAllImgDataNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));

                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void updateUploadStatus(String uploadStatus,String url,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            values.put(IMAGE_URL,url);
            db.update(TABLE_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel>getImgurlData(String reqDeatilId, String Cusid) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + REQ_CODE + " = ? AND " + CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{reqDeatilId,Cusid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static byte[] getSingleImage(String Pkey) {

        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
}
