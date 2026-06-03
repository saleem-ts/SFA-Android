package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import java.util.ArrayList;

public class InvoiceDetailTableAdapter {

    private static final String TAG = "DBInvoiceDetailAdapters";

    //Table Name
    private static final String TABLE_INVOICE_DETAILS = "tb_InvoiceDetail";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_ID= "h_uom_id";
    private static final String L_UOM_ID= "l_uom_id";
    private static final String H_UOM_UPC= "h_uom_upc";
    private static final String L_UOM_UPC= "l_uom_upc";
    private static final String H_UOM_RTN_PRICE= "h_uom_rtn_price";
    private static final String L_UOM_RTN_PRICE= "l_uom_rtn_price";
    private static final String UPC= "upc";
    private static final String DISCOUNT= "discount";
    private static final String VAT_AMT= "vat_amt";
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
    private static final String SAL_ID = "sal_ID";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String RET_INVOICE_NO = "ret_invoice_no";
    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String STD_PIECE_PRICE = "std_piece_price";
    private static final String STD_CASE_PRICE = "std_case_price";
    private static final String SELLING_CASE_PRICE = "selling_case_price";
    private static final String SELLING_PIECE_PRICE = "selling_piece_price";
    private static final String RET_TYPE = "ret_type";
    private static final String ITEM_IMG = "item_img";
    private static final String BAD_RTN_IMG_UPL_STATUS = "bad_rtn_img_upl_status";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String HIGHER_SPL_PRICE_ID = "higher_spl_price_Id";
    private static final String LOWER_SPL_PRICE_ID = "lower_spl_price_Id";
    private static final String PRD_SECURITY_AMOUNT = "prd_security_amt";





    //Create table query
    private static final String CREATE_INVOICE_DETAILS = "CREATE TABLE " + TABLE_INVOICE_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CASE_QTY + " INTEGER,"
            + PIECE_QTY + " INTEGER,"
            + CASE_PRICE + " TEXT,"
            + PIECE_PRICE + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + H_UOM_RTN_PRICE + " TEXT,"
            + L_UOM_RTN_PRICE + " TEXT,"
            + UPC + " TEXT,"
            + STD_CASE_PRICE + " TEXT,"
            + STD_PIECE_PRICE + " TEXT,"
            + SELLING_CASE_PRICE + " TEXT,"
            + SELLING_PIECE_PRICE + " TEXT,"
            + RET_TYPE + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + VAT_AMT + " DOUBLE,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " INTEGER,"
            + VAT_PERCENT + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + RSN_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + RET_INVOICE_NO + " TEXT,"
            + ELG_RET_CASE_QTY + " INTEGER,"
            + ELG_RET_PIECE_QTY + " INTEGER,"
            + ITEM_IMG + " BLOB,"
            + BAD_RTN_IMG_UPL_STATUS + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + HIGHER_SPL_PRICE_ID + " TEXT,"
            + LOWER_SPL_PRICE_ID + " TEXT,"
            + PRD_SECURITY_AMOUNT + " TEXT,"
            + "UNIQUE("+CLD_CLR_ID+","+CLD_ITM_ID+","+TRANSACTION_TYPE+","+RET_INVOICE_NO+")" //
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

