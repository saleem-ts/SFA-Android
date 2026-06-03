package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductComplaintTempImageModels;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

public class ImageCaptureProductSpecComplaintTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_IMAGE = "tb_Product_Spec_Image";
    //Columns
    private static final String ID = "id";
    private static final String CUST_ID = "cust_id";
    private static final String PHEAD_ID = "phead_id";
    private static final String CHEAD_ID = "chead_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUST_ID + " TEXT NOT NULL,"
            + CHEAD_ID + " TEXT NOT NULL,"
            + PHEAD_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT ,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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
        db.execSQL(CREATE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(ImageDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,model.getImage());
            values.put(CUST_ID,model.getCusId());
            values.put(PHEAD_ID,model.getPheadID());
            values.put(CHEAD_ID,model.getCheadID());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteOneRecord(String headid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE, CHEAD_ID + " = ? ",
                new String[]{headid});

        db.close();

    }

    public static ArrayList<CaptureImageMerchandisingArrayList> getListOfImage(String headid) {

        ArrayList<CaptureImageMerchandisingArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + PHEAD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageMerchandisingArrayList data = new CaptureImageMerchandisingArrayList();
                ByteArrayInputStream imageStream = new ByteArrayInputStream(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                data.setImage(bitmapImage);
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ProductComplaintTempImageModels> getListOfBitmapImage(String headid) {

        ArrayList<ProductComplaintTempImageModels> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + PHEAD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductComplaintTempImageModels data = new ProductComplaintTempImageModels();
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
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
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));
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

    public static ArrayList<ImageDataModel> getList(String Cheadid,String Pheadid) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + CHEAD_ID + " = ? " + "AND " + PHEAD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Cheadid,Pheadid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUST_ID)));

                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

//
//    public static void deleteSurveyRecord(String transId) {
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//
//        db.delete(TABLE_IMAGE, TRANSACTION_ID + " = ? ",
//                new String[]{transId});
//
//        db.close();
//
//    }
//
//        public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {
//
//        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ImageDataModel data = new ImageDataModel();
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                imageCaptureList.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }
//
//        public static void updateUploadStatus(String uploadStatus,String url,int id){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
//            values.put(IMAGE_URL,url);
//            db.update(TABLE_IMAGE,values,ID + " = "+ id,null);
//            db.setTransactionSuccessful();
//
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
//
//    public static ArrayList<ImageDataModel> getListforUploadAll(String flag,String transId) {
//
//        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ImageDataModel data = new ImageDataModel();
//                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                imageCaptureList.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }
//
//    public static ArrayList<ImageDataModel> getListByImageNotUploaded(String flag,String transId) {
//
//        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + IS_IMAGE_UPLOAD_STATUS + " = 0 " + " AND " + TRANSACTION_ID + " = ? ";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{flag,transId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                ImageDataModel data = new ImageDataModel();
//                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
//                data.setFlag(flag);
//                imageCaptureList.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return imageCaptureList;
//    }
//
    public static ArrayList<ImageDataModel> getListOfUrl(String CHeadId,String PHeadId) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? " + "AND " + CHEAD_ID + " = ? "  + "AND " + PHEAD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"Y",CHeadId,PHeadId});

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

}
