package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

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
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class PartialDeliveryApprovalHeaderTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_PARTIAL_DELIVERY_APPROVAL = "tb_partial_delivery_approval_header";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
    private static final String DELIVERY_NUMBER = "delivery_number";
    private static final String DELIVERY_NUMBER_LOADIN = "delivery_number_loadin";
    private static final String DLN_ID = "dlnId";
    private static final String CUS_ID = "cus_id";
    private static final String USR_ID = "usr_id";
    private static final String SALES_NUMBER = "sales_number";
    private static final String TRANSACTION_DATE = "transaction_date";
    private static final String TRANSACTION_TIME = "transaction_time";
    private static final String SUB_TOTAL = "sub_total";
    private static final String VAT = "vat";
    private static final String TOTAL_INVOICE_AMOUNT = "total_invoice_amount";
    private static final String TOTAL_SALES_AMOUNT = "total_sales_amount";
    private static final String TOTAL_RETURN_AMOUNT = "total_return_amount";
    private static final String TOTAL_GOOD_RETURN_AMOUNT = "total_good_return_amount";
    private static final String TOTAL_BAD_RETURN_AMOUNT = "total_bad_return_amount";
    private static final String TOTAL_SALES_VAT_AMOUNT = "total_sales_vat_amount";
    private static final String TOTAL_GOOD_RETURN_VAT_AMOUNT = "total_good_return_vat_amount";
    private static final String TOTAL_BAD_RETURN_VAT_AMOUNT = "total_bad_return_vat_amount";
    private static final String TOTAL_FREE_SAMPLE_AMOUNT = "total_free_sample_amount";
    private static final String TOTAL_INVOICE_BALANCE = "total_invoice_balance";
    private static final String TOTAL_AMOUNT_PAID = "total_amount_paid";
    private static final String TOTAL_DISCOUNT_AMOUNT = "total_discount_amount";
    private static final String IS_PARTIALLY_DELIVERED = "is_partially_delivered";
    private static final String REMARKS = "remarks";
    private static final String ORDER_ID = "order_id";
    private static final String INVOICE_ID = "invoice_id";
    private static final String DSP_DELIVERY_TYPE = "dsp_delivery_type";
    private static final String DELIVERY_TYPE = "delivery_type";
    private static final String DELIVERY_STATUS = "delivery_status";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String ISUPDATED = "is_update";
    private static final String DSP_ID = "dsp_id";
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String LPO_NUMBER = "lpo_number";
    private static final String TYPE = "type";
    private static final String DEPARTMENT_ID = "department_id";
    private static final String IS_PICKUP_ORDERS = "is_pickup_orders";
    private static final String ACTION_DONE_STATUS = "action_done_status";
    private static final String SAL_ID = "sal_id";
    private static final String DSP_ORD_ID = "dsp_ord_id";
    private static final String PAYMENT_TYPE = "payment_type";



    //Create table query
    private static final String CREATE_PARTIAL_DELIVERY_APPROVAL = "CREATE TABLE " + TABLE_PARTIAL_DELIVERY_APPROVAL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + DELIVERY_NUMBER + " TEXT,"
            + DELIVERY_NUMBER_LOADIN + " TEXT,"
            + DLN_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + USR_ID + " TEXT,"
            + SALES_NUMBER + " TEXT,"
            + SUB_TOTAL + " DOUBLE,"
            + VAT + " DOUBLE,"
            + TOTAL_INVOICE_AMOUNT + " DOUBLE,"
            + TOTAL_SALES_AMOUNT + " DOUBLE,"
            + TOTAL_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_GOOD_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_AMOUNT + " DOUBLE,"
            + TOTAL_SALES_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_GOOD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_FREE_SAMPLE_AMOUNT + " DOUBLE,"
            + TOTAL_INVOICE_BALANCE + " DOUBLE,"
            + TOTAL_AMOUNT_PAID + " DOUBLE,"
            + TOTAL_DISCOUNT_AMOUNT + " DOUBLE,"
            + REMARKS + " TEXT,"
            + ORDER_ID + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + DELIVERY_TYPE + " TEXT,"
            + DSP_DELIVERY_TYPE + " TEXT,"
            + DELIVERY_STATUS + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + ISUPDATED + " TEXT,"
            + DSP_ID + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + IS_PARTIALLY_DELIVERED + " TEXT,"
            + MODE + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + DEPARTMENT_ID + " TEXT,"
            + ACTION_DONE_STATUS + " TEXT,"
            + TYPE + " TEXT,"
            + IS_PICKUP_ORDERS + " TEXT,"
            + SAL_ID + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + DSP_ORD_ID + " TEXT"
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

        db.execSQL(CREATE_PARTIAL_DELIVERY_APPROVAL);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_PARTIAL_DELIVERY_APPROVAL);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PARTIAL_DELIVERY_APPROVAL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PARTIAL_DELIVERY_APPROVAL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void updateDeliveryOrderID(long pkey,String invoiceId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
       //     values.put(ORDER_ID,orderId);
            values.put(INVOICE_ID,invoiceId);
           // values.put(SALES_NUMBER,orderId);
            db.update(TABLE_PARTIAL_DELIVERY_APPROVAL,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static long insertNewSalesHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            db.execSQL("delete from "+ TABLE_PARTIAL_DELIVERY_APPROVAL +" where dsp_id = "+model.getDspId());
            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusId());
            values.put(USR_ID, model.getUsrId());
            values.put(DELIVERY_NUMBER, model.getDelverynumber());
            values.put(DELIVERY_NUMBER_LOADIN, model.getDeliveryNumberLoadIn());
            values.put(DLN_ID, model.getDlnId());
            values.put(SUB_TOTAL, model.getSubTotal());
            values.put(TOTAL_SALES_AMOUNT, model.getSubTotal());
            values.put(TOTAL_SALES_VAT_AMOUNT, model.getVat());
            values.put(VAT, model.getVat());
            values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
            values.put(ORDER_ID, model.getOrder_Id());
            values.put(INVOICE_ID, model.getInvoiceId());
            values.put(DELIVERY_TYPE, model.getDeliveyType());
            values.put(DSP_ID, model.getDspId());
            values.put(DSP_DELIVERY_TYPE, model.getDsp_DeliveryType());
            values.put(IS_PARTIALLY_DELIVERED, model.getIsPartiallyDelivered());
            values.put(DELIVERY_STATUS, model.getDeliveryStatus());
            values.put(SAL_ID, model.getSalId());
            values.put(DSP_ORD_ID, model.getDsp_ord_id());
           // values.put(LPO_NUMBER, model.getLpoNumber());
           // values.put(DEPARTMENT_ID, model.getDepartmentId());
           // values.put(IS_PICKUP_ORDERS, model.getIsPickupOrders());
            values.put(TYPE, model.getType());
            values.put(ACTION_DONE_STATUS, "N");
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(MODE, model.getMode());
            values.put(GEO_CODE,model.getGeoCode());
            values.put(GEO_NAME,model.getGeoName());
            values.put(PAYMENT_TYPE,model.getPayment_type());

            pKey = (long) db.insert(TABLE_PARTIAL_DELIVERY_APPROVAL, null, values);

            db.setTransactionSuccessful();
        } catch(Exception e){
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally{
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

//
//


    public static int updateIsUpdateStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(ISUPDATED, status);
        updated = db.update(TABLE_PARTIAL_DELIVERY_APPROVAL, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static int updateActionDoneStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(ACTION_DONE_STATUS, status);
        updated = db.update(TABLE_PARTIAL_DELIVERY_APPROVAL, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static int updateDeliveryStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DELIVERY_STATUS, status);
        updated = db.update(TABLE_PARTIAL_DELIVERY_APPROVAL, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }

//    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String cusId) {
//
//        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " +  CUS_ID + " = "+cusId+" and " + DELIVERY_STATUS +" in('PD','TC','AT') and " + ACTION_DONE_STATUS + " = 'N'";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SalesHeaderDataModel data = new SalesHeaderDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
//                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
//                data.setDelverynumber(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
//                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
//                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
//                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
//                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
//                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
//                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
//                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
//                data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
//                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
//                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
//                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
//                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
//                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
//                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
//                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
//                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
//                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
//                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
//                data.setIsPartiallyDelivered(cursor.getString(cursor.getColumnIndex(IS_PARTIALLY_DELIVERED)));
//                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
//                data.setOrder_Id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
//                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
//                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
//                data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
//                data.setIsPickupOrders(cursor.getString(cursor.getColumnIndex(IS_PICKUP_ORDERS)));
//                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//
//    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderDatawithtranidcusid(String transId,String cusId) {
//
//        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " +  CUS_ID + " = "+cusId+" and " + TRANSACTION_ID + " = "+transId+"";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SalesHeaderDataModel data = new SalesHeaderDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
//                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
//                data.setDelverynumber(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
//                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
//                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
//                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
//                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
//                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
//                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
//                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
//                data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
//                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
//                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
//                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
//                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
//                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
//                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
//                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
//                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
//                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
//                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
//                data.setIsPartiallyDelivered(cursor.getString(cursor.getColumnIndex(IS_PARTIALLY_DELIVERED)));
//                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
//                data.setOrder_Id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
//                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
//                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
//                data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
//                data.setIsPickupOrders(cursor.getString(cursor.getColumnIndex(IS_PICKUP_ORDERS)));
//                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
//
//
//    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderDatawithtranidcusidNew(String transId,String cusId,String dspID) {
//
//        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " +  DSP_ID + " = "+dspID+" and " +  CUS_ID + " = "+cusId+" and " + TRANSACTION_ID + " = "+transId+"";
//
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SalesHeaderDataModel data = new SalesHeaderDataModel();
//                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
//                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
//                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
//                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
//                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
//                data.setDelverynumber(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
//                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
//                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
//                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
//                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
//                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
//                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
//                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
//                data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
//                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
//                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
//                data.setVat(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
//                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
//                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
//                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
//                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
//                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
//                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
//                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
//                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
//                data.setIsPartiallyDelivered(cursor.getString(cursor.getColumnIndex(IS_PARTIALLY_DELIVERED)));
//                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
//                data.setOrder_Id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
//                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
//                data.setLpoNumber(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
//                data.setDepartmentId(cursor.getString(cursor.getColumnIndex(DEPARTMENT_ID)));
//                data.setIsPickupOrders(cursor.getString(cursor.getColumnIndex(IS_PICKUP_ORDERS)));
//                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }

    public static ArrayList<SalesHeaderDataModel> getNotUploadData() {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + UPLOAD_STATUS + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setGeoCode(cursor.getString(cursor.getColumnIndex(GEO_CODE)));
                data.setGeoName(cursor.getString(cursor.getColumnIndex(GEO_NAME)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static  void deleteCollection(long pKey){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PARTIAL_DELIVERY_APPROVAL,TRANSACTION_ID + " = "+ pKey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  void deletetrxnhdr(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PARTIAL_DELIVERY_APPROVAL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateUploadStatus(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS,"Y");
            db.update(TABLE_PARTIAL_DELIVERY_APPROVAL,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int IsItemExistsInDb(String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + DSP_ID+ " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(DSP_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int IsItemExistsInDbDelivery(String dspId) {

        int isExits = 0;
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + DSP_ID+ " = ? and " +DELIVERY_STATUS +" in('PD','TC','AT') and " + ACTION_DONE_STATUS + " = 'N'" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{dspId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(DSP_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static int isApproval(String cusId) {
        int id = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + CUS_ID + " = ? and " + ACTION_DONE_STATUS + " = 'N'";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{cusId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return id;
    }

    public static void deletePartialDelivery(String dlnid){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PARTIAL_DELIVERY_APPROVAL,DSP_ID + " = "+ dlnid,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getcld_clr_id(String dlnid) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + DSP_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                GoodReturnID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return GoodReturnID;
    }
    public static String getApprovalStatus(String dspId) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " + DSP_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                GoodReturnID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return GoodReturnID;
    }
    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderDatawithtranidcusidNew(String transId,String cusId,String dspID) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " +  DSP_ID + " = "+dspID+" and " +  CUS_ID + " = "+cusId+" and " + TRANSACTION_ID + " = "+transId+"";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setDelverynumber(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
                data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setIsPartiallyDelivered(cursor.getString(cursor.getColumnIndex(IS_PARTIALLY_DELIVERED)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setOrder_Id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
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
    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String cusId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PARTIAL_DELIVERY_APPROVAL + " WHERE " +  CUS_ID + " = "+cusId+" and " + DELIVERY_STATUS +" in('PD','TC','AT') and " + ACTION_DONE_STATUS + " = 'N'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setDelverynumber(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setDlnId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER_LOADIN)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setDeliveyType(cursor.getString(cursor.getColumnIndex(DELIVERY_TYPE)));
                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex(DSP_DELIVERY_TYPE)));
                data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_BALANCE)));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setIsPartiallyDelivered(cursor.getString(cursor.getColumnIndex(IS_PARTIALLY_DELIVERED)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setOrder_Id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
                data.setInvoiceId(cursor.getString(cursor.getColumnIndex(INVOICE_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setSalId(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setDsp_ord_id(cursor.getString(cursor.getColumnIndex(DSP_ORD_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}

