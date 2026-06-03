package com.product.sfa.utils.sqlite.adapter;

import static android.provider.Telephony.BaseMmsColumns.TRANSACTION_ID;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import java.util.ArrayList;

public class SalesTransactionDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_DETAILS = "tb_trxndetail";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_PRICE = "h_uom_price";
    private static final String L_UOM_PRICE = "l_uom_price";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String L_UOM_QTY = "l_uom_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String H_UOM_UPC = "h_uom_upc";
    private static final String L_UOM_UPC = "l_uom_upc";
    private static final String UPC= "upc";
    private static final String LINE_TOTAL= "line_total";
    private static final String TOTAL_QTY= "total_qty";
    private static final String VAT_PERCENT= "vat_percent";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String RSN_ID = "rsn_ID";
    private static final String DISCOUNT= "discount";
    private static final String DISC = "disc";
    private static final String VAT_AMT= "vat_amt";
    private static final String RET_INVOICE_NO = "ret_invoice_no";

    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String ELG_RET_H_UOM = "elg_ret_h_uom";
    private static final String ELG_RET_L_UOM = "elg_ret_L_uom";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String SAL_ID = "sal_ID";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String CAT_ID = "cat_id";
    private static final String SLD_HIGHER_PRICE = "sld_StdHigherPrice";
    private static final String SLD_LOWER_PRICE = "sld_StdLowerPrice";
    private static final String SLD_SELLING_HIGHER_PRICE = "sld_SellingHigherPrice";
    private static final String SLD_SELLING_LOWER_PRICE = "sld_SellingLowerPrice";
    private static final String RET_TYPE = "ret_Type";
    private static final String REQ_ID = "req_ID";
    private static final String ITEM_IMG = "item_img";
    private static final String REASON_ID = "reason_id";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";

    private static final String RET_TOTAL_QTY= "ret_total_qty";
    private static final String TRANSACTIONTYPE_NEW = "transactionType_New";
    private static final String HIGHER_SPL_PRICE_ID = "higher_spl_price_Id";
    private static final String LOWER_SPL_PRICE_ID = "lower_spl_price_Id";
    private static final String CONFIRM_FLAG = "Confirm_Flag";
    private static final String CONFIRM_FLAG_N = "Confirm_Flag_N";
    private static final String INVOICE_ITEM = "invoice_item";
    private static final String ELG_INV_CASE_QTY = "elg_inv_case_qty";
    private static final String ELG_INV_PIECE_QTY = "elg_inv_piece_qty";
    private static final String ELG_INV_H_UOM = "elg_inv_h_uom";
    private static final String ELG_INV_L_UOM = "elg_inv_L_uom";








    //Create table query
    private static final String CREATE_SALES_TRANSACTION_DETAILS = "CREATE TABLE " + TABLE_SALES_TRANSACTION_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + L_UOM_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            //+ CASE_PRICE + " TEXT,"
            //+ PIECE_PRICE + " TEXT,"
            + H_UOM_PRICE + " TEXT,"
            + L_UOM_PRICE + " TEXT,"
            + UPC + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + SAL_ID + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + RSN_ID + " TEXT,"
            + RET_INVOICE_NO + " TEXT,"
            + ELG_RET_CASE_QTY + " TEXT,"
            + ELG_RET_PIECE_QTY + " TEXT,"
            + ELG_RET_H_UOM + " TEXT,"
            + ELG_RET_L_UOM + " TEXT,"
            + DISC + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + VAT_AMT + " DOUBLE,"
            + PRM_TRN_ID + " TEXT,"
            + SLD_HIGHER_PRICE + " TEXT,"
            + SLD_LOWER_PRICE + " TEXT,"
            + SLD_SELLING_HIGHER_PRICE + " TEXT,"
            + SLD_SELLING_LOWER_PRICE + " TEXT,"
            + RET_TYPE + " TEXT,"
            + REQ_ID + " TEXT,"
            + ITEM_IMG + " BLOB,"
            + REASON_ID + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + RET_TOTAL_QTY + " TEXT,"
            + TRANSACTIONTYPE_NEW + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + SPEC + " TEXT,"
            + CONFIRM_FLAG + " TEXT,"
            + CONFIRM_FLAG_N + " TEXT,"
            + INVOICE_ITEM + " TEXT,"
            + ELG_INV_CASE_QTY + " TEXT,"
            + ELG_INV_PIECE_QTY + " TEXT,"
            + ELG_INV_H_UOM + " TEXT,"
            + ELG_INV_L_UOM + " TEXT,"
            + HIGHER_SPL_PRICE_ID + " TEXT,"
            + LOWER_SPL_PRICE_ID + " TEXT"
