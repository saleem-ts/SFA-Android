package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CaptureImageCompetitorDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompetitorActivityModels.CompetitorActivitiesDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class AssetTrackingDetailsTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_ASSET_DETAILS = "tb_Asset_Details";
    //Columns
    private static final String ID = "id";

    private static final String COOLER_ID = "cooler_id";
    private static final String COOLER_NAME = "cooler_name";
    private static final String IMG = "Image";
    private static final String REMARK = "remark";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String CUS_ID = "cus_id";
    private static final String AST_ID = "ast_id";
    private static final String ASSET_TYPE_NAME = "AssetTypeName";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String IMG_UPLOAD_STATUS = "img_upload_status";
    private static final String AST_UNIQUE_ID = "ast_unique_id";
    private static final String REASON_ID = "reason_ID";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String EXP_STARTDATE = "exp_startdate";
    private static final String EXP_ENDDATE = "exp_enddate";


    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_ASSET_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COOLER_ID + " TEXT,"
            + COOLER_NAME + " TEXT ,"
            + IMG + " BLOB,"
            + REMARK + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + AST_ID + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + IMG_UPLOAD_STATUS + " TEXT,"
            + AST_UNIQUE_ID + " TEXT,"
            + REASON_ID + " TEXT,"
            + ASSET_TYPE_NAME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + EXP_STARTDATE + " TEXT,"
            + EXP_ENDDATE + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSET_DETAILS);
        onCreate(db);
    }


    public static void insertAllCustomerRequest(CaptureImageAssetTrackingArrayList model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(COOLER_ID, model.getCooler_ID());
            values.put(COOLER_NAME, model.getCooler_Name());
            values.put(IMG, model.getImages());
            values.put(REMARK, model.getRemark());
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(CUS_ID, model.getCus_id());
            values.put(AST_ID, model.getAsc_id());
            values.put(ASSET_TYPE_NAME, model.getAsset_typeName());
            values.put(UPLOAD_STATUS, "N");
            values.put(IMG_UPLOAD_STATUS, "N");
            values.put(AST_UNIQUE_ID, model.getAst_unique_id());
            values.put(REASON_ID, model.getReason());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            //values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(EXP_STARTDATE, model.getStartDay());
            values.put(EXP_ENDDATE, model.getEndDay());
//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");

            db.insert(TABLE_ASSET_DETAILS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getSingleActivityData(String id) {

        ArrayList<CaptureImageAssetTrackingArrayList> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS + " WHERE " + AST_UNIQUE_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setCooler_Name(cursor.getString(cursor.getColumnIndex(COOLER_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setAsc_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(EXP_STARTDATE)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(EXP_ENDDATE)));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static String getSingleAssetId(String uniqueID) {
        String ascId = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS + " WHERE " + AST_UNIQUE_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uniqueID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ascId = cursor.getString(cursor.getColumnIndex(AST_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ascId;
    }



    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderData(String cus_id) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS ;

        //String selectQuery = "SELECT distinct cooler_id,cooler_name FROM " + TABLE_ASSET_DETAILS ;
        String selectQuery = "SELECT distinct cooler_name AS 'asset_refer',ast_unique_id as 'cooler_id',t.AssetTypeName as 'cooler_name',d.ast_unique_id from tb_Asset_Details d inner join "+
        "tb_asset_type t on t.AssetTypeID=D.AST_ID where d.cus_id="+cus_id+" order by d.CreatedDateTime desc ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex("cooler_name")));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex("cooler_id")));
                data.setSerAssetRefer(cursor.getString(cursor.getColumnIndex("asset_refer")));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex("ast_unique_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderDatawithtransid(String cus_id,String uniqueid) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS ;

        //String selectQuery = "SELECT distinct cooler_id,cooler_name FROM " + TABLE_ASSET_DETAILS ;
        String selectQuery = "SELECT distinct cooler_name AS 'asset_refer',ast_unique_id as 'cooler_id',t.AssetTypeName as 'cooler_name',d.ast_unique_id from tb_Asset_Details d inner join "+
                "tb_asset_type t on t.AssetTypeID=D.AST_ID where d.ast_unique_id not in("+uniqueid+") and d.cus_id="+cus_id+" order by d.CreatedDateTime desc ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex("cooler_name")));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex("cooler_id")));
                data.setSerAssetRefer(cursor.getString(cursor.getColumnIndex("asset_refer")));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex("ast_unique_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderDatawithtransidNew(String cus_id,String uniqueid,String transactionId) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();

//        String selectQuery = "SELECT distinct cooler_name AS 'asset_refer',ast_unique_id as 'cooler_id',t.AssetTypeName as 'cooler_name',d.ast_unique_id from tb_Asset_Details d inner join "+
//                "tb_asset_type t on t.AssetTypeID=D.AST_ID where d.ast_unique_id not in("+uniqueid+") and d.cus_id="+cus_id+"  and d.transaction_id="+transactionId+" order by d.CreatedDateTime desc ";

        String selectQuery = "SELECT DISTINCT cooler_name AS 'asset_refer', ast_unique_id AS 'cooler_id', "+
                "COALESCE(t.AssetTypeName, d.AssetTypeName) AS 'cooler_name', d.ast_unique_id " +
        "FROM tb_Asset_Details d "+
        "LEFT JOIN tb_asset_type t ON t.AssetTypeID = D.AST_ID "+
        " WHERE d.ast_unique_id NOT IN (" + uniqueid + ") "+
        " AND d.cus_id ="+cus_id+" AND d.transaction_id = "+transactionId+" "+
        " ORDER BY d.CreatedDateTime DESC ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex("cooler_name")));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex("cooler_id")));
                data.setSerAssetRefer(cursor.getString(cursor.getColumnIndex("asset_refer")));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex("ast_unique_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getNotUploadData() {
        ArrayList<CaptureImageAssetTrackingArrayList> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS + " WHERE " + UPLOAD_STATUS + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setCooler_ID(cursor.getString(cursor.getColumnIndex(COOLER_ID)));
                data.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCooler_Name(cursor.getString(cursor.getColumnIndex(COOLER_NAME)));
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex(IMG));
                data.setImages(imageData);
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setAsc_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static CaptureImageAssetTrackingArrayList getSingleCustomerId() {

        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
        // Select All Query
        String selectQuery = "SELECT CUS_ID FROM " + TABLE_ASSET_DETAILS ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                model.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static long updateStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            id = db.update(TABLE_ASSET_DETAILS, values,
                    ID + " = " + ids, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }



    public static float getAssetCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ASSET_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";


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


    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS + " WHERE " + UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(AST_ID)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<ImageDataModel> getAllListByImageNotUploadedNew() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_DETAILS + " WHERE " + IMG_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setAst_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                data.setAst_unique_id(cursor.getString(cursor.getColumnIndex(AST_UNIQUE_ID)));
                data.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setReasonid(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setAssetName(cursor.getString(cursor.getColumnIndex(COOLER_NAME)));
                data.setStartDay(cursor.getString(cursor.getColumnIndex(EXP_STARTDATE)));
                data.setEndDay(cursor.getString(cursor.getColumnIndex(EXP_ENDDATE)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static void updateUploadStatusRemove(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_ASSET_DETAILS,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateUploadImgStatus(String uploadStatus,int id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IMG_UPLOAD_STATUS,uploadStatus);
            db.update(TABLE_ASSET_DETAILS,values,ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getImgData(String id) {

        ArrayList<CaptureImageAssetTrackingArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT Image FROM " + TABLE_ASSET_DETAILS + " WHERE " + AST_UNIQUE_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex("Image"));
                if (imageData != null) {
                    CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                    data.setImages(imageData);
                    imageCaptureList.add(data);
                }
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }

    public static float getAssetAddRequestCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_ASSET_DETAILS + " WHERE " + TRANSACTION_ID + " = ?";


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


}
