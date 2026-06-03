package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;


import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryHeaderArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;

import java.util.ArrayList;

public class NewDeliveryHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_DELIVERY_HEADER = "tb_New_Delivery_Header";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String DELIVERY_NUMBER = "delivery_number";
    private static final String DELIVERY_NUMBER_LOADIN = "delivery_number_loadin";
    private static final String DLN_ID = "dlnId";
    private static final String INVOICE_ID = "invoice_id";
    private static final String CUS_ID = "cus_id";
    private static final String DSP_ID = "dsp_id";
    private static final String USR_ID = "usr_id";
    private static final String OTY_ID = "oty_id";
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String GEO_NAME = "geo_name";
    private static final String GEO_CODE  = "geo_code";
    private static final String REMARK = "remark";
    private static final String SUB_TOTAL = "sub_total";
    private static final String VAT = "vat";
    private static final String TOTAL_AMOUNT = "total_amount";
    private static final String RECEIVED_AMOUNT = "received_amount";
    private static final String MODE = "mode";
    private static final String LPO_NUMBER = "lpo_number";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String IMG_CASH_RECEIPT = "img_cash_receipt";
    private static final String IMAGE_URL = "image_url";
    private static final String IMAGE_UPLOAD_STATUS = "image_upload_status";
    private static final String DSP_DELIVERY_TYPE = "dsp_delivery_type";
    private static final String DELIVERY_TYPE = "delivey_type";
    private static final String DELIVERY_STATUS = "delivey_status";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String IS_PARTIAL = "is_partial";
    private static final String DEPARTMENT_ID = "departmentId";
    private static final String IS_PICKUP_ORDER = "is_pickup_order";
    private static final String PRICE_CHANGE_FLAG = "price_change_flag";
    private static final String TYPE = "type";
    private static final String UPDATE_CSEID_STATUS = "update_cseid_status";
    private static final String CSEID = "cseid";
    private static final String ERROR_IMG_UPLOAD_STATUS = "error_img_upload_status";
    private static final String CASH_REMARK = "cash_remark";
    private static final String CASH_RECIEPT_UPLOAD_STATUS = "cash_receipt_upload_status";
    private static final String INVOICE_TYPE = "invoice_type";
    private static final String SAL_ID = "sal_id";
    private static final String DEL_STATUS_UPDATE = "del_status_update";
    private static final String TRANS_CURRENCY = "trans_currency";
    private static final String TRANS_AMT = "trans_amt";
    private static final String CONVERSION_FACTOR = "conversion_factor";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";


    //Create table query
    private static final String CREATE_NEW_DELIVERY_HEADER_TABLE = "CREATE TABLE " + TABLE_NEW_DELIVERY_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + DELIVERY_NUMBER + " TEXT,"
            + DELIVERY_NUMBER_LOADIN + " TEXT,"
            + DLN_ID + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + DSP_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + OTY_ID + " TEXT,"
            + REMARK + " TEXT,"
            + VOID_FLAG + " TEXT,"
            + VOID_DATE + " TEXT,"
            + SUB_TOTAL + " TEXT,"
            + VAT + " TEXT,"
            + TOTAL_AMOUNT + " TEXT,"
            + RECEIVED_AMOUNT + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + MODE + " TEXT,"
            + IS_PARTIAL + " TEXT,"
            + DELIVERY_STATUS + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + IMG_CASH_RECEIPT +" BLOB,"
            + IMAGE_URL + " TEXT,"
            + IMAGE_UPLOAD_STATUS + " TEXT,"
            + DSP_DELIVERY_TYPE + " TEXT,"
            + DELIVERY_TYPE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + DEPARTMENT_ID + " TEXT,"
            + IS_PICKUP_ORDER + " TEXT,"
            + PRICE_CHANGE_FLAG + " TEXT,"
            + TYPE + " TEXT,"
            + CASH_RECIEPT_UPLOAD_STATUS + " TEXT,"
            + CASH_REMARK + " TEXT,"
            + UPDATE_CSEID_STATUS + " TEXT,"
            + ERROR_IMG_UPLOAD_STATUS + " TEXT,"
            + CSEID + " TEXT,"
            + INVOICE_TYPE + " TEXT,"
            + SAL_ID + " TEXT,"
            + DEL_STATUS_UPDATE + " TEXT,"
            + TRANS_CURRENCY + " TEXT,"
            + TRANS_AMT + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + CONVERSION_FACTOR + " TEXT"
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

        db.execSQL(CREATE_NEW_DELIVERY_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_DELIVERY_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_DELIVERY_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertNewDeliveryHeader(DeliveryHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;

        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTransaction_id());
            values.put(DELIVERY_NUMBER, model.getOrder_id());
            values.put(DELIVERY_NUMBER_LOADIN, model.getDeliveryNumberLoadIn());
            values.put(DLN_ID, model.getDlnID());
            values.put(INVOICE_ID, model.getInvoiceId());
            values.put(CUS_ID, model.getCus_id());
            values.put(DSP_ID, model.getDsp_id());
            values.put(USR_ID, LoginSharedPref.getUsrId());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(OTY_ID, model.getOty_id());
            values.put(VOID_FLAG, "0");
            values.put(REMARK, model.getRemark());
            values.put(SUB_TOTAL, model.getSub_Total());
            values.put(VAT, model.getVat());
            values.put(TOTAL_AMOUNT, model.getTotal_amount());
            values.put(RECEIVED_AMOUNT, model.getReceive_amount());
            values.put(MODE, model.getCreation_mode());
            values.put(IS_PARTIAL, model.getIsPartiallyDelivered());
            values.put(DELIVERY_STATUS, model.getDeliveryStatus());
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoCodeName());
            values.put(UPLOAD_STATUS, "N");
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(PAYMENT_TYPE, model.getPaymentType());
            values.put(IMG_CASH_RECEIPT, model.getImgCashReceipt());
            values.put(IMAGE_UPLOAD_STATUS, "N");
            values.put(ERROR_IMG_UPLOAD_STATUS, "N");
           // values.put(LPO_NUMBER, model.getLpoNumber());
            values.put(DSP_DELIVERY_TYPE, model.getDsp_DeliveryType());
            values.put(DELIVERY_TYPE, model.getDeliveyType());
            //values.put(DEPARTMENT_ID, model.getDepartmentId());
          //  values.put(IS_PICKUP_ORDER, model.getIsPickupOrder());
            values.put(PRICE_CHANGE_FLAG, model.getPriceChangeFlag());
            values.put(CASH_REMARK, model.getCashRemark());
            values.put(TYPE, model.getType());
            values.put(INVOICE_TYPE, model.getInvoice_type());
            values.put(SAL_ID, model.getSalesId());
            values.put(CASH_RECIEPT_UPLOAD_STATUS,"N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPDATE_CSEID_STATUS, "N");
            values.put(DEL_STATUS_UPDATE, "N");
            values.put(CSEID, "0");
            values.put(STATUS, "Y");
            values.put(TRANS_CURRENCY, model.getTransactionCurrency());
            values.put(TRANS_AMT, model.getTransactionAmt());
            values.put(DELNOTE_INVOICETYPE, model.getDelNoteInvoiceType());
            values.put(CONVERSION_FACTOR, model.getConversionFactor());
            pKey = (int) db.insert(TABLE_NEW_DELIVERY_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewDeliveryHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static ArrayList<DeliveryHeaderDataModel> getAllDeliveryHeaderData(String cus_id,String transactionId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?"  + " AND " +
                TRANSACTION_ID + " = ? ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                //data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                // data.setVoidFlag(cursor.getString(cursor.getColumnIndex("0")));
              //  data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
             //   data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
                //  data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderArrayList> getAllDeliveryHeaderDataNew(String cus_id, String transid) {

        ArrayList<DeliveryHeaderArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT id,transaction_id,invoice_id,oty_id,delivery_number,delnote_invoicetype,delivery_number_loadin,delivery_number," +
                "dlnid,cus_id,sub_total,vat,transaction_date,total_amount,received_amount,upload_status,payment_type,dsp_id,remark," +
                "created_date_time,created_date,ifnull(lpo_number,'') as lpo_number,delivey_status,transaction_time,departmentid," +
                "price_change_flag,type,invoice_type FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?"  + " AND  " +
                TRANSACTION_ID + " = ? AND  " +
                UPLOAD_STATUS + " = ? AND " +
                VOID_FLAG + " = ?  " +
                " ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,transid,"N","0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderArrayList data = new DeliveryHeaderArrayList();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setOrderNo(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDispatch_id(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setInvoiceStatus(cursor.getString(cursor.getColumnIndex(INVOICE_TYPE)));
                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setCusId(cus_id);
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllLpoNumber(String cus_id,String transactionId,String dept) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT distinct ifnull(lpo_number,'')  as lpo_number FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and " + CUS_ID + " = ?"  + " AND " + DEPARTMENT_ID + " = ?"  + " AND " +
                TRANSACTION_ID + " = ? ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,dept,transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
              //  data.setLpoNumber(cursor.getString(cursor.getColumnIndex("lpo_number")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllLpoNumberOutside(String cus_id) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT distinct ifnull(lpo_number,'')  as lpo_number FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and " + CUS_ID + " = ? "  + " AND " +
                UPLOAD_STATUS + " = ? ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
              //  data.setLpoNumber(cursor.getString(cursor.getColumnIndex("lpo_number")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderDataModel> getAllLpoNumberOutsideforheadoffice(String cus_id) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT distinct ifnull(lpo_number,'')  as lpo_number FROM " + TABLE_NEW_DELIVERY_HEADER + " h inner join tb_customer c on c.customer_id=h.cus_id WHERE void_flag='0' and c.csh_id="+cus_id+ "  AND " +
                UPLOAD_STATUS + " = ? ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
             //   data.setLpoNumber(cursor.getString(cursor.getColumnIndex("lpo_number")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }





    public static ArrayList<DeliveryHeaderDataModel> getNotUploadData() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + UPLOAD_STATUS + " = ?" +" AND " + VOID_FLAG + " ='0'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoCodeName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderDataModel> getNotUploadDatas() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and price_change_flag='0' and   " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoCodeName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }





    public static ArrayList<DeliveryHeaderDataModel> getNotUploadDataswithoutinvoicecustomer() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT d.* FROM tb_customer c inner join  " + TABLE_NEW_DELIVERY_HEADER + "  d on d.cus_id=c.customer_id  WHERE d.void_flag='0' and  c.cus_DocType='D'  AND d.price_change_flag='0' and   " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoCodeName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<DeliveryHeaderDataModel> getNotUploadDatas(String DlnID) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_New_Delivery_Header  WHERE void_flag='0' and dlnId in("+DlnID+")  and upload_status='N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoCodeName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getNotUploadDatasForImageUpload() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_New_Delivery_Header  WHERE void_flag='0' and cash_receipt_upload_status ='N' and img_cash_receipt IS NOT NULL and error_img_upload_status = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getNotUploadImageUpload() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_New_Delivery_Header  WHERE void_flag='0' and cash_receipt_upload_status ='N' and img_cash_receipt IS NOT NULL ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getUploadStatuscount(String customer_id) {

        String isPartial = "0";
        // Select All Query
        String selectQuery = "SELECT count(*) as 'count' FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and upload_status='N' AND " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customer_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isPartial = cursor.getString(cursor.getColumnIndex("count"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isPartial;
    }


    public static String getUploadStatuscountwithinvcustomer() {

        String isPartial = "0";
        // Select All Query
        String selectQuery = "SELECT count(*) as 'count' FROM tb_customer c inner join  " + TABLE_NEW_DELIVERY_HEADER + "  d on d.cus_id=c.customer_id    WHERE c.csh_OutletType='P' and  c.cus_DocType='I' and d.void_flag='0' and d.upload_status='N' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isPartial = cursor.getString(cursor.getColumnIndex("count"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isPartial;
    }

    public static String getUploadStatuscountwithinvcustomerForpandv() {

        String isPartial = "0";
        // Select All Query
        String selectQuery = "SELECT count(*) as 'count' FROM tb_customer c inner join  " + TABLE_NEW_DELIVERY_HEADER + "  d on d.cus_id=c.customer_id    WHERE   c.cus_DocType='I' and d.void_flag='0' and d.upload_status='N' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isPartial = cursor.getString(cursor.getColumnIndex("count"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isPartial;
    }
    public static String getUploadStatusPriceupdateFlagecount(String customer_id) {

        String isPartial = "0";
        // Select All Query
        String selectQuery = "SELECT count(*) as 'count' FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE price_change_flag='1' and void_flag='0' and upload_status='N' AND " + CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customer_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isPartial = cursor.getString(cursor.getColumnIndex("count"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isPartial;
    }

    public static void updateUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_DELIVERY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateUploadStatusNew(String dspId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_DELIVERY_HEADER,values,DSP_ID + " = "+ dspId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateReceiptImageUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CASH_RECIEPT_UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_DELIVERY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateErrorImageUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ERROR_IMG_UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_DELIVERY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateUploadStatusbydspid(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_NEW_DELIVERY_HEADER,values,DSP_ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateNewDeliveryUploadStatusNew(String pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_NEW_DELIVERY_HEADER+" SET UPLOAD_STATUS ='Y' "   + "  WHERE dlnId in( "+pkey+")");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<DeliveryHeaderDataModel> getDeliveryHeaderData(String transactionId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and " + TRANSACTION_ID + " = ?  ORDER BY created_date_time desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderDataModel> getInvoicePaymentDataKpi(String paymentType) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER  + " WHERE  payment_type IN ("+ paymentType +") and  void_flag=0 ORDER BY created_date_time desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static void updateDeliveryOrderID(int pkey,String invoiceId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
           // values.put(DELIVERY_NUMBER,orderId);
            values.put(INVOICE_ID,invoiceId);
            db.update(TABLE_NEW_DELIVERY_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteDelivery(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_DELIVERY_HEADER,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public  static boolean IsDeliveryHeader(String transactionID) {

        String selectQuery = "SELECT 1 FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + TRANSACTION_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionID});
        boolean chk=false;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                chk=true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return chk;
    }
    public static String getPartialDelivered(String pkey) {

        String isPartial = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isPartial = cursor.getString(cursor.getColumnIndex(IS_PARTIAL));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isPartial;
    }

    public static DeliveryHeaderDataModel getPDFSingleDeliveryHeaderData(String Pid) {

        DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Pid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A);
                data.setCreate_date_time( DateTimeUtils.parseTwoDateFormats(model));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                if(data.getVoidFlag().equals("0")){
                    data.setVoidDate("");
                }
                else {
                    model.setValue(cursor.getString(cursor.getColumnIndex(VOID_DATE)));
                    model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    model.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A);
                    data.setVoidDate(DateTimeUtils.parseTwoDateFormats(model));
                }
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }



    public static void updatevoidflagAH(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_NEW_DELIVERY_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static int getPartialDelCount() {
        int amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and "+ DELIVERY_STATUS + " = 'PD'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_NEW_DELIVERY_HEADER + " WHERE   void_flag='0' and " + TRANSACTION_ID + " = ?";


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
    public static int getFullyDelCount() {
        int amount = 0;

        String sumQuery = "SELECT COUNT(*) TOTAL" + " FROM "
                + TABLE_NEW_DELIVERY_HEADER + " WHERE void_flag='0' and "+ DELIVERY_STATUS + " = 'FD'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

    public static int getProductiveCount(String rotprodmode) {
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct A.cus_id from tb_New_Delivery_Header A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id " +
                "inner join tb_New_Delivery_Details C on C.head_id = A.id where C.trans_type = '"+rotprodmode+"'  and A.void_flag = '0') A";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }
    public static String getSingleDspID(String id) {

        String dspId = "0";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dspId = cursor.getString(cursor.getColumnIndex(DSP_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return dspId;
    }
    public static String getTotalHcAmount() {
        String amount = "0";

        String sumQuery = "select " +
                " cast((select ifnull(sum(total_collected_amt),0) as ARamount  from tb_AR_Collection_Header AR  where cash_sub_type='HC' and void_flag=0) as double) +" +
                " cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='HC'  and void_flag=0) as double) +" +
                " cast((select  ifnull(sum(total_amount),0) as INVamount  from tb_New_Delivery_Header INV  where payment_type='HC'  and void_flag=0) as double)  as HCTotalAmt ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("HCTotalAmt"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static String getTotalPOSAmount() {
        String amount = "0";

        String sumQuery = "select " +
                "cast((select   ifnull(sum(total_collected_amt),0) as ARamount  from tb_AR_Collection_Header AR  where cash_sub_type='POS' and void_flag=0) as double) +" +
                "cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='POS'  and void_flag=0) as double)  +" +
                " cast((select  ifnull(sum(total_amount),0) as INVamount  from tb_New_Delivery_Header INV  where payment_type='POS'  and void_flag=0) as double)as POSTotalAmt ";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("POSTotalAmt"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static String getTotalOPAmount() {
        String amount = "0";

        String sumQuery = "select " +
                "cast((select   ifnull(sum(total_collected_amt),0) as ARamount  from tb_AR_Collection_Header AR  where cash_sub_type='OP' and void_flag=0) as double) +" +
                "cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='OP'  and void_flag=0) as double)  +" +
                "cast((select  ifnull(sum(total_amount),0) as INVamount  from tb_New_Delivery_Header INV  where payment_type='OP'  and void_flag=0) as double)as OPTotalAmt ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("OPTotalAmt"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static String getSingleImage(int Pkey) {

        String selectQuery = "SELECT img_cash_receipt FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static String getSingleImageKPI(int Pkey) {

        String selectQuery = "SELECT img_cash_receipt FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE "  + DSP_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static String getDeliveryNumber(String  dlnid) {

        String selectQuery = "SELECT delivery_number_loadin FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE "  + DLN_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(dlnid)});
        String img = "";
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex("delivery_number_loadin"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }




    public static ArrayList<DeliveryHeaderDataModel> getDelivery() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " ORDER BY " + CREATED_DATE_TIME + " DESC";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                //data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static int getPaymentTypeCount(String type) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_NEW_DELIVERY_HEADER +
                " Where " + PAYMENT_TYPE + " = ? and void_flag=0";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{type});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }




    public static ArrayList<DeliveryHeaderDataModel> getNotUploadDataswithuploadcseidstatus() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE VOID_FLAG='0' and " + UPDATE_CSEID_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoCodeName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setCreation_mode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setSignature(cursor.getBlob(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setUpload_cseid_status(cursor.getString(cursor.getColumnIndex(UPDATE_CSEID_STATUS)));
                data.setCseid(cursor.getString(cursor.getColumnIndex(CSEID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static float getInvoiceTotalAmountwithType(String paymentType) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_AMOUNT + ") TOTAL" + " FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + PAYMENT_TYPE + " = ? and void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{paymentType});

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

    public static int getPaymentTypeTCCount() {
        int count = 0;


//        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_NEW_DELIVERY_HEADER +
//                " Where " + PAYMENT_TYPE + " = ? and void_flag=0";
        String sumQuery = "select Count( distinct c.id) TOTAL from tb_New_Delivery_Header c inner join tb_customer d on c.cus_id = d.customer_id  WHERE  d.rcs_cusType='TC' and c.payment_type='CR' and c.void_flag='0'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getPaymentTypeGCCount() {
        int count = 0;


//        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_NEW_DELIVERY_HEADER +
//                " Where " + PAYMENT_TYPE + " = ? and void_flag=0";
        String sumQuery = "select Count( distinct c.id) TOTAL from tb_New_Delivery_Header c inner join tb_customer d on c.cus_id = d.customer_id  WHERE  d.rcs_cusType='CR' and c.payment_type='CR' and c.void_flag='0'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static float getCRTotalAmountwithType() {
        float amount = 0;

//        String sumQuery = "SELECT SUM(" + TOTAL_AMOUNT + ") TOTAL" + " FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + PAYMENT_TYPE + " = ? and void_flag=0";
        String sumQuery = "select ifnull(sum(c.total_amount),0) as Total  from tb_New_Delivery_Header c inner join tb_customer d on c.cus_id = d.customer_id  WHERE  d.rcs_cusType='CR' and c.payment_type='CR' and c.void_flag='0'";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("Total"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }

    public static float getTCTotalAmountwithType() {
        float amount = 0;

//        String sumQuery = "SELECT SUM(" + TOTAL_AMOUNT + ") TOTAL" + " FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + PAYMENT_TYPE + " = ? and void_flag=0";
        String sumQuery = "select ifnull(sum(c.total_amount),0) as Total  from tb_New_Delivery_Header c inner join tb_customer d on c.cus_id = d.customer_id  WHERE  d.rcs_cusType='TC' and c.payment_type='CR' and c.void_flag='0'";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("Total"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static float getInvoiceTotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_AMOUNT + ") TOTAL" + " FROM " + TABLE_NEW_DELIVERY_HEADER +" where void_flag=0";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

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
    public static ArrayList<DeliveryHeaderDataModel> getDeliveryHeaderDataForAh() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + VOID_FLAG + " = ?"  + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static int getIsPartial(String orderId) {
        int id = 0;

        String selectQuery = "Select a.id from tb_New_Delivery_Header a inner join tb_Delivery_Header b on a.dsp_id = b.dsp_id " +
                "where a.delivey_status = ? and b.is_loadout = ? and a.delivery_number = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{"PD","Y",orderId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getInt(cursor.getColumnIndex("id"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return id;
    }



    public static ArrayList<DeliveryHeaderDataModel> getDeliveryInvId() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderDataModel> getDlnidbycseid(String cseid) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + "  where void_flag='0' and cseid='"+cseid+"' and update_cseid_status='N'   ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<DeliveryHeaderDataModel> getAllDeliveryHeader(String outletId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?"  + " AND " + UPLOAD_STATUS + " = ? AND " +
                VOID_FLAG + " = ?  " +
                "ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{outletId,"N","0"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                //data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
               // data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static void updateVoidFlag(String dln_ID, String flag) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(VOID_FLAG, flag );
        db.update(TABLE_NEW_DELIVERY_HEADER, values, DSP_ID + " = ?  "  , new String[]{dln_ID});
        db.close();
        //return status;
    }

    public static void updateCSEID(String tranid,String cseid) {
        try {


            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(CSEID, cseid);
            db.update(TABLE_NEW_DELIVERY_HEADER, values, TRANSACTION_ID + " = ?  ", new String[]{tranid});
            db.close();
            //return status;
        }
        catch (Exception ex)
        {

        }
    }

    public static void updateCSEIDFLAG(String cseid) {
        try {


            final SQLiteDatabase db = open();
            ContentValues values = new ContentValues();
            values.put(UPDATE_CSEID_STATUS, "Y");
            db.update(TABLE_NEW_DELIVERY_HEADER, values, CSEID + " = ?  ", new String[]{cseid});
            db.close();
            //return status;
        }
        catch (Exception ex)
        {

        }
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllDeliveryHeaderVertual(String cusId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "select * FROM tb_customer c inner join tb_New_Delivery_Header  d on d.cus_id=c.customer_id  WHERE  c.csh_ID IN (?) and d.void_flag='0' and d.upload_status='N'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransaction_id(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnID(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSub_Total(cursor.getString(cursor.getColumnIndex(SUB_TOTAL)));
                data.setOty_id(cursor.getString(cursor.getColumnIndex(OTY_ID)));
                data.setVat(cursor.getString(cursor.getColumnIndex(VAT)));
                data.setDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex(TOTAL_AMOUNT)));
                data.setReceive_amount(cursor.getString(cursor.getColumnIndex(RECEIVED_AMOUNT)));
                data.setUpload_status(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setRemark(cursor.getString(cursor.getColumnIndex(REMARK)));
                data.setCreate_date_time(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
             //   data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
               // data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
                data.setPriceChangeFlag(cursor.getString(cursor.getColumnIndex(PRICE_CHANGE_FLAG)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setIsChecked("N");
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllData() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + INVOICE_TYPE + " = 'pre_invoice' and "+DEL_STATUS_UPDATE + " = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setSalesId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactionCurrency(cursor.getString(cursor.getColumnIndex(TRANS_CURRENCY)));
                data.setTransactionAmt(cursor.getString(cursor.getColumnIndex(TRANS_AMT)));
                data.setConversionFactor(cursor.getString(cursor.getColumnIndex(CONVERSION_FACTOR)));
                //  data.setNdreasoinid(cursor.getString(cursor.getColumnIndex(ND_REASON)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int updateDelStatus(int pkey) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DEL_STATUS_UPDATE, "Y");
        updated = db.update(TABLE_NEW_DELIVERY_HEADER, contentValues, ID + " = " + pkey, null);
        db.close();
        return updated;
    }
    public static void deleteDeliveryVoid(String dspId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_DELIVERY_HEADER,DSP_ID + " = "+ dspId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<DeliveryHeaderArrayList> getAllDeliveryHeaderforPDF(String cus_id, String transid) {

        ArrayList<DeliveryHeaderArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT id,transaction_id,invoice_id,oty_id,delivery_number,delnote_invoicetype,delivery_number_loadin,delivery_number," +
                "dlnid,cus_id,sub_total,vat,transaction_date,total_amount,received_amount,upload_status,payment_type,dsp_id,remark," +
                "created_date_time,created_date,ifnull(lpo_number,'') as lpo_number,delivey_status,transaction_time,departmentid," +
                "price_change_flag,type,invoice_type FROM " + TABLE_NEW_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?"  + " AND  " +
                DSP_ID + " = ?  " +
                " ORDER BY CREATED_DATE_TIME DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cus_id,transid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderArrayList data = new DeliveryHeaderArrayList();
                data.setDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setOrderNo(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDispatch_id(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setInvoiceStatus(cursor.getString(cursor.getColumnIndex(INVOICE_TYPE)));
                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));
                data.setHeadId(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTotal_amount(cursor.getString(cursor.getColumnIndex("total_amount")));
                data.setCusId(cus_id);
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }
}

