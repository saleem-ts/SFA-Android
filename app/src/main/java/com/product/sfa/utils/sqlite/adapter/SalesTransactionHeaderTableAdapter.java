package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class SalesTransactionHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_HEADER = "tb_trxnhdr";

    private static final String TRANSACTION_ID = "transaction_id";
    //Columns
    private static final String ID = "id";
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
    private static final String REMARKS = "remarks";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String UPLOAD_STATUS = "upload_status";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String GEO_CODE  = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String ORD_ID = "ord_ID";
    private static final String KEY1 = "Genkey";
    private static final String PASS = "pass";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";

    private static final String ALT_INV_NUMBER = "altinvnumber";
    private static final String REQ_ID = "req_id";
    private static final String SCHEDULE_RETURN_REQ_ID = "schedule_return_req_id";
    private static final String MUST_SELL_TRANS_ID = "must_sell_trans_id";
    private static final String RETURN_TYPE = "return_Type";
    private static final String INV_TYPE = "inv_type";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";
    private static final String GR_RETURNPRICECHANGEAPPROVAL_HEADERID = "Gr_ret_pricechangeapproval_headerid";
    private static final String BR_RETURNPRICECHANGEAPPROVAL_HEADERID = "Br_ret_pricechangeapproval_headerid";
    private static final String GR_OP_SC_RETURNAPPROVAL_HEADERID = "Gr_op_sc_returnapproval_headerid";
    private static final String BR_OP_SC_RETURNAPPROVAL_HEADERID = "Br_op_sc_returnapproval_headerid";
    private static final String GR_RES_RETURNAPPROVAL_HEADERID = "Gr_Res_Returnapproval_headerid";
    private static final String BR_RES_RETURNAPPROVAL_HEADERID = "Br_Res_Returnapproval_headerid";
    private static final String DOCUMENT_TYPECHANGE_APPROVALID = "document_type_change_approvalid";
    private static final String PAYMENT_TYPECHANGE_APPROVALID = "payment_type_change_approvalid";
//    private static final String PRICECHANGE_APPROVALID = "pricechange_approvalid";
    private static final String PD_APPROVALID = "pd_approvalid";

    private static final String PCH_ID = "pch_ID";
    private static final String MSA_ID = "msa_id";

    private static final String OOA_ID = "ooa_ID";



    //Create table query
    private static final String CREATE_SALES_TRANSACTION_HEADER = "CREATE TABLE " + TABLE_SALES_TRANSACTION_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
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
            + PAYMENT_TYPE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + ORD_ID + " TEXT,"
            + MODE + " TEXT,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + ALT_INV_NUMBER + " TEXT,"
            + REQ_ID + " TEXT,"
            + SCHEDULE_RETURN_REQ_ID + " TEXT,"
            + MUST_SELL_TRANS_ID + " TEXT,"
            + RETURN_TYPE + " TEXT,"
            + INV_TYPE + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + GR_RES_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + BR_RES_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + PCH_ID + " TEXT DEFAULT '',"
            + MSA_ID + " TEXT DEFAULT '',"
            + GR_RETURNPRICECHANGEAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + BR_RETURNPRICECHANGEAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + GR_OP_SC_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + BR_OP_SC_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + DOCUMENT_TYPECHANGE_APPROVALID + " TEXT DEFAULT '',"
            + PAYMENT_TYPECHANGE_APPROVALID + " TEXT DEFAULT '',"