        db.execSQL(CREATE_INVOICE_DETAILS);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSalesDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                if(model.get(i).getWeighing_item().equals("N")){
                    values.put(CASE_QTY, Integer.parseInt(model.get(i).getCaseQty()));
                    values.put(PIECE_QTY,Integer.parseInt(model.get(i).getPieceQty()));
                    values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                    values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                    values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                }else {
//                    values.put(CASE_QTY, Double.parseDouble(model.get(i).getCaseQty()));
//                    values.put(PIECE_QTY,Double.parseDouble(model.get(i).getPieceQty()));
//                    values.put(ELG_RET_CASE_QTY, Double.parseDouble(model.get(i).getElgretcaseQty()));
//                    values.put(ELG_RET_PIECE_QTY, Double.parseDouble(model.get(i).getElgretpieceQty()));
//                    values.put(TOTAL_QTY, Double.parseDouble(model.get(i).getOdd_TotalQty()));
                    values.put(CASE_QTY, Double.parseDouble(cleanNumber(model.get(i).getCaseQty())));
                    values.put(PIECE_QTY, Double.parseDouble(cleanNumber(model.get(i).getPieceQty())));
                    values.put(ELG_RET_CASE_QTY, Double.parseDouble(cleanNumber(model.get(i).getElgretcaseQty())));
                    values.put(ELG_RET_PIECE_QTY, Double.parseDouble(cleanNumber(model.get(i).getElgretpieceQty())));
                    values.put(TOTAL_QTY, Double.parseDouble(cleanNumber(model.get(i).getOdd_TotalQty())));
                }
                values.put(CASE_PRICE, model.get(i).getCasePrice());
                values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                values.put(H_UOM_ID, model.get(i).getSelectedHigherUom());
                values.put(L_UOM_ID, model.get(i).getSelectedLowerUom());
                values.put(H_UOM_UPC, model.get(i).getHigherUpc());
                values.put(L_UOM_UPC, model.get(i).getLowerUpc());
                values.put(H_UOM_RTN_PRICE, model.get(i).gethUomreturnPrice());
                values.put(L_UOM_RTN_PRICE, model.get(i).getlUomreturnPrice());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(STD_CASE_PRICE, model.get(i).getStdCasePiece());
                values.put(STD_PIECE_PRICE, model.get(i).getStdPiecePrice());
                values.put(SELLING_CASE_PRICE, model.get(i).getSellingCasePrice());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(SELLING_PIECE_PRICE, model.get(i).getSellingPiecePrice());
                //values.put(UPC, model.get(i).getUpc());
                values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                values.put(VAT_AMT, Double.parseDouble(model.get(i).getVat_amt()));
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                values.put(PRD_SECURITY_AMOUNT, model.get(i).getPrd_SecurityDepositAmount());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
//                values.put(ITEM_IMG, decodedByte1);
                values.put(ITEM_IMG, model.get(i).getItem_img());

//                values.put(BAD_RTN_IMG_UPL_STATUS, model.get(i).getBad_rtn_img_upl_status());
                values.put(BAD_RTN_IMG_UPL_STATUS, "N");

                db.insert(TABLE_INVOICE_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllSalesDetails(SQLiteDatabase db, ArrayList<SalesDetailDataModel> model) {



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                if(model.get(i).getWeighing_item().equals("N")){
                    values.put(CASE_QTY, Integer.parseInt(model.get(i).getCaseQty()));
                    values.put(PIECE_QTY,Integer.parseInt(model.get(i).getPieceQty()));
                    values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                    values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                    values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                }else {
//                    values.put(CASE_QTY, Double.parseDouble(model.get(i).getCaseQty()));
//                    values.put(PIECE_QTY,Double.parseDouble(model.get(i).getPieceQty()));
//                    values.put(ELG_RET_CASE_QTY, Double.parseDouble(model.get(i).getElgretcaseQty()));
//                    values.put(ELG_RET_PIECE_QTY, Double.parseDouble(model.get(i).getElgretpieceQty()));
//                    values.put(TOTAL_QTY, Double.parseDouble(model.get(i).getOdd_TotalQty()));
                    values.put(CASE_QTY, Double.parseDouble(cleanNumber(model.get(i).getCaseQty())));
                    values.put(PIECE_QTY, Double.parseDouble(cleanNumber(model.get(i).getPieceQty())));
                    values.put(ELG_RET_CASE_QTY, Double.parseDouble(cleanNumber(model.get(i).getElgretcaseQty())));
                    values.put(ELG_RET_PIECE_QTY, Double.parseDouble(cleanNumber(model.get(i).getElgretpieceQty())));
                    values.put(TOTAL_QTY, Double.parseDouble(cleanNumber(model.get(i).getOdd_TotalQty())));
                }
                values.put(CASE_PRICE, model.get(i).getCasePrice());
                values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                values.put(H_UOM_ID, model.get(i).getSelectedHigherUom());
                values.put(L_UOM_ID, model.get(i).getSelectedLowerUom());
                values.put(H_UOM_UPC, model.get(i).getHigherUpc());
                values.put(L_UOM_UPC, model.get(i).getLowerUpc());
                values.put(H_UOM_RTN_PRICE, model.get(i).gethUomreturnPrice());
                values.put(L_UOM_RTN_PRICE, model.get(i).getlUomreturnPrice());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(STD_CASE_PRICE, model.get(i).getStdCasePiece());
                values.put(STD_PIECE_PRICE, model.get(i).getStdPiecePrice());
                values.put(SELLING_CASE_PRICE, model.get(i).getSellingCasePrice());
                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(SELLING_PIECE_PRICE, model.get(i).getSellingPiecePrice());
                //values.put(UPC, model.get(i).getUpc());
                values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                values.put(VAT_AMT, Double.parseDouble(model.get(i).getVat_amt()));
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                values.put(PRD_SECURITY_AMOUNT, model.get(i).getPrd_SecurityDepositAmount());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
//                values.put(ITEM_IMG, decodedByte1);
                values.put(ITEM_IMG, model.get(i).getItem_img());

//                values.put(BAD_RTN_IMG_UPL_STATUS, model.get(i).getBad_rtn_img_upl_status());
                values.put(BAD_RTN_IMG_UPL_STATUS, "N");

                db.insert(TABLE_INVOICE_DETAILS, null, values);
            }


        // db.close();
    }