//            + "UNIQUE("+CLD_CLR_ID+","+CLD_ITM_ID+","+TRANSACTION_TYPE+")"
//            + "UNIQUE("+CLD_CLR_ID+","+CLD_ITM_ID+","+TRANSACTION_TYPE+","+RET_INVOICE_NO+")"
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

        db.execSQL(CREATE_SALES_TRANSACTION_DETAILS);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_TRANSACTION_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_TRANSACTION_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSalesDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {

                String[] whereArgs = {model.get(i).getReq_id()};
                db.delete(TABLE_SALES_TRANSACTION_DETAILS, REQ_ID + " = ?", whereArgs);

                ContentValues values = new ContentValues();

                long tranid = IsSalesDetailExits(model.get(i).getCld_itm_id(),model.get(i).getTransactionType(), db);
                if (tranid == 0)
                {
                    values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                    values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                    values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                    values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                    values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                    values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                    values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                    values.put(H_UOM_ID, model.get(i).getH_uom_id());
                    values.put(L_UOM_ID, model.get(i).getL_uom_id());
                    values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                    values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                    values.put(REQ_ID, model.get(i).getReq_id());

                    //values.put(UPC, model.get(i).getUpc());
                    values.put(RSN_ID, model.get(i).getRsn_id());
                    values.put(SAL_ID, model.get(i).getSal_id());
                    values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                    values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                    values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                    values.put(ELG_RET_PIECE_QTY, Integer.parseInt(model.get(i).getElgretpieceQty()));
                    values.put(LINE_TOTAL, model.get(i).getLineTotal());
                    if (model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
                        values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                    } else {
                        values.put(DISCOUNT, 0.00);
                    }
                    values.put(VAT_AMT, 0.00);
                    values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                    values.put(VAT_PERCENT, model.get(i).getVatPercent());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(STATUS, "Y");
                    values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
                    values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
                    values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
                    values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
                    values.put(RET_TYPE, model.get(i).getRetType());
                    values.put(APPROVAL_STATUS, "");
                    values.put(REASON_ID, "0");
                    if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                        values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                    } else {
                        values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                    }

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
                    values.put(ITEM_IMG, model.get(i).getItem_img());

                    db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllResReturnDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {

                String[] whereArgs = {model.get(i).getReq_id()};
                db.delete(TABLE_SALES_TRANSACTION_DETAILS, REQ_ID + " = ?", whereArgs);

                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(REQ_ID, model.get(i).getReq_id());

                //values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_H_UOM, model.get(i).getElgHUom());
                values.put(ELG_RET_L_UOM, model.get(i).getElgLUom());
                values.put(ELG_RET_CASE_QTY, model.get(i).getElgretcaseQty());
                values.put(ELG_RET_PIECE_QTY, model.get(i).getElgretpieceQty());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                if(model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
                    values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                }
                else
                {
                    values.put(DISCOUNT, 0.00);
                }
                values.put(VAT_AMT, 0.00);
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
                values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
                values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
                values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(RET_TOTAL_QTY, model.get(i).getTotalpcs());
                values.put(TRANSACTIONTYPE_NEW, model.get(i).getTransTypenew());
                values.put(APPROVAL_STATUS, model.get(i).getApprovalStatus());
                values.put(REASON_ID, model.get(i).getApprovalReasonId());
                if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                else
                {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
                values.put(ITEM_IMG, model.get(i).getItem_img());
                values.put(CONFIRM_FLAG, model.get(i).getConfirmFlag());
                values.put(CONFIRM_FLAG_N, model.get(i).getConfirmFlagN());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(INVOICE_ITEM, model.get(i).getInvoice_item());
                values.put(HIGHER_SPL_PRICE_ID, "0");
                values.put(LOWER_SPL_PRICE_ID, "0");
                values.put(ELG_INV_CASE_QTY, model.get(i).getEcaseInvqty());
                values.put(ELG_INV_PIECE_QTY, model.get(i).getEpieceInvqty());
                values.put(ELG_INV_H_UOM, model.get(i).getElgInvHuom());
                values.put(ELG_INV_L_UOM, model.get(i).getElgInvLUom());

                db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllSalesDeliveryDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {

                String[] whereArgs = {model.get(i).getReq_id()};
                db.delete(TABLE_SALES_TRANSACTION_DETAILS, REQ_ID + " = ?", whereArgs);

                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(REQ_ID, model.get(i).getReq_id());

                //values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                //if(model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
                    values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                //}
                //else
                //{
                //    values.put(DISCOUNT, 0.00);
                //}
                values.put(VAT_AMT, 0.00);
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
                values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
                values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
                values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                values.put(APPROVAL_STATUS, "");
                values.put(REASON_ID, "0");
                if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                else
                {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
                values.put(ITEM_IMG, model.get(i).getItem_img());

                db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllSalesDetailsScheduleReturnDetail(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {

                String[] whereArgs = {model.get(i).getReq_id()};
//                db.delete(TABLE_SALES_TRANSACTION_DETAILS, REQ_ID + " = ?", whereArgs);
//                db.delete(TABLE_SALES_TRANSACTION_DETAILS,null,null);


                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(REQ_ID, model.get(i).getReq_id());

                //values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_CASE_QTY, model.get(i).getElgretcaseQty());
                values.put(ELG_RET_PIECE_QTY,model.get(i).getElgretpieceQty());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                if(model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
                    values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                }
                else
                {
                    values.put(DISCOUNT, 0.00);
                }
                values.put(VAT_AMT, 0.00);
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
                values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
                values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
                values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(APPROVAL_STATUS, model.get(i).getApprovalStatus());
                if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                else
                {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
                values.put(ITEM_IMG, model.get(i).getItem_img());
                values.put(HIGHER_SPL_PRICE_ID, "0");
                values.put(LOWER_SPL_PRICE_ID, "0");

                db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static Double GetLineItemAmt(String itmID,String Type) {
        Double amt = 0.0;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +" AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,Type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amt = cursor.getDouble(cursor.getColumnIndex(LINE_TOTAL));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return amt;
    }

    public static void updateDiscount(double disc,String itmID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(DISCOUNT,disc);

            db.update(TABLE_SALES_TRANSACTION_DETAILS,values,CLD_ITM_ID + " = "+ itmID+"  AND "+ TRANSACTION_TYPE + " = 'SL'" ,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


//    public static ArrayList<SalesDetailDataModel> getSalesDetails(String pkey) {
//
//        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SalesDetailDataModel data = new SalesDetailDataModel();
//                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
//                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
//                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
//                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
//                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
//                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
//                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
//                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
//                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
//                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
//                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
//                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
//                model.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
public static ArrayList<SalesDetailDataModel> getSalesDetails(String pkey,String page) {

    ArrayList<SalesDetailDataModel> model = new ArrayList<>();
    // Select All Query
    //String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
    String selectQuery = "SELECT d.weighing_item as weighing_item,a.prm_trn_id,a.discount,a.trans_type,a.cld_itm_id,a.line_total," +
            "a.total_qty,a.vat_percent,a.created_date_time,ifnull(a.rsn_ID,'') as rsn_ID,ifnull(ret_invoice_no,'0') as ret_invoice_no," +
            "ifnull(elg_ret_case_qty,'0') as elg_ret_case_qty,ifnull(elg_ret_piece_qty,'0') as elg_ret_piece_qty," +
            "ifnull(c.quantity,0) as quantity,d.prd_name,ifnull(d.prd_NameArabic,'') as prd_NameArabic,e.rcs_IsVAT,ifnull(f.quantity,0) as focquantity,d.prd_cat_id," +
            "d.prd_sct_id,a.h_uom_qty,a.l_uom_qty,a.h_uom_id,a.l_uom_id,a.h_uom_upc,a.l_uom_upc,h_uom_price,l_uom_price,d.prd_code " +
            "FROM tb_trxnhdr h inner join tb_trxndetail a on h.id=a.cld_clr_id "+
            //inner join tb_Customer_Items b on b.prd_id=a.cld_itm_id and b.rcs_cus_ID=h.cus_id
    "inner  JOIN tb_Stock c ON c.itm_id=a.cld_itm_id "+
    "inner join tb_Route_Items d on d.prd_id=a.cld_itm_id inner join  tb_Customer e on e.Customer_id=h.cus_id "+
            "left join tb_Foc f "+
    "on f.itm_id= a.cld_itm_id and f.customer_code=h.cus_id   "+
            "WHERE d.EnableSalesHold='N' and trans_type='"+page+"' AND  " + CLD_CLR_ID + " = ? order by CAST(ifnull(d.sort_id,0) as INT)";

//    String selectQuery = "SELECT a.prd_id,c.cus_id," +
//            "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,ifnull(g.quantity,0) as focquantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
//            "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//            "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//            "inner join tb_Customer d on d.Customer_id=c.cus_id " +
//            "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
//            "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
//            "left join tb_Foc g on g.itm_id= a.prd_id and g.customer_code=d.customer_id " +
//            "WHERE c.cus_id = ? order by CAST(a.sort_id as INT)";


    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            SalesDetailDataModel data = new SalesDetailDataModel();
            data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
            data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
            data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
            data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
            data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
            data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
            data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
            data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
            data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
            data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
            data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
            data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
            data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
            data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
            data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
            data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
            data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
            data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
            data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
            data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
            data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
            //data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
            data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
            data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
            data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
            data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
            data.setDiscount(cursor.getString(cursor.getColumnIndex("discount")));
            data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex("prm_trn_id")));
            data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
            data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
            model.add(data);

            cursor.moveToNext();
        }
        cursor.close();
    }

    db.close();
    return model;
}


    public static ArrayList<SalesDetailDataModel> getSalesDetails(String page) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT a.prm_trn_id,a.discount,a.trans_type,a.cld_itm_id,a.h_uom_price,a.l_uom_price,a.h_uom_qty,a.l_uom_qty,a.h_uom_id,a.l_uom_id,a.h_uom_upc,a.l_uom_upc,a.line_total,a.total_qty,a.vat_percent,a.created_date_time,ifnull(a.rsn_ID,'') as rsn_ID,ifnull(ret_invoice_no,'0') as ret_invoice_no,ifnull(elg_ret_case_qty,'0') as elg_ret_case_qty,ifnull(elg_ret_piece_qty,'0') as elg_ret_piece_qty,ifnull(c.quantity,0) as quantity,d.prd_name,e.rcs_IsVAT,ifnull(f.quantity,0) as focquantity,d.prd_cat_id,d.prd_sct_id FROM tb_trxnhdr h inner join tb_trxndetail a on h.id=a.cld_clr_id  left join tb_Customer_Items b on b.prd_id=a.cld_itm_id and b.rcs_cus_ID=h.cus_id inner  JOIN tb_Stock c ON c.itm_id=a.cld_itm_id inner join tb_Route_Items d on d.prd_id=a.cld_itm_id left join  tb_Customer e on e.Customer_id=b.rcs_cus_ID  left join tb_Foc f on f.itm_id= a.cld_itm_id and f.customer_code=b.rcs_cus_ID   WHERE trans_type='"+page+"' ";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                //data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setDiscount(cursor.getString(cursor.getColumnIndex("discount")));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex("prm_trn_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsReturn(String pkey,String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID
                + " = ? AND  trans_type in (" + type + ")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setCld_clr_id(pkey);
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsOpenReturn(String pkey,String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID
                + " = ? AND  trans_type in (" + type + ")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                data.setCld_clr_id(pkey);
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsReturnApproval(String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE   trans_type in (" + type + ")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsItem(String itmID,String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                //data.setCld_clr_id(pkey);
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesDetailDataModel> getSalesDetailsItemAll(String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                //data.setCld_clr_id(pkey);
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String GetFinalQty(String itmID,String type) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ? AND trans_type in("+type+")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(TOTAL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetFinalQtySUM(String itmID,String type) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT SUM(total_qty) AS total_quantity FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ? AND trans_type in("+type+")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
              //  qty = cursor.getString(cursor.getColumnIndex("total_quantity"));

                if (!cursor.isNull(cursor.getColumnIndex("total_quantity"))) {
                    qty = cursor.getString(cursor.getColumnIndex("total_quantity"));
                } else {
                    qty = "0";
                }

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsold(String id) {
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        //String selectQuery = "SELECT t.*,i.prd_cat_id,i.prd_sct_id FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE  cld_clr_id = " +id+" ";
        String selectQuery = "SELECT t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_qty,t.l_uom_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.total_qty,t.vat_percent,t.vat_amt "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                " i.prd_cat_id,i.prd_sct_id ,i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
                " FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE  cld_clr_id = " +id+"  "+
                " and  trans_type not in('BBFGR','BBFBR','FG') "+
                " group by t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.vat_percent,t.vat_amt "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                "i.prd_cat_id,i.prd_sct_id "+
                " union "+
                " SELECT t.cld_clr_id,t.trans_type,t.cld_itm_id,sum(t.h_uom_qty) as h_uom_qty,sum(t.l_uom_qty) as l_uom_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,sum(t.total_qty) as total_qty,t.vat_percent,t.vat_amt "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                " i.prd_cat_id,i.prd_sct_id,i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
                " FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE  cld_clr_id = " +id+" "+
                " and  trans_type  in('BBFGR','BBFBR','FG') "+
                "group by t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.vat_percent,t.vat_amt "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, "+
                "t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                "i.prd_cat_id,i.prd_sct_id ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));

                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setIsRbItem(cursor.getString(cursor.getColumnIndex("prd_EnableRb")));



                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_SecurityDepositAmount(cursor.getString(cursor.getColumnIndex("prd_SecurityDepositAmount")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesDetailDataModel> getAllSalesDetails(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        // 1. Fetch Header Info needed for Special Price Logic
        String cusId = "";
        String payMode = "";
        Cursor headerCursor = null;
        try {
            headerCursor = db.rawQuery("SELECT cus_id, payment_type FROM tb_trxnhdr WHERE id = ?", new String[]{id});
            if (headerCursor != null && headerCursor.moveToFirst()) {
                cusId = headerCursor.getString(0);
                payMode = headerCursor.getString(1);
            }
        } catch (Exception e) {
            // Loggable.e(TAG, "Error fetching header info: " + e.getMessage());
        } finally {
            if (headerCursor != null) headerCursor.close();
        }

        // 2. Prepare Subquery for Special Prices (Optimization of getSellingPriceNew logic)
        // We filter by Current Customer and Payment Mode to reduce join overhead.
//        String spSubQuery = "(SELECT d.prd_id, d.pld_uom_ID, d.pld_price, d.pld_returnprice " +
//                "FROM tb_cus_secial_price_header h " +
//                "INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
//                "WHERE h.rcs_cus_id = '" + cusId + "' AND h.prh_paymode = '" + payMode + "' " +
//                "AND d.prd_id IN (SELECT cld_itm_id FROM tb_trxndetail WHERE cld_clr_id = " + id + ") " +
//                "AND h.StartDate_new = (SELECT MAX(h2.StartDate_new) FROM tb_cus_secial_price_header h2 " +
//                "INNER JOIN tb_cus_special_price_detail d2 ON h2.prh_id = d2.crp_prh_id " +
//                "WHERE h2.rcs_cus_id = h.rcs_cus_id AND d2.prd_id = d.prd_id AND h2.prh_paymode = h.prh_paymode))";

        String spSubQuery =
                "(SELECT d.prd_id, d.pld_uom_ID, d.pld_price, d.pld_returnprice " +
                        "FROM tb_cus_secial_price_header h " +
                        "INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
                        "WHERE h.rcs_cus_id = '" + cusId + "' " +
                        "AND h.prh_paymode = '" + payMode + "' " +
                        "AND d.prd_id IN (SELECT cld_itm_id FROM tb_trxndetail WHERE cld_clr_id = " + id + ") " +
                        "AND h.prh_id = ( " +
                        "    SELECT h2.prh_id " +
                        "    FROM tb_cus_secial_price_header h2 " +
                        "    INNER JOIN tb_cus_special_price_detail d2 ON h2.prh_id = d2.crp_prh_id " +
                        "    WHERE h2.rcs_cus_id = h.rcs_cus_id " +
                        "      AND d2.prd_id = d.prd_id " +
                        "      AND h2.prh_paymode = h.prh_paymode " +
                        "    ORDER BY h2.StartDate_new DESC, h2.prh_id DESC " +
                        "    LIMIT 1 " +
                        "))";



        // 3. Main Query with Joins
        String selectQuery = "SELECT t.cld_clr_id, t.trans_type, t.cld_itm_id, " +
                "t.h_uom_qty, t.l_uom_qty, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.total_qty, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id, " +
                "i.spec, " +
                "COALESCE(sp_h.pld_price, uom_h.pru_price, '0.00') as calc_h_price, " +
                "COALESCE(sp_l.pld_price, uom_l.pru_price, '0.00') as calc_l_price, " +
                "IFNULL(uom_h.pru_price, '0.00') as base_h_price, IFNULL(uom_l.pru_price, '0.00') as base_l_price, " +
                "COALESCE(sp_h.pld_returnprice, uom_h.pru_return_price, '0.00') as calc_h_return_price, " +
                "COALESCE(sp_l.pld_returnprice, uom_l.pru_return_price, '0.00') as calc_l_return_price " +
                ",i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
                "FROM tb_trxndetail t " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = t.cld_itm_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_h ON uom_h.rop_prd_id = t.cld_itm_id AND uom_h.pru_uom_id = t.h_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_h ON sp_h.prd_id = t.cld_itm_id AND sp_h.pld_uom_ID = t.h_uom_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_l ON uom_l.rop_prd_id = t.cld_itm_id AND uom_l.pru_uom_id = t.l_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_l ON sp_l.prd_id = t.cld_itm_id AND sp_l.pld_uom_ID = t.l_uom_id " +
                "WHERE t.cld_clr_id = " + id + " " +
                "AND t.trans_type NOT IN('BBFGR','BBFBR','FG') " +
                "GROUP BY t.cld_clr_id, t.trans_type, t.cld_itm_id, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id " +
                "UNION " +
                "SELECT t.cld_clr_id, t.trans_type, t.cld_itm_id, " +
                "SUM(t.h_uom_qty) as h_uom_qty, SUM(t.l_uom_qty) as l_uom_qty, " +
                "t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, SUM(t.total_qty) as total_qty, " +
                "t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id, " +
                "i.spec,  " +
                "MAX(COALESCE(sp_h.pld_price, uom_h.pru_price, '0.00')) as calc_h_price, " +
                "MAX(COALESCE(sp_l.pld_price, uom_l.pru_price, '0.00')) as calc_l_price, " +
                "MAX(IFNULL(uom_h.pru_price, '0.00')) as base_h_price, MAX(IFNULL(uom_l.pru_price, '0.00')) as base_l_price, " +
                "MAX(COALESCE(sp_h.pld_returnprice, uom_h.pru_return_price, '0.00')) as calc_h_return_price, " +
                "MAX(COALESCE(sp_l.pld_returnprice, uom_l.pru_return_price, '0.00')) as calc_l_return_price " +
                ",i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
            "FROM tb_trxndetail t " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = t.cld_itm_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_h ON uom_h.rop_prd_id = t.cld_itm_id AND uom_h.pru_uom_id = t.h_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_h ON sp_h.prd_id = t.cld_itm_id AND sp_h.pld_uom_ID = t.h_uom_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_l ON uom_l.rop_prd_id = t.cld_itm_id AND uom_l.pru_uom_id = t.l_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_l ON sp_l.prd_id = t.cld_itm_id AND sp_l.pld_uom_ID = t.l_uom_id " +
                "WHERE t.cld_clr_id = " + id + " " +
                "AND t.trans_type IN('BBFGR','BBFBR','FG') " +
                "GROUP BY t.cld_clr_id, t.trans_type, t.cld_itm_id, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id";

        Cursor cursor = null;
        try {
            cursor = db.rawQuery(selectQuery, null);
            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    SalesDetailDataModel data = new SalesDetailDataModel();
                    data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                    data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                    data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                    data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                    data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                    data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                    data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                    data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                    data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                    data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                    data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                    data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                    data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                    //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                    data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                    data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                    data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                    data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                    data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                    data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                    data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                    data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));

                    data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                    data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));

                    data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                    data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));

                    // Optimized Fields
                    data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                    //data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                    //data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                    //data.setItemnamearabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));

                    // Pricing Logic
                    data.setSellingCasePrice(cursor.getString(cursor.getColumnIndex("calc_h_price")));
                    data.setSellingPiecePrice(cursor.getString(cursor.getColumnIndex("calc_l_price")));
                    data.setStdCasePiece(cursor.getString(cursor.getColumnIndex("base_h_price")));
                    data.setStdPiecePrice(cursor.getString(cursor.getColumnIndex("base_l_price")));

                    // Return Pricing Logic
                    data.sethUomreturnPrice(cursor.getString(cursor.getColumnIndex("calc_h_return_price")));
                    data.setlUomreturnPrice(cursor.getString(cursor.getColumnIndex("calc_l_return_price")));

                    data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                    data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                    data.setWeighing_item(cursor.getString(cursor.getColumnIndex("weighing_item")));
                    data.setIsRbItem(cursor.getString(cursor.getColumnIndex("prd_EnableRb")));

                    data.setPrd_SecurityDepositAmount(cursor.getString(cursor.getColumnIndex("prd_SecurityDepositAmount")));

                    model.add(data);

                    cursor.moveToNext();
                }
            }
        } catch (Exception e) {
            //Loggable.e(TAG, "getAllSalesDetails Exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getAllSalesDetails(SQLiteDatabase db, String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();


        // 1. Fetch Header Info needed for Special Price Logic
        String cusId = "";
        String payMode = "";
        Cursor headerCursor = null;

            headerCursor = db.rawQuery("SELECT cus_id, payment_type FROM tb_trxnhdr WHERE id = ?", new String[]{id});
            if (headerCursor != null && headerCursor.moveToFirst()) {
                cusId = headerCursor.getString(0);
                payMode = headerCursor.getString(1);
            }

            if (headerCursor != null) headerCursor.close();


        // 2. Prepare Subquery for Special Prices (Optimization of getSellingPriceNew logic)
        // We filter by Current Customer and Payment Mode to reduce join overhead.
//        String spSubQuery = "(SELECT d.prd_id, d.pld_uom_ID, d.pld_price, d.pld_returnprice " +
//                "FROM tb_cus_secial_price_header h " +
//                "INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
//                "WHERE h.rcs_cus_id = '" + cusId + "' AND h.prh_paymode = '" + payMode + "' " +
//                "AND d.prd_id IN (SELECT cld_itm_id FROM tb_trxndetail WHERE cld_clr_id = " + id + ") " +
//                "AND h.StartDate_new = (SELECT MAX(h2.StartDate_new) FROM tb_cus_secial_price_header h2 " +
//                "INNER JOIN tb_cus_special_price_detail d2 ON h2.prh_id = d2.crp_prh_id " +
//                "WHERE h2.rcs_cus_id = h.rcs_cus_id AND d2.prd_id = d.prd_id AND h2.prh_paymode = h.prh_paymode))";

        String spSubQuery =
                "(SELECT d.prd_id, d.pld_uom_ID, d.pld_price, d.pld_returnprice " +
                        "FROM tb_cus_secial_price_header h " +
                        "INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
                        "WHERE h.rcs_cus_id = '" + cusId + "' " +
                        "AND h.prh_paymode = '" + payMode + "' " +
                        "AND d.prd_id IN (SELECT cld_itm_id FROM tb_trxndetail WHERE cld_clr_id = " + id + ") " +
                        "AND h.prh_id = ( " +
                        "    SELECT h2.prh_id " +
                        "    FROM tb_cus_secial_price_header h2 " +
                        "    INNER JOIN tb_cus_special_price_detail d2 ON h2.prh_id = d2.crp_prh_id " +
                        "    WHERE h2.rcs_cus_id = h.rcs_cus_id " +
                        "      AND d2.prd_id = d.prd_id " +
                        "      AND h2.prh_paymode = h.prh_paymode " +
                        "    ORDER BY h2.StartDate_new DESC, h2.prh_id DESC " +
                        "    LIMIT 1 " +
                        "))";



        // 3. Main Query with Joins
        String selectQuery = "SELECT t.cld_clr_id, t.trans_type, t.cld_itm_id, " +
                "t.h_uom_qty, t.l_uom_qty, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.total_qty, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id, " +
                "i.spec, " +
                "COALESCE(sp_h.pld_price, uom_h.pru_price, '0.00') as calc_h_price, " +
                "COALESCE(sp_l.pld_price, uom_l.pru_price, '0.00') as calc_l_price, " +
                "IFNULL(uom_h.pru_price, '0.00') as base_h_price, IFNULL(uom_l.pru_price, '0.00') as base_l_price, " +
                "COALESCE(sp_h.pld_returnprice, uom_h.pru_return_price, '0.00') as calc_h_return_price, " +
                "COALESCE(sp_l.pld_returnprice, uom_l.pru_return_price, '0.00') as calc_l_return_price " +
                ",i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
                "FROM tb_trxndetail t " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = t.cld_itm_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_h ON uom_h.rop_prd_id = t.cld_itm_id AND uom_h.pru_uom_id = t.h_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_h ON sp_h.prd_id = t.cld_itm_id AND sp_h.pld_uom_ID = t.h_uom_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_l ON uom_l.rop_prd_id = t.cld_itm_id AND uom_l.pru_uom_id = t.l_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_l ON sp_l.prd_id = t.cld_itm_id AND sp_l.pld_uom_ID = t.l_uom_id " +
                "WHERE t.cld_clr_id = " + id + " " +
                "AND t.trans_type NOT IN('BBFGR','BBFBR','FG') " +
                "GROUP BY t.cld_clr_id, t.trans_type, t.cld_itm_id, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id " +
                "UNION " +
                "SELECT t.cld_clr_id, t.trans_type, t.cld_itm_id, " +
                "SUM(t.h_uom_qty) as h_uom_qty, SUM(t.l_uom_qty) as l_uom_qty, " +
                "t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, SUM(t.total_qty) as total_qty, " +
                "t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no,t.higher_spl_price_Id,t.lower_spl_price_Id, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id, " +
                "i.spec,  " +
                "MAX(COALESCE(sp_h.pld_price, uom_h.pru_price, '0.00')) as calc_h_price, " +
                "MAX(COALESCE(sp_l.pld_price, uom_l.pru_price, '0.00')) as calc_l_price, " +
                "MAX(IFNULL(uom_h.pru_price, '0.00')) as base_h_price, MAX(IFNULL(uom_l.pru_price, '0.00')) as base_l_price, " +
                "MAX(COALESCE(sp_h.pld_returnprice, uom_h.pru_return_price, '0.00')) as calc_h_return_price, " +
                "MAX(COALESCE(sp_l.pld_returnprice, uom_l.pru_return_price, '0.00')) as calc_l_return_price " +
                ",i.weighing_item,i.prd_SecurityDepositAmount,i.prd_EnableRb "+
                "FROM tb_trxndetail t " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = t.cld_itm_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_h ON uom_h.rop_prd_id = t.cld_itm_id AND uom_h.pru_uom_id = t.h_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_h ON sp_h.prd_id = t.cld_itm_id AND sp_h.pld_uom_ID = t.h_uom_id " +
                "LEFT JOIN tb_Route_Items_Sel_UOM uom_l ON uom_l.rop_prd_id = t.cld_itm_id AND uom_l.pru_uom_id = t.l_uom_id " +
                "LEFT JOIN " + spSubQuery + " sp_l ON sp_l.prd_id = t.cld_itm_id AND sp_l.pld_uom_ID = t.l_uom_id " +
                "WHERE t.cld_clr_id = " + id + " " +
                "AND t.trans_type IN('BBFGR','BBFBR','FG') " +
                "GROUP BY t.cld_clr_id, t.trans_type, t.cld_itm_id, t.h_uom_id, t.l_uom_id, t.h_uom_upc, t.l_uom_upc, " +
                "t.h_uom_price, t.l_uom_price, t.upc, t.line_total, t.vat_percent, t.vat_amt, " +
                "t.status, t.sal_ID, t.spa_prm_id, t.rsn_id, t.ret_invoice_no, " +
                "t.elg_ret_case_qty, t.elg_ret_piece_qty, t.discount, t.prm_trn_id, " +
                "t.sld_StdHigherPrice, t.sld_SellingLowerPrice, t.sld_SellingHigherPrice, t.sld_SellingLowerPrice, " +
                "t.ret_Type, t.req_ID, t.item_img, t.reason_id, t.approval_status, " +
                "i.prd_cat_id, i.prd_sct_id";

        Cursor cursor = null;

            cursor = db.rawQuery(selectQuery, null);
            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    SalesDetailDataModel data = new SalesDetailDataModel();
                    data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                    data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                    data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                    data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                    data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                    data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                    data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                    data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                    data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                    data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                    data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                    data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                    data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                    //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                    data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                    data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                    data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                    data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                    data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                    data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                    data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                    data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                    data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                    data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));

                    data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                    data.setReq_id(cursor.getString(cursor.getColumnIndex(REQ_ID)));

                    data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                    data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));

                    // Optimized Fields
                    data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                    //data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                    //data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                    //data.setItemnamearabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));

                    // Pricing Logic
                    data.setSellingCasePrice(cursor.getString(cursor.getColumnIndex("calc_h_price")));
                    data.setSellingPiecePrice(cursor.getString(cursor.getColumnIndex("calc_l_price")));
                    data.setStdCasePiece(cursor.getString(cursor.getColumnIndex("base_h_price")));
                    data.setStdPiecePrice(cursor.getString(cursor.getColumnIndex("base_l_price")));

                    // Return Pricing Logic
                    data.sethUomreturnPrice(cursor.getString(cursor.getColumnIndex("calc_h_return_price")));
                    data.setlUomreturnPrice(cursor.getString(cursor.getColumnIndex("calc_l_return_price")));

                    data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                    data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                    data.setWeighing_item(cursor.getString(cursor.getColumnIndex("weighing_item")));
                    data.setIsRbItem(cursor.getString(cursor.getColumnIndex("prd_EnableRb")));

                    data.setPrd_SecurityDepositAmount(cursor.getString(cursor.getColumnIndex("prd_SecurityDepositAmount")));

                    model.add(data);

                    cursor.moveToNext();
                }
            }

            if (cursor != null) cursor.close();
            // db.close();

        return model;
    }

    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsForBuyBackFree(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE trans_type in('BBFGR','BBFBR')  and " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsForBuyBackFree(SQLiteDatabase db, String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE trans_type in('BBFGR','BBFBR')  and " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }


    public static  void deleteCollection(int clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId+"   ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteCollectionForFC(int clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId+" and trans_type='FC'  ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteCollectionForSL(int clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId+" and trans_type='SL'  ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteCollectionForFG(long clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId+" and trans_type='FG'  ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteReturn(int clrId, String itemId){
        int result = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            result = (int) db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = ? and " + CLD_ITM_ID + " = ?",new String[] {String.valueOf(clrId),itemId});
//            result = (int) db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
            Log.d("result",String.valueOf(result));
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deletetrxndetail(SQLiteDatabase db){




            db.delete(TABLE_SALES_TRANSACTION_DETAILS,null,null);


        // db.close();
    }

    public static  void deletetrxndetailwithType(String type){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,TRANSACTION_TYPE + " = '"+ type + "'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getFilteredSalesItems(String Query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Sales_Transaction_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + Query;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsFiltered(String Query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT a.prm_trn_id,a.discount,a.trans_type,a.cld_itm_id,a.case_price,a.piece_price,a.case_qty,a.piece_qty,a.upc,a.line_total,a.total_qty,a.vat_percent,a.created_date_time,ifnull(a.rsn_ID,'') as rsn_ID,ifnull(ret_invoice_no,'0') as ret_invoice_no,ifnull(elg_ret_case_qty,'0') as elg_ret_case_qty,ifnull(elg_ret_piece_qty,'0') as elg_ret_piece_qty,ifnull(c.quantity,0) as quantity,d.prd_name,e.rcs_IsVAT,ifnull(f.quantity,0) as focquantity  FROM tb_trxnhdr h inner join tb_trxndetail a on h.id=a.cld_clr_id  inner join tb_Customer_Items b on b.prd_id=a.cld_itm_id and b.rcs_cus_ID=h.cus_id inner  JOIN tb_Stock c ON c.itm_id=b.prd_id inner join tb_Route_Items d on d.prd_id=b.prd_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID  left join tb_Foc f on f.itm_id= b.prd_id and f.customer_code=b.rcs_cus_ID    WHERE " + Query;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                //data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                data.setDiscount(cursor.getString(cursor.getColumnIndex("discount")));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex("prm_trn_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getSingleGRReturnId(String pkey,String type) {

        String GoodReturnID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID
                + " = ? AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey,type});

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

    public static String getTransctionkey() {

        String key = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                key = cursor.getString(cursor.getColumnIndex(CLD_CLR_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return key;
    }



    public static String GetHUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetLUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetHUomName(String itmID) {
        String qty = "cs";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "select uom.uom_name from tb_trxndetail dt inner join tb_ItemUOM uom" +
                " on uom.uom_id=dt.h_uom_id where cld_itm_id='"+itmID+"' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetLUomName(String itmID,String HuomName) {
        String qty = HuomName;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "select uom.uom_name from tb_trxndetail dt inner join tb_ItemUOM uom" +
                " on uom.uom_id=dt.l_uom_id where cld_itm_id='"+itmID+"' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static String GetTransactiongetFinalQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetTransactiongetHUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetTransactiongetLUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getInvoiceData(String id,String type) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_CLR_ID + " = ? AND trans_type in("+type+")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetailsReturnApprovalType(String id,String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + "  WHERE " + CLD_CLR_ID + " = ? AND trans_type in("+type+")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,a.weighing_item,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as rsn_ID "+
                "FROM tb_temp_sales_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+query+
                " union SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty," +
                "(\n" +
                "                     SELECT pru_uom_id\n" +
                "                      FROM tb_Route_Items_Sel_UOM \n" +
                "                      WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc DESC\n" +
                "                       LIMIT 1 \n" +
                "                    ) as h_uom_id,\n" +
                "\t\t\t\t\t(\n" +
                "                       SELECT pru_uom_id \n" +
                "                       FROM tb_Route_Items_Sel_UOM \n" +
                "                     WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc ASC \n" +
                "                       LIMIT 1 \n" +
                "                   ) as l_uom_id,"+
                "0.00 as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,'0' as rsn_ID FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id "+
                "not in(select ifnull(cld_itm_id,'') from tb_temp_sales_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));

                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData_mustell(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,a.weighing_item,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as" +
                " rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
                "FROM tb_temp_sales_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE ot.IsMustSellItem='Y' AND d.Customer_id="+cusId+query+
                " union SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty,0 as h_uom_id,0 as l_uom_id, "+
                "0.00 as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE b.IsMustSellItem='Y' and a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id "+
                "not in(select ifnull(cld_itm_id,'') from tb_temp_sales_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewOrderRequestDataSales(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id "+
                "FROM tb_temp_sales_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+query+
                " union SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty,0 as h_uom_id,0 as l_uom_id, "+
                "0.00 as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                "WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id "+
                "not in(select ifnull(cld_itm_id,'') from tb_temp_sales_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getDeliverySalesItemsFilter(String pkey, int count, String query) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();

        String selectQuery = " SELECT X.* FROM ( "+
                " SELECT "+
                " dd.transtype,dd.HigherPrice,dd.LowerPrice,dd.itm_ID AS sld_itm_ID,h.ord_cusID AS sal_cus_ID,dd.TotalQty,b.prd_NameArabic_Long_Description, "+
                " b.prd_item_long_desc,dd.HigherQty,IFNULL(dd.LowerQty, 0) AS LowerQty,b.sort_id,'0' AS pmd_VATPerc,b.prd_image,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id, "+
                " b.prd_sct_id,IFNULL(g.quantity, 0) AS quantity,IFNULL(ot.h_uom_id, dd.HigherUOM) AS h_uom_id,IFNULL(ot.l_uom_id, dd.LowerUOM) AS l_uom_id, "+
                " dd.Sold_H_UOM,dd.Sold_H_Qty,dd.Sold_L_UOM,dd.Sold_L_Qty,dd.Sale_H_UOM,IFNULL(ot.h_uom_qty, dd.Sale_H_Qty) AS Sale_H_Qty, dd.Sale_L_UOM, "+
                " IFNULL(ot.l_uom_qty, dd.Sale_L_Qty) AS Sale_L_Qty,dd.SubTotal AS SubTotal_OD,dd.VATAmount AS VATAmount_OD,dd.Discount AS Discount_OD,ifnull(dd.odd_DiscountPercentage,'0.00') AS odd_DiscountPercentage, b.prd_code,dd.Sale_H_Qty AS ordhqty,dd.Sale_L_Qty AS ordlqty, "+
                " IFNULL(ot.rsn_ID, '0') AS rsn_ID FROM tb_recent_order_delivery_detail dd INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = dd.OrderID "+
                " INNER JOIN tb_Route_Items b ON b.prd_id = dd.itm_ID "+
                " INNER JOIN tb_Customer e ON e.Customer_id = h.ord_cusID "+
                " LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = b.prd_id AND ot.trans_type = dd.transtype "+
                " INNER JOIN ( "+
                " SELECT pru_price AS h_price, rop_prd_id, pru_uom_id, pru_upc AS h_pru_upc "+
                " FROM tb_Route_Items_Sel_UOM ) tmphigher ON tmphigher.rop_prd_id = dd.itm_ID AND tmphigher.pru_uom_id = dd.Sale_H_UOM "+
                " LEFT OUTER JOIN ( SELECT pru_price AS l_price, rop_prd_id, pru_uom_id, pru_upc AS l_pru_upc FROM tb_Route_Items_Sel_UOM) tmplower ON tmplower.rop_prd_id = dd.itm_ID AND tmplower.pru_uom_id = dd.Sale_L_UOM "+
                " LEFT OUTER JOIN tb_Stock g ON g.itm_id = dd.itm_ID WHERE b.EnableSalesHold = 'N' AND dd.OrderID = " + pkey + " " + query + " AND dd.transtype IN ('SL', 'FG') "+
        " ) AS X ORDER BY CAST(IFNULL(X.sort_id, 0) AS INT), X.transtype ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setDiscperc(cursor.getString(cursor.getColumnIndex("odd_DiscountPercentage")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));

                data.setOrdhqty(cursor.getString(cursor.getColumnIndex("ordhqty")));
                data.setOrdlqty(cursor.getString(cursor.getColumnIndex("ordlqty")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentSalesHomeModel> getOrderDeliverySalesItemsFilter(String pkey, int count, String query) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();

        String selectQuery = " SELECT X.* FROM ( "+
                " SELECT "+
                " dd.transtype,dd.isPromo,IFNULL(NULLIF(dd.HigherPrice, ''), 0) AS HigherPrice,IFNULL(NULLIF(dd.LowerPrice, ''), 0) AS LowerPrice,dd.itm_ID AS sld_itm_ID,h.ord_cusID AS sal_cus_ID,dd.TotalQty,b.prd_NameArabic_Long_Description,b.weighing_item, "+
                " b.prd_item_long_desc,dd.HigherQty,IFNULL(dd.LowerQty, 0) AS LowerQty,b.sort_id,dd.VATPercent AS pmd_VATPerc,b.prd_image,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id, "+
                " b.prd_sct_id,IFNULL(g.quantity, 0) AS quantity,IFNULL(ot.h_uom_id, dd.HigherUOM) AS h_uom_id,IFNULL(ot.l_uom_id, dd.LowerUOM) AS l_uom_id, "+
                " dd.Sold_H_UOM,dd.Sold_H_Qty,dd.Sold_L_UOM,dd.Sold_L_Qty,dd.Sale_H_UOM,IFNULL(ot.h_uom_qty, dd.Sale_H_Qty) AS Sale_H_Qty, dd.Sale_L_UOM, "+
                " IFNULL(ot.l_uom_qty, dd.Sale_L_Qty) AS Sale_L_Qty,dd.SubTotal AS SubTotal_OD,dd.VATAmount AS VATAmount_OD,dd.Discount AS Discount_OD,ifnull(dd.odd_DiscountPercentage,'0.00') AS odd_DiscountPercentage, b.prd_code,dd.Sale_H_Qty AS ordhqty,dd.Sale_L_Qty AS ordlqty, "+
                " IFNULL(ot.rsn_ID, '0') AS rsn_ID FROM tb_recent_order_delivery_detail dd INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = dd.OrderID "+
                " INNER JOIN tb_Route_Items b ON b.prd_id = dd.itm_ID "+
                " INNER JOIN tb_Customer e ON e.Customer_id = h.ord_cusID "+
                " LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = b.prd_id AND ot.trans_type = dd.transtype "+
                " INNER JOIN ( "+
                " SELECT pru_price AS h_price, rop_prd_id, pru_uom_id, pru_upc AS h_pru_upc "+
                " FROM tb_Route_Items_Sel_UOM ) tmphigher ON tmphigher.rop_prd_id = dd.itm_ID AND tmphigher.pru_uom_id = dd.Sale_H_UOM "+
                " LEFT OUTER JOIN ( SELECT pru_price AS l_price, rop_prd_id, pru_uom_id, pru_upc AS l_pru_upc FROM tb_Route_Items_Sel_UOM) tmplower ON tmplower.rop_prd_id = dd.itm_ID AND tmplower.pru_uom_id = dd.Sale_L_UOM "+
            //    " LEFT OUTER JOIN tb_Stock g ON g.itm_id = dd.itm_ID WHERE b.EnableSalesHold = 'N' AND dd.OrderID = " + pkey + " " + query + " AND dd.transtype IN ('SL', 'FG') "+
                " LEFT OUTER JOIN tb_Stock g ON g.itm_id = dd.itm_ID WHERE b.EnableSalesHold = 'N' AND dd.OrderID = " + pkey + " " + query + " AND dd.transtype IN ('SL') "+
                " ) AS X ORDER BY CAST(IFNULL(X.sort_id, 0) AS INT), X.transtype ";
        Log.d("SelectQueryA",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("TotalQty")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setDiscperc(cursor.getString(cursor.getColumnIndex("odd_DiscountPercentage")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));

                data.setOrdhqty(cursor.getString(cursor.getColumnIndex("ordhqty")));
                data.setOrdlqty(cursor.getString(cursor.getColumnIndex("ordlqty")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("isPromo")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData_order_delivery(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,a.weighing_item,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_ord_qty as h_uom_ord_qty,ot.l_uom_ord_qty as l_uom_ord_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent,ifnull(ot.discount,'0.00') as 'Discount_OD',ot.trans_type as transtype, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as rsn_ID "+
                "FROM tb_temp_sales_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                " left outer  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+query+
                " )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        Log.d("SelectQueryA",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex("h_uom_ord_qty")));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex("l_uom_ord_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex("transtype")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getOrderDeliverySalesItemsFilterAssignment(String pkey) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();

        String selectQuery = " SELECT X.* FROM ( "+
                " SELECT "+
                " dd.transtype,dd.HigherPrice,dd.LowerPrice,dd.itm_ID AS sld_itm_ID,h.ord_cusID AS sal_cus_ID,dd.TotalQty,b.prd_NameArabic_Long_Description,b.weighing_item, "+
                " b.prd_item_long_desc,b.spec,dd.HigherQty,IFNULL(dd.LowerQty, 0) AS LowerQty,b.sort_id,dd.VATPercent AS pmd_VATPerc,b.prd_image,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id, "+
                " b.prd_sct_id,IFNULL(g.quantity, 0) AS quantity,IFNULL(ot.h_uom_id, dd.HigherUOM) AS h_uom_id,IFNULL(ot.l_uom_id, dd.LowerUOM) AS l_uom_id, "+
                " dd.Sold_H_UOM,dd.Sold_H_Qty,dd.Sold_L_UOM,dd.Sold_L_Qty,dd.Sale_H_UOM,IFNULL(ot.h_uom_qty, dd.Sale_H_Qty) AS Sale_H_Qty, dd.Sale_L_UOM, "+
                " IFNULL(ot.l_uom_qty, dd.Sale_L_Qty) AS Sale_L_Qty,dd.SubTotal AS SubTotal_OD,dd.VATAmount AS VATAmount_OD,dd.Discount AS Discount_OD,ifnull(dd.odd_DiscountPercentage,'0.00') AS odd_DiscountPercentage, b.prd_code,dd.Sale_H_Qty AS ordhqty,dd.Sale_L_Qty AS ordlqty, "+
                " IFNULL(ot.rsn_ID, '0') AS rsn_ID FROM tb_recent_order_delivery_detail dd INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = dd.OrderID "+
                " INNER JOIN tb_Route_Items b ON b.prd_id = dd.itm_ID "+
                " INNER JOIN tb_Customer e ON e.Customer_id = h.ord_cusID "+
                " LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = b.prd_id AND ot.trans_type = dd.transtype "+
                " INNER JOIN ( "+
                " SELECT pru_price AS h_price, rop_prd_id, pru_uom_id, pru_upc AS h_pru_upc "+
                " FROM tb_Route_Items_Sel_UOM ) tmphigher ON tmphigher.rop_prd_id = dd.itm_ID AND tmphigher.pru_uom_id = dd.Sale_H_UOM "+
                " LEFT OUTER JOIN ( SELECT pru_price AS l_price, rop_prd_id, pru_uom_id, pru_upc AS l_pru_upc FROM tb_Route_Items_Sel_UOM) tmplower ON tmplower.rop_prd_id = dd.itm_ID AND tmplower.pru_uom_id = dd.Sale_L_UOM "+
            //    " LEFT OUTER JOIN tb_Stock g ON g.itm_id = dd.itm_ID WHERE b.EnableSalesHold = 'N' AND dd.OrderID = " + pkey + " " + query + " AND dd.transtype IN ('SL', 'FG') "+
                " LEFT OUTER JOIN tb_Stock g ON g.itm_id = dd.itm_ID WHERE b.EnableSalesHold = 'N' AND dd.OrderID = " + pkey + " " + " AND dd.transtype IN ('FG') "+
                " ) AS X ORDER BY CAST(IFNULL(X.sort_id, 0) AS INT), X.transtype ";
        Log.d("SelectQueryA",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("TotalQty")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setDiscperc(cursor.getString(cursor.getColumnIndex("odd_DiscountPercentage")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));

                data.setOrdhqty(cursor.getString(cursor.getColumnIndex("ordhqty")));
                data.setOrdlqty(cursor.getString(cursor.getColumnIndex("ordlqty")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("spec")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsFilter(String pkey, int count, String query, String cusId) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.weighing_item, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,'0.00') as prd_case_price,ifnull(ot.l_uom_price,'0.00') as prd_piece_price," +
                "ifnull(ot.h_uom_upc,'0') as h_uom_upc,ifnull(ot.l_uom_upc,'0') as l_uom_upc,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name," +
                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion " +
                " FROM tb_recent_sales b " +
                " inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id " +
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE b.sal_id="+pkey+" " + query +
                " union " +
                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty," +
                "ifnull(ot.h_uom_id,(\n" +
                "                      SELECT pru_uom_id\n" +
                "                      FROM tb_Route_Items_Sel_UOM \n" +
                "                      WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc DESC\n" +
                "                       LIMIT 1 \n" +
                "                    )) as h_uom_id,\n" +
                "\t\t\t\t\tifnull(ot.l_uom_id,(\n" +
                "                       SELECT pru_uom_id \n" +
                "                       FROM tb_Route_Items_Sel_UOM \n" +
                "                     WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc ASC \n" +
                "                       LIMIT 1 \n" +
                "                   )) as l_uom_id,"+
                " ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc," +
                " ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
                " d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+") and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsFilter_must_sell(String pkey, int count, String query, String cusId) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.weighing_item, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,'0.00') as prd_case_price,ifnull(ot.l_uom_price,'0.00') as prd_piece_price," +
                "ifnull(ot.h_uom_upc,'0') as h_uom_upc,ifnull(ot.l_uom_upc,'0') as l_uom_upc,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name," +
                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion " +
                " FROM tb_recent_sales b " +
                " inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id " +
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE ot.IsMustSellItem='Y' and b.sal_id="+pkey+" " + query +
                " union " +
                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id," +
                " ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc," +
                " ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
                " d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE b.IsMustSellItem='Y' and a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+") and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void insertAllReturnDAta(ReturnDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, model.getTrasaction_ID());
            values.put(RET_INVOICE_NO, model.getInvoiceNumber());
            values.put(REQ_ID, model.getRequestId());
            values.put(RET_TYPE, "SR");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllReturnDeatils(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(REQ_ID, model.get(i).getReq_id());

                //values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                if(model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
                    values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                }
                else
                {
                    values.put(DISCOUNT, 0.00);
                }
                values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
                values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
                values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
                values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
                values.put(RET_TYPE, model.get(i).getRetType());
                if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                else
                {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SalesDetailDataModel> getAllSalesDetailForEnableDisableCondition() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT t.*,i.prd_cat_id,i.prd_sct_id FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getSingleRetType(String prdID, String page) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT ret_Type FROM " + TABLE_SALES_TRANSACTION_DETAILS  +  " rt inner join tb_trxnhdr  im on rt.cld_clr_id=im.id WHERE   cus_id = ? and  trans_type = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID, page});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(RET_TYPE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }



    public static void deleteOneRecordWithDlnid(String reqid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SALES_TRANSACTION_DETAILS, REQ_ID + " = ? " ,
                new String[]{String.valueOf(reqid)});

        db.close();

    }


    public static ArrayList<SalesDetailDataModel> getAllSaleData() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_trxndetail ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static int getRowCount() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(*) FROM tb_trxndetail";

        // Open the database for read
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0); // The count is in the first column (index 0)
            }
            cursor.close();
        }

        db.close();

        return count;
    }

    public static   String getLinetotalamount(String reqid) {
        String amt="0.0";
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Retrieve the current TOTAL_GOOD_RETURN_AMOUNT using an alias
           // Cursor cursor = db.rawQuery("SELECT line_total  FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE req_ID = '" + reqid + "'", null);

            String selectQuery = "SELECT line_total FROM tb_trxndetail WHERE req_ID = '" + reqid + "' ";
            // Open database for Read / Write
            //final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, null);
            Double currentAmount = 0.0;

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    currentAmount =currentAmount+ Double.parseDouble(cursor.getString(cursor.getColumnIndex("line_total")));
                    cursor.moveToNext();
                }
                cursor.close();
            }
            amt=String.valueOf(currentAmount);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return amt;
    }

    public static int checkscheduleretwithoutinvoice(String cldid,String itmid,String transtype) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE cld_clr_id='"+cldid+"' AND cld_itm_id='"+itmid+"' AND trans_type='"+transtype+"'   ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  null);


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static String GetHigherPrice(String itmID,String type,String retType,String approvalStatus) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +
                " AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? AND " + APPROVAL_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type,retType,approvalStatus});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetHigherQty(String itmID,String type,String retType,String approvalStatus) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +
                " AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? AND " + APPROVAL_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type,retType,approvalStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetLowerPrice(String itmID,String type,String retType,String approvalStatus) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +
                " AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? AND " + APPROVAL_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type,retType,approvalStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_PRICE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetLowerQty(String itmID,String type,String retType,String approvalStatus) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +
                " AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? AND " + APPROVAL_STATUS + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type,retType,approvalStatus});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static void deleteForReturn(String itemId,String transType,String retType,String approvalStatus) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_ITM_ID + " = ?" +
                        " AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? AND " + APPROVAL_STATUS + " = ?",
                new String[]{itemId,transType,retType,approvalStatus});

        db.close();

    }
//    public static  void deleteForReturn(String itemId,String transType,String retType,String approvalStatus){
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_ITM_ID + " = "+ itemId+" AND trans_type='"+transType+" ' AND ret_Type ='"+retType+"' AND approval_status ='"+approvalStatus+"' ",null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }
    public static void updateQtyWithReason(String itemId,String approvalStatus,String reasonId,String transType,String retType) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_SALES_TRANSACTION_DETAILS, values, CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? ", new String[]{itemId,transType,retType});
        db.close();
        //return status;
    }

    public static void updateQtyWithReasonInvoice(String itemId,String invoiceId,String approvalStatus,String reasonId,String transType,String retType) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_SALES_TRANSACTION_DETAILS, values, CLD_ITM_ID + " = ? AND " + RET_INVOICE_NO + " = ? AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? ", new String[]{itemId,invoiceId,transType,retType});
        db.close();
        //return status;
    }
