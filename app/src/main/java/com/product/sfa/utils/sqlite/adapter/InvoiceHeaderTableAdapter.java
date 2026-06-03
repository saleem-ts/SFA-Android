package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class InvoiceHeaderTableAdapter {

    private static final String TAG = "DBInvoiceHeaderAdapters";

    //Table Name
    private static final String TABLE_INVOICE_HEADER = "tb_InvoiceHeader";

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
    private static final String VOID_FLAG = "void_flag";
    private static final String VOID_DATE = "void_date";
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
    private static final String SIGNATURE_IMG = "signature_img";
    private static final String GEO_CODE = "geo_code";
    private static final String GEO_NAME = "geo_name";
    private static final String MODE = "mode";
    private static final String ORD_ID = "ord_ID";
    private static final String IMG_CASH_RECEIPT = "img_cash_receipt";
    private static final String IMG_CASH_RECEIPT_2 = "img_cash_receipt_2";
    private static final String KEY1 = "GenKey";
    private static final String PASS = "Pass";
    private static final String OVERRIDETYPE = "overridetype";
    private static final String CREDITLIMITKEY1 = "creditlimitGenkey";
    private static final String CREDITLIMITPASS = "creditlimitpass";
    private static final String VOIDKEY1 = "voidGenkey";
    private static final String VOIDPASS = "voidpass";
    private static final String DUPL_STATUS = "dupl_status";
    private static final String ALT_INV_NUMBER = "altinvnumber";
    private static final String FG_SEPERATE = "fg_seperate";
    private static final String SCHEDULE_RETURN_REQ_ID = "schedule_return_req_id";
    private static final String MUST_SELL_TRANS_ID = "must_sell_trans_id";
    private static final String LPO_NUMBER = "LPONumber";
    private static final String RETURN_TYPE = "return_Type";
    private static final String TRANSACTION_CURRENCY = "transaction_currency";
    private static final String TRANSACTION_AMT = "transaction_amt";
    private static final String CONVERSION_FACTOR = "conversion_factor";
    private static final String INV_TYPE = "Inv_Type";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";
    private static final String GR_RES_RETURNAPPROVAL_HEADERID = "Gr_Res_Returnapproval_headerid";
    private static final String BR_RES_RETURNAPPROVAL_HEADERID = "Br_Res_Returnapproval_headerid";
    private static final String PCH_ID = "pch_ID";
    private static final String MSA_ID = "msa_id";
    private static final String OOA_ID = "ooa_ID";
    private static final String GR_RETURNPRICECHANGEAPPROVAL_HEADERID = "Gr_ret_pricechangeapproval_headerid";
    private static final String BR_RETURNPRICECHANGEAPPROVAL_HEADERID = "Br_ret_pricechangeapproval_headerid";
    private static final String GR_OP_SC_RETURNAPPROVAL_HEADERID = "Gr_op_sc_returnapproval_headerid";
    private static final String BR_OP_SC_RETURNAPPROVAL_HEADERID = "Br_op_sc_returnapproval_headerid";
    private static final String DOCUMENT_TYPECHANGE_APPROVALID = "document_type_change_approvalid";
    private static final String PAYMENT_TYPECHANGE_APPROVALID = "payment_type_change_approvalid";
//    private static final String PRICECHANGE_APPROVALID = "pricechange_approvalid";
    private static final String PD_APPROVALID = "pd_approvalid";


    //"CreditAmntOverrideKey",
    //"CreditAmntOverridePass",
    //"CreditDayOverrideKey",
    //"CreditDayOverridePass",
    //"VoidOverrideKey",
    //"VoidOverridePass",

    //Create table query
    private static final String CREATE_INVOICE_HEADER = "CREATE TABLE " + TABLE_INVOICE_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + CUS_ID + " TEXT NOT NULL,"
            + USR_ID + " TEXT,"
            + SALES_NUMBER + " TEXT NOT NULL UNIQUE,"
            + SUB_TOTAL + " DOUBLE,"
            + VAT + " DOUBLE NOT NULL,"
            + TOTAL_INVOICE_AMOUNT + " DOUBLE NOT NULL,"
            + TOTAL_SALES_AMOUNT + " DOUBLE NOT NULL,"
            + TOTAL_RETURN_AMOUNT + " DOUBLE,"
            + VOID_FLAG + " TEXT NOT NULL,"
            + VOID_DATE + " TEXT ,"
            + TOTAL_GOOD_RETURN_AMOUNT + " DOUBLE ,"
            + TOTAL_BAD_RETURN_AMOUNT + " DOUBLE ,"
            + TOTAL_SALES_VAT_AMOUNT + " DOUBLE ,"
            + TOTAL_GOOD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_BAD_RETURN_VAT_AMOUNT + " DOUBLE,"
            + TOTAL_FREE_SAMPLE_AMOUNT + " DOUBLE,"
            + TOTAL_INVOICE_BALANCE + " DOUBLE,"
            + TOTAL_AMOUNT_PAID + " DOUBLE,"
            + TOTAL_DISCOUNT_AMOUNT + " DOUBLE,"
            + REMARKS + " TEXT,"
            + PAYMENT_TYPE + " TEXT NOT NULL,"
            + CREATED_DATE_TIME + " TEXT,"
            + TRANSACTION_DATE + " TEXT,"
            + TRANSACTION_TIME + " TEXT,"
            + UPLOAD_STATUS + " TEXT,"
            + CREATED_DATE + " TEXT NOT NULL,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + SIGNATURE_IMG + " BLOB,"
            + GEO_CODE + " TEXT,"
            + GEO_NAME + " TEXT,"
            + ORD_ID + " TEXT,"
            + MODE + " TEXT,"
            + IMG_CASH_RECEIPT +" BLOB,"
            + IMG_CASH_RECEIPT_2 +" BLOB,"
            + KEY1 + " TEXT,"
            + PASS + " TEXT,"
            + OVERRIDETYPE + " TEXT,"
            + CREDITLIMITKEY1 + " TEXT,"
            + CREDITLIMITPASS + " TEXT,"
            + VOIDKEY1 + " TEXT,"
            + VOIDPASS + " TEXT,"
            + DUPL_STATUS + " TEXT,"
            + ALT_INV_NUMBER + " TEXT,"
            + FG_SEPERATE + " TEXT,"
            + SCHEDULE_RETURN_REQ_ID + " TEXT,"
            + MUST_SELL_TRANS_ID + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + RETURN_TYPE + " TEXT,"
            + TRANSACTION_CURRENCY + " TEXT,"
            + TRANSACTION_AMT + " TEXT,"
            + CONVERSION_FACTOR + " TEXT,"
            + INV_TYPE + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + GR_RES_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + BR_RES_RETURNAPPROVAL_HEADERID + " TEXT DEFAULT '',"
            + PCH_ID + " TEXT DEFAULT '',"
            + MSA_ID + " TEXT DEFAULT '',"
            + OOA_ID + " TEXT DEFAULT '',"
            + GR_RETURNPRICECHANGEAPPROVAL_HEADERID + " TEXT,"
            + BR_RETURNPRICECHANGEAPPROVAL_HEADERID + " TEXT,"
            + GR_OP_SC_RETURNAPPROVAL_HEADERID + " TEXT ,"
            + BR_OP_SC_RETURNAPPROVAL_HEADERID + " TEXT ,"
            + DOCUMENT_TYPECHANGE_APPROVALID + " TEXT DEFAULT '',"
            + PAYMENT_TYPECHANGE_APPROVALID + " TEXT DEFAULT '',"
//            + PRICECHANGE_APPROVALID + " TEXT DEFAULT '',"
            + PD_APPROVALID + " TEXT DEFAULT ''"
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

        db.execSQL(CREATE_INVOICE_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertInvoiceHeader(SalesHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();

            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusId());
            values.put(USR_ID, model.getUsrId());

            values.put(SALES_NUMBER, model.getSaleNumber());
            values.put(SUB_TOTAL, model.getSubTotal());
            values.put(VAT, model.getVat());
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(VOID_FLAG, "0");
            values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
            values.put(TOTAL_SALES_AMOUNT, model.getTotalSalesAmt());
            values.put(TOTAL_SALES_VAT_AMOUNT, model.getTotalSalesVatAmt());
            values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
            values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
            values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, model.getTotalGoodReturnVatAmt());
            values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalBadReturnAmt());
            values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, model.getTotalBadReturnVatAmt());
            values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
            values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
            values.put(TOTAL_AMOUNT_PAID, model.getTotalPaidAmt());
            values.put(TOTAL_DISCOUNT_AMOUNT,0.00);
            values.put(REMARKS, model.getRemarks());
            values.put(LPO_NUMBER, model.getLPO_NUMBER());
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(INV_TYPE, model.getInvType());


            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(MODE, model.getMode());
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoName());
            values.put(ORD_ID, model.getOrd_ID());
            values.put(IMG_CASH_RECEIPT, model.getImgCashReceipt());
            values.put(IMG_CASH_RECEIPT_2, model.getImgCashReceipt2());
