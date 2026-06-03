package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class InvoiceDetailServiceJobTableAdapter {

    private static final String TAG = "DBInvoiceDetailAdapters";

    //Table Name
    private static final String TABLE_INVOICE_DETAILS_SERVICE_JOB = "tb_InvoiceDetail_service_job";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String H_UOM_UPC = "h_uom_upc";
    private static final String L_UOM_UPC = "l_uom_upc";
    private static final String H_UOM_RTN_PRICE = "h_uom_rtn_price";
    private static final String L_UOM_RTN_PRICE = "l_uom_rtn_price";
    private static final String UPC = "upc";
    private static final String DISCOUNT = "discount";
    private static final String TOTAL_WITHOUT_DISC = "total_without_disc";
    private static final String LINE_TOTAL = "line_total";
    private static final String TOTAL_QTY = "total_qty";
    private static final String VAT_PERCENT = "vat_percent";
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
    private static final String IS_CHARGABLE = "is_chargable";
    private static final String IS_VAT = "is_vat";



    //Create table query
    private static final String CREATE_INVOICE_DETAILS_SERVICE_JOB = "CREATE TABLE " + TABLE_INVOICE_DETAILS_SERVICE_JOB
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
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " INTEGER,"
            + VAT_PERCENT + " TEXT,"
            + TOTAL_WITHOUT_DISC + " TEXT,"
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
            + IS_CHARGABLE + " TEXT,"
            + IS_VAT + " TEXT"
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

        db.execSQL(CREATE_INVOICE_DETAILS_SERVICE_JOB);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_DETAILS_SERVICE_JOB);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_DETAILS_SERVICE_JOB + " ADD COLUMN " + columnName + " " + columnType + ";");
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
                values.put(CASE_QTY, Integer.parseInt(model.get(i).getCaseQty()));
                values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPieceQty()));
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
                values.put(TOTAL_WITHOUT_DISC, model.get(i).getTotalWithoutDisc());
                //values.put(UPC, model.get(i).getUpc());
                values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY, Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(IS_VAT, model.get(i).getIsVatEnabled());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_CHARGABLE, model.get(i).getIsChargable());
                db.insert(TABLE_INVOICE_DETAILS_SERVICE_JOB, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getSalesDetails(String pkey) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS_SERVICE_JOB + " WHERE " + CLD_CLR_ID + " = ?";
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
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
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
                data.setTotalWithoutDisc(cursor.getString(cursor.getColumnIndex(TOTAL_WITHOUT_DISC)));
               // data.setDiscTotal(cursor.getString(cursor.getColumnIndex(DIS)));
                data.setRetType(cursor.getString(cursor.getColumnIndex(RET_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData(String pkey) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT DISTINCT a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,ot.case_qty as h_uom_qty,ot.h_uom_id as h_uom_id,ot.case_price as " +
                "prd_case_price,ot.vat_percent,ot.line_total,a.prd_name,a.prd_NameArabic,a.prd_code,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,ot.discount " +
                " FROM tb_InvoiceDetail_service_job ot " +
                " inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id " +
                " inner join tb_Customer d  WHERE ot.cld_clr_id= " + pkey;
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
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setDiscAmt(cursor.getString(cursor.getColumnIndex("discount")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex("line_total")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getInvoiceDetailData(String pkey, String cusId, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_NameArabic_Long_Description,hu.uom_name AS huom_name, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.case_qty as case_qty,ot.piece_qty as piece_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.case_price as case_price,ot.piece_price "+
                "as piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent,ot.is_vat,ot.total_without_disc,"+
                "a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,-1 as sort_id,ot.is_chargable,ot.discount,ot.line_total "+
//                "ot.disc_amt, "+
                "FROM tb_InvoiceDetail_service_job ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id "+
                "LEFT JOIN tb_ItemUom hu ON hu.uom_id = ot.h_uom_id "+
                "inner join tb_Customer d "+
//                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+query+
                ")A group by a.prd_id order by CAST(ifnull(A.sort_id,0) as INT)";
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
//                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
//                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setIsChargable(cursor.getString(cursor.getColumnIndex("is_chargable")));
//                data.setDiscPrice(cursor.getString(cursor.getColumnIndex("discount")));
                data.setDiscount(cursor.getString(cursor.getColumnIndex("discount")));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex("line_total")));
                data.setTotalWithoutDisc(cursor.getString(cursor.getColumnIndex("total_without_disc")));
                data.setHuomname(cursor.getString(cursor.getColumnIndex("huom_name")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("is_vat")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getInvoiceDetailItemCount(String cusId, String query) {

        int itemCount = 0;

        String countQuery =
                "SELECT COUNT(*) AS item_count FROM ( " +
                        "SELECT a.prd_id " +
                        "FROM tb_InvoiceDetail_service_job ot " +
                        "INNER JOIN tb_Route_Items a ON a.prd_id = ot.cld_itm_id " +
                        "LEFT JOIN tb_ItemUom hu ON hu.uom_id = ot.h_uom_id " +
                        "INNER JOIN tb_Customer d " +
                        "WHERE d.Customer_id = " + cusId + query + " " +
                        "GROUP BY a.prd_id " +
                        ") A";

        // Open database
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                itemCount = cursor.getInt(cursor.getColumnIndexOrThrow("item_count"));
            }
            cursor.close();
        }

        db.close();
        return itemCount;
    }


}