//    public static ArrayList<SalesDetailDataModel> getNewEditData(String pkey, String cusId, int count, String query,String payType,String query2,String query3) {
//
//        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
//        String firstQuery = "CREATE TABLE TEMPSpecialPrice AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
//        String secondQuery = "CREATE TABLE FinalItemPrice AS\n" +
//                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
//                "from\n" +
//                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
//                " \n" +
//                " from\n" +
//                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
//                " ) A \n" +
//                " left outer join TEMPSpecialPrice B\n" +
//                " ON B.prd_id=A.rop_prd_id \n" +
//                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
//                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
//                //" group by pru_uom_id,pru_price "+
//                " order by cast(IM.pru_upc as int) desc ";
////        String finalQuery = "select *,quantity/h_uom_upc as h_van_stock,quantity % h_uom_upc as l_van_stock" +
////                " from (select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id, ot.h_uom_qty as h_uom_qty,\n" +
////                "ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price as prd_piece_price,\n" +
////                "ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,ot.vat_percent,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,\n" +
////                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as \n" +
////                "rsn_ID FROM tb_temp_sales_request ot \n" +
////                "inner join tb_Route_Items a ON \n" +
////                " a.prd_id = ot.cld_itm_id \n" +
////                " inner join tb_Customer d \n" +
////                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id \n" +
////                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
////                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
////                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid',pru_uom_id as h_pru_uom_id\n" +
////                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
////                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
////                " \n" +
////                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid',pru_uom_id as l_pru_uom_id,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
////                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
////                " WHERE d.Customer_id="+cusId+query+query2+
////                " union \n" +
////                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 as h_uom_qty,0 as l_uom_qty,\n" +
////                " RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
////                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
////                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,\n" +
////                " RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
////                " ifnull(promotion,'0') as Ispromotion,'0' as rsn_ID FROM tb_Route_Items a \n" +
////                " inner join tb_cus_map_detail b ON b.prd_id = a.prd_id \n" +
////                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
////                " inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
////                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id \n" +
////                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id  \n" +
////                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
////                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
////                "\t\t\t\t   \n" +
////                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,\n" +
////                " \n" +
////                " pru_price as h_pru_price\n" +
////                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
////                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
////                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc \n" +
////                " as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
////                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
////                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+query3+" and a.prd_id not in(select ifnull(cld_itm_id,'') \n" +
////                "from tb_temp_sales_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET  ("+count+" - 1) * 300)B";
//
//        String finalQuery ="select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock ,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "                        (select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc\n" +
//                "\n" +
//                "from (select A.* FROM ( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id \n" +
//                ",COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id))  l_pru_price,\n" +
//                " a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id, ot.h_uom_qty as h_uom_qty,\n" +
//                "ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price as prd_piece_price,\n" +
//                "ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,ot.vat_percent,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,\n" +
//                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as \n" +
//                "rsn_ID FROM tb_temp_sales_request ot \n" +
//                "inner join tb_Route_Items a ON \n" +
//                " a.prd_id = ot.cld_itm_id \n" +
//                " inner join tb_Customer d \n" +
//                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                "   left outer join \n" +
//                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "                          left outer join \n" +
//                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
//                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " WHERE d.Customer_id="+cusId+query+query2+
//                " union " +
//                "SELECT  RT1.h_pru_upc ,RT1.h_pru_uom_id AS h_pru_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = RT1.h_pru_uom_id) h_pru_price ,\n" +
//                "RT1.h_uom_name AS h_uom_name,RT2.l_pru_upc, RT2.l_pru_uom_id AS l_pru_uom_id \n" +
//                ",RT2.l_uom_name AS l_uom_name,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id =  RT2.l_pru_uom_id)  l_pru_price,a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 as h_uom_qty,0 as l_uom_qty,\n" +
//                " RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,\n" +
//                " RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                " ifnull(promotion,'0') as Ispromotion,'0' as rsn_ID FROM tb_Route_Items a \n" +
//                " inner join tb_cus_map_detail b ON b.prd_id = a.prd_id \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id \n" +
//                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
//                "\t\t\t\t   left outer join \n" +
//                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "                          left outer join \n" +
//                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
//                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " WHERE a.EnableSalesHold='N' and  c.cus_id = "+cusId+query+query3+" and a.prd_id not in(select ifnull(cld_itm_id,'') \n" +
//                "from tb_temp_sales_request ) )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET  (1 - 1) * 300)B";
//        // Open database for Read / Write
////        final SQLiteDatabase db = open();
////        Cursor cursor = db.rawQuery(selectQuery, null);
//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor=null;
//        db.beginTransaction();
//        try {
//            db.execSQL(firstQuery);
//            db.execSQL(secondQuery);
//            cursor = db.rawQuery(finalQuery, null);
//            db.setTransactionSuccessful();
//
//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//        }
//        finally {
//            db.endTransaction();
//        }
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SalesDetailDataModel data = new SalesDetailDataModel();
//                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
//                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
//                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
//                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
//                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
//                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
//                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
//                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
//                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
//                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
//                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
//                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
//                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
//                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
//                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
//
//                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
//                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
//                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
//
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
//                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
//                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
//                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
//                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
//                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                model.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        try{
//            db.execSQL(dropQuery1);
//            db.execSQL(dropQuery2);
//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//        }
//
//        db.close();
//        return model;
//    }
    public static ArrayList<SalesDetailDataModel> getNewEditData(String pkey, String cusId, int count, String query,String payType,String query2,String query3) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";


