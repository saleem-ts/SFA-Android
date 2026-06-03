package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestDetailModel;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestHeaderModel;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class ServiceRequestHeaderTableAdapter {
    private static final String TAG = "DBAdapters";
    //Table Name
    private static final String TABLE_SERVICE_REQUEST = "tb_service_req_header";
    //Columns
    private static final String ID = "id";

    private static final String ASSET_TYPE = "asset_type";
    private static final String ASSET_CODE = "asset_Code";
    private static final String COMPLAINT_TYPE = "complaint_type";
    private static final String COMPLAINT_TITLE = "complaint_title";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String REMARK = "remark";
    private static final String AST_ID = "ast_id";
    private static final String IMG = "img";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CUS_ID = "cus_id";
    private static final String SEQ_NO = "seq_No";
    private static final String IMG_UPLOAD_STATUS = "img_upload_status";
    private static final String STATUS = "status";
    private static final String TROUBLE_SHOOT_ID = "trouble_shoot_id";
    private static final String COMPLAINT_ID = "complaint_id";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String SERVICE_REQ_ID = "service_request_id";


    private static final String CREATE_IMAGE_TABLE = "CREATE TABLE " + TABLE_SERVICE_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSET_TYPE + " TEXT,"
            + ASSET_CODE + " TEXT ,"
            + COMPLAINT_TYPE + " TEXT,"
            + COMPLAINT_TITLE + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + REMARK + " TEXT,"
            + AST_ID + " TEXT,"
            + IMG + " BLOB,"
            + UPLOAD_STATUS + " TEXT,"
            + CUS_ID + " TEXT,"
            + SEQ_NO + " TEXT,"
            + IMG_UPLOAD_STATUS + " TEXT,"
            + STATUS + " TEXT,"
            + TROUBLE_SHOOT_ID + " TEXT,"
            + COMPLAINT_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + SERVICE_REQ_ID + " TEXT"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SERVICE_REQUEST);
        onCreate(db);
    }


    public static void insertAllCustomerRequest(CaptureImageAssetTrackingArrayList model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(ASSET_TYPE, model.getAsset_type());
            values.put(ASSET_CODE, model.getAsset_Code());
            values.put(COMPLAINT_TYPE, model.getComplaint_type());
            values.put(COMPLAINT_TITLE, model.getComplaint_title());
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(REMARK, model.getRemark());
            values.put(AST_ID, model.getAsc_id());
            values.put(IMG, model.getImages());
            values.put(UPLOAD_STATUS, "N");
            values.put(CUS_ID, model.getCus_id());
            values.put(SEQ_NO, model.getSeq_no());
            values.put(IMG_UPLOAD_STATUS, "N");
            values.put(STATUS, "Created");
            values.put(TROUBLE_SHOOT_ID, model.getTroubleshoot_id());
            values.put(SERVICE_REQ_ID, "0");
          //  values.put(COMPLAINT_ID, model.getComplaint_id());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_2));
            //values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3));
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
//            values.put(IMAGE_DATA,model.getImage());

//            values.put(IS_IMAGE_UPLOAD_STATUS,"0");

            db.insert(TABLE_SERVICE_REQUEST, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerRequest exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<CaptureImageAssetTrackingArrayList> getNotUploadData() {
        ArrayList<CaptureImageAssetTrackingArrayList> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT DISTINCT asset_type,asset_Code,complaint_title,complaint_type,img,remark,cus_id,transaction_id,ast_id,asset_type,\n" +
                "seq_no FROM " + TABLE_SERVICE_REQUEST + " WHERE  " + UPLOAD_STATUS + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setAsset_type(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                //data.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setComplaint_title(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setComplaint_type(cursor.getString(cursor.getColumnIndex(COMPLAINT_TYPE)));
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex(IMG));
                data.setImages(imageData);
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setAsc_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                data.setAsset_type(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                data.setSeq_no(cursor.getString(cursor.getColumnIndex(SEQ_NO)));
                data.setAsset_Code(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getNotUploadDataImg() {
        ArrayList<CaptureImageAssetTrackingArrayList> model = new ArrayList<>();
        // Select All Query// + CUS_ID + " = ?" + " AND "
        String selectQuery = "SELECT DISTINCT asset_type,complaint_title,complaint_type,img,remark,cus_id,transaction_id,ast_id,asset_type,\n" +
                "seq_no FROM " + TABLE_SERVICE_REQUEST + " WHERE img is not null and " + UPLOAD_STATUS + " = ?" + "";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setAsset_type(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                //data.setPkey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setComplaint_title(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                data.setComplaint_type(cursor.getString(cursor.getColumnIndex(COMPLAINT_TYPE)));
                byte[] imageData = cursor.getBlob(cursor.getColumnIndex(IMG));
                data.setImages(imageData);
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setAsc_id(cursor.getString(cursor.getColumnIndex(AST_ID)));
                data.setAsset_type(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                data.setSeq_no(cursor.getString(cursor.getColumnIndex(SEQ_NO)));
                model.add(data);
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
            id = db.update(TABLE_SERVICE_REQUEST, values,
                    SEQ_NO + " = '" + ids+"'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }


    public static long updateImageStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IMG_UPLOAD_STATUS, "Y");
            id = db.update(TABLE_SERVICE_REQUEST, values,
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


    public static ArrayList<ImageDataModel> getAllListByImageNotUploaded() {

        ArrayList<ImageDataModel> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST + " WHERE img is not null and " + IMG_UPLOAD_STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ImageDataModel data = new ImageDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setAst_type_id(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                data.setImage(cursor.getBlob(cursor.getColumnIndex(IMG)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSeq_no(cursor.getString(cursor.getColumnIndex(SEQ_NO)));
                data.setComplaint_type(cursor.getString(cursor.getColumnIndex(COMPLAINT_TYPE)));
                data.setComplaint_title(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                imageCaptureList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }


    public static ArrayList<ServiceRequestHeaderModel> getAllServiceRequest(String cusid) {
        ArrayList<ServiceRequestHeaderModel> model = new ArrayList<>();
        // Select All Query

        //  String selectQuery = "SELECT * FROM " + TABLE_NEW_REQUEST + " WHERE " + CUST_ID + " = ? " + " AND " + ;
        //String selectQuery =   " SELECT  DISTINCT seq_no,createddate,asset_code,status FROM tb_service_req_header WHERE Status In ('Created','Responded') order by CreatedDateTime desc";
//
//        String selectQuery =   "select A.asset_type,t.AssetTypeName,m.AssetName,A.seq_no,A.createddate,A.asset_code,ifnull(m.Status,A.status) as status,A.CreatedDateTime " +
//                "from(SELECT  DISTINCT H.seq_no,H.createddate,H.asset_code,H.status,H.CreatedDateTime,H.asset_type "+
//        " FROM tb_service_req_header H "+
//        " Where H.cus_id="+cusid+" AND H.status In ('Created','Assigned','Open','Responded'))A "+
//        " left outer JOIN "+ complaint_title
//        " tb_service_request_master m on m.RequestCode=A.seq_No inner join tb_Asset_Type t on t.AssetTypeID=A.asset_type order by A.CreatedDateTime desc";
//        String selectQuery =  " SELECT A.asset_type,t.AssetTypeName,m.AssetName,A.seq_no,A.createddate,A.asset_code,ifnull(m.Status,A.status) "+
//        " as status,A.CreatedDateTime,A.complaint_type,A.remark,M.Service_request_id from(SELECT  DISTINCT H.seq_no,H.createddate,H.asset_code,H.status,H.CreatedDateTime,"+
//               " H.asset_type,H.complaint_type,H.remark  FROM tb_service_req_header H  Where H.cus_id="+cusid+" AND H.status In ('Created','Assigned','Open','Responded'))A left outer JOIN  tb_service_request_master m on m.RequestCode=A.seq_No inner join tb_Asset_Type t on t.AssetTypeID=A.asset_type " +
//
//        "union"+
//
//        " select Asset_Type_Id as asset_type,AssetType as AssetTypeName,AssetName,RequestCode as seq_no,createddate,AssetCode as asset_code,Status"+
//        " as status,CreatedDateTime as CreatedDateTime,Complaint_Id as complaint_type,Remarks as remark,Service_request_id from tb_service_request_master where Cus_ID="+cusid+" and  RequestCode not in(select  seq_No from tb_service_req_header where cus_id="+cusid+")" +
//        " order by A.CreatedDateTime desc ";
        String selectQuery =  " SELECT A.asset_type,t.AssetTypeName,t.AssetTypeNameArb,m.AssetName,A.seq_no,A.createddate,A.asset_code,ifnull(m.Status,A.status) "+
                " as status,A.CreatedDateTime,A.complaint_type,A.complaint_title,A.ast_id,A.remark,M.Service_request_id from(SELECT  DISTINCT H.seq_no,H.createddate,H.asset_code,H.status,H.CreatedDateTime,"+
                " H.asset_type,H.complaint_type,H.remark,H.complaint_title,H.ast_id FROM tb_service_req_header H  Where H.cus_id="+cusid+" AND H.status In ('Created','Assigned','Open','Responded'))A left outer JOIN  tb_service_request_master m on m.RequestCode=A.seq_No inner join tb_Asset_Type t on t.AssetTypeID=A.asset_type " +

                "union"+

                " select Asset_Type_Id as asset_type,AssetType as AssetTypeName,'' AS AssetTypeNameArb,AssetName,RequestCode as seq_no,createddate,AssetCode as asset_code,Status"+
                " as status,CreatedDateTime as CreatedDateTime,Complaint_Id as complaint_type,Complaint as complaint_title,AssetID as ast_id, Remarks as remark,Service_request_id from tb_service_request_master where Cus_ID="+cusid+" and  RequestCode not in(select  seq_No from tb_service_req_header where cus_id="+cusid+")" +
                " order by A.CreatedDateTime desc ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestHeaderModel data = new ServiceRequestHeaderModel();
                data.setDate(cursor.getString(cursor.getColumnIndex("CreatedDateTime")));
                data.setAsset_code(cursor.getString(cursor.getColumnIndex("asset_code")));
                data.setAsset_type(cursor.getString(cursor.getColumnIndex("AssetTypeName")));
                data.setReqCode(cursor.getString(cursor.getColumnIndex("seq_no")));
                data.setStatus(cursor.getString(cursor.getColumnIndex("status")));
                data.setCompId(cursor.getString(cursor.getColumnIndex("complaint_type")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
                data.setServiceReqId(cursor.getString(cursor.getColumnIndex("Service_request_id")));
                data.setComplaint_title(cursor.getString(cursor.getColumnIndex("complaint_title")));
                data.setAssetId(cursor.getString(cursor.getColumnIndex("ast_id")));
                data.setAsset_Name(cursor.getString(cursor.getColumnIndex("AssetTypeNameArb")));
                //data.setAsset_Reference(cursor.getString(cursor.getColumnIndex("AssetName")));



                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static ArrayList<CaptureImageAssetTrackingArrayList> getTroubleShootHeaderData(String troubleShootId) {

        ArrayList<CaptureImageAssetTrackingArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST + " WHERE "  + TROUBLE_SHOOT_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{troubleShootId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setAsset_type(cursor.getString(cursor.getColumnIndex(ASSET_TYPE)));
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setComments(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setComplaint(cursor.getString(cursor.getColumnIndex(COMPLAINT_TITLE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getSingleActivityData(String seqNo) {

        ArrayList<CaptureImageAssetTrackingArrayList> contactList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST + " WHERE " + SEQ_NO + " = ?";
        String selectQuery =  " SELECT A.asset_type,H.complaint_type,m.AssetName,A.seq_no,A.remark, "+
                " A.CreatedDateTime from(SELECT  DISTINCT H.seq_No,H.complaint_type,H.remark,H.status,"+
                " H.asset_type  FROM tb_service_req_header H  Where H.seq_No = "+seqNo+" )A left outer JOIN  tb_service_request_master m on m.RequestCode=A.seq_No " +

                "union"+

                " select AssetID as asset_type,Complaint_Id as complaint_type,AssetName,RequestCode as seq_no,createddate,Remarks as remark"+
                " from tb_service_request_master where RequestCode = "+seqNo+" ";

//        String selectQuery = "SELECT A.complaintId, A.remark "+
//       " FROM ( SELECT DISTINCT H.remark, H.asset_type "+
//               " FROM tb_service_req_header H "+
//               " WHERE H.seq_No = "+seqNo+") A "+
//
//                " UNION "+
//
//        "SELECT Complaint_Id as complaintId, Remarks as remark "+
//        "FROM tb_service_request_master "+
//        " WHERE RequestCode ="+seqNo+" ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{seqNo});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
                data.setComplaint_id(cursor.getString(cursor.getColumnIndex("complaint_type")));
                contactList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getImgData(String id) {

        ArrayList<CaptureImageAssetTrackingArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST + " WHERE " + SEQ_NO + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setImages(cursor.getBlob(cursor.getColumnIndex(IMG)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
    public static String getHeaderId(String id) {
        String count = "";


        String selectQuery = "SELECT * FROM " + TABLE_SERVICE_REQUEST + " WHERE " + SEQ_NO + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getString(cursor.getColumnIndex("id"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_SERVICE_REQUEST + " WHERE " + TRANSACTION_ID + " = ?";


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
