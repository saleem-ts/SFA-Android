package com.product.sfa.utils.sqlite.adapter;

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
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ImageSignCopyTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_IMAGE_SIGN_COPY = "tb_Image_SignCopy";
    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_id";
    private static final String IMAGE_DATA = "image_data";
    private static final String IMAGE_URL = "image_url";
    private static final String DLN_ID = "dlnId";
    private static final String FLAG = "flag";
    private static final String ERROR_UPLOAD_STATUS = "error_upload_status";
    private static final String IS_IMAGE_UPLOAD_STATUS = "is_image_upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_IMAGE_TABLE_SIGN_COPY = "CREATE TABLE " + TABLE_IMAGE_SIGN_COPY
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + IMAGE_DATA + " BLOB,"
            + IMAGE_URL + " TEXT,"
            + FLAG + " TEXT,"
            + DLN_ID + " TEXT,"
            + IS_IMAGE_UPLOAD_STATUS + " TEXT,"
            + ERROR_UPLOAD_STATUS + " TEXT,"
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
        db.execSQL(CREATE_IMAGE_TABLE_SIGN_COPY);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_IMAGE_SIGN_COPY);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_IMAGE_SIGN_COPY);
    }


    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_IMAGE_SIGN_COPY + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCaptureImage(ImageDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID,model.getTransactionId());
            values.put(CUS_ID,model.getCusId());
            values.put(IMAGE_DATA,model.getImage());
            values.put(FLAG,model.getFlag());
            values.put(DLN_ID,model.getInv_Id());
            values.put(IS_IMAGE_UPLOAD_STATUS,"N");
            values.put(ERROR_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_IMAGE_SIGN_COPY, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }




    public static ArrayList<ImageDataModel> getListOfImageWithDlnID(String DlnID) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE  " + DLN_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{DlnID});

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




    public static void deleteOneRecordWithDlnid(String dlnid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_IMAGE_SIGN_COPY,DLN_ID + " = ? ",
                new String[]{dlnid});

        db.close();

    }


    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? and " + ERROR_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                //String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)), Base64.DEFAULT);
                //data.setImageArray(img1Base64);
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setInv_Id(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static ArrayList<ImageDataModel> getAllImageNotUpload() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                //String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)), Base64.DEFAULT);
                //data.setImageArray(img1Base64);
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setInv_Id(cursor.getString(cursor.getColumnIndex(DLN_ID)));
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
            db.update(TABLE_IMAGE_SIGN_COPY,values,ID + " = "+ id,null);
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
            db.update(TABLE_IMAGE_SIGN_COPY,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateUploadImageStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IS_IMAGE_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_IMAGE_SIGN_COPY,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ImageDataModel> getListforUploadAllwithdlnid(String dlnid) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + DLN_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setImgUrl(cursor.getString(cursor.getColumnIndex(IMAGE_URL)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }



    public static ArrayList<ImageDataModel> getListByImageNotUploadedWithDlnID(String dlnID) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + DLN_ID + " = ? " + " AND " + IS_IMAGE_UPLOAD_STATUS + " = 0 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setFlag("");
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<ImageDataModel> getListOfImageForAhHome(String imageCaptureFlag) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + FLAG + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{imageCaptureFlag});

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


    public static String getListforUploadedAllwithdlnid(String dln_ID) {

        String CusId = "";
        // Select All Query
        String selectQuery = "SELECT is_image_upload_status FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + DLN_ID + " = ? " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                CusId = cursor.getString(cursor.getColumnIndex("is_image_upload_status"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return CusId;
    }




    public static ArrayList<ImageDataModel> getAllListByImageNotUploadedKPI(String dln_id) {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ? AND  "+ DLN_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N",dln_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                //String img1Base64 = Base64.encodeToString(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)), Base64.DEFAULT);
                //data.setImageArray(img1Base64);
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setInv_Id(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static String getDlnId() {

        String DlnId = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_IMAGE_SIGN_COPY + " WHERE " + IS_IMAGE_UPLOAD_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                DlnId = cursor.getString(cursor.getColumnIndex(DLN_ID));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return DlnId;
    }

//    public static ArrayList<DeliveryHeaderDataModel> getNotUploadData() {
//
//
//        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
//
////            String selectQuery = "select distinct d.delivery_number_loadin FROM tb_Image c left outer join tb_New_Delivery_Header  d on d.dlnId=c.dlnId  WHERE d.void_flag='0' and c.is_image_upload_status='N' or d.cash_receipt_upload_status ='N' and d.img_cash_receipt IS NOT NULL";
//        String selectQuery = "select delivery_number_loadin from tb_New_Delivery_Header where dlnId in(select dlnId from  tb_Image  where  is_image_upload_status = 'N' union " +
//                "select  dlnId from tb_New_Delivery_Header  where void_flag='0' and cash_receipt_upload_status ='N' and img_cash_receipt IS NOT NULL)";
//
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
//                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex("delivery_number_loadin")));
////
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }


}