//        String firstQuery = "CREATE TABLE TEMPSpecialPrice AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE TABLE FinalItemPrice AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPrice B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

//        String finalQuery ="select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock ,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "                        (select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
//                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc\n" +
//                "\n" +
//                "from (select A.* FROM ( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id \n" +
//                ",COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id))  l_pru_price,\n" +
//                " a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id, ot.h_uom_qty as h_uom_qty,\n" +
//                "ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price as prd_piece_price,\n" +
//                "ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,ot.vat_percent, ifnull(c.quantity, 0) - ifnull(( \n" +
//                "           select sum(td.total_qty) \n" +
//                "           from tb_trxndetail td \n" +
//                "           where td.cld_itm_id = c.itm_id and td.trans_type = 'FC' \n" +
//                "       ), 0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code, \n" +
//                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as \n" +
//                "rsn_ID,a.weighing_item FROM tb_temp_sales_request ot \n" +
//                "inner join tb_Route_Items a ON \n" +
//                " a.prd_id = ot.cld_itm_id \n" +
//                " inner join tb_Customer d \n" +
//                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                "   left outer join \n" +
//                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "                          left outer join \n" +
//                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
//                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " WHERE d.Customer_id="+cusId+query+query2+
//                " union " +
//                "SELECT  RT1.h_pru_upc ,RT1.h_pru_uom_id AS h_pru_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = RT1.h_pru_uom_id) h_pru_price ,\n" +
//                "RT1.h_uom_name AS h_uom_name,RT2.l_pru_upc, RT2.l_pru_uom_id AS l_pru_uom_id \n" +
//                ",RT2.l_uom_name AS l_uom_name,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id =  RT2.l_pru_uom_id)  l_pru_price,a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 as h_uom_qty,0 as l_uom_qty,\n" +
//                " RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,\n" +
//                " RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(c.quantity, 0) - ifnull(( \n" +
//                " select sum(td.total_qty) \n" +
//                " from tb_trxndetail td \n" +
//                " where td.cld_itm_id = c.itm_id and td.trans_type = 'FC' \n" +
//                "   ), 0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                " ifnull(promotion,'0') as Ispromotion,'0' as rsn_ID,a.weighing_item FROM tb_Route_Items a \n" +
//                " inner join tb_cus_map_detail b ON b.prd_id = a.prd_id \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id \n" +
//                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
//                "\t\t\t\t   left outer join \n" +
//                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "                          left outer join \n" +
//                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
//                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " WHERE a.EnableSalesHold='N' and  c.cus_id = "+cusId+query+query3+" and a.prd_id not in(select ifnull(cld_itm_id,'') \n" +
//                " from tb_temp_sales_request ) )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET  (1 - 1) * 300)B";


        String finalQuery ="select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock ,\n" +
                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
                "                        IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
                "                        (select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "                        IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
                "                        ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and\n" +
                "                        IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc\n" +
                "\n" +
                "from (select A.* FROM ( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id \n" +
                ",COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id))  l_pru_price,\n" +
                " a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id, ot.h_uom_qty as h_uom_qty,\n" +
                "ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price as prd_piece_price,\n" +
                "ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,ot.vat_percent, ifnull(c.quantity, 0) - ifnull(( \n" +
                "           select sum(td.total_qty) \n" +
                "           from tb_trxndetail td \n" +
                "           where td.cld_itm_id = c.itm_id and td.trans_type = 'FC' \n" +
                "       ), 0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code, \n" +
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,ifnull(ot.rsn_ID,'0') as \n" +
                "rsn_ID,a.weighing_item,d.rcs_EnableFrequentlyBoughtItems,\n" +
                " CASE WHEN FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority, \n" +
                " CASE \n" +
                " WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL \n" +
                " THEN '1' \n" +
                " ELSE '0' \n" +
                " END AS IsFrequentlyBought \n" +
                " FROM tb_temp_sales_request ot \n" +
                " inner join tb_Route_Items a ON \n" +
                " a.prd_id = ot.cld_itm_id \n" +
                " inner join tb_Customer d \n" +
                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id \n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                "   left outer join \n" +
                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
                "                          left outer join \n" +
                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ \n" +
                "      ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = d.customer_id \n" +
                " WHERE d.Customer_id="+cusId+query+query2+
                " union " +
                "SELECT  RT1.h_pru_upc ,RT1.h_pru_uom_id AS h_pru_uom_id, \n" +
                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = RT1.h_pru_uom_id) h_pru_price ,\n" +
                "RT1.h_uom_name AS h_uom_name,RT2.l_pru_upc, RT2.l_pru_uom_id AS l_pru_uom_id \n" +
                ",RT2.l_uom_name AS l_uom_name,\n" +
                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id =  RT2.l_pru_uom_id)  l_pru_price,a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 as h_uom_qty,0 as l_uom_qty,\n" +
                " RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,\n" +
                " RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(c.quantity, 0) - ifnull(( \n" +
                " select sum(td.total_qty) \n" +
                " from tb_trxndetail td \n" +
                " where td.cld_itm_id = c.itm_id and td.trans_type = 'FC' \n" +
                "   ), 0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
                " ifnull(promotion,'0') as Ispromotion,'0' as rsn_ID,a.weighing_item,\n" +
                "      d.rcs_EnableFrequentlyBoughtItems, \n" +
                "      CASE WHEN FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority, \n" +
                "      CASE \n" +
                "        WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL \n" +
                "        THEN '1' \n" +
                "        ELSE '0' \n" +
                "      END AS IsFrequentlyBought \n" +
                " FROM tb_Route_Items a \n" +
                " inner join tb_cus_map_detail b ON b.prd_id = a.prd_id \n" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id \n" +
                " inner  JOIN tb_Stock c ON c.itm_id=a.prd_id  \n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
                "\t\t\t\t   left outer join \n" +
                "                          (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
                "                          pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
                "                          on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
                "                          left outer join \n" +
                "                          (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                "                          u.uom_name as l_uom_name,rop_prd_id \n" +
                "                          from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ \n" +
                "      ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id \n" +
                "    WHERE a.EnableSalesHold = 'N' \n" +
                "      AND c.cus_id = " + cusId + query + query3 + "\n" +
                "      AND a.prd_id NOT IN (SELECT IFNULL(cld_itm_id, '') FROM tb_temp_sales_request) \n" +
                "  ) A  WHERE quantity > 0 \n" +
                "  ORDER BY sort_priority ASC, CAST(IFNULL(A.sort_id, 0) AS INT) \n" +
                "  LIMIT 300 OFFSET (1 - 1) * 300 \n" +
                ") B";

        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {

            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(finalQuery, null);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));

                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_ID")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));

                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsNew(String pkey, int count, String query, String cusId,String payType,String query2,String query3) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        String firstQuery = "CREATE Temp TABLE TEMPSpecialPrice AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id ="+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE Temp TABLE FinalItemPrice AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id,'"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPrice B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
               // " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";