    private static String cleanNumber(String value) {
        if (value == null || value.trim().isEmpty()) return "0";
        return value.replaceAll("[^0-9.]", ""); // removes commas, AED, spaces
    }


    public static ArrayList<SalesDetailDataModel> getSalesDetails(String pkey) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.sethUomreturnPrice(cursor.getString(cursor.getColumnIndex(H_UOM_RTN_PRICE)));
                data.setlUomreturnPrice(cursor.getString(cursor.getColumnIndex(L_UOM_RTN_PRICE)));
                data.setStdCasePiece(cursor.getString(cursor.getColumnIndex(STD_CASE_PRICE)));
                data.setStdPiecePrice(cursor.getString(cursor.getColumnIndex(STD_PIECE_PRICE)));
                data.setSellingCasePrice(cursor.getString(cursor.getColumnIndex(SELLING_CASE_PRICE)));
                data.setSellingPiecePrice(cursor.getString(cursor.getColumnIndex(SELLING_PIECE_PRICE)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                data.setPrd_SecurityDepositAmount(cursor.getString(cursor.getColumnIndex(PRD_SECURITY_AMOUNT)));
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
        // Select All Query
        String selectQuery = "SELECT a.*,b.*,h.ord_ID FROM tb_InvoiceDetail a inner join tb_InvoiceHeader h on h.id=a.cld_clr_id  inner join tb_Route_Items b on b.prd_id=a.cld_itm_id WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setRetType(cursor.getString(cursor.getColumnIndex("ret_type")));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getAllSalesDetails(SQLiteDatabase db,String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT a.*,b.*,h.ord_ID FROM tb_InvoiceDetail a inner join tb_InvoiceHeader h on h.id=a.cld_clr_id  inner join tb_Route_Items b on b.prd_id=a.cld_itm_id WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setRetType(cursor.getString(cursor.getColumnIndex("ret_type")));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return model;
    }

    public static int getInvoiceData(String id) {
        int amount = 0;

        String selectQuery = "SELECT Count(*) as count FROM tb_InvoiceDetail d inner join tb_Route_Items i on i.prd_id=d.cld_itm_id "+
                        " where cld_clr_id="+id+" and  i.prd_EnableRb='Y' ";



        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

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




    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsForGR(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_InvoiceDetail a inner join tb_Route_Items b on b.prd_id=a.cld_itm_id WHERE trans_type in('GR','BBFGR') and " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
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

    public static  void deleteCollection(int clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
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
            db.delete(TABLE_INVOICE_DETAILS,null,null);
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
        String selectQuery = "SELECT * FROM tb_InvoiceDetail a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + Query;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteInvoiceDetail(int pkey){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_INVOICE_DETAILS,CLD_CLR_ID + " = "+ pkey,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus NewPrvRtnHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    //    public static String getFinalQty(String itmID,String type) {
//        String qty = "0";
//        // Select All Query
//        try {
//            //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//            String selectQuery = "SELECT ifnull(sum(TOTAL_QTY),0) as LOADIN_TOTAL_QTY  FROM " + TABLE_INVOICE_DETAILS + " WHERE  " + CLD_ITM_ID + " = ?"+" AND " + TRANSACTION_TYPE + " = ?";
//            // Open database for Read / Write
//            final SQLiteDatabase db = open();
//            Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type});
//            if (cursor != null) {
//                cursor.moveToFirst();
//                while (!cursor.isAfterLast()) {
//                    qty = cursor.getString(0);
//
//                    cursor.moveToNext();
//                }
//                cursor.close();
//            }
//
//            db.close();
//        }
//        catch (Exception e)
//        {
//
//        }
//        return qty;
//    }
    public static String GetFinalQty(String itmID,String type) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS +  " WHERE " + CLD_ITM_ID + " = ? AND trans_type in("+type+")";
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



    public static ArrayList<SalesDetailDataModel> getPDFAllSalesDetails(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT d.*,'' as cus_itm_code FROM tb_InvoiceDetail d "+
                " inner join tb_InvoiceHeader h ON  h.id = d.cld_clr_id " +
                // " inner join tb_Customer d on d.customer_id=h.cus_id " +
                //" inner join tb_cus_map_header c ON c.cus_id = h.cus_id " +
                //" inner join tb_cus_map_detail b ON  b.prd_id = d.cld_itm_id and c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Route_Items i on i.prd_id=d.cld_itm_id "+
                " where d.cld_clr_id="+id+" order by cast(ifnull(i.sort_id,0) as int)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCus_itm_code(cursor.getString(cursor.getColumnIndex("cus_itm_code")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                // data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesDetailDataModel> getPDFAllSalesDetailsforsingleuom(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "Select A.* from( " +
                "SELECT d.*,b.cus_itm_code,U.uom_id,d.case_qty as qty,d.case_price as price,i.sort_id FROM tb_InvoiceDetail d "+
                        " inner join tb_InvoiceHeader h ON  h.id = d.cld_clr_id " +
                        " inner join tb_cus_map_header c ON c.cus_id = h.cus_id " +
                        " inner join tb_cus_map_detail b ON  b.prd_id = d.cld_itm_id and c.cpm_pmg_id = b.cpm_pmg_id " +
                        " inner join tb_Route_Items i on i.prd_id=d.cld_itm_id "+
                        " INNER JOIN TB_UOM U ON U.uom_id=d.h_uom_id  "+
                        " where d.case_qty>0 and d.cld_clr_id="+id+" " +
                       " union "+
                "SELECT d.*,b.cus_itm_code,U.uom_id,d.piece_qty as qty,d.piece_price as price,i.sort_id FROM tb_InvoiceDetail d "+
                " inner join tb_InvoiceHeader h ON  h.id = d.cld_clr_id " +
                " inner join tb_cus_map_header c ON c.cus_id = h.cus_id " +
                " inner join tb_cus_map_detail b ON  b.prd_id = d.cld_itm_id and c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Route_Items i on i.prd_id=d.cld_itm_id "+
                " INNER JOIN TB_UOM U ON U.uom_id=d.l_uom_id  "+
                " where d.piece_qty>0 and d.cld_clr_id="+id+"  )A " +
                "order by cast(ifnull(A.sort_id,0) as int),cast(ifnull(A.uom_id,0) as int)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCus_itm_code(cursor.getString(cursor.getColumnIndex("cus_itm_code")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("uom_id")));
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setPrice(cursor.getString(cursor.getColumnIndex("price")));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                // data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesDetailDataModel> getPDFAllSalesDetailsTEMP() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_Route_Items WHERE prd_code>0";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setTransactionType("SL");
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getAllListByImageNotUploaded() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "Select h.sales_number,d.cld_itm_id,d.cld_clr_id, d.item_img from tb_InvoiceDetail d inner join tb_InvoiceHeader h on h.id=d.cld_clr_id where bad_rtn_img_upl_status='N' and item_img is NOT NULL";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setSalNumber(cursor.getString(cursor.getColumnIndex("sales_number")));
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("cld_itm_id")));
                data.setCld_clr_id(cursor.getString(cursor.getColumnIndex("cld_clr_id")));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex("item_img")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static long updateImageStatus1(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(BAD_RTN_IMG_UPL_STATUS, "Y");
            id = db.update(TABLE_INVOICE_DETAILS, values,
                    ID + " = " + ids, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "badreturn image upload exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }
    public static void updateImageStatus(String itmID,String cld_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(BAD_RTN_IMG_UPL_STATUS, "Y");

//            db.update(TABLE_INVOICE_DETAILS,values,CLD_ITM_ID + " = "+itmID+"  AND " + TRANSACTION_TYPE + " = 'BR' AND " + CLD_CLR_ID + " = "+cld_id+" ",null);
            db.update(TABLE_INVOICE_DETAILS,values,CLD_ITM_ID + " = "+itmID+"  AND " + CLD_CLR_ID + " = "+cld_id+" ",null);
//            db.update(TABLE_INVOICE_DETAILS, values, CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = 'BR'" + CLD_CLR_ID + " = ? ", new String[]{itmID,cld_id});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String GetTransactiongetHUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT ifnull(sum(case_qty),0) as case_qty  FROM  tb_InvoiceDetail d inner join tb_InvoiceHeader h on h.id=d.cld_clr_id   WHERE void_flag='0' and trans_type in('GR','BR') and " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("case_qty"));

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
        String selectQuery = "SELECT ifnull(sum(piece_qty),0) as piece_qty FROM  tb_InvoiceDetail d inner join tb_InvoiceHeader h on h.id=d.cld_clr_id   WHERE void_flag='0' and trans_type in('GR','BR') and " +  RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("piece_qty"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetgetHUomQtSum(String sal_id, String itmID) {

        String qty = "0";

        String selectQuery =
                "SELECT IFNULL(SUM(d.case_qty), 0) AS case_qty " +
                        "FROM tb_InvoiceDetail d " +
                        "INNER JOIN tb_InvoiceHeader h ON h.id = d.cld_clr_id " +
                        "WHERE d.trans_type IN ('GR','BR') " +
                        "AND h.void_flag = '0' " +
                        "AND h.upload_status = 'N' " +
                        "AND " + RET_INVOICE_NO + " = ? " +
                        "AND " + CLD_ITM_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id, itmID});

        if (cursor != null && cursor.moveToFirst()) {
            qty = cursor.getString(cursor.getColumnIndexOrThrow("case_qty"));
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetgetLUomQtySum(String sal_id, String itmID) {

        String qty = "0";

        String selectQuery =
                "SELECT IFNULL(SUM(d.piece_qty), 0) AS piece_qty " +
                        "FROM tb_InvoiceDetail d " +
                        "INNER JOIN tb_InvoiceHeader h ON h.id = d.cld_clr_id " +
                        "WHERE d.trans_type IN ('GR','BR') " +
                        "AND h.void_flag = '0' " +
                        "AND h.upload_status = 'N' " +
                        "AND " + RET_INVOICE_NO + " = ? " +
                        "AND " + CLD_ITM_ID + " = ?";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id, itmID});

        if (cursor != null && cursor.moveToFirst()) {
            qty = cursor.getString(cursor.getColumnIndexOrThrow("piece_qty"));
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static String GetTransgetHUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT ifnull(sum(case_qty),0) as case_qty  FROM  tb_InvoiceDetail d inner join tb_InvoiceHeader h on h.id=d.cld_clr_id   WHERE d.trans_type in('GR','BR')   and h.void_flag='0' and h.upload_status = 'N' and " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("case_qty"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetTransgetLUomQty(String sal_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT ifnull(sum(piece_qty),0) as piece_qty FROM  tb_InvoiceDetail d inner join tb_InvoiceHeader h on h.id=d.cld_clr_id   WHERE d.trans_type in('GR','BR') AND h.void_flag='0'  and h.upload_status = 'N' and  " + RET_INVOICE_NO + " = ?" +" AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex("piece_qty"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static ArrayList<SalesDetailDataModel> getSalesDetailsConfirm(String id,String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        String selectQuery ="";
        // Select All Query
//        String selectQuery = "SELECT a.*,b.*,h.ord_ID FROM tb_InvoiceDetail a inner join tb_InvoiceHeader h on h.id=a.cld_clr_id  inner join tb_Route_Items b on b.prd_id=a.cld_itm_id WHERE " + CLD_CLR_ID + " = ?";
        if (query.equals("")) {
            selectQuery = "SELECT a.*,b.*,h.ord_ID,h.transaction_currency,h.transaction_amt FROM tb_InvoiceDetail a inner join tb_InvoiceHeader h on h.id=a.cld_clr_id  inner join tb_Route_Items b on b.prd_id=a.cld_itm_id where a.cld_clr_id = "+id+" order by CAST(ifnull(b.sort_id,0) as INT)";
        }else {
            selectQuery = "SELECT a.*,b.*,h.ord_ID,h.transaction_currency,h.transaction_amt FROM tb_InvoiceDetail a inner join tb_InvoiceHeader h on h.id=a.cld_clr_id  inner join tb_Route_Items b on b.prd_id=a.cld_itm_id where a.cld_clr_id = "+id+" and "+query+" order by CAST(ifnull(b.sort_id,0) as INT)";
        }

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTransaction_currency(cursor.getString(cursor.getColumnIndex("transaction_currency")));
                data.setTransaction_currencyamt(cursor.getString(cursor.getColumnIndex("transaction_amt")));
                data.setOrd_ID(cursor.getString(cursor.getColumnIndex("ord_ID")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setRetType(cursor.getString(cursor.getColumnIndex("ret_type")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsForGRNew(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT sum(total_qty) as total_qty,cld_itm_id FROM tb_InvoiceDetail a  WHERE trans_type in('GR','BBFGR') and cld_clr_id="+id+"  group by cld_itm_id";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static String getUomHIDFromCode(String itemId, String invNumber) {
        String uomID = "0";

        String selectQuery = "SELECT " + H_UOM_ID + " FROM " + TABLE_INVOICE_DETAILS +
                " WHERE " + CLD_ITM_ID + " = ? AND " + RET_INVOICE_NO + " = ?";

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
        String selectQuery = "SELECT "+  L_UOM_ID +" FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_ITM_ID + " = ? " + " AND " + RET_INVOICE_NO + " = ?";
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



}

