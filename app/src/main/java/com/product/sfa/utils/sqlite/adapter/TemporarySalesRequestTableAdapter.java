package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;

import java.util.ArrayList;

public class TemporarySalesRequestTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_TEMP_SALES_REQUEST = "tb_temp_sales_request";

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
    private static final String H_UOM_ORD_QTY = "h_uom_ord_qty";
    private static final String L_UOM_ORD_QTY = "l_uom_ord_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String H_UOM_NAME = "h_uom_name";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String L_UOM_NAME = "l_uom_name";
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
    private static final String H_PRH_ID = "h_prh_id";
    private static final String L_PRH_ID = "l_prh_id";
    private static final String SAL_ID = "sal_ID";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String CAT_ID = "cat_id";
    private static final String SUB_CAT_ID = "sub_cat_id";
    private static final String IS_VAT_ENABLED = "is_vat_enabled";
    private static final String IS_MUST_SELL_ITEM = "IsMustSellItem";
    private static final String IS_PRICE_CHANGE= "is_price_change";
    private static final String SPEC= "spec";
    private static final String CAL= "cal";
    private static final String WEIGHING_ITEM= "weighing_item";
    private static final String DEL_TYPE= "delType";



    //Create table query
    private static final String CREATE_TEMP_SALES_REQUEST = "CREATE TABLE " + TABLE_TEMP_SALES_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + L_UOM_QTY + " TEXT,"
            + H_UOM_ORD_QTY + " TEXT,"
            + L_UOM_ORD_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + H_UOM_NAME + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + L_UOM_NAME + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + H_PRH_ID + " TEXT,"
            + L_PRH_ID + " TEXT,"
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
            + DISCOUNT + " DOUBLE,"
            + CAT_ID + " TEXT,"
            + SUB_CAT_ID + " TEXT,"
            + IS_VAT_ENABLED + " TEXT,"
            + PRM_TRN_ID + " TEXT,"
            + IS_MUST_SELL_ITEM + " TEXT,"
            + IS_PRICE_CHANGE + " TEXT,"
            + SPEC + " TEXT,"
            + CAL + " TEXT,"
            + DEL_TYPE + " TEXT,"
            + WEIGHING_ITEM + " TEXT"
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

        db.execSQL(CREATE_TEMP_SALES_REQUEST);
    }


    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_SALES_REQUEST);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_SALES_REQUEST);
    }


    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_SALES_REQUEST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllTempSalesRequest(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        //
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_TEMP_SALES_REQUEST +" where cld_itm_id = "+model.get(i).getCld_itm_id());
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_ORD_QTY, "0");
                values.put(L_UOM_ORD_QTY, "0");
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_PRH_ID, model.get(i).getHigherSpclPriceId());
                values.put(L_PRH_ID, model.get(i).getLowerSpclPriceId());
                values.put(H_UOM_NAME, model.get(i).getH_uom_name());
                values.put(L_UOM_NAME, model.get(i).getL_uom_name());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(IS_PRICE_CHANGE, model.get(i).getIsPriceChange());
//                values.put(UPC, "");
//                values.put(RSN_ID, model.get(i).getRsn_id());
//                values.put(SAL_ID, model.get(i).getSal_id());
//                values.put(SPA_PRM_ID, "");
//                values.put(RET_INVOICE_NO,"");
//                values.put(ELG_RET_CASE_QTY, 0);
//                values.put(ELG_RET_PIECE_QTY,0);
               values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(DISCOUNT, 0.00);
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
               values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(IS_VAT_ENABLED, model.get(i).getIsVatEnabled());
                values.put(CAT_ID, model.get(i).getCatID());
                values.put(SUB_CAT_ID, model.get(i).getSubCatID());
                values.put(RSN_ID, model.get(i).getApprovalReasonId());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_MUST_SELL_ITEM, model.get(i).getIs_mus_sell_item());
                values.put(SPEC, model.get(i).getSpec());
//                values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                db.insert(TABLE_TEMP_SALES_REQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllTempSalesRequestDelivery(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("DELETE FROM " + TABLE_TEMP_SALES_REQUEST +
                        " WHERE cld_itm_id = " + model.get(i).getCld_itm_id() +
                        " AND trans_type = '" + model.get(i).getTransactionType() + "'");
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_ORD_QTY, model.get(i).getH_uom_ord_qty());
                values.put(L_UOM_ORD_QTY, model.get(i).getL_uom_ord_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());

                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(DISCOUNT, model.get(i).getDiscount_od());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