//        String selectQuery = " select *,quantity/h_uom_upc as h_van_stock,quantity % h_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty)\n" +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as\n" +
//                " rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion  \n" +
//                " FROM tb_recent_sales b  inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id  inner join tb_Customer d on d.Customer_id="+cusId +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p inner join tb_Promo_Qualification pq on \n" +
//                " pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid',pru_upc \n" +
//                " as h_pru_upc,pru_uom_id as h_pru_uom_id\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid',pru_upc \n" +
//                " as l_pru_upc,pru_uom_id as l_pru_uom_id,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " WHERE b.sal_id="+pkey+"  and  quantity>0 "+ query +query2+
//                " union \n" +
//                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, \n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty, RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(quantity,0) as quantity,\n" +
//                "\t\t\t\t   a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                "\t\t\t\t   left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.prd_id \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                "\t\t\t\t    left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,\n" +
//                " \n" +
//                " pru_price as h_pru_price\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc \n" +
//                " as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "\t\t\t\t   WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +query3+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+")\n" +
//                "\t\t\t\t   and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

//        String selectQuery ="select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock\n" +
//                ",\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc\n" +
//                " from\n" +
//                "(SELECT RT1.h_pru_upc\n" +
//                " ,COALESCE(b.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "(select u.uom_name from tb_Route_Items_Sel_UOM I inner join tb_ItemUOM u on u.uom_id=I.pru_uom_id where rop_prd_id=a.prd_id and pru_uom_id=COALESCE(b.h_uom_id, RT1.h_pru_uom_id))h_uom_name,\n" +
//                "--COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,\n" +
//                "RT2.l_pru_upc,COALESCE(b.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(b.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,\n" +
//                "  ifnull((select u.uom_name from tb_Route_Items_Sel_UOM I inner join tb_ItemUOM u on u.uom_id=I.pru_uom_id where rop_prd_id=a.prd_id and pru_uom_id=COALESCE(b.l_uom_id, RT2.l_pru_uom_id)),'')l_uom_name,\n" +
//                " -- COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                " a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId +" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty)\n" +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,\n" +
//                " 0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as\n" +
//                " rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(b.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion,a.weighing_item  \n" +
//                " FROM tb_recent_sales b  inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//        " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id and  c.cus_id="+cusId +"  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p inner join tb_Promo_Qualification pq on \n" +
//                " pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId +") PRM on PRM.promotion=a.prd_id  \n" +
//                " left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "  \n" +
//                " WHERE b.sal_id="+pkey+"  and  quantity>0 "+ query +query2+  "   union "+
//                " SELECT  RT1.h_pru_upc  ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                " a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, \n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
//                "\t\t\t\t   b.pmd_VATPerc,ifnull(quantity,0) as quantity,\n" +
//                "\t\t\t\t   a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id and  c.cus_id="+cusId +"  inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                "\t\t\t\t   left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.prd_id \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId +") PRM on PRM.promotion=a.prd_id \n" +
//                " left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "\t\t\t\t   WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +query3+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+")\n" +
//                "\t\t\t\t   and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300";

        String selectQuery =
                "SELECT *, " +
                        "       quantity/h_pru_upc AS h_van_stock, " +
                        "       quantity % h_pru_upc AS l_van_stock, " +
                        "       (SELECT MAX(U.uom_name) " +
                        "          FROM tb_Route_Items_Sel_UOM IM " +
                        "          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=h_pru_upc) AS h_van_uom_name, " +
                        "       (SELECT MAX(U.uom_name) " +
                        "          FROM tb_Route_Items_Sel_UOM IM " +
                        "          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=l_pru_upc) AS l_van_uom_name, " +
                        "       IFNULL((SELECT MAX(IM.pru_upc) " +
                        "                 FROM tb_Route_Items_Sel_UOM IM " +
                        "                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= h_pru_uom_id " +
                        "                  AND U.uom_name = h_uom_name),'0') AS h_upc, " +
                        "       IFNULL((SELECT MAX(IM.pru_upc) " +
                        "                 FROM tb_Route_Items_Sel_UOM IM " +
                        "                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= l_pru_uom_id " +
                        "                  AND U.uom_name = l_uom_name), '0') AS l_upc " +
                        "FROM ( " +

                        "  SELECT RT1.h_pru_upc, " +
                        "         COALESCE(b.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price, " +
                        "         (SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id " +
                        "           WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_uom_name, " +
                        "         RT2.l_pru_upc, " +
                        "         COALESCE(b.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price, " +
                        "         IFNULL((SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id " +
                        "                  WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.l_uom_id, RT2.l_pru_uom_id)),'') AS l_uom_name, " +
                        "         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, " +
                        "         " + cusId + " AS cus_id, IFNULL(ot.h_uom_qty,b.sld_CaseQty) AS h_uom_qty, IFNULL(ot.l_uom_qty,b.sld_PieceQty) AS l_uom_qty, " +
                        "         0 AS vat_percent, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat AS rcs_IsVAT, " +
                        "         a.prd_cat_id,a.prd_sct_id,-1 AS sort_id, IFNULL(CMD.IsMustSellItem,'N') AS IsMustSellItem, " +
                        "         IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "  FROM tb_recent_sales b " +
                        "  INNER JOIN tb_Route_Items a ON a.prd_id=b.sld_itm_id " +
                        "  INNER JOIN tb_cus_map_detail CMD ON CMD.prd_id=a.prd_id " +
                        "  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=CMD.cpm_pmg_id AND c.cus_id=" + cusId + " " +
                        "  INNER JOIN tb_Customer d ON d.Customer_id=" + cusId + " " +
                        "  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id " +
                        "  INNER JOIN tb_Stock g ON g.itm_id=b.sld_itm_id " +
                        "  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM ON PRM.promotion=a.prd_id " +
                        "  LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
                        "  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "  WHERE b.sal_id=" + pkey + " AND quantity>0 " + query + query2 +

                        "  UNION " +

                        "  SELECT RT1.h_pru_upc, " +
                        "         COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price, " +
                        "         COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name, " +
                        "         RT2.l_pru_upc, " +
                        "         COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price, " +
                        "         COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name, " +
                        "         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, " +
                        "         c.cus_id,IFNULL(ot.h_uom_qty,0) AS h_uom_qty, IFNULL(ot.l_uom_qty,0) AS l_uom_qty, " +
                        "         b.pmd_VATPerc, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat AS rcs_IsVAT, " +
                        "         a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion,a.weighing_item, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "  FROM tb_Route_Items a " +
                        "  INNER JOIN tb_cus_map_detail b ON b.prd_id=a.prd_id " +
                        "  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=b.cpm_pmg_id AND c.cus_id=" + cusId + " " +
                        "  INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id " +
                        "  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id " +
                        "  INNER JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                        "  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM ON PRM.promotion=a.prd_id " +
                        "  LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
                        "  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "  WHERE a.EnableSalesHold='N' AND c.cus_id=" + cusId + query + query3 + " " +
                        "    AND a.prd_id NOT IN (SELECT sld_itm_id FROM tb_recent_sales WHERE sal_id=" + pkey + ") " +
                        "    AND quantity>0 " +

                        ") A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300";
