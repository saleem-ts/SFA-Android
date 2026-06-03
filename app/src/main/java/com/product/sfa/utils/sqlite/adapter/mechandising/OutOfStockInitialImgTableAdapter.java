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
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class OutOfStockInitialImgTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_OUT_STOCK_INTIAL_IMAGE = "tb_out_stock_initial_image";
    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String FLAG = "flag";
    private static final String BRAND_NAME = "brand_name";
    private static final String CUS_ID = "cus_id";
    private static final String LOCATION = "location";
    private static final String INL_ID = "inl_id";
    private static final String BRAND_ID = "brand_id";
    private static final String REMARK = "remark";
    private static final String BRD_HEADER_ID = "brd_header_id";
    private static final String IMG_URL_STATUS = "img_url_status";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String IS_IMAGE_CAPTURED = "is_image_captured";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_OUT_OF_STOCK_INITIAL_IMAGE = "CREATE TABLE " + TABLE_OUT_STOCK_INTIAL_IMAGE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT ,"
            + FLAG + " TEXT NOT NULL,"
            + BRAND_NAME + " TEXT NOT NULL,"
            + LOCATION + " TEXT NOT NULL,"
            + INL_ID + " TEXT NOT NULL,"
            + BRAND_ID + " TEXT NOT NULL,"
            + REMARK + " TEXT,"
            + BRD_HEADER_ID + " TEXT,"
            + IMG_URL_STATUS + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + IS_IMAGE_CAPTURED + " TEXT,"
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
        db.execSQL(CREATE_OUT_OF_STOCK_INITIAL_IMAGE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUT_STOCK_INTIAL_IMAGE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OUT_STOCK_INTIAL_IMAGE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(ImageDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            Log.d("tra",model.getTransactionId());
            values.put(TRANSACTION_ID,model.getTransactionId());
            values.put(CUS_ID,model.getCusId());
            values.put(IMAGE_DATA,model.getImage());
            values.put(FLAG,model.getFlag());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(IS_IMAGE_CAPTURED,"Y");
            values.put(BRAND_NAME,model.getBrandName());
            values.put(LOCATION,model.getLocation());
            values.put(INL_ID,model.getInlId());
            values.put(BRAND_ID,model.getBrandId());
            values.put(REMARK,model.getRemark());
            values.put(BRD_HEADER_ID,model.getBrdHeaderId());
            values.put(IMG_URL_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_OUT_STOCK_INTIAL_IMAGE, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getListOfImage(String imageCaptureFlag, String transID,String brandName,String cusId,String location) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_STOCK_INTIAL_IMAGE + " WHERE " + FLAG + " = ? " + " AND " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? AND "  + LOCATION  + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag,transID,brandName,cusId,location});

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

    public static ArrayList<ImageDataModel> getSize( String transID,String brandName,String cusId,String location) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_STOCK_INTIAL_IMAGE + " WHERE " + TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ? AND "  + LOCATION  + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID,brandName,cusId,location});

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


    public static void deleteOneRecord(String flag, String transId,String accessPoint,String brandName) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_OUT_STOCK_INTIAL_IMAGE,FLAG + " = ? " + "AND " + TRANSACTION_ID + " = ? AND " + LOCATION + " = ? AND " + BRAND_NAME + " = ? ",
                new String[]{flag, transId,accessPoint,brandName});

        db.close();

    }

    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_STOCK_INTIAL_IMAGE + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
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
            db.update(TABLE_OUT_STOCK_INTIAL_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateImageUrl(String uploadStatus,String url,long id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            values.put(IMAGE_URL,url);
            db.update(TABLE_OUT_STOCK_INTIAL_IMAGE,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getAllImageData(String brdId,String transactionId) {

        ArrayList<ImageDataModel> imgList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "Select A.inl_ID , A.initialRemarks,  B.finalRemarks , A.initialImages , B.FinalImages from " +
//                "( select distinct inl_id ,remark initialRemarks  , (select group_concat(image_url , ',') from tb_out_stock_initial_image Y where Y.inl_ID = X.inl_id and Y.transaction_id = X.transaction_id and flag = 'InitialImg' ) as initialImages " +
//                "from tb_out_stock_initial_image X where brand_id = "+ brdId +" and transaction_id = "+ transactionId +" and flag = 'InitialImg' and is_image_upload_status = 'Y' ) A ," +
//                "( select distinct inl_id  ,remark finalRemarks ," +
//                " (select group_concat(image_url , ',') from tb_out_stock_initial_image Y where Y.inl_ID = X.inl_id  and Y.transaction_id = X.transaction_id  and flag = 'FinalImg' ) as FinalImages " +
//                "from tb_out_stock_initial_image X where brand_id = "+ brdId +" and transaction_id = "+ transactionId +" and flag = 'FinalImg') B where A.inl_ID = B.inl_ID";
//-- LEFT JOIN: Get all initial entries (even if final missing)\n"
//        String selectQuery = "SELECT \n" +
//                "    COALESCE(A.inl_id, B.inl_id) AS inl_ID,\n" +
//                "    A.initialRemarks,\n" +
//                "    B.finalRemarks,\n" +
//                "    A.initialImages,\n" +
//                "    B.finalImages \n" +
//                "FROM \n" +
//                "(SELECT \n" +
//                "        inl_id, \n" +
//                "        GROUP_CONCAT(remark, ' | ') AS initialRemarks,\n" +
//                "        GROUP_CONCAT(image_url, ',') AS initialImages \n" +
//                "    FROM tb_out_stock_initial_image \n" +
//                "    WHERE \n" +
//                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
//                " AND flag = 'InitialImg' AND is_image_upload_status = 'Y'\n" +
//                "    GROUP BY inl_id\n" +
//                ") A \n" +
//                "LEFT JOIN \n" +
//                "(SELECT \n" +
//                "        inl_id, \n" +
//                "        GROUP_CONCAT(remark, ' | ') AS finalRemarks,\n" +
//                "        GROUP_CONCAT(image_url, ',') AS finalImages \n" +
//                "    FROM tb_out_stock_initial_image \n" +
//                "    WHERE \n" +
//                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
//                " AND flag = 'FinalImg'\n" +
//                "    GROUP BY inl_id\n" +
//                ") B \n" +
//                "ON A.inl_id = B.inl_id \n" +
//
//                "UNION ALL\n" +
//
//                "SELECT \n" +
//                "    COALESCE(A.inl_id, B.inl_id) AS inl_ID,\n" +
//                "    A.initialRemarks,\n" +
//                "    B.finalRemarks,\n" +
//                "    A.initialImages,\n" +
//                "    B.finalImages \n" +
//                "FROM \n" +
//                "(SELECT \n" +
//                "        inl_id, \n" +
//                "        GROUP_CONCAT(remark, ' | ') AS finalRemarks,\n" +
//                "        GROUP_CONCAT(image_url, ',') AS finalImages \n" +
//                "    FROM tb_out_stock_initial_image \n" +
//                "    WHERE \n" +
//                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
//                " AND flag = 'FinalImg'\n" +
//                "    GROUP BY inl_id\n" +
//                ") B \n" +
//                "LEFT JOIN \n" +
//                "(SELECT \n" +
//                "        inl_id, \n" +
//                "        GROUP_CONCAT(remark, ' | ') AS initialRemarks,\n" +
//                "        GROUP_CONCAT(image_url, ',') AS initialImages \n" +
//                "    FROM tb_out_stock_initial_image \n" +
//                "    WHERE \n" +
//                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
//                " AND flag = 'InitialImg' AND is_image_upload_status = 'Y'\n" +
//                "    GROUP BY inl_id\n" +
//                ") A \n" +
//                "ON A.inl_id = B.inl_id \n" +
//                "WHERE A.inl_id IS NULL";

        String selectQuery = "SELECT \n" +
                "    COALESCE(A.inl_id, B.inl_id) AS inl_ID,\n" +
                "    A.initialRemarks,\n" +
                "    B.finalRemarks,\n" +
                "    A.initialImages,\n" +
                "    B.finalImages \n" +
                "FROM \n" +
                "(SELECT \n" +
                "        inl_id, \n" +
                "        GROUP_CONCAT(DISTINCT remark) AS initialRemarks,\n" +
                "        GROUP_CONCAT(image_url, ',') AS initialImages \n" +
                "    FROM tb_out_stock_initial_image \n" +
                "    WHERE \n" +
                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
                " AND flag = 'InitialImg' AND is_image_upload_status = 'Y'\n" +
                "    GROUP BY inl_id\n" +
                ") A \n" +
                "LEFT JOIN \n" +
                "(SELECT \n" +
                "        inl_id, \n" +
                "        GROUP_CONCAT(DISTINCT remark) AS finalRemarks,\n" +
                "        GROUP_CONCAT(image_url, ',') AS finalImages \n" +
                "    FROM tb_out_stock_initial_image \n" +
                "    WHERE \n" +
                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
                " AND flag = 'FinalImg'\n" +
                "    GROUP BY inl_id\n" +
                ") B \n" +
                "ON A.inl_id = B.inl_id \n" +

                "UNION ALL\n" +

                "SELECT \n" +
                "    COALESCE(A.inl_id, B.inl_id) AS inl_ID,\n" +
                "    A.initialRemarks,\n" +
                "    B.finalRemarks,\n" +
                "    A.initialImages,\n" +
                "    B.finalImages \n" +
                "FROM \n" +
                "(SELECT \n" +
                "        inl_id, \n" +
                "        GROUP_CONCAT(DISTINCT remark) AS finalRemarks,\n" +
                "        GROUP_CONCAT(image_url, ',') AS finalImages \n" +
                "    FROM tb_out_stock_initial_image \n" +
                "    WHERE \n" +
                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
                " AND flag = 'FinalImg'\n" +
                "    GROUP BY inl_id\n" +
                ") B \n" +
                "LEFT JOIN \n" +
                "(SELECT \n" +
                "        inl_id, \n" +
                "        GROUP_CONCAT(DISTINCT remark) AS initialRemarks,\n" +
                "        GROUP_CONCAT(image_url, ',') AS initialImages \n" +
                "    FROM tb_out_stock_initial_image \n" +
                "    WHERE \n" +
                "        transaction_id = " + transactionId + " AND brand_id = " + brdId +
                " AND flag = 'InitialImg' AND is_image_upload_status = 'Y'\n" +
                "    GROUP BY inl_id\n" +
                ") A \n" +
                "ON A.inl_id = B.inl_id \n" +
                "WHERE A.inl_id IS NULL";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setInlId(cursor.getString(cursor.getColumnIndex("inl_ID")));
                data.setInitialImage(cursor.getString(cursor.getColumnIndex("initialImages")));
                data.setFinalImage(cursor.getString(cursor.getColumnIndex("finalImages")));
                data.setInitialRemark(cursor.getString(cursor.getColumnIndex("initialRemarks")));
                data.setFinalRemark(cursor.getString(cursor.getColumnIndex("finalRemarks")));
                imgList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imgList;
    }
    public static ArrayList<ImageDataModel> getListOfImageForAhHome(String imageCaptureFlag,String brandName,String location) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_OUT_STOCK_INTIAL_IMAGE + " WHERE " + FLAG + " = ?    AND " + BRAND_NAME + " = ?  AND "  + LOCATION  + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag,brandName,location});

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
    public static long deleteItem(String transactionId,String brandName,String cusId,String accessPoint) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_OUT_STOCK_INTIAL_IMAGE, TRANSACTION_ID + " = ? AND " + BRAND_NAME + " = ? AND " + CUS_ID + " = ?AND " + LOCATION + " = ?",
                new String[]{transactionId, brandName, cusId,accessPoint});
        db.close();
        return row;
    }

}

