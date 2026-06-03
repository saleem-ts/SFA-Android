package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class DeliverNewAssetTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_DELIVER_NEW_ASSET_DETAILS = "tb_deliver_new_asset_Details";
    //Columns
    private static final String ID = "id";

    private static final String ASSTID = "ast_id";
    private static final String IMG = "Image";
    private static final String REMARK = "remark";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String ASSET_TYPE_NAME = "AssetTypeName";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String IMG_UPLOAD_STATUS = "img_upload_status";
    private static final String AST_UNIQUE_ID = "ast_unique_id";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String DISPATCH_NO = "dispatchno";



    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_DELIVER_NEW_ASSET_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSTID + " TEXT,"
            + IMG + " BLOB,"
            + REMARK + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + IMG_UPLOAD_STATUS + " TEXT,"
            + AST_UNIQUE_ID + " TEXT,"
            + ASSET_TYPE_NAME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + DISPATCH_NO + " TEXT"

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
        Loggable.d(TAG, "NewRequestTableAdapter onCreate: ");
        db.execSQL(CREATE_IMAGE_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "NewRequestTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DELIVER_NEW_ASSET_DETAILS);
        onCreate(db);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_DELIVER_NEW_ASSET_DETAILS);
    }

    public static void insertAllCustomerRequest(DelivernewAssetArraylist model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(ASSTID, model.getAst_Code());
            values.put(IMG, model.getImages());
            values.put(REMARK, model.getRemarks());
            values.put(TRANSACTION_ID, model.getTransac_id());
            values.put(UPLOAD_STATUS, "N");
            values.put(IMG_UPLOAD_STATUS, "N");
            values.put(AST_UNIQUE_ID, model.getAst_unique_id());
            values.put(DISPATCH_NO, model.getAdh_DispatchNo());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            //values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3));

//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");

            db.insert(TABLE_DELIVER_NEW_ASSET_DETAILS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<DelivernewAssetArraylist> getAllListByImageNotUploadedNew() {

        ArrayList<DelivernewAssetArraylist> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVER_NEW_ASSET_DETAILS + " WHERE " + IMG_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DelivernewAssetArraylist data = new DelivernewAssetArraylist();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImages(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setAst_Code(cursor.getString(cursor.getColumnIndex(ASSTID)));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex(AST_UNIQUE_ID)));
                data.setTransac_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setAdh_DispatchNo(cursor.getString(cursor.getColumnIndex(DISPATCH_NO)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static void updateUploadImgStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IMG_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_DELIVER_NEW_ASSET_DETAILS,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}