//                        "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                        "LIMIT 300 OFFSET ("+count+" - 1) * 300";

//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";
        Log.d("firstQuery",firstQuery);
        Log.d("secondQuery",secondQuery);
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(selectQuery, null);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));

                // data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                // data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
//                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
//                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));

                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_van_Upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_van_Upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought"))); // 🔹 new field

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        db.close();
        return model;
    }

    public static int getNewCollectionDetailsNewCount(String pkey, int count, String query, String cusId,String payType,String query2,String query3) {

        int totalCount=0;

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        String firstQuery = "CREATE Temp TABLE TEMPSpecialPriceCount AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id ="+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE Temp TABLE FinalItemPriceCount AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id,'"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPriceCount B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
               // " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";
        String selectQuery = "SELECT COUNT(*) AS total_count\n" +
                "FROM (\n" +
                "    SELECT A.*,\n" +
                "           A.quantity / A.h_pru_upc AS h_van_stock,\n" +
                "           A.quantity % A.h_pru_upc AS l_van_stock,\n" +
                "           (SELECT MAX(U.uom_name)\n" +
                "              FROM tb_Route_Items_Sel_UOM IM\n" +
                "              INNER JOIN tb_ItemUOM U ON U.uom_id = IM.pru_uom_id\n" +
                "             WHERE IM.rop_prd_id = A.prd_id AND IM.pru_upc = A.h_pru_upc) AS h_van_uom_name,\n" +
                "           (SELECT MAX(U.uom_name)\n" +
                "              FROM tb_Route_Items_Sel_UOM IM\n" +
                "              INNER JOIN tb_ItemUOM U ON U.uom_id = IM.pru_uom_id\n" +
                "             WHERE IM.rop_prd_id = A.prd_id AND IM.pru_upc = A.l_pru_upc) AS l_van_uom_name,\n" +
                "           IFNULL((SELECT MAX(IM.pru_upc)\n" +
                "                     FROM tb_Route_Items_Sel_UOM IM\n" +
                "                     INNER JOIN tb_ItemUOM U ON U.uom_id = IM.pru_uom_id\n" +
                "                    WHERE IM.rop_prd_id = A.prd_id AND IM.pru_uom_id = A.h_pru_uom_id\n" +
                "                      AND U.uom_name = A.h_uom_name), '0') AS h_upc,\n" +
                "           IFNULL((SELECT MAX(IM.pru_upc)\n" +
                "                     FROM tb_Route_Items_Sel_UOM IM\n" +
                "                     INNER JOIN tb_ItemUOM U ON U.uom_id = IM.pru_uom_id\n" +
                "                    WHERE IM.rop_prd_id = A.prd_id AND IM.pru_uom_id = A.l_pru_uom_id\n" +
                "                      AND U.uom_name = A.l_uom_name), '0') AS l_upc\n" +
                "    FROM (\n" +
                "        -- Inner UNION query\n" +
                "        SELECT RT1.h_pru_upc,\n" +
                "               COALESCE(b.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id,\n" +
                "               (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price,\n" +
                "               (SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id\n" +
                "                 WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_uom_name,\n" +
                "               RT2.l_pru_upc,\n" +
                "               COALESCE(b.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id,\n" +
                "               (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price,\n" +
                "               IFNULL((SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id\n" +
                "                        WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.l_uom_id, RT2.l_pru_uom_id)), '') AS l_uom_name,\n" +
                "               a.prd_id, a.prd_image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc,\n" +
                "               <cusId> AS cus_id,\n" +
                "               IFNULL(ot.h_uom_qty, b.sld_CaseQty) AS h_uom_qty,\n" +
                "               IFNULL(ot.l_uom_qty, b.sld_PieceQty) AS l_uom_qty,\n" +
                "               0 AS vat_percent,\n" +
                "               IFNULL(quantity,0) AS quantity,\n" +
                "               a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat AS rcs_IsVAT,\n" +
                "               a.prd_cat_id, a.prd_sct_id, -1 AS sort_id, IFNULL(CMD.IsMustSellItem,'N') AS IsMustSellItem,\n" +
                "               IFNULL(promotion,'0') AS Ispromotion, a.weighing_item,\n" +
                "               CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought\n" +
                "        FROM tb_recent_sales b\n" +
                "        INNER JOIN tb_Route_Items a ON a.prd_id=b.sld_itm_id\n" +
                "        INNER JOIN tb_cus_map_detail CMD ON CMD.prd_id=a.prd_id\n" +
                "        INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=CMD.cpm_pmg_id AND c.cus_id=<cusId>\n" +
                "        INNER JOIN tb_Customer d ON d.Customer_id=<cusId>\n" +
                "        LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id\n" +
                "        INNER JOIN tb_Stock g ON g.itm_id=b.sld_itm_id\n" +
                "        LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p\n" +
                "                          INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=<cusId>) PRM\n" +
                "                     ON PRM.promotion=a.prd_id\n" +
                "        LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id\n" +
                "        LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc, IU.id AS hid, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, u.uom_name AS h_uom_name, rop_prd_id\n" +
                "                         FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT1\n" +
                "                 ON RT1.rop_prd_id=a.prd_id\n" +
                "        LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc, IU.id AS lid, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id\n" +
                "                         FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT2\n" +
                "                 ON RT2.rop_prd_id=a.prd_id\n" +
                "        WHERE b.sal_id=<pkey> AND quantity>0 <query> <query2>\n" +
                "\n" +
                "        UNION\n" +
                "\n" +
                "        -- Second part of UNION\n" +
                "        SELECT RT1.h_pru_upc,\n" +
                "               COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id,\n" +
                "               (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price,\n" +
                "               COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,\n" +
                "               RT2.l_pru_upc,\n" +
                "               COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id,\n" +
                "               (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price,\n" +
                "               COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
                "               a.prd_id, a.prd_image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc,\n" +
                "               c.cus_id, IFNULL(ot.h_uom_qty,0) AS h_uom_qty, IFNULL(ot.l_uom_qty,0) AS l_uom_qty,\n" +
                "               b.pmd_VATPerc, IFNULL(quantity,0) AS quantity, a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat AS rcs_IsVAT,\n" +
                "               a.prd_cat_id, a.prd_sct_id, a.sort_id, b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion, a.weighing_item,\n" +
                "               CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought\n" +
                "        FROM tb_Route_Items a\n" +
                "        INNER JOIN tb_cus_map_detail b ON b.prd_id=a.prd_id\n" +
                "        INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=b.cpm_pmg_id AND c.cus_id=<cusId>\n" +
                "        INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id\n" +
                "        LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id\n" +
                "        INNER JOIN tb_Stock g ON g.itm_id=b.prd_id\n" +
                "        LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p\n" +
                "                          INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=<cusId>) PRM\n" +
                "                     ON PRM.promotion=a.prd_id\n" +
                "        LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id\n" +
                "        LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc, IU.id AS hid, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, u.uom_name AS h_uom_name, rop_prd_id\n" +
                "                         FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT1\n" +
                "                 ON RT1.rop_prd_id=a.prd_id\n" +
                "        LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc, IU.id AS lid, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id\n" +
                "                         FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT2\n" +
                "                 ON RT2.rop_prd_id=a.prd_id\n" +
                "        WHERE a.EnableSalesHold='N' AND c.cus_id=<cusId> <query> <query3>\n" +
                "          AND a.prd_id NOT IN (SELECT sld_itm_id FROM tb_recent_sales WHERE sal_id=<pkey>)\n" +
                "          AND quantity>0\n" +
                "    ) A\n" +
                ") total_result";
//                        "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                        "LIMIT 300 OFFSET ("+count+" - 1) * 300";

//        String dropQuery1 = "drop table TEMPSpecialPriceCount";
//        String dropQuery2 = "drop table FinalItemPriceCount";
        Log.d("firstQuery",firstQuery);
        Log.d("secondQuery",secondQuery);
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            Cursor countCursor = db.rawQuery(selectQuery, null);
            if (countCursor.moveToFirst()) {
                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));

            }
            countCursor.close();
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }


        try{
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        db.close();
        return totalCount;
    }

    public static int getNewCollectionDetailsCount(String pkey, String cusId, String payType, String query, String query2, String query3) {

        int totalCount = 0;

        // Updated temp table names
        String firstQuery = "CREATE Temp TABLE TEMPSpecialPrice AS\n" +
                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
                "WHERE h.rcs_cus_id ="+cusId+
                " AND prh_paymode = '"+payType+"' "+
                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String secondQuery = "CREATE Temp TABLE FinalItemPrice AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id,'"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPrice B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";
        // Count query
        String countQuery =
                "SELECT COUNT(*) AS total_count FROM (\n" +
                        "SELECT *, \" +\n" +
                        "                        \"       quantity/h_pru_upc AS h_van_stock, \" +\n" +
                        "                        \"       quantity % h_pru_upc AS l_van_stock, \" +\n" +
                        "                        \"       (SELECT MAX(U.uom_name) \" +\n" +
                        "                        \"          FROM tb_Route_Items_Sel_UOM IM \" +\n" +
                        "                        \"          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id \" +\n" +
                        "                        \"         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=h_pru_upc) AS h_van_uom_name, \" +\n" +
                        "                        \"       (SELECT MAX(U.uom_name) \" +\n" +
                        "                        \"          FROM tb_Route_Items_Sel_UOM IM \" +\n" +
                        "                        \"          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id \" +\n" +
                        "                        \"         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=l_pru_upc) AS l_van_uom_name, \" +\n" +
                        "                        \"       IFNULL((SELECT MAX(IM.pru_upc) \" +\n" +
                        "                        \"                 FROM tb_Route_Items_Sel_UOM IM \" +\n" +
                        "                        \"                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id \" +\n" +
                        "                        \"                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= h_pru_uom_id \" +\n" +
                        "                        \"                  AND U.uom_name = h_uom_name),'0') AS h_upc, \" +\n" +
                        "                        \"       IFNULL((SELECT MAX(IM.pru_upc) \" +\n" +
                        "                        \"                 FROM tb_Route_Items_Sel_UOM IM \" +\n" +
                        "                        \"                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id \" +\n" +
                        "                        \"                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= l_pru_uom_id \" +\n" +
                        "                        \"                  AND U.uom_name = l_uom_name), '0') AS l_upc \" +\n" +
                        "                        \"FROM ( \" +\n" +
                        "\n" +
                        "                        \"  SELECT RT1.h_pru_upc, \" +\n" +
                        "                        \"         COALESCE(b.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \" +\n" +
                        "                        \"         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price, \" +\n" +
                        "                        \"         (SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id \" +\n" +
                        "                        \"           WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) AS h_uom_name, \" +\n" +
                        "                        \"         RT2.l_pru_upc, \" +\n" +
                        "                        \"         COALESCE(b.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, \" +\n" +
                        "                        \"         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price, \" +\n" +
                        "                        \"         IFNULL((SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id \" +\n" +
                        "                        \"                  WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.l_uom_id, RT2.l_pru_uom_id)),'') AS l_uom_name, \" +\n" +
                        "                        \"         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, \" +\n" +
                        "                        \"         \" + cusId + \" AS cus_id, IFNULL(ot.h_uom_qty,b.sld_CaseQty) AS h_uom_qty, IFNULL(ot.l_uom_qty,b.sld_PieceQty) AS l_uom_qty, \" +\n" +
                        "                        \"         0 AS vat_percent, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat AS rcs_IsVAT, \" +\n" +
                        "                        \"         a.prd_cat_id,a.prd_sct_id,-1 AS sort_id, IFNULL(CMD.IsMustSellItem,'N') AS IsMustSellItem, \" +\n" +
                        "                        \"         IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, \" +\n" +
                        "                        \"         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought \" +\n" +
                        "                        \"  FROM tb_recent_sales b \" +\n" +
                        "                        \"  INNER JOIN tb_Route_Items a ON a.prd_id=b.sld_itm_id \" +\n" +
                        "                        \"  INNER JOIN tb_cus_map_detail CMD ON CMD.prd_id=a.prd_id \" +\n" +
                        "                        \"  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=CMD.cpm_pmg_id AND c.cus_id=\" + cusId + \" \" +\n" +
                        "                        \"  INNER JOIN tb_Customer d ON d.Customer_id=\" + cusId + \" \" +\n" +
                        "                        \"  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id \" +\n" +
                        "                        \"  INNER JOIN tb_Stock g ON g.itm_id=b.sld_itm_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p \" +\n" +
                        "                        \"                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=\" + cusId + \") PRM ON PRM.promotion=a.prd_id \" +\n" +
                        "                        \"  LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id \" +\n" +
                        "                        \"                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id \" +\n" +
                        "                        \"                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id \" +\n" +
                        "                        \"  WHERE b.sal_id=\" + pkey + \" AND quantity>0 \" + query + query2 +\n" +
                        "\n" +
                        "                        \"  UNION \" +\n" +
                        "\n" +
                        "                        \"  SELECT RT1.h_pru_upc, \" +\n" +
                        "                        \"         COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \" +\n" +
                        "                        \"         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price, \" +\n" +
                        "                        \"         COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name, \" +\n" +
                        "                        \"         RT2.l_pru_upc, \" +\n" +
                        "                        \"         COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, \" +\n" +
                        "                        \"         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price, \" +\n" +
                        "                        \"         COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name, \" +\n" +
                        "                        \"         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, \" +\n" +
                        "                        \"         c.cus_id,IFNULL(ot.h_uom_qty,0) AS h_uom_qty, IFNULL(ot.l_uom_qty,0) AS l_uom_qty, \" +\n" +
                        "                        \"         b.pmd_VATPerc, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat AS rcs_IsVAT, \" +\n" +
                        "                        \"         a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion,a.weighing_item, \" +\n" +
                        "                        \"         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought \" +\n" +
                        "                        \"  FROM tb_Route_Items a \" +\n" +
                        "                        \"  INNER JOIN tb_cus_map_detail b ON b.prd_id=a.prd_id \" +\n" +
                        "                        \"  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=b.cpm_pmg_id AND c.cus_id=\" + cusId + \" \" +\n" +
                        "                        \"  INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id \" +\n" +
                        "                        \"  INNER JOIN tb_Stock g ON g.itm_id=b.prd_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p \" +\n" +
                        "                        \"                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=\" + cusId + \") PRM ON PRM.promotion=a.prd_id \" +\n" +
                        "                        \"  LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id \" +\n" +
                        "                        \"                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id \" +\n" +
                        "                        \"  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id \" +\n" +
                        "                        \"                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id \" +\n" +
                        "                        \"  WHERE a.EnableSalesHold='N' AND c.cus_id=\" + cusId + query + query3 + \" \" +\n" +
                        "                        \"    AND a.prd_id NOT IN (SELECT sld_itm_id FROM tb_recent_sales WHERE sal_id=\" + pkey + \") \" +\n" +
                        "                        \"    AND quantity>0 \" +\n" +
                        "\n" +
                        "                        \") A)";

        String dropQuery1 = "DROP TABLE IF EXISTS TempSpecialPrice";
        String dropQuery2 = "DROP TABLE IF EXISTS FinalItemPrice";

        SQLiteDatabase db = open();
        Cursor cursor = null;
        db.beginTransaction();
        try {
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(countQuery, null);
            db.setTransactionSuccessful();

            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(cursor.getColumnIndex("total_count"));
            }

        } catch (Exception e) {
            Log.d("exception", String.valueOf(e));
        } finally {
            db.endTransaction();
            if (cursor != null) cursor.close();
            try {
                db.execSQL(dropQuery1);
                db.execSQL(dropQuery2);
            } catch (Exception e) {
                Log.d("exception", String.valueOf(e));
            }
            db.close();
        }

        return totalCount;
    }


    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsNewOfftake(String pkey, int count, String query, String cusId,String payType,String query2,String query3) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        String firstQuery = "CREATE Temp TABLE TEMPSpecialPrice AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id ="+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE Temp TABLE FinalItemPrice AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id,'"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPrice B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";