//            + PRICECHANGE_APPROVALID + " TEXT DEFAULT '',"
            + PD_APPROVALID + " TEXT DEFAULT '',"
            + OOA_ID + " TEXT DEFAULT ''"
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

        db.execSQL(CREATE_SALES_TRANSACTION_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_TRANSACTION_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_TRANSACTION_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertNewSalesHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsSalesHeaderExits(model.getTransactionID(), db);
            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTransactionID());
                values.put(CUS_ID, model.getCusId());
                values.put(USR_ID, model.getUsrId());
                values.put(PAYMENT_TYPE, model.getPayment_type());
                values.put(SCHEDULE_RETURN_REQ_ID, model.getScheduledRequestNumber());
                values.put(RETURN_TYPE, model.getRetType());

                values.put(VAT, "0");
                values.put(TOTAL_INVOICE_AMOUNT, "0");
                values.put(TOTAL_SALES_AMOUNT, "0");
                values.put(TOTAL_RETURN_AMOUNT, "0");
                values.put(TOTAL_GOOD_RETURN_AMOUNT, "0");
                values.put(TOTAL_BAD_RETURN_AMOUNT, "0");
                values.put(TOTAL_SALES_VAT_AMOUNT, "0");
                values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, "0");
                values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, "0");
                values.put(TOTAL_FREE_SAMPLE_AMOUNT, "0");
                values.put(TOTAL_INVOICE_BALANCE, "0");
                values.put(TOTAL_AMOUNT_PAID, "0");
                values.put(TOTAL_DISCOUNT_AMOUNT, "0");
                values.put(KEY1, "");
                values.put(PASS, "");
                values.put(CREDITLIMITKEY1, "");
                values.put(CREDITLIMITPASS, "");
                values.put(OVERRIDETYPE, "");


            }
            else {
                //values.put(SALES_NUMBER, model.getSaleNumber());
                // values.put(SUB_TOTAL, model.getSubTotal());
                //values.put(VAT, model.getVat());
                // values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
                //values.put(TOTAL_SALES_AMOUNT, model.getTotalSalesAmt());
                //values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
                //values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
                //values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
                // values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
                // values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
                // values.put(TOTAL_AMOUNT_PAID, model.getTotalAmoutPaid());
                // values.put(TOTAL_DISCOUNT_AMOUNT, model.getTotalDiscountAmt());
                //values.put(REMARKS, model.getRemarks());

                //db.update(TABLE_SALES_TRANSACTION_HEADER, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                //String SQL= "UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET SA = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_AMOUNT =  " + model.getTotalSalesAmt()  + "  WHERE ID = '"+tranid+"'");
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_AMOUNT = " + model.getTotalGoodReturnAmt()  + "  WHERE ID = '"+tranid+"'");
                //db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_AMOUNT = " + model.getTotalBadReturnAmt()  + "  WHERE ID = '"+tranid+"'");
            }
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
            values.put(MUST_SELL_TRANS_ID,model.getMust_sell_transId());
            if (model.getOrd_ID() != null && !model.getOrd_ID().isEmpty() && !model.getOrd_ID().equals("null"))
            {
                values.put(ORD_ID, model.getOrd_ID());
            }
            else
            {
                values.put(ORD_ID,"0");
            }
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(RETURN_TYPE, model.getRetType());
            values.put(DELNOTE_INVOICETYPE, model.getDelNoteInvoiceType());
            values.put(DOCUMENT_TYPECHANGE_APPROVALID, model.getDocumentTypeChangeApprovalID());
            values.put(PAYMENT_TYPECHANGE_APPROVALID, model.getPaymentTermsChangeApprovalID());
