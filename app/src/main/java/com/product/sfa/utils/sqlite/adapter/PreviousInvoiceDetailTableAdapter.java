package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class PreviousInvoiceDetailTableAdapter {
    private static final String TAG = "DBInvoiceDetailAdapters";

    //Table Name
    private static final String TABLE_PREVIOUS_INVOICE_DETAILS = "tb_Previous_InvoiceDetail";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String PRD_NAME = "prd_name";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_ITEM_LONG_DESC = "prd_item_long_desc";
    private static final String PRD_NAME_ARABIC = "prd_NameArabic";
    private static final String PRD_NAME_ARABIC_LONG_DESCRIPTION = "prd_NameArabic_Long_Description";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_ID= "h_uom_id";
    private static final String L_UOM_ID= "l_uom_id";
    private static final String H_UOM_NAME= "h_uom_name";
    private static final String L_UOM_NAME= "l_uom_name";
    private static final String H_UOM_UPC= "h_uom_upc";
    private static final String L_UOM_UPC= "l_uom_upc";
    private static final String H_UOM_RTN_PRICE= "h_uom_rtn_price";
    private static final String L_UOM_RTN_PRICE= "l_uom_rtn_price";
    private static final String UPC= "upc";
    private static final String DISCOUNT= "discount";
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
    private static final String VAT_AMT= "vat_amt";
    private static final String RET_TYPE = "ret_type";
    private static final String ITEM_IMG = "item_img";
    private static final String BAD_RTN_IMG_UPL_STATUS = "bad_rtn_img_upl_status";
    private static final String SPEC = "spec";
    private static final String SORT_ID = "sort_id";
    private static final String CUSITMCODE = "CusItmCode";



    //Create table query
    private static final String CREATE_PREVIOUS_INVOICE_DETAILS = "CREATE TABLE " + TABLE_PREVIOUS_INVOICE_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_NAME_ARABIC + " TEXT,"
            + PRD_ITEM_LONG_DESC + " TEXT,"
            + PRD_NAME_ARABIC_LONG_DESCRIPTION + " TEXT,"
            + CASE_QTY + " INTEGER,"
            + PIECE_QTY + " INTEGER,"
            + CASE_PRICE + " TEXT,"
            + PIECE_PRICE + " TEXT,"
            + STD_CASE_PRICE + " TEXT,"
            + STD_PIECE_PRICE + " TEXT,"
            + SELLING_CASE_PRICE + " TEXT,"
            + SELLING_PIECE_PRICE + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + H_UOM_NAME + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + L_UOM_NAME + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + H_UOM_RTN_PRICE + " TEXT,"
            + L_UOM_RTN_PRICE + " TEXT,"
            + UPC + " TEXT,"
            + DISCOUNT + " TEXT,"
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
            + RET_TYPE + " TEXT,"
            + VAT_AMT + " TEXT,"
            + ITEM_IMG + " BLOB,"
            + BAD_RTN_IMG_UPL_STATUS + " TEXT,"
            + SORT_ID + " TEXT,"
            + SPEC + " TEXT,"
            + CUSITMCODE + " TEXT"
            //   + "UNIQUE("+CLD_CLR_ID+","+CLD_ITM_ID+","+TRANSACTION_TYPE+")" //,"+RET_INVOICE_NO+"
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

        db.execSQL(CREATE_PREVIOUS_INVOICE_DETAILS);
    }
    public static void deleteData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PREVIOUS_INVOICE_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PREVIOUS_INVOICE_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PREVIOUS_INVOICE_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_PREVIOUS_INVOICE_DETAILS);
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
                values.put(PIECE_QTY,Integer.parseInt(model.get(i).getPieceQty()));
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
                values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CUSITMCODE, model.get(i).getCus_itm_code());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");

                values.put(ITEM_IMG, model.get(i).getItem_img());

                values.put(BAD_RTN_IMG_UPL_STATUS, "N");
                Log.d("DB_INSERT", "cld_clr_id='" + model.get(i).getCld_clr_id() + "', cld_itm_id='" + model.get(i).getCld_itm_id() + "', trans_type='" + model.get(i).getTransactionType() + "', ret_invoice_no='" + model.get(i).getRet_Invoice_No() + "'");

                int x= (int) db.insert(TABLE_PREVIOUS_INVOICE_DETAILS, null, values);
                Log.d("invoice detail", String.valueOf(x));
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<SalesDetailDataModel> getPDFAllSalesDetails() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_INVOICE_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_Previous_InvoiceDetail d "+
               " order by cast(ifnull(d.sort_id,0) as int)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                //data.setCus_itm_code(cursor.getString(cursor.getColumnIndex("cus_itm_code")));
                data.setCus_itm_code("");
                data.setItm_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setItenamelong(cursor.getString(cursor.getColumnIndex(PRD_ITEM_LONG_DESC)));
                data.setItemnamearblong(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC_LONG_DESCRIPTION)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex(H_UOM_NAME)));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex(L_UOM_NAME)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                // data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCus_itm_code(cursor.getString(cursor.getColumnIndex(CUSITMCODE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                //data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                //data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                //data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                //data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