//        String selectQuery = " select *,quantity/h_uom_upc as h_van_stock,quantity % h_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty)\n" +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as\n" +
//                " rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion  \n" +
//                " FROM tb_recent_sales b  inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id  inner join tb_Customer d on d.Customer_id="+cusId +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p inner join tb_Promo_Qualification pq on \n" +
//                " pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid',pru_upc \n" +
//                " as h_pru_upc,pru_uom_id as h_pru_uom_id\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid',pru_upc \n" +
//                " as l_pru_upc,pru_uom_id as l_pru_uom_id,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " WHERE b.sal_id="+pkey+"  and  quantity>0 "+ query +query2+
//                " union \n" +
//                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, \n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty, RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id, \n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,ifnull(quantity,0) as quantity,\n" +
//                "\t\t\t\t   a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                "\t\t\t\t   left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.prd_id \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                "\t\t\t\t    left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,\n" +
//                " \n" +
//                " pru_price as h_pru_price\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc \n" +
//                " as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "\t\t\t\t   WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +query3+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+")\n" +
//                "\t\t\t\t   and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

//        String selectQuery ="select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock\n" +
//                ",\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc\n" +
//                " from\n" +
//                "(SELECT RT1.h_pru_upc\n" +
//                " ,COALESCE(b.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(b.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "(select u.uom_name from tb_Route_Items_Sel_UOM I inner join tb_ItemUOM u on u.uom_id=I.pru_uom_id where rop_prd_id=a.prd_id and pru_uom_id=COALESCE(b.h_uom_id, RT1.h_pru_uom_id))h_uom_name,\n" +
//                "--COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,\n" +
//                "RT2.l_pru_upc,COALESCE(b.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(b.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,\n" +
//                "  ifnull((select u.uom_name from tb_Route_Items_Sel_UOM I inner join tb_ItemUOM u on u.uom_id=I.pru_uom_id where rop_prd_id=a.prd_id and pru_uom_id=COALESCE(b.l_uom_id, RT2.l_pru_uom_id)),'')l_uom_name,\n" +
//                " -- COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                " a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId +" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty)\n" +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,b.sld_PieceQty) as l_uom_qty,\n" +
//                " 0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as\n" +
//                " rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(b.IsMustSellItem,'N') AS 'IsMustSellItem' ,ifnull(promotion,'0') as Ispromotion,a.weighing_item  \n" +
//                " FROM tb_recent_sales b  inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//        " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id and  c.cus_id="+cusId +"  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p inner join tb_Promo_Qualification pq on \n" +
//                " pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId +") PRM on PRM.promotion=a.prd_id  \n" +
//                " left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "  \n" +
//                " WHERE b.sal_id="+pkey+"  and  quantity>0 "+ query +query2+  "   union "+
//                " SELECT  RT1.h_pru_upc  ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,\n" +
//                " a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, \n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
//                "\t\t\t\t   b.pmd_VATPerc,ifnull(quantity,0) as quantity,\n" +
//                "\t\t\t\t   a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id and  c.cus_id="+cusId +"  inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
//                "\t\t\t\t   left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.prd_id \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId +") PRM on PRM.promotion=a.prd_id \n" +
//                " left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "\t\t\t\t   WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +query3+" and a.prd_id  not in(select sld_itm_id from tb_recent_sales where sal_id = "+pkey+")\n" +
//                "\t\t\t\t   and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300";

        String selectQuery =
                "SELECT *, " +
                        "       quantity/h_pru_upc AS h_van_stock, " +
                        "       quantity % h_pru_upc AS l_van_stock, " +
                        "       (SELECT MAX(U.uom_name) " +
                        "          FROM tb_Route_Items_Sel_UOM IM " +
                        "          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=h_pru_upc) AS h_van_uom_name, " +
                        "       (SELECT MAX(U.uom_name) " +
                        "          FROM tb_Route_Items_Sel_UOM IM " +
                        "          INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "         WHERE IM.rop_prd_id=prd_id AND IM.pru_upc=l_pru_upc) AS l_van_uom_name, " +
                        "       IFNULL((SELECT MAX(IM.pru_upc) " +
                        "                 FROM tb_Route_Items_Sel_UOM IM " +
                        "                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= h_pru_uom_id " +
                        "                  AND U.uom_name = h_uom_name),'0') AS h_upc, " +
                        "       IFNULL((SELECT MAX(IM.pru_upc) " +
                        "                 FROM tb_Route_Items_Sel_UOM IM " +
                        "                 INNER JOIN tb_ItemUOM U ON U.uom_id=IM.pru_uom_id " +
                        "                WHERE IM.rop_prd_id=prd_id AND IM.pru_uom_id= l_pru_uom_id " +
                        "                  AND U.uom_name = l_uom_name), '0') AS l_upc " +
                        "FROM ( " +

                        "  SELECT RT1.h_pru_upc, " +
                        "         COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id,IFNULL(ot.total_qty,'0') AS total_qty_new,IFNULL(b.TotalQty,'0') AS lastvisitqty,IFNULL(ots.total_qty,'0') AS offtakesalesqty, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.HUOM_ID, RT1.h_pru_uom_id)) AS h_pru_price, " +
                        //"         (SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id " +
                        //"           WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.HUOM_ID, RT1.h_pru_uom_id)) AS h_uom_name, " +
                        "  COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name, " +
                        "         RT2.l_pru_upc, " +
                        "         COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = COALESCE(b.LUOM_ID, RT2.l_pru_uom_id)) AS l_pru_price, " +
                        //"         IFNULL((SELECT u.uom_name FROM tb_Route_Items_Sel_UOM I INNER JOIN tb_ItemUOM u ON u.uom_id=I.pru_uom_id " +
                        //"                  WHERE rop_prd_id=a.prd_id AND pru_uom_id=COALESCE(b.LUOM_ID, RT2.l_pru_uom_id)),'') AS l_uom_name, " +
                        "         COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name, " +
                        "         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, " +
                        "         " + cusId + " AS cus_id, IFNULL(ot.h_uom_qty,b.HQTY) AS h_uom_qty, IFNULL(ot.l_uom_qty,b.LQTY) AS l_uom_qty, " +
                        "         0 AS vat_percent, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat AS rcs_IsVAT, " +
                        "         a.prd_cat_id,a.prd_sct_id,-1 AS sort_id, IFNULL(CMD.IsMustSellItem,'N') AS IsMustSellItem, " +
                        "         IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "  FROM tb_last_visit_sales b  " +
                        "  INNER JOIN tb_Route_Items a ON a.prd_id=b.prd_ID " +
                        "  INNER JOIN tb_cus_map_detail CMD ON CMD.prd_id=a.prd_id " +
                        "  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=CMD.cpm_pmg_id AND c.cus_id=" + cusId + " " +
                        "  INNER JOIN tb_Customer d ON d.Customer_id=" + cusId + " " +
                        "  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id " +
                        "  LEFT OUTER JOIN tb_temp_OffTakeSales_Detail ots ON ots.item_ID=a.prd_id " +
                        "  INNER JOIN tb_Stock g ON g.itm_id=b.prd_ID " +
                        "  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM ON PRM.promotion=a.prd_id " +
                        "  LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
                        "  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "  WHERE   quantity>0 " + query + query2 +

                        "  UNION " +

                        "  SELECT RT1.h_pru_upc, " +
                        "         COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id,IFNULL(ot.total_qty,'0') AS total_qty_new,'0' AS lastvisitqty,'0' AS offtakesalesqty, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) AS h_pru_price, " +
                        "         COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name, " +
                        "         RT2.l_pru_upc, " +
                        "         COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id, " +
                        "         (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID=a.prd_id AND X.pru_uom_id=COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) AS l_pru_price, " +
                        "         COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name, " +
                        "         a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc, " +
                        "         c.cus_id,IFNULL(ot.h_uom_qty,0) AS h_uom_qty, IFNULL(ot.l_uom_qty,0) AS l_uom_qty, " +
                        "         b.pmd_VATPerc, IFNULL(quantity,0) AS quantity, a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat AS rcs_IsVAT, " +
                        "         a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion,a.weighing_item, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "  FROM tb_Route_Items a " +
                        "  INNER JOIN tb_cus_map_detail b ON b.prd_id=a.prd_id " +
                        "  INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id=b.cpm_pmg_id AND c.cus_id=" + cusId + " " +
                        "  INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id " +
                        "  LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id=a.prd_id " +
                        "  INNER JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                        "  LEFT OUTER JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "                    INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM ON PRM.promotion=a.prd_id " +
                        "  LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
                        "  LEFT OUTER JOIN (SELECT MAX(CAST(IU.pru_upc AS INTEGER)) AS h_pru_upc,IU.id AS hid,pru_uom_id AS h_pru_uom_id,pru_price AS h_pru_price,u.uom_name AS h_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "  LEFT OUTER JOIN (SELECT MIN(CAST(IU.pru_upc AS INTEGER)) AS l_pru_upc,IU.id AS lid,pru_uom_id AS l_pru_uom_id,pru_price AS l_pru_price,u.uom_name AS l_uom_name,rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "  WHERE a.EnableSalesHold='N' AND c.cus_id=" + cusId + query + query3 + " " +
                        "    AND a.prd_id NOT IN (SELECT prd_ID FROM tb_last_visit_sales  ) " +
                        "    AND quantity>0 " +

                        ") A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300";
//                        "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                        "LIMIT 300 OFFSET ("+count+" - 1) * 300";

//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";
        Log.d("firstQuery",firstQuery);
        Log.d("secondQuery",secondQuery);
        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(selectQuery, null);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setTotal_qty_new(cursor.getString(cursor.getColumnIndex("total_qty_new")));
                data.setOfftakesaleqty(cursor.getString(cursor.getColumnIndex("offtakesalesqty")));
                data.setLastvisitsalesqty(cursor.getString(cursor.getColumnIndex("lastvisitqty")));
                // data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                // data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
//                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
//                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));

                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_van_Upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_van_Upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought"))); // 🔹 new field

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        db.close();
        return model;
    }

    public static boolean IsSalesdataexist() {
        Boolean prdName = false;

        // Select All Query
        String selectQuery = "SELECT 1 from tb_trxndetail where trans_type='SL'" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = true;
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static boolean getitemexist(String type) {
        Boolean prdName = false;

        // Select All Query
        String selectQuery = "SELECT 1 from tb_trxndetail where trans_type='"+type+"' " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = true;
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsForrecalculation() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        //String selectQuery = "SELECT t.*,i.prd_cat_id,i.prd_sct_id FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE  cld_clr_id = " +id+" ";
        String selectQuery = "SELECT t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_qty,t.l_uom_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.total_qty,t.vat_percent "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                " i.prd_cat_id,i.prd_sct_id "+
                " FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE  trans_type not in('BBFGR','BBFBR','FG') "+
                " group by t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.vat_percent "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                "i.prd_cat_id,i.prd_sct_id "+
                " union "+
                " SELECT t.cld_clr_id,t.trans_type,t.cld_itm_id,sum(t.h_uom_qty) as h_uom_qty,sum(t.l_uom_qty) as l_uom_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,sum(t.total_qty) as total_qty,t.vat_percent "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no, "+
                " t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                " i.prd_cat_id,i.prd_sct_id "+
                " FROM tb_trxndetail t inner join tb_Route_Items i on i.prd_id = t.cld_itm_id  WHERE    trans_type  in('BBFGR','BBFBR','FG') "+
                "group by t.cld_clr_id,t.trans_type,t.cld_itm_id,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.l_uom_upc, "+
                " t.h_uom_price,t.l_uom_price,upc,t.line_total,t.vat_percent "+
                " ,t.status,t.sal_ID,t.spa_prm_id,t.rsn_id,t.ret_invoice_no, "+
                "t.elg_ret_case_qty,t.elg_ret_piece_qty,t.discount,t.prm_trn_id,t.sld_StdHigherPrice,t.sld_SellingLowerPrice,t.sld_SellingHigherPrice,t.sld_SellingLowerPrice, "+
                " t.ret_Type,t.req_ID,t.item_img,t.reason_id,t.approval_status, "+
                "i.prd_cat_id,i.prd_sct_id ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));

                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));

                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesDetailDataModel> getSalesDetailsalldata() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                // data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                // data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                // data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                // data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                //data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                //data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                // data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                //data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                //data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                //data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                //data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String GetHRetUomQty(String itmID,String invNumber) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +" AND " + RET_INVOICE_NO + " = ? " + " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,invNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetLRetUomQty(String itmID,String invNumber) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?" +" AND " + RET_INVOICE_NO + " = ? " + " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,invNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static ArrayList<SalesDetailDataModel> getResDetailsReturn(String pkey,String type) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID
                + " = ? AND  trans_type in (" + type + ")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setElgHUom(cursor.getString(cursor.getColumnIndex(ELG_RET_H_UOM)));
                data.setElgLUom(cursor.getString(cursor.getColumnIndex(ELG_RET_L_UOM)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setTotalpcs(cursor.getString(cursor.getColumnIndex(RET_TOTAL_QTY)));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex(TRANSACTIONTYPE_NEW)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setConfirmFlag(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG)));
                data.setConfirmFlagN(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG_N)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setDisc(cursor.getString(cursor.getColumnIndex(DISC)));
                data.setInvoice_item(cursor.getString(cursor.getColumnIndex(INVOICE_ITEM)));
                data.setEcaseInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_CASE_QTY)));
                data.setEpieceInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_PIECE_QTY)));
                data.setElgInvHuom(cursor.getString(cursor.getColumnIndex(ELG_INV_H_UOM)));
                data.setElgInvLUom(cursor.getString(cursor.getColumnIndex(ELG_INV_L_UOM)));
                data.setCld_clr_id(pkey);
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static String getUomHIDFromCode(String itemId,String invNumber){
        String uomID = "0";
        // Select All Query
        String selectQuery = "SELECT "+  H_UOM_ID +" FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_ITM_ID + " = ? " + " AND " + RET_INVOICE_NO + " = ?";
        ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                uomID = cursor.getString(cursor.getColumnIndex(H_UOM_ID));
            }
            cursor.close();
        }

        db.close();
        return uomID;
    }

    @SuppressLint("Range")
    public static String getLUomIDFromCode(String itemId,String invNumber){
        String uomID = "0";
        // Select All Query
        String selectQuery = "SELECT "+  L_UOM_ID +" FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_ITM_ID + " = ? " + " AND " + RET_INVOICE_NO + " = ?";
        ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                uomID = cursor.getString(cursor.getColumnIndex(L_UOM_ID));
            }
            cursor.close();
        }

        db.close();
        return uomID;
    }


    public static ArrayList<SalesDetailDataModel> getSecuritDepositSaleItems() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT   COALESCE(rs.bal_qty, 0) AS balance, a.cld_itm_id,a.cld_clr_id,a.h_uom_qty,a.l_uom_qty,a.total_qty,d.prd_name,d.prd_code,d.prd_SecurityDepositAmount FROM tb_trxnhdr h " +
