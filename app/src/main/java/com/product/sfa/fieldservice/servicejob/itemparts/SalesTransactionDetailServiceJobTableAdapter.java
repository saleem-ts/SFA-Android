package com.product.sfa.fieldservice.servicejob.itemparts;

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

public class SalesTransactionDetailServiceJobTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS = "tb_trxndetail_service_job";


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
    private static final String RET_INVOICE_NO = "ret_invoice_no";

    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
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
    private static final String IS_CHARGABLE = "is_chargable";
    private static final String DISC_PRICE = "disc_price";
    private static final String DISC_AMT = "disc_amt";



    //Create table query
    private static final String CREATE_SALES_TRANSACTION_SERVICE_JOB_DETAILS ="CREATE TABLE " + TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS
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
            + TOTAL_QTY + " INTEGER,"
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
            + ELG_RET_CASE_QTY + " INTEGER,"
            + ELG_RET_PIECE_QTY + " INTEGER,"
            + DISCOUNT + " DOUBLE,"
            + PRM_TRN_ID + " TEXT,"
            + SLD_HIGHER_PRICE + " TEXT,"
            + SLD_LOWER_PRICE + " TEXT,"
            + SLD_SELLING_HIGHER_PRICE + " TEXT,"
            + SLD_SELLING_LOWER_PRICE + " TEXT,"
            + RET_TYPE + " TEXT,"
            + REQ_ID + " TEXT,"
            + IS_CHARGABLE + " TEXT,"
            + DISC_PRICE + " TEXT,"
            + DISC_AMT + " TEXT"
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

        db.execSQL(CREATE_SALES_TRANSACTION_SERVICE_JOB_DETAILS);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSalesDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                String[] whereArgs = {model.get(i).getReq_id()};
                db.delete(TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS, REQ_ID + " = ?", whereArgs);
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
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());

                //values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(SAL_ID, model.get(i).getSal_id());
                values.put(SPA_PRM_ID, model.get(i).getSpa_prm_id());
                values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
//                if(model.get(i).getTransactionType().equals("BR") || model.get(i).getTransactionType().equals("GR")) {
//                    values.put(DISCOUNT, Double.parseDouble(model.get(i).getDiscount()));
//                }
//                else
//                {
//                    values.put(DISCOUNT, 0.00);
//                }
                //values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
//                values.put(SLD_HIGHER_PRICE, model.get(i).getSld_H_Price());
//                values.put(SLD_LOWER_PRICE, model.get(i).getSld_L_Price());
//                values.put(SLD_SELLING_HIGHER_PRICE, model.get(i).getSld_selling_H());
//                values.put(SLD_SELLING_LOWER_PRICE, model.get(i).getSld_selling_L());
//                values.put(RET_TYPE, model.get(i).getRetType());
                values.put(IS_CHARGABLE, model.get(i).getIsChargable());
                values.put(DISC_PRICE, model.get(i).getDiscPrice());
                values.put(DISC_AMT, model.get(i).getDiscAmt());
                if (model.get(i).getPrm_trn_id() == null || model.get(i).getPrm_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                else
                {
                    values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                }
                db.insert(TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteCollectionForSL(int clrId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS,CLD_CLR_ID + " = "+ clrId+" and trans_type='SL'  ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int getRowCount() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(DISTINCT cld_itm_id) FROM tb_trxndetail_service_job";
//        String countQuery = "SELECT COUNT(*) FROM tb_trxndetail_service_job";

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
    public static int getRowCountWithDiscount() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(*) FROM tb_trxndetail_service_job where disc_amt > 0";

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
    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,-1 as sort_id,ot.is_chargable,ot.disc_price,ot.disc_amt "+
                "FROM tb_trxndetail_service_job ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+query+
                " union SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty,ifnull(e.pru_uom_id,0) as h_uom_id,0 as l_uom_id, "+
                "ifnull(e.pru_price,0) as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,a.sort_id,e.is_chargable,0.00 as disc_price,0.00 as disc_amt FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
                " inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id " +
                "WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+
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
                data.setIsChargable(cursor.getString(cursor.getColumnIndex("is_chargable")));
                data.setDiscPrice(cursor.getString(cursor.getColumnIndex("disc_price")));
                data.setDiscAmt(cursor.getString(cursor.getColumnIndex("disc_amt")));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getNewOrderRequestDataForInvoice(String pkey, String cusId, int count, String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "ifnull(c.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,-1 as sort_id,ot.is_chargable,ot.disc_price,ot.disc_amt,ot.line_total "+
                "FROM tb_trxndetail_service_job ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                "inner  JOIN tb_Stock c ON c.itm_id=a.prd_id "+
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
                data.setIsChargable(cursor.getString(cursor.getColumnIndex("is_chargable")));
                data.setDiscPrice(cursor.getString(cursor.getColumnIndex("disc_price")));
                data.setDiscAmt(cursor.getString(cursor.getColumnIndex("disc_amt")));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex("line_total")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_SERVICE_JOB_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


}
