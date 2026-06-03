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
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;

import java.util.ArrayList;

public class InvoiceDetialLmdTableAdapter {
    private static final String TAG = "DBInvoiceDetailLmdAdapters";

    //Table Name
    private static final String TABLE_INVOICE_DETAILS_LMD = "tb_InvoiceDetailLmd";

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





    //Create table query
    private static final String CREATE_INVOICE_DETAILS = "CREATE TABLE " + TABLE_INVOICE_DETAILS_LMD
//    prd_ID,HUOM,HQty,LUOM,LQty,prd_Name,prd_LongDesc,prd_cat_id,prd_sub_ID,prd_brd_ID,
//    prd_NameArabic,prd_LongDescArabic,prd_Image,InvoiceNumber,inv_ID,prd_code,
//    rrd_ID,rrd_rrh_ID,prd_IsBatchItem,sld_ID,sld_sal_ID,prd_BaseUOM

//    sld_itm_ID,sld_HigherUOM, sld_LowerUOM, sld_HigherQty,sld_LowerQty,
//    sld_HigherPrice, sld_LowerPrice,sld_LineTotal,sld_TransType, sld_TotalQty,
//    sld_VatPercent, sld_Discount,sld_ReturnHigherUOM,sld_ReturnLowerUOM,
//    sld_ReturnHigherQty,sld_ReturnLowerQty,sld_PieceDiscount,sld_GrandTotal,sld_LineVAT,
//    sld_HUOMRtnAmount, sld_LUOMRtnAmount,sld_ReturnAmount,sld_StdHigherPrice, sld_StdLowerPrice,
//    sld_SellingHigherPrice,sld_SellingLowerPrice,
//    sld_ReturnType,sld_ReasonID,sal_ID
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CASE_QTY + " TEXT,"
            + PIECE_QTY + " TEXT,"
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
            + TOTAL_QTY + " TEXT,"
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
            + ELG_RET_CASE_QTY + " TEXT,"
            + ELG_RET_PIECE_QTY + " TEXT,"
            + ITEM_IMG + " BLOB,"
            + BAD_RTN_IMG_UPL_STATUS + " TEXT,"
            + SPEC + " TEXT"
             //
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

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_INVOICE_DETAILS_LMD);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_INVOICE_DETAILS_LMD + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_INVOICE_DETAILS_LMD);
    }
    public static int insertAllPreviousReturnDetails(ArrayList<PreviousReturnDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getHead_id());
                values.put(CLD_ITM_ID, model.get(i).getItem_id());
//                values.put(DLN_ID, model.get(i).getDln_id());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(CASE_PRICE, model.get(i).getCaseprice());
                values.put(PIECE_PRICE, model.get(i).getPieceprice());
                values.put(CASE_QTY, model.get(i).getEcaseqty());
                values.put(PIECE_QTY, model.get(i).getEpieceqty());
                values.put(ELG_RET_CASE_QTY, model.get(i).getRcaseqty());
                values.put(ELG_RET_PIECE_QTY, model.get(i).getRpieceqty());
                values.put(SAL_ID, model.get(i).getOrd_id());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(UPC, model.get(i).getUpc());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(VAT_AMT,  model.get(i).getVatamt());
                values.put(TOTAL_QTY, Double.parseDouble(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
//                values.put(CASEADJQTY, model.get(i).getCsAdjQty());
//                values.put(PIECEADJQTY, model.get(i).getPcAdjQty());
//                values.put(CASERTNQTY, model.get(i).getRqty());
//                values.put(PIECERTNQTY, model.get(i).getPcRqty());
//                values.put(CASEFINQTY, model.get(i).getCsFinQty());
//                values.put(PIECEFINQTY, model.get(i).getPcFinQty());
                values.put(TRANSACTION_TYPE, model.get(i).getTranstype());
                values.put(RET_TYPE, model.get(i).getReturnType());
                values.put(RET_INVOICE_NO, model.get(i).getRequestNumber());
                insertNo = (int) db.insert(TABLE_INVOICE_DETAILS_LMD, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllPreviousReturnDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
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
                values.put(CASE_QTY, Double.parseDouble(model.get(i).getCaseQty()));
                values.put(PIECE_QTY,Double.parseDouble(model.get(i).getPieceQty()));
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
                values.put(ELG_RET_CASE_QTY, Double.parseDouble(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY,Double.parseDouble(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, Double.parseDouble(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");

//                byte[] decodedByte1 = Base64.decode(model.get(i).getItem_img(), 0);
//                values.put(ITEM_IMG, decodedByte1);
                values.put(ITEM_IMG, model.get(i).getItem_img());

//                values.put(BAD_RTN_IMG_UPL_STATUS, model.get(i).getBad_rtn_img_upl_status());
                values.put(BAD_RTN_IMG_UPL_STATUS, "N");

                db.insert(TABLE_INVOICE_DETAILS_LMD, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getReturnDetails(String pkey) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS_LMD + " WHERE " + CLD_CLR_ID + " = ?";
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
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static   String getLinetotalamount(String reqid) {
        String amt="0.0";
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Retrieve the current TOTAL_GOOD_RETURN_AMOUNT using an alias
            // Cursor cursor = db.rawQuery("SELECT line_total  FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE req_ID = '" + reqid + "'", null);

            String selectQuery = "SELECT line_total FROM tb_InvoiceDetailLmd WHERE ret_invoice_no = '" + reqid + "' ";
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

    public static void deleteOneRecordWithDlnid(String reqid) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVOICE_DETAILS_LMD, RET_INVOICE_NO + " = ? " ,
                new String[]{String.valueOf(reqid)});

        db.close();

    }

    public static void deleteByReqNumber(String returnNumber) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_INVOICE_DETAILS_LMD, RET_INVOICE_NO + " = ?  " ,
                new String[]{returnNumber});

        db.close();
    }



}