//                values.put(TOTAL_QTY, Integer.parseInt(model.get(i).getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(IS_VAT_ENABLED, model.get(i).getIsVatEnabled());
                values.put(CAT_ID, model.get(i).getCatID());
                values.put(SUB_CAT_ID, model.get(i).getSubCatID());
                values.put(RSN_ID, model.get(i).getApprovalReasonId());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_MUST_SELL_ITEM, model.get(i).getIs_mus_sell_item());
                values.put(CAL, model.get(i).getTrans_type());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                db.insert(TABLE_TEMP_SALES_REQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllTempSalesRequestDeliveryBatch(SalesDetailDataModel model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
//            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_TEMP_SALES_REQUEST +" where cld_itm_id = "+model.getCld_itm_id());
//                db.execSQL("delete from "+ TABLE_TEMP_SALES_REQUEST +" where cld_itm_id = " + model.getCld_itm_id() + " and trans_type = "+model.getTrans_type() + "'");
                values.put(CLD_CLR_ID, model.getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.getTransactionType());
                values.put(CLD_ITM_ID, model.getCld_itm_id());
                values.put(H_UOM_QTY, model.getH_uom_qty());
                values.put(L_UOM_QTY, model.getL_uom_qty());
                values.put(H_UOM_ORD_QTY, model.getH_uom_ord_qty());
                values.put(L_UOM_ORD_QTY, model.getL_uom_ord_qty());
                values.put(H_UOM_UPC, model.getH_uom_upc());
                values.put(L_UOM_UPC, model.getL_uom_upc());
                values.put(H_UOM_ID, model.getH_uom_id());
                values.put(L_UOM_ID, model.getL_uom_id());
                values.put(H_UOM_PRICE, model.getH_uom_price());
                values.put(L_UOM_PRICE, model.getL_uom_price());
//                values.put(UPC, "");
//                values.put(RSN_ID, model.get(i).getRsn_id());
//                values.put(SAL_ID, model.get(i).getSal_id());
//                values.put(SPA_PRM_ID, "");
//                values.put(RET_INVOICE_NO,"");
//                values.put(ELG_RET_CASE_QTY, 0);
//                values.put(ELG_RET_PIECE_QTY,0);
                values.put(LINE_TOTAL, model.getLineTotal());
                values.put(DISCOUNT, model.getDiscount_od());
                values.put(TOTAL_QTY, Integer.parseInt(model.getOdd_TotalQty()));
                values.put(VAT_PERCENT, model.getVatPercent());
                values.put(IS_VAT_ENABLED, model.getIsVatEnabled());
                values.put(CAT_ID, model.getCatID());
                values.put(SUB_CAT_ID, model.getSubCatID());
                values.put(RSN_ID, model.getApprovalReasonId());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_MUST_SELL_ITEM, model.getIs_mus_sell_item());
                values.put(CAL, model.getTrans_type());
//                values.put(PRM_TRN_ID, model.get(i).getPrm_trn_id());
                db.insert(TABLE_TEMP_SALES_REQUEST, null, values);
//            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static  void deleteTempSalesRequestTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_SALES_REQUEST,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getNewCollectionDetails() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_sales_request";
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
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(CAL)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(H_PRH_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(L_PRH_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsToSubmit() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_sales_request";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setIsPriceChange(cursor.getString(cursor.getColumnIndex(IS_PRICE_CHANGE)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(H_PRH_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(L_PRH_ID)));

                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsToSubmitForfG() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_sales_request WHERE trans_type ='FG'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setIsPriceChange(cursor.getString(cursor.getColumnIndex(IS_PRICE_CHANGE)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(H_PRH_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(L_PRH_ID)));

                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SALES_REQUEST + " WHERE " + CLD_ITM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return isExits;
    }
    public static int IsItemExistsInDbBatch(String prdID,String transType) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SALES_REQUEST + " WHERE " + CLD_ITM_ID + " = ?" +" AND " + TRANSACTION_TYPE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,transType});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return isExits;
    }

    public static ArrayList<SalesDetailDataModel> getNewSelesDetails(String query) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery ="";
        // Select All Query
        if (query.equals("")) {
            selectQuery = " SELECT b.cld_itm_id,a.prd_name,a.prd_code,b.h_uom_qty,b.l_uom_qty,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,b.h_uom_ord_qty,b.l_uom_ord_qty,b.trans_type FROM tb_temp_sales_request b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id WHERE (b.l_uom_qty <> 0 OR b.h_uom_qty <> 0) order by CAST(ifnull(a.sort_id,0) as INT)";
        }else {
            selectQuery = " SELECT b.cld_itm_id,a.prd_name,a.prd_code,b.h_uom_qty,b.l_uom_qty,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,b.h_uom_ord_qty,b.l_uom_ord_qty,b.trans_type FROM tb_temp_sales_request b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id where (b.l_uom_qty <> 0 OR b.h_uom_qty <> 0) and "+query+" order by CAST(ifnull(a.sort_id,0) as INT)";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();

                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateHigherPrice(String itemId,String HuomId,String hPrice){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(H_UOM_PRICE,hPrice);
            db.update(TABLE_TEMP_SALES_REQUEST,values,CLD_ITM_ID + " = "+ itemId + " and " + H_UOM_ID + " = " + HuomId,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateLowerPrice(String itemId,String LuomId,String lPrice){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(L_UOM_PRICE,lPrice);
            db.update(TABLE_TEMP_SALES_REQUEST,values,CLD_ITM_ID + " = "+ itemId + " and " + L_UOM_ID + " = " + LuomId,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getDataForPriceChangeCheck() {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT cld_itm_id,h_uom_id,l_uom_id FROM tb_temp_sales_request";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getCollectionDetailsByItemId(String prdID) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_sales_request where "+ CLD_ITM_ID +"= ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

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
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int IsItemExistsInDbReason(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SALES_REQUEST + " WHERE " + CLD_ITM_ID + " = ? "  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(RSN_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return isExits;
    }
    public static  String getHUomQty(String prdID, String transType) {

        String HUomQty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SALES_REQUEST + " WHERE " + CLD_ITM_ID + " = ?" +" AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                HUomQty = cursor.getString(cursor.getColumnIndex(H_UOM_QTY));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return HUomQty;
    }
    public static  String getLUomQty(String prdID,String transType) {

        String LUomQty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_SALES_REQUEST + " WHERE " + CLD_ITM_ID + " = ?" +" AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID,transType});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LUomQty = cursor.getString(cursor.getColumnIndex(L_UOM_QTY));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return LUomQty;
    }
    public static ArrayList<SalesDetailDataModel> getNewCollectionDetailsForChecking(String OrdId) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT   tsr.*, dd.Sale_H_Qty AS ordhqty,dd.Sale_L_Qty AS ordlqty \n" +
                "FROM tb_temp_sales_request tsr LEFT JOIN tb_recent_order_delivery_detail dd " +
                "    ON dd.itm_ID = tsr.cld_itm_id\n" +
                "   AND dd.OrderID = ?" +
                "   AND dd.transtype = 'SL';";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{OrdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_ord_qty(cursor.getString(cursor.getColumnIndex(H_UOM_ORD_QTY)));
                data.setL_uom_ord_qty(cursor.getString(cursor.getColumnIndex(L_UOM_ORD_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setIsPriceChange(cursor.getString(cursor.getColumnIndex(IS_PRICE_CHANGE)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(H_PRH_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(L_PRH_ID)));

                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setCsdelive(cursor.getString(cursor.getColumnIndex("ordhqty")));
                data.setPcdelive(cursor.getString(cursor.getColumnIndex("ordlqty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



        public static int getReasonCount(String transType) {
            int count = 0;
            SQLiteDatabase db = open();
            Cursor cursor = null;

            String selectQuery = "SELECT COUNT(*) AS count FROM "
                    + TABLE_TEMP_SALES_REQUEST
                    + " WHERE " + TRANSACTION_TYPE + " = ? AND RSN_ID != 0";

            try {
                cursor = db.rawQuery(selectQuery, new String[]{transType});

                if (cursor != null && cursor.moveToFirst()) {
                    count = cursor.getInt(cursor.getColumnIndexOrThrow("count"));
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                    db.close();
                }
            }

            return count;
        }

    public static String DelFgQty() {
        String totalFGQty = " ";
        String selectQuery = "SELECT SUM(TOTAL_QTY) AS TotalFGQty FROM tb_temp_sales_request WHERE trans_type='FG'";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{});

            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndexOrThrow("TotalFGQty");
                if (!cursor.isNull(index)) {
                    totalFGQty = cursor.getString(index);
                }
            }
        }
        catch (SQLiteException e) {
            e.printStackTrace();
        }
        finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
            db.close();
        }
        return totalFGQty;
    }
    public static void deleteFGSalesRequestTable() {
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            // Delete only FG transaction records
            db.delete(
                    TABLE_TEMP_SALES_REQUEST,
                    TRANSACTION_TYPE + " = ?",
                    new String[]{"FG"}
            );

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteTempSalesRequestTable exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

}