//            byte [] decodedByte3 = Base64.decode(model.getImgCashReceipt(),0);
//            values.put(IMG_CASH_RECEIPT, decodedByte3);
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(DUPL_STATUS,"N");
            values.put(ALT_INV_NUMBER, model.getAltinvnumber());
            values.put(FG_SEPERATE, model.getFgseperate());
            values.put(SCHEDULE_RETURN_REQ_ID, model.getScheduledRequestNumber());
            values.put(MUST_SELL_TRANS_ID, model.getMust_sell_transId());
            values.put(RETURN_TYPE, model.getRetType());
            values.put(TRANSACTION_CURRENCY, model.getTransactionCurrency());
            values.put(TRANSACTION_AMT, model.getTransactionAmt());
            values.put(CONVERSION_FACTOR, model.getConversionFactor());
            values.put(DELNOTE_INVOICETYPE, model.getDelNoteInvoiceType());
            pKey = (int) db.insert(TABLE_INVOICE_HEADER, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }
    public static int insertInvoiceHeader(SQLiteDatabase db, SalesHeaderDataModel model) {

        int pKey = 0;


            ContentValues values = new ContentValues();

            values.put(TRANSACTION_ID, model.getTransactionID());
            values.put(CUS_ID, model.getCusId());
            values.put(USR_ID, model.getUsrId());

            values.put(SALES_NUMBER, model.getSaleNumber());
            values.put(SUB_TOTAL, model.getSubTotal());
            values.put(VAT, model.getVat());
            values.put(PAYMENT_TYPE, model.getPayment_type());
            values.put(VOID_FLAG, "0");
            values.put(TOTAL_INVOICE_AMOUNT, model.getTotalInvoiceAmt());
            values.put(TOTAL_SALES_AMOUNT, model.getTotalSalesAmt());
            values.put(TOTAL_SALES_VAT_AMOUNT, model.getTotalSalesVatAmt());
            values.put(TOTAL_RETURN_AMOUNT, model.getTotalReturnAmt());
            values.put(TOTAL_GOOD_RETURN_AMOUNT, model.getTotalGoodReturnAmt());
            values.put(TOTAL_GOOD_RETURN_VAT_AMOUNT, model.getTotalGoodReturnVatAmt());
            values.put(TOTAL_BAD_RETURN_AMOUNT, model.getTotalBadReturnAmt());
            values.put(TOTAL_BAD_RETURN_VAT_AMOUNT, model.getTotalBadReturnVatAmt());
            values.put(TOTAL_FREE_SAMPLE_AMOUNT, model.getTotalFreeSampleAmt());
            values.put(TOTAL_INVOICE_BALANCE, model.getTotalInvoiceBalance());
            values.put(TOTAL_AMOUNT_PAID, model.getTotalPaidAmt());
            values.put(TOTAL_DISCOUNT_AMOUNT,0.00);
            values.put(REMARKS, model.getRemarks());
            values.put(LPO_NUMBER, model.getLPO_NUMBER());
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(INV_TYPE, model.getInvType());


            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            values.put(TRANSACTION_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TRANSACTION_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
            values.put(UPLOAD_STATUS, "N");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(SIGNATURE_IMG, model.getSignature());
            values.put(MODE, model.getMode());
            values.put(GEO_CODE, model.getGeoCode());
            values.put(GEO_NAME, model.getGeoName());
            values.put(ORD_ID, model.getOrd_ID());
            values.put(IMG_CASH_RECEIPT, model.getImgCashReceipt());
            values.put(IMG_CASH_RECEIPT_2, model.getImgCashReceipt2());
//            byte [] decodedByte3 = Base64.decode(model.getImgCashReceipt(),0);
//            values.put(IMG_CASH_RECEIPT, decodedByte3);
            values.put(KEY1, model.getKey());
            values.put(PASS, model.getPass());
            values.put(CREDITLIMITKEY1, model.getCreditlimitkey());
            values.put(CREDITLIMITPASS, model.getCreditlimitpass());
            values.put(VOIDKEY1, "");
            values.put(VOIDPASS, "");
            values.put(OVERRIDETYPE, model.getOverridetype());
            values.put(DUPL_STATUS,"N");
            values.put(ALT_INV_NUMBER, model.getAltinvnumber());
            values.put(FG_SEPERATE, model.getFgseperate());
            values.put(SCHEDULE_RETURN_REQ_ID, model.getScheduledRequestNumber());
            values.put(MUST_SELL_TRANS_ID, model.getMust_sell_transId());
            values.put(RETURN_TYPE, model.getRetType());
            values.put(TRANSACTION_CURRENCY, model.getTransactionCurrency());
            values.put(TRANSACTION_AMT, model.getTransactionAmt());
            values.put(CONVERSION_FACTOR, model.getConversionFactor());
            values.put(DELNOTE_INVOICETYPE, model.getDelNoteInvoiceType());
            values.put(GR_RES_RETURNAPPROVAL_HEADERID, model.getGr_Res_Returnapproval_headerid());
            values.put(BR_RES_RETURNAPPROVAL_HEADERID, model.getBr_Res_Returnapproval_headerid());
            values.put(PCH_ID, model.getPch_ID());
            values.put(MSA_ID, model.getMsa_id());
            values.put(OOA_ID, model.getOoa_ID());
            values.put(GR_OP_SC_RETURNAPPROVAL_HEADERID, model.getGROp_SC_ReturnApprovalHeaderId());
            values.put(BR_OP_SC_RETURNAPPROVAL_HEADERID, model.getBROp_Sc_ReturnApprovalHeaderId());
            values.put(GR_RETURNPRICECHANGEAPPROVAL_HEADERID, model.getGRPriceChangeReturnApprovalHeaderId());
            values.put(BR_RETURNPRICECHANGEAPPROVAL_HEADERID, model.getBRPriceChangeReturnApprovalHeaderId());
            values.put(DOCUMENT_TYPECHANGE_APPROVALID, model.getDocumentTypeChangeApprovalID());
            values.put(PAYMENT_TYPECHANGE_APPROVALID, model.getPaymentTermsChangeApprovalID());
//            values.put(PRICECHANGE_APPROVALID, model.getPriceChangeApprovalID());
            values.put(PD_APPROVALID, model.getPdApprovalID());
            pKey = (int) db.insert(TABLE_INVOICE_HEADER, null, values);


        // db.close();
        return pKey;
    }


//
//

    public static int IsSalesHeaderExits(String tranID, SQLiteDatabase db) {

        int isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static int GetSalesHeaderID(String tranID) {

        int isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER + " WHERE " + TRANSACTION_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{tranID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isTranExits;
    }

    public static ArrayList<SalesHeaderDataModel> getAllSalesHeaderData(String transactionId) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER + " WHERE " + TRANSACTION_ID + " = ? ORDER BY " + CREATED_DATE_TIME + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setUsrId(cursor.getString(cursor.getColumnIndex(USR_ID)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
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
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex(TRANSACTION_DATE)));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex(UPLOAD_STATUS)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                data.setTransactionCurrency(cursor.getString(cursor.getColumnIndex(TRANSACTION_CURRENCY)));
                data.setTransaction_CurrencyAmt(cursor.getString(cursor.getColumnIndex(TRANSACTION_AMT)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_INVOICE_HEADER + " WHERE " + TRANSACTION_ID + " = ?";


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

    public static int getInvoiceData() {
        int amount = 0;

        String selectQuery = "SELECT Count(*) as count FROM " + TABLE_INVOICE_HEADER + " WHERE " + UPLOAD_STATUS + " = ?" + "";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("count"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

    public static ArrayList<SalesHeaderDataModel> getNotUploadData() {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT h.*,ifnull(d.status,'') as 'deliverystatus' FROM " + TABLE_INVOICE_HEADER + " h left outer join tb_recent_order_delivery_header d on d.ord_id=h.ord_ID WHERE " + UPLOAD_STATUS + " = ?" + "";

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
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex(SUB_TOTAL)));
                data.setVat(cursor.getDouble(cursor.getColumnIndex(VAT)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_FREE_SAMPLE_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_DISCOUNT_AMOUNT)));
                data.setTotalPaidAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setSignature(cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setImgCashReceipt(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT)));
                data.setImgCashReceipt2(cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT_2)));
                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                data.setScheduledRequestNumber(cursor.getString(cursor.getColumnIndex(SCHEDULE_RETURN_REQ_ID)));
                data.setMust_sell_transId(cursor.getString(cursor.getColumnIndex(MUST_SELL_TRANS_ID)));
                data.setDelivery_status(cursor.getString(cursor.getColumnIndex("deliverystatus")));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex(LPO_NUMBER)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RETURN_TYPE)));
                data.setTransactionCurrency(cursor.getString(cursor.getColumnIndex(TRANSACTION_CURRENCY)));
                data.setTransactionAmt(cursor.getString(cursor.getColumnIndex(TRANSACTION_AMT)));
                data.setConversionFactor(cursor.getString(cursor.getColumnIndex(CONVERSION_FACTOR)));
                data.setInvType(cursor.getString(cursor.getColumnIndex(INV_TYPE)));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex(DELNOTE_INVOICETYPE)));

                if(cursor.getString(cursor.getColumnIndex(VOID_FLAG)).equals("0")) {
                    //data.setVoidFlag(null);
                    //data.setVoidDate(null);
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(CREATED_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                else
                {
                    data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                    DateTimeModel dateModel = new DateTimeModel();
                    String datevoid = cursor.getString(cursor.getColumnIndex(VOID_DATE));
                    dateModel.setValue(datevoid);
                    dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                    dateModel.setToFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                    String datevoidNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                    data.setVoidDate(datevoidNewFormat);
                }
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void deleteCollection(int pKey) {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_HEADER, TRANSACTION_ID + " = " + pKey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deletetrxnhdr() {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_HEADER, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesNumber(int pkey, String collectionNumber) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SALES_NUMBER, collectionNumber);
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateTotDsicount(int pkey, Double totdisc) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_DISCOUNT_AMOUNT = TOTAL_DISCOUNT_AMOUNT+  " + totdisc + "  WHERE ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateTotDsicount(SQLiteDatabase db, int pkey, Double totdisc) {





            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_DISCOUNT_AMOUNT = TOTAL_DISCOUNT_AMOUNT+  " + totdisc + "  WHERE ID = " + pkey + "");


        // db.close();
    }







    public static void updateInvoiceAmount(String pkey, Double invamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_INVOICE_AMOUNT = TOTAL_INVOICE_AMOUNT+  " + invamt + "  WHERE TRANSACTION_ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesVatAmount(int pkey, Double vatamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_SALES_VAT_AMOUNT =   " + vatamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateGoodReturnVatAmount(int pkey, Double vatamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_GOOD_RETURN_VAT_AMOUNT =  " + vatamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBadReturnVatAmount(int pkey, Double vatamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_BAD_RETURN_VAT_AMOUNT = " + vatamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateSalesAmount(int pkey, Double salesamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_SALES_AMOUNT =  " + salesamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateGoodReturnAmount(int pkey, Double goodretamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_GOOD_RETURN_AMOUNT =  " + goodretamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBadReturnAmount(int pkey, Double badretamt) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET TOTAL_BAD_RETURN_AMOUNT =  " + badretamt + "  WHERE ID = '" + pkey + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateSalesHeaderData(int pkey, String subTotal) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(SUB_TOTAL, subTotal);
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateUploadStatus(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(UPLOAD_STATUS, "Y");
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deleteInvoiceHeader(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_HEADER, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updatevoidflag(int pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updatevoidflag(SQLiteDatabase db,int pkey) {

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }


    public static SalesHeaderDataModel getPDFSingleSalesHeaderData(String pkey) {

        SalesHeaderDataModel data = new SalesHeaderDataModel();
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                DateTimeModel model = new DateTimeModel();
                model.setValue(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
                data.setCreatedDateTime(DateTimeUtils.parseTwoDateFormats(model));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex(TRANSACTION_TIME)));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex(VOID_FLAG)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_AMOUNT)));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_INVOICE_AMOUNT)));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex(TOTAL_AMOUNT_PAID)));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_SALES_VAT_AMOUNT)));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_VAT_AMOUNT)));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_GOOD_RETURN_AMOUNT)));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_VAT_AMOUNT)));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex(TOTAL_BAD_RETURN_AMOUNT)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex(SALES_NUMBER)));
                data.setAltinvnumber(cursor.getString(cursor.getColumnIndex(ALT_INV_NUMBER)));
                data.setFgseperate(cursor.getString(cursor.getColumnIndex(FG_SEPERATE)));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return data;
    }

    public static int getSaleJobCount(String type) {
        int amount = 0;

        // Type values SL- Sales,
        // GR- Good Return,
        // BR- Bad Return,
        // FC - Free of Cost
        // Sending blank type will return total sales count which includes all types

        if (type.length() > 0) {
            String sumQuery = "Select Count( distinct A.id) TOTAL from tb_InvoiceHeader A" +
                    " inner join tb_InvoiceDetail B on A.id = B.cld_clr_id " +
                    "where B.trans_type in('" + type + "') and A.void_flag=0";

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
        } else {
            String sumQuery = "Select Count( distinct A.id) TOTAL from tb_InvoiceHeader A" +
                    " inner join tb_InvoiceDetail B on A.id = B.cld_clr_id and A.void_flag=0";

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

    }


    public static int getSaleJobCountNew(String type) {
        int amount = 0;

        // Type values SL- Sales,
        // GR- Good Return,
        // BR- Bad Return,
        // FC - Free of Cost
        // Sending blank type will return total sales count which includes all types

        if (type.length() > 0) {
            String sumQuery = "Select Count( distinct A.id) TOTAL from tb_InvoiceHeader A" +
                    " inner join tb_InvoiceDetail B on A.id = B.cld_clr_id " +
                    "where B.trans_type in(" + type + ")";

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
        } else {
            String sumQuery = "Select Count( distinct A.id) TOTAL from tb_InvoiceHeader A" +
                    " inner join tb_InvoiceDetail B on A.id = B.cld_clr_id";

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

    }

    public static int getScheduledCustomerProductiveCount(String rotprodmode) {
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct A.cus_id from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id " +
                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmode+"'  and  B.isScheduled = 'Y' and A.void_flag = '0') A";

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

    public static int getUnScheduledCustomerProductiveCount(String rotprodmodes) {
        int count = 0;

        String sumQuery = "select count(cus_id ) TOTAL from (Select Distinct A.cus_id from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_customer_visit_status D on A.cus_id = D.cus_id " +
                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type = '"+rotprodmodes+"' and  B.isScheduled = 'N' and A.void_flag = '0') A";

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


    public static float getTotalInvoiceAmount() {
        float count = 0;

        String sumQuery = "Select Sum( A.total_invoice_amount) TOTAL from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where A.void_flag = '0'";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }

    public static float getCashInvoiceAmount() {
        float count = 0;

//        String sumQuery = "Select Sum( A.total_invoice_amount) TOTAL from tb_InvoiceHeader A" +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type in ('SL','GR','BR') AND B.customer_type = 'CS' AND A.void_flag = '0'";
        String sumQuery = "Select Sum( A.total_invoice_amount) TOTAL from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.rcs_cusType = 'CS' AND A.void_flag = '0'";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }

    public static void updatevoidflagAH(int pkey,String Genkey,String pass)
    {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatevoidflagAH(SQLiteDatabase db,int pkey,String Genkey,String pass)
    {

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            ContentValues values = new ContentValues();
            values.put(VOID_FLAG, "1");
            values.put(VOIDKEY1, Genkey);
            values.put(VOIDPASS, pass);
            values.put(MODE, "online");
            values.put(VOID_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            db.update(TABLE_INVOICE_HEADER, values, ID + " = " + pkey, null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }

    public static int getCashInvoiceCount() {
        int count = 0;

        String sumQuery = "Select Count(DISTINCT A.id) TOTAL from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type in ('SL','GR','BR') AND B.rcs_cusType = 'CS' AND A.void_flag = '0'";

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

    public static float getCreditInvoiceAmount() {
        float count = 0;

//        String sumQuery = "Select Sum( A.total_invoice_amount) TOTAL from tb_InvoiceHeader A" +
//                " inner join tb_Customer B on A.cus_id = B.customer_id " +
//                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type in ('SL','GR','BR') AND B.customer_type = 'CR' AND A.void_flag = '0'";
        String sumQuery = "Select Sum( A.total_invoice_amount) TOTAL from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "where B.rcs_cusType = 'CR' AND A.void_flag = '0'";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();


        return count;

    }

    public static int getCreditInvoiceCount() {
        int count = 0;

        String sumQuery = "Select Count(DISTINCT A.id) TOTAL from tb_InvoiceHeader A" +
                " inner join tb_Customer B on A.cus_id = B.customer_id " +
                "inner join tb_InvoiceDetail C on C.cld_clr_id = A.id where C.trans_type in ('SL','GR','BR') AND B.customer_type = 'CR' AND A.void_flag = '0'";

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

    public static ArrayList<SalesHeaderDataModel> getInvoiceData(String type, String transactionId) {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,LPONumber,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,payment_type,A.created_date_time,transaction_date," +
                "transaction_time,upload_status,void_flag,A.created_date,ifnull(A.ord_ID,'0') as ord_ID,delnote_invoicetype from tb_InvoiceHeader A INNER JOIN tb_InvoiceDetail B " +
                "on A.id = B.cld_clr_id WHERE  B.trans_type IN (" + type + ") AND transaction_id = ? ORDER BY A.created_date_time desc";//A.void_flag= 0 AND
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transactionId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVat(cursor.getDouble(cursor.getColumnIndex("vat")));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex("total_invoice_amount")));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_amount")));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_amount")));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_amount")));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_vat_amount")));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_vat_amount")));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_vat_amount")));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex("total_free_sample_amount")));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex("total_invoice_balance")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex("total_discount_amount")));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex("created_date_time")));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex("transaction_time")));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex("upload_status")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex("created_date")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
                //data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                //data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                //data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                //data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                //data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                //data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                //data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex("payment_type")));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex("LPONumber")));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex("delnote_invoicetype")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static float getInvoiceTotalAmount() {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_INVOICE_AMOUNT + ") TOTAL" + " FROM " + TABLE_INVOICE_HEADER +" where void_flag=0";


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

    public static float getInvoiceTotalAmountwithType(String paymentType) {
        float amount = 0;

        String sumQuery = "SELECT SUM(" + TOTAL_INVOICE_AMOUNT + ") TOTAL" + " FROM " + TABLE_INVOICE_HEADER + " WHERE " + PAYMENT_TYPE + " = ? and void_flag=0";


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

    public static int getPaymentTypeCount(String type) {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_INVOICE_HEADER +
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

    public static ArrayList<SalesHeaderDataModel> getInvoiceDataKpi(String type) {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,LPONumber,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,payment_type,A.created_date_time,transaction_date," +
                "transaction_time,upload_status,void_flag,A.created_date from tb_InvoiceHeader A INNER JOIN tb_InvoiceDetail B " +
                "on A.id = B.cld_clr_id WHERE  B.trans_type IN (" + type + ") and  void_flag=0 ORDER BY A.created_date_time desc";//A.void_flag= 0 AND
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVat(cursor.getDouble(cursor.getColumnIndex("vat")));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex("total_invoice_amount")));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_amount")));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_amount")));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_amount")));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_vat_amount")));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_vat_amount")));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_vat_amount")));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex("total_free_sample_amount")));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex("total_invoice_balance")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex("total_discount_amount")));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex("created_date_time")));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex("transaction_time")));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex("upload_status")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex("created_date")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex("payment_type")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex("LPONumber")));
//                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
//                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
//                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
//                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
//                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
//                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
//                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesHeaderDataModel> getInvoiceDataforImage() {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
       // String selectQuery ="SELECT * FROM tb_InvoiceHeader JOIN tb_Image ON tb_InvoiceHeader.sales_number = tb_Image.flag WHERE tb_Image.is_image_upload_status = 'N'";