//            values.put(PRICECHANGE_APPROVALID, model.getPriceChangeApprovalID());

            if (tranid == 0) {

                pKey = (long) db.insert(TABLE_SALES_TRANSACTION_HEADER, null, values);
            } else {
                db.update(TABLE_SALES_TRANSACTION_HEADER, values, TRANSACTION_ID + " = ?", new String[]{model.getTransactionID()});
                pKey= Long.parseLong(model.getTransactionID());
            }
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


    public static void updateCreditlimitOverrideData(String key,String pass,String overridetype){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(CREDITLIMITKEY1,key);
            values.put(CREDITLIMITPASS,pass);
            values.put(OVERRIDETYPE,overridetype);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateCreditlimitOverrideData(SQLiteDatabase db, String key,String pass,String overridetype){

            ContentValues values = new ContentValues();
            values.put(CREDITLIMITKEY1,key);
            values.put(CREDITLIMITPASS,pass);
            values.put(OVERRIDETYPE,overridetype);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);

    }


    public static void updateCreditDaysOverrideData(String key,String pass,String overridetype){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(KEY1,key);
            values.put(pass,pass);
            values.put(OVERRIDETYPE,overridetype);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updatePCH_ID(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(PCH_ID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateMSA_ID(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(MSA_ID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateOOA_ID(String id) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(OOA_ID, id);
            db.update(TABLE_SALES_TRANSACTION_HEADER, values, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatePDArrovalID(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(PD_APPROVALID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



        public static void updateHeaderAmount(double vat,double subtotal,double total){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VAT,vat);
            values.put(TOTAL_SALES_VAT_AMOUNT,vat);
            values.put(SUB_TOTAL,subtotal);
            values.put(TOTAL_INVOICE_AMOUNT,total);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateDiscAmount(double disc){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(TOTAL_DISCOUNT_AMOUNT,disc);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static long IsSalesHeaderExits(String tranID, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static long GetSalesHeaderID(String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
          final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }
    public static long GetSalesHeaderID(SQLiteDatabase db, String tranID) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return isTranExits;
    }


    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String transactionId) {


        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                //data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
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
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
             //   data.setOverridetype(cursor.getString(cursor.getColumnIndex("overridetype")));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setScheduledRequestNumber(cursor.getString(cursor.getColumnIndex(SCHEDULE_RETURN_REQ_ID)));
                data.setMust_sell_transId(cursor.getString(cursor.getColumnIndex(MUST_SELL_TRANS_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                data.setInvType(cursor.getString(cursor.getColumnIndex(INV_TYPE)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));
                model.add(data);
                cursor.close();
              cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(SQLiteDatabase db, String transactionId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                //data.setTotalReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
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
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                //   data.setOverridetype(cursor.getString(cursor.getColumnIndex("overridetype")));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setScheduledRequestNumber(cursor.getString(cursor.getColumnIndex(SCHEDULE_RETURN_REQ_ID)));
                data.setMust_sell_transId(cursor.getString(cursor.getColumnIndex(MUST_SELL_TRANS_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                data.setInvType(cursor.getString(cursor.getColumnIndex(INV_TYPE)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));
                data.setGr_Res_Returnapproval_headerid(cursor.getString(cursor.getColumnIndex(GR_RES_RETURNAPPROVAL_HEADERID)));
                data.setBr_Res_Returnapproval_headerid(cursor.getString(cursor.getColumnIndex(BR_RES_RETURNAPPROVAL_HEADERID)));
                data.setPch_ID(cursor.getString(cursor.getColumnIndex(PCH_ID)));
                data.setMsa_id(cursor.getString(cursor.getColumnIndex(MSA_ID)));
                data.setOoa_ID(cursor.getString(cursor.getColumnIndex(OOA_ID)));
                data.setGROp_SC_ReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(GR_OP_SC_RETURNAPPROVAL_HEADERID)));
                data.setBROp_Sc_ReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(BR_OP_SC_RETURNAPPROVAL_HEADERID)));
                data.setGRPriceChangeReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(GR_RETURNPRICECHANGEAPPROVAL_HEADERID)));
                data.setBRPriceChangeReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(BR_RETURNPRICECHANGEAPPROVAL_HEADERID)));
                data.setDocumentTypeChangeApprovalID(cursor.getString(cursor.getColumnIndex(DOCUMENT_TYPECHANGE_APPROVALID)));
                data.setPaymentTermsChangeApprovalID(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPECHANGE_APPROVALID)));
//                data.setPriceChangeApprovalID(cursor.getString(cursor.getColumnIndex(PRICECHANGE_APPROVALID)));
                data.setPdApprovalID(cursor.getString(cursor.getColumnIndex(PD_APPROVALID)));

                model.add(data);
                cursor.moveToNext();

            }
            cursor.close();
        }

        // db.close();
        return model;
    }

    public static ArrayList<SalesHeaderDataModel> getNotUploadData() {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + UPLOAD_STATUS + " = ?";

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

                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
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
            db.delete(TABLE_SALES_TRANSACTION_HEADER,TRANSACTION_ID + " = "+ pKey,null);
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
            db.delete(TABLE_SALES_TRANSACTION_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deletetrxnhdr(SQLiteDatabase db){




            db.delete(TABLE_SALES_TRANSACTION_HEADER,null,null);


        // db.close();
    }

    public static void updateSalesNumber(long pkey,String collectionNumber,String altinvnumber){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SALES_NUMBER,collectionNumber);
            values.put(ALT_INV_NUMBER,altinvnumber);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getSalesNumber(String transID) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                GoodReturnID = cursor.getString(cursor.getColumnIndex(SALES_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return GoodReturnID;
    }

    public static void updateSalesNumberforReturnonly(String sal_number){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SALES_NUMBER,sal_number);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateInvoiceAmount(String pkey,Double invamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_INVOICE_AMOUNT = " + invamt  + "  WHERE TRANSACTION_ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesVatAmount(long pkey,Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_VAT_AMOUNT =   " + vatamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesVatAmountNew(Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_VAT_AMOUNT =   " + vatamt  + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateVatNew(Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET VAT =   " + vatamt  + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSubTotalNew(Double subtotal){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET SUB_TOTAL =   " + subtotal  + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateGoodReturnVatAmount(long pkey,Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_VAT_AMOUNT =  " + vatamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateGoodReturnVatAmountNew(Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_VAT_AMOUNT =  " + vatamt  + " ");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateBadReturnVatAmount(long pkey,Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_VAT_AMOUNT = " + vatamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBadReturnVatAmountNew(Double vatamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_VAT_AMOUNT = " + vatamt  + " ");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateSalesAmount(long pkey,Double salesamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_AMOUNT =  " + salesamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesAmountnew(Double salesamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_SALES_AMOUNT =  " + salesamt  + "  ");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static void updateGoodReturnAmount(long pkey,Double goodretamt){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_AMOUNT =  " + goodretamt  + "  WHERE ID = '"+pkey+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static void updateGoodReturnAmountNew(Double goodretamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_GOOD_RETURN_AMOUNT =  " + goodretamt  + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBadReturnAmount(long pkey,Double badretamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_AMOUNT =  " + badretamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateBadReturnAmountNew(Double badretamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_BAD_RETURN_AMOUNT =  " + badretamt  + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateFreeGoodAmount(long pkey,Double FGamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_SALES_TRANSACTION_HEADER+" SET TOTAL_FREE_SAMPLE_AMOUNT =  " + FGamt  + "  WHERE ID = '"+pkey+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateSalesHeaderData(long pkey,String subTotal){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SUB_TOTAL,subTotal);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,ID + " = "+ pkey,null);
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
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleId(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? AND " + TOTAL_SALES_AMOUNT + " > 0";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String getSingleIdServiceJob(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }

    public static String getSingleGRReturnId(String transID) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? AND " + TOTAL_GOOD_RETURN_AMOUNT + " < 0";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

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

    public static String getSingleBRReturnId(String transID) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? AND " + TOTAL_BAD_RETURN_AMOUNT + " < 0";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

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
    public static String getSingleFOCId(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? AND " + TOTAL_FREE_SAMPLE_AMOUNT + " > 0";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static String getId(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }


    public static long insertScheduledReturnHeader(ReturnDataModel model) {
        final SQLiteDatabase db = open();
        long pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            long tranid = IsSalesHeaderExits(model.getTrasaction_ID(), db);
            if (tranid == 0) {
                values.put(TRANSACTION_ID, model.getTrasaction_ID());
                values.put(CUS_ID, model.getCusId());
                values.put(SALES_NUMBER, model.getReturnNumber());
                values.put(REQ_ID, model.getRequestId());
                pKey = (long) db.insert(TABLE_SALES_TRANSACTION_HEADER, null, values);
            } else {
                db.update(TABLE_SALES_TRANSACTION_HEADER, values, TRANSACTION_ID + " = ?", new String[]{model.getTrasaction_ID()});
                pKey= Long.parseLong(model.getTrasaction_ID());
            }
            db.setTransactionSuccessful();
        } catch(Exception e){
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally{
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static long GetHeaderIDNew() {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT ID FROM " + TABLE_SALES_TRANSACTION_HEADER + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }

    public static long GetHeaderID() {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT ID FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }

    public static String GetInvoiceID() {

        String isTranExits = "";
        // Select All Query
        String selectQuery = "SELECT sales_number FROM " + TABLE_SALES_TRANSACTION_HEADER + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = cursor.getString(cursor.getColumnIndex(SALES_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }



    public static String GoodReturnAmount() {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM  TABLE_SALES_TRANSACTION_HEADER " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static void updateGoodReturnAmountforScheduled(String type,long pkey, Double goodretamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Retrieve the current TOTAL_GOOD_RETURN_AMOUNT using an alias
            Cursor cursor = db.rawQuery("SELECT TOTAL_GOOD_RETURN_AMOUNT AS CURRENT_AMOUNT FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE   ID = '" + pkey + "'", null);
            double currentAmount = 0;
            if (cursor.moveToFirst()) {
                // Get the value from the correct column using the alias
                currentAmount = cursor.getDouble(cursor.getColumnIndex("CURRENT_AMOUNT"));
            }
            cursor.close();

            // Update TOTAL_GOOD_RETURN_AMOUNT with the sum of current amount and goodretamt
            double newAmount = currentAmount + goodretamt;
            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_GOOD_RETURN_AMOUNT = " + newAmount + " WHERE   ID = '" + pkey + "'");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }



    public static void updateBadReturnAmountforScheduled(String type,long pkey, Double badretamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Retrieve the current TOTAL_GOOD_RETURN_AMOUNT using an alias
            Cursor cursor = db.rawQuery("SELECT TOTAL_BAD_RETURN_AMOUNT AS CURRENT_AMOUNT FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE   ID = '" + pkey + "'", null);
            double currentAmount = 0;
            if (cursor.moveToFirst()) {
                // Get the value from the correct column using the alias
                currentAmount = cursor.getDouble(cursor.getColumnIndex("CURRENT_AMOUNT"));
            }
            cursor.close();

            // Update TOTAL_GOOD_RETURN_AMOUNT with the sum of current amount and goodretamt
            double newAmount = currentAmount + badretamt;
            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_BAD_RETURN_AMOUNT = " + newAmount + " WHERE   ID = '" + pkey + "'");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }


    public static void updateGoodReturnAmountReduce(Double goodretamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_GOOD_RETURN_AMOUNT = TOTAL_GOOD_RETURN_AMOUNT+" + goodretamt + " ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static void updateGoodReturnVatReduce(Double vatamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_GOOD_RETURN_VAT_AMOUNT = TOTAL_GOOD_RETURN_VAT_AMOUNT+" + vatamt + " ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }


    public static void updateBadReturnAmountReduce(Double badretamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_BAD_RETURN_AMOUNT = TOTAL_BAD_RETURN_AMOUNT+" + badretamt + " ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }
    public static void updateBadReturnVatReduce(Double vatamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_BAD_RETURN_VAT_AMOUNT = TOTAL_BAD_RETURN_VAT_AMOUNT+" + vatamt + " ");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static void updateGoodReturnAmount(long pkey, Double goodretamt) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {


            db.execSQL("UPDATE " + TABLE_SALES_TRANSACTION_HEADER + " SET TOTAL_GOOD_RETURN_AMOUNT = " + goodretamt + " WHERE ID = '" + pkey + "'");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static String getInvoiceNumber() {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(SALES_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static void updateScheduleReturnNumber(long pkey,String returnNumber) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(SCHEDULE_RETURN_REQ_ID, returnNumber);
        // updating row

        db.update(TABLE_SALES_TRANSACTION_HEADER,values,ID + " = "+ pkey,null);
        db.close();
        //return status;
    }


    public static Double getTotalInvoiceAmount() {

        Double invamt = 0.00;
        // Select All Query
        String selectQuery = "SELECT TOTAL_INVOICE_AMOUNT FROM " + TABLE_SALES_TRANSACTION_HEADER + "  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                invamt = cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return invamt;
    }


    public static void updateHeaderAmountvalue(double subtotal,double vat,double disc,double total,double salamt,double bramt,double gramt,
                                               double salamtvat,double bramtvat,double gramtvat){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SUB_TOTAL,subtotal);
            values.put(VAT,vat);
            values.put(TOTAL_DISCOUNT_AMOUNT,disc);
            values.put(TOTAL_INVOICE_AMOUNT,total);
            values.put(TOTAL_SALES_AMOUNT,salamt);
            values.put(TOTAL_BAD_RETURN_AMOUNT,bramt);
            values.put(TOTAL_GOOD_RETURN_AMOUNT,gramt);
            values.put(TOTAL_SALES_VAT_AMOUNT,salamtvat);
            values.put(TOTAL_BAD_RETURN_VAT_AMOUNT,bramtvat);
            values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT,gramtvat);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getOverridetype(String transID) {

        String overridetype = "";
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + SALES_NUMBER
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                overridetype = cursor.getString(cursor.getColumnIndex(OVERRIDETYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return overridetype;
    }
    public static String getOverridetype(SQLiteDatabase db, String transID) {

        String overridetype = "";
        // Select All Query

        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_HEADER + " WHERE " + SALES_NUMBER
                + " = ? ";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                overridetype = cursor.getString(cursor.getColumnIndex(OVERRIDETYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return overridetype;
    }

    public static void updateType(String type){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(INV_TYPE,type);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateBROpenReturnApprovalId(String id) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(BR_OP_SC_RETURNAPPROVAL_HEADERID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();


    }

    public static void updateOpenReturnApprovalId(String id){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(GR_OP_SC_RETURNAPPROVAL_HEADERID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();


    }

    public static void updateSceduleReturnApprovalId(String ApprovalID) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(GR_OP_SC_RETURNAPPROVAL_HEADERID, ApprovalID);
            db.update(TABLE_SALES_TRANSACTION_HEADER, values, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateBRSceduleReturnApprovalId(String ApprovalID) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(BR_OP_SC_RETURNAPPROVAL_HEADERID, ApprovalID);
            db.update(TABLE_SALES_TRANSACTION_HEADER, values, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateGRPricechangeApprovalHeaderId(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(GR_RETURNPRICECHANGEAPPROVAL_HEADERID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBRPricechangeApprovalHeaderId(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(BR_RETURNPRICECHANGEAPPROVAL_HEADERID,id);
            db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        //return status;
    }

    public static void updateResGrReturnApprovalId(String ApprovalID) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(GR_RES_RETURNAPPROVAL_HEADERID, ApprovalID);
        // updating row

        db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
        db.close();
        //return status;
    }

    public static void updateResReturnBrApprovalId(String ApprovalID) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(BR_RES_RETURNAPPROVAL_HEADERID, ApprovalID);
        // updating row

        db.update(TABLE_SALES_TRANSACTION_HEADER,values,null,null);
        db.close();
        //return status;
    }


}