//                "inner join tb_trxndetail a on h.id=a.cld_clr_id  " +
//                "inner join tb_Route_Items d on d.prd_id=a.cld_itm_id " +
//                "left outer join tb_ReturnEmptyBottleStock rs on d.prd_id=a.cld_itm_id " +
//               // "inner join tb_CouponSecurityDetail cs on d.prd_id=cs.prdId " +
//                " WHERE d.prd_EnableRb = 'Y'";

        String selectQuery = "SELECT   COALESCE(rs.bal_qty, 0) AS balance ,COALESCE(rs.ret_qty, 0) AS ret_qty , a.cld_itm_id,a.cld_clr_id,a.h_uom_qty,a.l_uom_qty,a.total_qty,d.prd_name,d.prd_code,\n" +
                "d.prd_SecurityDepositAmount FROM tb_trxnhdr h\n" +
                " inner join tb_trxndetail a on h.id=a.cld_clr_id  inner join tb_Route_Items d on \n" +
                "d.prd_id=a.cld_itm_id left outer  join tb_ReturnEmptyBottleStock rs on rs.item_id=a.cld_itm_id\n" +
                " WHERE d.prd_EnableRb = 'Y'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCld_clr_id(cursor.getString(cursor.getColumnIndex(CLD_CLR_ID)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setRetQty(cursor.getString(cursor.getColumnIndex("ret_qty")));

                data.setBalance(cursor.getString(cursor.getColumnIndex("balance")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex("prd_SecurityDepositAmount")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateQtyWithprmdatanew(String itemId,String transType,Integer totqty,String uomid) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOTAL_QTY, totqty);
        values.put(H_UOM_QTY, totqty);
        values.put(H_UOM_ID, uomid);
        values.put(L_UOM_QTY, "0");
        values.put(L_UOM_ID, "0");
        values.put(H_UOM_UPC, "1");
        values.put(L_UOM_UPC, "0");
        values.put(H_UOM_PRICE, "0.00");
        values.put(L_UOM_PRICE, "0.00");
        // updating row

        int x= db.update(TABLE_SALES_TRANSACTION_DETAILS, values, CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = ?  ", new String[]{itemId,transType});
        Log.d("Hai",String.valueOf(x)) ;
        Log.d("TOTAL_QTY",  String.valueOf(totqty)) ;
        Log.d("H_UOM_QTY", String.valueOf(totqty)) ;
        Log.d("L_UOM_QTY", String.valueOf(totqty)) ;
        Log.d("TRANSACTION_TYPE",transType) ;
        Log.d("CLD_ITM_ID",itemId) ;
        db.close();
        //return status;
    }
    public static long IsSalesDetailExits(String item_id,String type, SQLiteDatabase db)
    {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT 1 as id FROM " + TABLE_SALES_TRANSACTION_DETAILS + " where cld_itm_id='"+item_id+"' and trans_type='"+type+"' ";

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex("id")));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }

    public static int getPromoItemCountForOrder(String orderId) {

        int promoCount = 0;

        String query =
                "SELECT COUNT(*) AS PromoCount " +
                        "FROM tb_recent_order_delivery_detail dd " +
                        "WHERE dd.OrderID = ? " +
                        "AND dd.transtype IN ('SL') " +
                        "AND dd.isPromo = 'Y'";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{orderId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                promoCount = cursor.getInt(cursor.getColumnIndexOrThrow("PromoCount"));
            }
            cursor.close();
        }

        db.close();
        return promoCount;
    }

    public static boolean isPromoItemExistsForOrder(String orderId, String itemId) {

        boolean exists = false;

        String query =
                "SELECT COUNT(*) " +
                        "FROM tb_recent_order_delivery_detail " +
                        "WHERE OrderID = ? " +
                        "AND itm_ID = ? " +
                        "AND transtype = 'SL' " +
                        "AND isPromo = 'Y'";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{orderId, itemId});

        if (cursor != null && cursor.moveToFirst()) {
            exists = cursor.getInt(0) > 0;
            cursor.close();
        }

        db.close();
        return exists;
    }

    public static int getTotalQtyByItemId(String cldItemId) {

        int totalQty = 0;

        String selectQuery =
                "SELECT COALESCE((SELECT total_qty FROM tb_temp_sales_request WHERE cld_itm_id = ? and cal='SL'), 0)";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cldItemId});

        if (cursor != null) {
            cursor.moveToFirst();   // always returns one row
            totalQty = cursor.getInt(0);
            cursor.close();
        }

        db.close();
        return totalQty;
    }


}