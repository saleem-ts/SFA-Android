package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductComplaintTempImageModels;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

public class ProductComplaintTempImageTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_IMAGE = "tb_Temp_Image";
    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String IMAGE_DATA = "image_data";


    //Create table query
    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + IMAGE_DATA + " BLOB"
            + ")";

    private static final String CreateTable = "create table tb_Temp_Image (id integer primary key autoincrement," +
            "prd_id text,image_data blob)";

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

    public static void insertAllCaptureImage(ProductComplaintTempImageModels model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();

            values.put(IMAGE_DATA,model.getImage());
            values.put(PRD_ID,model.getPrd_id());
            db.insert(TABLE_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<Bitmap> getListOfBitmapImage(String prdId) {

        ArrayList<Bitmap> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + PRD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                ByteArrayInputStream imageStream = new ByteArrayInputStream(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                imageCaptureList.add(bitmapImage);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static ArrayList<ProductComplaintTempImageModels> getListOfImage(String prdId) {

        ArrayList<ProductComplaintTempImageModels> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE + " WHERE " + PRD_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ProductComplaintTempImageModels models = new ProductComplaintTempImageModels();
                models.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                imageCaptureList.add(models);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static void deleteAllRecord() {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE,null,
                null);

        db.close();

    }

    public static void deleteRecordById(String prdID) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE,PRD_ID + " = ?",
                new String[]{prdID});

        db.close();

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
//    public static ArrayList<ImageDataModel> getListForSurvey(String flag,String transId) {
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

}