//        String selectQuery =" SELECT DISTINCT i.cus_id,i.usr_id,i.sales_number,i.transaction_date,i.void_flag,i.transaction_time FROM tb_InvoiceHeader i " +
//                "JOIN tb_CaptureImage m  ON i.sales_number = m.PROCESS_ID WHERE m.upload_status = 'N'";

        String selectQuery  ="SELECT DISTINCT i.cus_id,i.usr_id,i.sales_number,i.transaction_date,i.void_flag,i.transaction_time FROM tb_InvoiceHeader i " +
                "LEFT JOIN tb_CaptureImage m ON i.sales_number = m.PROCESS_ID " +
                "WHERE (m.upload_status = 'Y' OR m.upload_status IS NULL)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
               // data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
               // data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
             //   data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
//                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
//                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
//                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
//                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
//                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
//                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
//                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesHeaderDataModel> getInvoicePaymentDataKpi(String paymentType) {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,LPONumber,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,A.created_date_time,transaction_date,A.payment_type," +
                "transaction_time,upload_status,void_flag,A.created_date from tb_InvoiceHeader A WHERE  A.payment_type IN (" + paymentType + ") ORDER BY A.created_date_time desc";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVat(cursor.getDouble(cursor.getColumnIndex("vat")));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex("total_invoice_amount")));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_amount")));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_amount")));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_amount")));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_vat_amount")));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_vat_amount")));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_vat_amount")));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex("total_free_sample_amount")));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex("total_invoice_balance")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex("total_discount_amount")));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex("created_date_time")));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex("transaction_time")));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex("upload_status")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex("created_date")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex("payment_type")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex("LPONumber")));
