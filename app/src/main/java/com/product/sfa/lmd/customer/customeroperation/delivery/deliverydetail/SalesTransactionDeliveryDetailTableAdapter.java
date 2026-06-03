package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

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

public class SalesTransactionDeliveryDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_DETAILS = "tb_trxndetail_delivery";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM = "h_uom";
    private static final String L_UOM = "l_uom";
    private static final String LI_H_UOM = "li_h_uom";
    private static final String LI_L_UOM = "li_l_uom";
    private static final String ADJ_H_UOM = "adj_h_uom";
    private static final String ADJ_L_UOM = "adj_l_uom";
    private static final String LO_CASE_QTY = "lo_case_qty";
    private static final String LO_PIECE_QTY = "lo_piece_qty";
    private static final String ADJ_CASE_QTY = "adj_case_qty";
    private static final String ADJ_PIECE_QTY = "adj_piece_qty";
    private static final String UPC= "upc";
    private static final String COLLECTED= "collected";
    private static final String UOM= "uom";
    private static final String LINE_TOTAL= "line_total";
    private static final String TOTAL_QTY= "total_qty";
    private static final String LO_TOTAL_QTY= "lo_total_qty";
    private static final String ADJ_TOTAL_QTY= "adj_total_qty";
    private static final String VAT_PERCENT= "vat_percent";
    private static final String VAT_AMT= "vat_amt";
    private static final String SPEC= "spec";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String RSN_ID = "rsn_ID";
    private static final String DISCOUNT= "discount";
    private static final String DISCOUNT_PERCENTAGE= "disc_percentage";
    private static final String RET_INVOICE_NO = "ret_invoice_no";
    private static final String SAL_ID = "sal_ID";
    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String DSP_ID = "dsp_id";
    private static final String REASON_ID = "reason_id";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String LINE_NUMBER = "line_number";
    private static final String PRICE_UPDATE_FLAG = "price_update_flag";
    private static final String ITEM_PRICE = "item_price";
    private static final String LOSEIN_TRANSIT = "loseIn_transit";
    private static final String REASON_CODE = "reason_code";
    private static final String IS_PROMO = "isPromo";




    //Create table query
    private static final String CREATE_SALES_TRANSACTION_DETAILS = "CREATE TABLE " + TABLE_SALES_TRANSACTION_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CASE_QTY + " INTEGER,"
            + PIECE_QTY + " INTEGER,"
            + H_UOM + " INTEGER,"
            + L_UOM + " INTEGER,"
            + LO_CASE_QTY + " INTEGER,"
            + LO_PIECE_QTY + " INTEGER,"
            + LI_H_UOM + " INTEGER,"
            + LI_L_UOM + " INTEGER,"
            + ADJ_CASE_QTY + " INTEGER,"
            + ADJ_PIECE_QTY + " INTEGER,"
            + ADJ_H_UOM + " INTEGER,"
            + ADJ_L_UOM + " INTEGER,"
            + CASE_PRICE + " TEXT,"
            + PIECE_PRICE + " TEXT,"
            + UPC + " TEXT,"
            + COLLECTED + " TEXT,"
            + UOM + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " INTEGER,"
            + LO_TOTAL_QTY + " INTEGER,"
            + ADJ_TOTAL_QTY + " INTEGER,"
            + VAT_PERCENT + " TEXT,"
            + VAT_AMT + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + SAL_ID + " TEXT,"
            + RSN_ID + " TEXT,"
            + RET_INVOICE_NO + " TEXT,"
            + ELG_RET_CASE_QTY + " INTEGER,"
            + ELG_RET_PIECE_QTY + " INTEGER,"
            + DISCOUNT + " DOUBLE,"
            + DISCOUNT_PERCENTAGE + " DOUBLE,"
            + PRM_TRN_ID + " TEXT,"
            + DSP_ID + " TEXT,"
            + REASON_ID + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + SPEC + " TEXT,"
            + PRICE_UPDATE_FLAG + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + ITEM_PRICE + " TEXT,"
            + LOSEIN_TRANSIT + " TEXT,"
            + REASON_CODE + " TEXT,"
            + IS_PROMO + " TEXT"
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
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(TRANSACTION_TYPE, model.get(i).getTransactionType());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(CASE_QTY, model.get(i).getCaseQty());
                values.put(PIECE_QTY,model.get(i).getPieceQty());
                values.put(H_UOM, model.get(i).getH_uom_id());
                values.put(L_UOM,model.get(i).getL_uom_id());
                values.put(LO_CASE_QTY, model.get(i).getLo_qty());
                values.put(LO_PIECE_QTY,model.get(i).getLo_pc_qty());
                values.put(LI_H_UOM, model.get(i).getLiHuom());
                values.put(LI_L_UOM,model.get(i).getLiLUom());
                values.put(ADJ_CASE_QTY, model.get(i).getAdj_qty());
                values.put(ADJ_PIECE_QTY,model.get(i).getAdj_pc_qty());
                values.put(ADJ_H_UOM, model.get(i).getAdjHUom());
                values.put(ADJ_L_UOM,model.get(i).getAdjLUom());
                //values.put(ADJ_TOTAL_QTY,model.get(i).getAdj_tot_qty());
                //values.put(LO_TOTAL_QTY,model.get(i).getLo_tot_qty());
                values.put(CASE_PRICE, model.get(i).getCasePrice());
                values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                //values.put(UPC, model.get(i).getUpc());
                //values.put(UOM, model.get(i).getUom());
                values.put(COLLECTED, model.get(i).getCollected());
                values.put(DSP_ID, model.get(i).getDsp_id());
                //values.put(RSN_ID, model.get(i).getRsn_id());
                //values.put(SAL_ID, model.get(i).getSalId());
                //values.put(RET_INVOICE_NO, model.get(i).getRet_Invoice_No());
                //values.put(ELG_RET_CASE_QTY, Integer.parseInt(model.get(i).getElgretcaseQty()));
                //values.put(ELG_RET_PIECE_QTY,Integer.parseInt(model.get(i).getElgretpieceQty()));
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(DISCOUNT, Double.parseDouble(model.get(i).getDisc_amt()));
                values.put(DISCOUNT_PERCENTAGE, Double.parseDouble(model.get(i).getDisc_percentage()));
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(REASON_ID, model.get(i).getReasonId());
                values.put(VAT_AMT, model.get(i).getVatAmt());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(SPEC, model.get(i).getSpec());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(PRICE_UPDATE_FLAG, model.get(i).getPriceUpdateFlag());
                values.put(ITEM_PRICE, model.get(i).getItemPrice());
                values.put(LOSEIN_TRANSIT, model.get(i).getLoseInTransit());
                values.put(REASON_CODE, model.get(i).getReasonCode());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");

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
                qty = cursor.getString(cursor.getColumnIndex(CASE_QTY));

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
                qty = cursor.getString(cursor.getColumnIndex(PIECE_QTY));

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
        String selectQuery = "select uom.uom_name from tb_trxndetail_delivery dt inner join tb_ItemUOM uom" +
                " on uom.uom_id=dt.h_uom where cld_itm_id='"+itmID+"' ";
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
        String selectQuery = "select uom.uom_name from tb_trxndetail_delivery dt inner join tb_ItemUOM uom" +
                " on uom.uom_id=dt.l_uom where cld_itm_id='"+itmID+"' ";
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


    public static ArrayList<SalesDetailDataModel> getSalesDetails(String page) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery =  "SELECT a.prm_trn_id,a.discount,disc_percentage,a.trans_type,a.cld_itm_id,a.case_price,a.piece_price,a.case_qty,a.piece_qty,a.upc,a.line_total," +
                "a.total_qty,a.vat_percent,a.created_date_time,ifnull(a.rsn_ID,'') as rsn_ID,ifnull(ret_invoice_no,'0') as ret_invoice_no," +
                "ifnull(elg_ret_case_qty,'0') as elg_ret_case_qty,ifnull(elg_ret_piece_qty,'0') as elg_ret_piece_qty," +
                "d.prd_name,d.prd_cat_id," +
                "d.prd_sct_id FROM tb_trxnhdr h " +
                "inner join tb_trxndetail_delivery a on h.id=a.cld_clr_id " +
                " left join tb_Customer_Items b on b.item_id=a.cld_itm_id and b.cus_ID=h.cus_id " +
                "inner join tb_Items d on d.prd_id=a.cld_itm_id " +
                "left join  tb_Customer e on e.Customer_id=b.cus_ID  " +
                "WHERE trans_type='"+page+"'";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));

                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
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
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setHUom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setLUom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRet_Invoice_No(cursor.getString(cursor.getColumnIndex(RET_INVOICE_NO)));
                data.setElgretcaseQty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setElgretpieceQty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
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
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS +  " WHERE " + CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,type});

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
    public static ArrayList<SalesDetailDataModel> getAllSalesDetails(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT d.*,i.prd_code,i.prd_item_long_desc,i.prd_cat_id,i.prd_sct_id,i.EnableSalesHold from tb_trxndetail_delivery d inner join tb_Route_Items i on i.prd_id=d.cld_itm_id  where  d.cld_clr_id='"+id+"'";
//        String selectQuery = "SELECT d.*,i.itm_Code,i.prd_cat_id,i.prd_sct_id from tb_trxndetail d inner join tb_Items i on i.prd_id=d.cld_itm_id  where  d.cld_clr_id='"+id+"' and total_Qty>0";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_pc_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setLo_qty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLo_pc_qty(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHuom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setHUom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setLUom(cursor.getString(cursor.getColumnIndex(L_UOM)));

                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setVatAmt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));

                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesDetailDataModel> getAllSalesDetailsNew(String id) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();//dh.qtychanged,inner join tb_Delivery_Header  dh on dh.
        // Select All Query
        String selectQuery = "SELECT dh.dsp_delivery_type,delivey_type,dh.dsp_id,dh.qtychanged,h.delivery_number,h.delivery_number_loadin,d.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_cat_id,i.prd_sct_id,i.EnableSalesHold FROM tb_trxnhdr_delivery  h  inner join tb_Delivery_Header  dh " +
                " on dh.dsp_dispatch_id=h.dlnId inner join tb_trxndetail_delivery d on h.id=d.cld_clr_id inner join tb_Route_Items i " +
                " on i.prd_id=d.cld_itm_id  WHERE h.transaction_id='"+id+"' ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setDeliverynumber(cursor.getString(cursor.getColumnIndex("delivery_number")));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex("delivery_number_loadin")));
                data.setDsp_DeliveryType(cursor.getString(cursor.getColumnIndex("dsp_delivery_type")));
                data.setDeliveyType(cursor.getString(cursor.getColumnIndex("delivey_type")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex("dsp_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_pc_qty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setLo_qty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLo_pc_qty(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHuom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setHUom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setLUom(cursor.getString(cursor.getColumnIndex(L_UOM)));

                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setVatAmt(cursor.getString(cursor.getColumnIndex(VAT_AMT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));

                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("isPromo")));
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
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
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
//    public static void updateQtyWithprmdatanew(String itemId,String transType,Integer totqty,String uomid) {
//        final SQLiteDatabase db = open();
//        ContentValues values = new ContentValues();
//        values.put(TOTAL_QTY, totqty);
//        values.put(H_UOM_QTY, totqty);
//        values.put(H_UOM_ID, uomid);
//        values.put(L_UOM_QTY, "0");
//        values.put(L_UOM_ID, "0");
//        values.put(H_UOM_UPC, "1");
//        values.put(L_UOM_UPC, "0");
//        values.put(H_UOM_PRICE, "0.00");
//        values.put(L_UOM_PRICE, "0.00");
//        // updating row
//
//        int x= db.update(TABLE_SALES_TRANSACTION_DETAILS, values, CLD_ITM_ID + " = ? AND " + TRANSACTION_TYPE + " = ?  ", new String[]{itemId,transType});
//        Log.d("Hai",String.valueOf(x)) ;
//        Log.d("TOTAL_QTY",  String.valueOf(totqty)) ;
//        Log.d("H_UOM_QTY", String.valueOf(totqty)) ;
//        Log.d("L_UOM_QTY", String.valueOf(totqty)) ;
//        Log.d("TRANSACTION_TYPE",transType) ;
//        Log.d("CLD_ITM_ID",itemId) ;
//        db.close();
//        //return status;
//    }

}