//                data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
//                data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
//                data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
//                data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
//                data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
//                data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
//                data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateDuplicateStatus(String pkey) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_INVOICE_HEADER + " SET DUPL_STATUS = 'Y'  WHERE ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getDuplicateStatus(String pkey) {
        String count = "N";


        String sumQuery = "Select ifnull(dupl_status,'N') as dupl_status from tb_invoiceheader where id="+pkey+"";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getString(cursor.getColumnIndex("dupl_status"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }

    public static int getTotalInvoiceCount() {
        int count = 0;


        String sumQuery = "Select Count( distinct id) TOTAL from " + TABLE_INVOICE_HEADER;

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

    public static String getTotalHcAmount() {
        String amount = "0";

        String sumQuery = "select " +
                " cast((select ifnull(sum(total_collected_amt),0) as ARamount  from tb_AR_Collection_Header AR  where cash_sub_type='HC' and void_flag=0) as double) +" +
                " cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='HC'  and void_flag=0) as double) +" +
                " cast((select ifnull(sum(total_amount_paid),0) as INVamount  from tb_InvoiceHeader INV  where payment_type='HC' and void_flag=0) as double)  as HCTotalAmt";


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

    public static int GetDataNew(String sal_id,String prm_id,String cus_id) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT cld_itm_id,d.sal_ID,d.total_qty from tb_Invoiceheader h " +
                "inner join tb_invoicedetail d on d.cld_clr_id=h.id "+
                "where d.trans_type in('BBFGR','BBFBR') and h.void_flag='0'  and  d.sal_ID="+sal_id+" and d.spa_prm_ID="+prm_id+" ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        int qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Integer.parseInt(cursor.getString(cursor.getColumnIndex("total_qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static double GetDataNewDb(String sal_id,String prm_id,String cus_id) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT cld_itm_id,d.sal_ID,d.total_qty from tb_Invoiceheader h " +
                "inner join tb_invoicedetail d on d.cld_clr_id=h.id "+
                "where d.trans_type in('BBFGR','BBFBR') and h.void_flag='0'  and  d.sal_ID="+sal_id+" and d.spa_prm_ID="+prm_id+" ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("total_qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static double GetDataNewDbPopulate(String sal_id,String cus_id) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT cld_itm_id,d.sal_ID,d.total_qty from tb_Invoiceheader h " +
                "inner join tb_invoicedetail d on d.cld_clr_id=h.id "+
                "where d.trans_type in('BBFGR','BBFBR') and h.void_flag='0'  and  d.sal_ID="+sal_id+" ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("total_qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static String getTotalPOSAmount() {
        String amount = "0";

        String sumQuery = "select " +
                "cast((select   ifnull(sum(total_collected_amt),0) as ARamount  from tb_AR_Collection_Header AR  where cash_sub_type='POS' and void_flag=0) as double) +" +
                "cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='POS'  and void_flag=0) as double) +" +
                "cast((select ifnull(sum(total_amount_paid),0) as INVamount  from tb_InvoiceHeader INV  where payment_type='POS' and void_flag=0) as double)  as POSTotalAmt";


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
                "cast((select  ifnull(sum(total_collected_amt),0) as APamount  from tb_Adv_payment_Header AP  where cash_sub_type='OP'  and void_flag=0) as double) +" +
                "cast((select ifnull(sum(total_amount_paid),0) as INVamount  from tb_InvoiceHeader INV  where payment_type='OP' and void_flag=0) as double)  as OPTotalAmt";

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

        String selectQuery = "SELECT img_cash_receipt FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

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
    public static String getSingleImage2(int Pkey) {

        String selectQuery = "SELECT img_cash_receipt_2 FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex(IMG_CASH_RECEIPT_2));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static String getSignatureImage(int Pkey) {

        String selectQuery = "SELECT signature_img FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getString(cursor.getColumnIndex(SIGNATURE_IMG));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static byte[] getImageReceipt(int Pkey) {
        String selectQuery = "SELECT img_cash_receipt FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(IMG_CASH_RECEIPT));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }

    public static byte[] getImageReceipt2(int Pkey) {

        String selectQuery = "SELECT img_cash_receipt_2 FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        byte[] img = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                img = cursor.getBlob(cursor.getColumnIndex(IMG_CASH_RECEIPT_2));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return img;
    }
    public static String getComment(int Pkey) {

        String selectQuery = "SELECT remarks FROM " + TABLE_INVOICE_HEADER + " WHERE "  + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(Pkey)});
        String comment = null;
        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                comment = cursor.getString(cursor.getColumnIndex(REMARKS));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return comment;
    }

    public static ArrayList<SalesHeaderDataModel> getInvoiceDataForAhHome(String type) {
        // Select All Query
        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,LPONumber,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,payment_type,A.created_date_time,transaction_date," +
                "transaction_time,upload_status,void_flag,transaction_currency,transaction_amt,A.created_date,ifnull(A.ord_ID,'0') as ord_ID,delnote_invoicetype  from tb_InvoiceHeader A INNER JOIN tb_InvoiceDetail B " +
                "on A.id = B.cld_clr_id WHERE  B.trans_type IN (" + type + ")  ORDER BY A.created_date_time desc";//A.void_flag= 0 AND
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex("transaction_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setUsrId(cursor.getString(cursor.getColumnIndex("usr_id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setSubTotal(cursor.getDouble(cursor.getColumnIndex("sub_total")));
                data.setVat(cursor.getDouble(cursor.getColumnIndex("vat")));
                data.setTotalInvoiceAmt(cursor.getDouble(cursor.getColumnIndex("total_invoice_amount")));
                data.setTotalSalesAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_amount")));
                data.setTotalGoodReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_amount")));
                data.setTotalBadReturnAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_amount")));
                data.setTotalSalesVatAmt(cursor.getDouble(cursor.getColumnIndex("total_sales_vat_amount")));
                data.setTotalGoodReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_good_return_vat_amount")));
                data.setTotalBadReturnVatAmt(cursor.getDouble(cursor.getColumnIndex("total_bad_return_vat_amount")));
                data.setTotalFreeSampleAmt(cursor.getDouble(cursor.getColumnIndex("total_free_sample_amount")));
                data.setTotalInvoiceBalance(cursor.getDouble(cursor.getColumnIndex("total_invoice_balance")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
//                data.setTotalDiscountAmt(cursor.getDouble(cursor.getColumnIndex("total_discount_amount")));
                data.setCreatedDateTime(cursor.getString(cursor.getColumnIndex("created_date_time")));
                data.setTransactiobDate(cursor.getString(cursor.getColumnIndex("transaction_date")));
                data.setTransactionTime(cursor.getString(cursor.getColumnIndex("transaction_time")));
                data.setUploadStatus(cursor.getString(cursor.getColumnIndex("upload_status")));
                data.setCreatedDate(cursor.getString(cursor.getColumnIndex("created_date")));
                data.setVoidFlag(cursor.getString(cursor.getColumnIndex("void_flag")));
                //data.setKey(cursor.getString(cursor.getColumnIndex(KEY1)));
                //data.setPass(cursor.getString(cursor.getColumnIndex(PASS)));
                //data.setOverridetype(cursor.getString(cursor.getColumnIndex(OVERRIDETYPE)));
                //data.setCreditlimitkey(cursor.getString(cursor.getColumnIndex(CREDITLIMITKEY1)));
                //data.setCreditlimitpass(cursor.getString(cursor.getColumnIndex(CREDITLIMITPASS)));
                //data.setVoidkey(cursor.getString(cursor.getColumnIndex(VOIDKEY1)));
                //data.setVoidpass(cursor.getString(cursor.getColumnIndex(VOIDPASS)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex("payment_type")));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTotalAmoutPaid(cursor.getDouble(cursor.getColumnIndex("total_amount_paid")));
                data.setLPO_NUMBER(cursor.getString(cursor.getColumnIndex("LPONumber")));
                data.setTransactionCurrency(cursor.getString(cursor.getColumnIndex("transaction_currency")));
                data.setTransactionAmt(cursor.getString(cursor.getColumnIndex("transaction_amt")));
                data.setDelNoteInvoiceType(cursor.getString(cursor.getColumnIndex("delnote_invoicetype")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesHeaderDataModel> getPrintingStatusDatas(String pkey) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT id,sales_number,dupl_status FROM " + TABLE_INVOICE_HEADER + " WHERE " + ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setSalId(cursor.getString(cursor.getColumnIndex("id")));
                data.setSaleNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setNewDuplicateStatus(cursor.getString(cursor.getColumnIndex("dupl_status")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static boolean getInvoiceDataForCusListIcon(String type, String customerId) {
        // Select All Query
        String selectQuery = "SELECT DISTINCT A.id,transaction_id,cus_id,usr_id,sales_number,sub_total," +
                "vat,total_invoice_amount,total_sales_amount,total_good_return_amount," +
                "total_bad_return_amount,total_sales_vat_amount,total_good_return_vat_amount," +
                "total_bad_return_vat_amount,total_free_sample_amount," +
                "total_invoice_balance,total_amount_paid,payment_type,A.created_date_time,transaction_date," +
                "transaction_time,upload_status,void_flag,A.created_date,ifnull(A.ord_ID,'0') as ord_ID from tb_InvoiceHeader A INNER JOIN tb_InvoiceDetail B " +
                "on A.id = B.cld_clr_id WHERE  B.trans_type IN (" + type + ") AND cus_id = ? ORDER BY A.created_date_time desc";//A.void_flag= 0 AND
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if(cursor.getCount() <= 0){
            cursor.close();
            return false;
        }

        db.close();
        return true;
    }


    public static String isdataexist() {
        String isdataexist = "0";

        String countQuery = "SELECT '1'  as 'data' FROM tb_InvoiceHeader";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static String getlastsequencenumber() {
        String isdataexist = "0";

        String countQuery = "SELECT cast(SUBSTR(sales_number, -6) as integer)  as 'data' FROM tb_InvoiceHeader " +
                "WHERE id = (SELECT MAX(id) FROM tb_InvoiceHeader) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static String isdataexistwithcustomer(String cusid) {
        String isdataexist = "0";

        String countQuery = "SELECT '1'  as 'data' FROM tb_Invoiceheader where void='0' and cus_ID='"+cusid+"' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }
    public static String getlastInvoiceName() {
        String isdataexist = "0";

        String countQuery = "SELECT sales_number  as 'data' FROM tb_InvoiceHeader " +
                "WHERE id = (SELECT MAX(id) FROM tb_InvoiceHeader) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            isdataexist = cursor.getString(cursor.getColumnIndex("data"));
            cursor.close();
        }

        db.close();
        return isdataexist;
    }

    public static ArrayList<SalesHeaderDataModel> getArrovalIdDetails(String pkey) {

        ArrayList<SalesHeaderDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT ifnull(Gr_Res_Returnapproval_headerid,'0') as Gr_Res_Returnapproval_headerid,ifnull(Br_Res_Returnapproval_headerid,'0') as Br_Res_Returnapproval_headerid,ifnull(pch_ID,'0') as pch_ID," +
                "ifnull(msa_id,'0') as msa_id,ifnull(ooa_ID,'0') as ooa_ID,ifnull(Gr_ret_pricechangeapproval_headerid,'0') as Gr_ret_pricechangeapproval_headerid," +
                "ifnull(Br_ret_pricechangeapproval_headerid,'0') as Br_ret_pricechangeapproval_headerid," +
                "ifnull(Gr_op_sc_returnapproval_headerid,'0') as Gr_op_sc_returnapproval_headerid,ifnull(Br_op_sc_returnapproval_headerid,'0') as Br_op_sc_returnapproval_headerid," +
                "ifnull(document_type_change_approvalid,'0') as document_type_change_approvalid,ifnull(payment_type_change_approvalid,'0') as payment_type_change_approvalid," +
                "ifnull(pd_approvalid,'0') as pd_approvalid FROM " + TABLE_INVOICE_HEADER + " WHERE " + ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesHeaderDataModel data = new SalesHeaderDataModel();
                data.setGr_Res_Returnapproval_headerid(cursor.getString(cursor.getColumnIndex(GR_RES_RETURNAPPROVAL_HEADERID)));
                data.setBr_Res_Returnapproval_headerid(cursor.getString(cursor.getColumnIndex(BR_RES_RETURNAPPROVAL_HEADERID)));
                data.setPch_ID(cursor.getString(cursor.getColumnIndex(PCH_ID)));
                data.setMsa_id(cursor.getString(cursor.getColumnIndex(MSA_ID)));
                data.setOoa_ID(cursor.getString(cursor.getColumnIndex(OOA_ID)));
                data.setGRPriceChangeReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(GR_RETURNPRICECHANGEAPPROVAL_HEADERID)));
                data.setBRPriceChangeReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(BR_RETURNPRICECHANGEAPPROVAL_HEADERID)));
                data.setGROp_SC_ReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(GR_OP_SC_RETURNAPPROVAL_HEADERID)));
                data.setBROp_Sc_ReturnApprovalHeaderId(cursor.getString(cursor.getColumnIndex(BR_OP_SC_RETURNAPPROVAL_HEADERID)));
                data.setDocumentTypeChangeApprovalID(cursor.getString(cursor.getColumnIndex(DOCUMENT_TYPECHANGE_APPROVALID)));
                data.setPaymentTermsChangeApprovalID(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPECHANGE_APPROVALID)));
                data.setPdApprovalID(cursor.getString(cursor.getColumnIndex(PD_APPROVALID)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }




}
