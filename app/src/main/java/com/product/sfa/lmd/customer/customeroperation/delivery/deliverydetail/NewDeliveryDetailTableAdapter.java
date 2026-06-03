package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;


import java.util.ArrayList;

public class NewDeliveryDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_DELIVERY_DETAILS = "tb_New_Delivery_Details";

    //Columns
    private static final String ID = "id";
    private static final String HEAD_ID = "head_id";
    private static final String ITM_ID = "itm_id";
    private static final String LO_CASE_QTY = "lo_case_qty";
    private static final String LO_PIECE_QTY = "lo_piece_qty";
    private static final String ADJ_CASE_QTY = "adj_case_qty";
    private static final String ADJ_PIECE_QTY = "adj_piece_qty";
    private static final String FINAL_CASE_QTY = "final_case_qty";
    private static final String FINAL_PIECE_QTY = "final_piece_qty";
    private static final String TOTAL_QTY = "total_qty";
    private static final String H_UOM = "h_uom";
    private static final String L_UOM = "l_uom";
    private static final String LI_H_UOM = "li_h_uom";
    private static final String LI_L_UOM = "li_l_uom";
    private static final String ADJ_H_UOM = "adj_h_uom";
    private static final String ADJ_L_UOM = "adj_l_uom";
    private static final String PRICE = "price";
    private static final String CASEPRICE = "caseprice";
    private static final String PIECEPRICE = "pieceprice";
    private static final String UPC = "upc";
    private static final String DISCOUNT = "discount";
    private static final String DISCOUNT_PERCENTAGE = "disc_percentage";
    private static final String LINETOTAL = "linetotal";
    private static final String IS_PARTIAL = "is_partial";
    private static final String REQ_QTY = "req_qty";
    private static final String COLLECTED = "collected";
    private static final String PRE_DELIVERED = "pre_delivered";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String VATAMOUNT = "vat_amount";
    private static final String VATPERC = "vat_perc";
    private static final String UOM = "uom";
    private static final String TRANS_TYPE = "trans_type";
    private static final String DSP_ID = "dsp_id";
    private static final String CUS_ID = "cus_id";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String PRICE_UPDATE_FLAG = "price_update_flag";
    private static final String ITEM_PRICE = "item_price";
    private static final String LOSEIN_TRANSIT = "loseIn_transit";
    private static final String REASON_CODE = "reason_code";
    private static final String LINE_NUMBER = "line_number";
    private static final String SPEC = "spec";



    //Create table query
    private static final String CREATE_NEW_DELIVERY_DETAILS_TABLE = "CREATE TABLE " + TABLE_NEW_DELIVERY_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEAD_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + LO_CASE_QTY + " TEXT,"
            + LO_PIECE_QTY + " TEXT,"
            + LI_H_UOM + " TEXT,"
            + LI_L_UOM + " TEXT,"
            + ADJ_CASE_QTY + " TEXT,"
            + ADJ_PIECE_QTY + " TEXT,"
            + ADJ_H_UOM + " TEXT,"
            + ADJ_L_UOM + " TEXT,"
            + FINAL_CASE_QTY + " TEXT,"
            + FINAL_PIECE_QTY + " TEXT,"
            + H_UOM + " TEXT,"
            + L_UOM + " TEXT,"
            + PRICE + " TEXT,"
            + IS_PARTIAL + " TEXT,"
            + CASEPRICE + " TEXT,"
            + PIECEPRICE + " TEXT,"
            + DISCOUNT + " TEXT,"
            + DISCOUNT_PERCENTAGE + " TEXT,"
            + UPC + " TEXT,"
            + LINETOTAL + " TEXT,"
            + REQ_QTY + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VATAMOUNT + " TEXT,"
            + VATPERC+ " TEXT,"
            + COLLECTED + " TEXT,"
            + PRE_DELIVERED + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + UOM + " TEXT,"
            + DSP_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + PRICE_UPDATE_FLAG + " TEXT,"
            + ITEM_PRICE + " TEXT,"
            + LOSEIN_TRANSIT + " TEXT,"
            + REASON_CODE + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + SPEC + " TEXT"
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

        db.execSQL(CREATE_NEW_DELIVERY_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_DELIVERY_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_DELIVERY_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllDeliveryDetails(ArrayList<DeliveryDetailNewDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(HEAD_ID, model.get(i).getHead_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(LO_CASE_QTY, model.get(i).getLo_qty());
                values.put(LO_PIECE_QTY, model.get(i).getLo_qty_Piece());
                values.put(LI_H_UOM, model.get(i).getLiHUom());
                values.put(LI_L_UOM, model.get(i).getLiLUom());
                values.put(ADJ_CASE_QTY, model.get(i).getAdj_qty());
                values.put(ADJ_PIECE_QTY, model.get(i).getAdj_qty_Piece());
                values.put(ADJ_H_UOM, model.get(i).getAdjHUom());
                values.put(ADJ_L_UOM, model.get(i).getAdjLUom());
                values.put(FINAL_CASE_QTY, model.get(i).getFinal_qty());
                values.put(FINAL_PIECE_QTY, model.get(i).getFinal_qty_Piece());
                values.put(H_UOM, model.get(i).getH_uom());
                values.put(L_UOM, model.get(i).getL_uom());
                values.put(TOTAL_QTY, model.get(i).getTot_qty());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(DISCOUNT_PERCENTAGE, model.get(i).getDisc_percentage());
                values.put(CASEPRICE, model.get(i).getCaseprice());
                values.put(IS_PARTIAL, model.get(i).getIs_partially_delivered());
                values.put(PIECEPRICE, model.get(i).getPieceprice());
                values.put(UPC, model.get(i).getItem_upc());
                values.put(LINETOTAL, model.get(i).getLineTotal());
                values.put(REQ_QTY, model.get(i).getReqQty());
                values.put(VATAMOUNT, model.get(i).getVatAmount());
                values.put(VATPERC, model.get(i).getVatPercent());
                values.put(COLLECTED, model.get(i).getCollected());
                values.put(PRE_DELIVERED, model.get(i).getPrevDelivered());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(TRANS_TYPE, model.get(i).getTrans_type());
                values.put(UOM, model.get(i).getUom());
                values.put(DSP_ID, model.get(i).getDsp_ID());
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(PAYMENT_TYPE, model.get(i).getPayment_type());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(PRICE_UPDATE_FLAG, model.get(i).getPriceUpdateFlag());
                values.put(ITEM_PRICE, model.get(i).getItemPrice());
                values.put(LINE_NUMBER, model.get(i).getLineNumber());
                values.put(LOSEIN_TRANSIT, model.get(i).getLoseInTransit());
                values.put(REASON_CODE, model.get(i).getReasonCode());
                values.put(SPEC, model.get(i).getSpec());
                db.insert(TABLE_NEW_DELIVERY_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<DeliveryDetailNewDataModel> getNewDeliveryDetails(String head_ID) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM tb_New_Delivery_Details a inner join   tb_cus_map_detail b ON  b.prd_id = a.itm_id WHERE " + HEAD_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        String selectQuery = "SELECT d.*,i.itm_Code,i.prd_name,i.itm_NameArabic, i.prd_cat_id, i.prd_sct_id,i.EnableDeliveryHold FROM tb_New_Delivery_Header h inner join  tb_New_Delivery_Details d on d.head_id=h.id inner join tb_Items i" +
                "  on i.prd_id=d.itm_id   WHERE  h.void_flag='0' and " + HEAD_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{head_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("itm_NameArabic")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableDeliveryHold")));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setLo_qty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHUom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setH_uom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setL_uom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setVatAmount(cursor.getString(cursor.getColumnIndex(VATAMOUNT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setIs_partially_delivered(cursor.getString(cursor.getColumnIndex(IS_PARTIAL)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setHead_id(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getNewDeliveryDetailsForMDI(String dlnid) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM tb_New_Delivery_Details a inner join   tb_cus_map_detail b ON  b.prd_id = a.itm_id WHERE " + HEAD_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        String selectQuery = "SELECT h.dlnId,d.*,i.itm_Code,i.prd_name,i.itm_NameArabic, i.prd_cat_id, i.prd_sct_id,i.EnableDeliveryHold FROM tb_New_Delivery_Details d inner join tb_Items i" +
                "  on i.prd_id=d.itm_id  inner join  tb_New_Delivery_Header h on h.id=d.head_id where h.void_flag='0' and  h.dlnId in("+dlnid+")";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setDln_id(cursor.getString(cursor.getColumnIndex("dlnId")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("itm_NameArabic")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableDeliveryHold")));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setLo_qty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHUom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setH_uom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setL_uom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setVatAmount(cursor.getString(cursor.getColumnIndex(VATAMOUNT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setIs_partially_delivered(cursor.getString(cursor.getColumnIndex(IS_PARTIAL)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setHead_id(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<DeliveryDetailNewDataModel> getNewDeliveryDetailsKPI(String dsp_ID) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM tb_New_Delivery_Details a inner join   tb_cus_map_detail b ON  b.prd_id = a.itm_id WHERE " + HEAD_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        String selectQuery = "SELECT DISTINCT d.*,i.itm_Code,i.prd_name,i.itm_NameArabic,i.EnableDeliveryHold,i.prd_cat_id,i.prd_sct_id" +
                " FROM tb_New_Delivery_Details d inner join tb_New_Delivery_Header h on h.id = d.head_id inner join tb_Items i" +
                "  on i.prd_id=d.itm_id   WHERE  d.dsp_id = "+dsp_ID+" and void_flag = '0'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("itm_NameArabic")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableDeliveryHold")));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setLiHQty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLiLQty(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHUom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdjHQty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdjLQty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setFinHQty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinLQty(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setFinHUom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setFinLUom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setVatAmount(cursor.getString(cursor.getColumnIndex(VATAMOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setIs_partially_delivered(cursor.getString(cursor.getColumnIndex(IS_PARTIAL)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setHead_id(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));
                data.setSpec((("B")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<DeliveryDetailNewDataModel> getNewDeliveryDetailsAh(String headId) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM tb_New_Delivery_Details a inner join   tb_cus_map_detail b ON  b.prd_id = a.itm_id WHERE " + HEAD_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        String selectQuery = "SELECT DISTINCT d.*,i.itm_Code,i.prd_name,i.itm_NameArabic,i.EnableDeliveryHold,i.prd_cat_id,i.prd_sct_id" +
                " FROM tb_New_Delivery_Details d inner join tb_Items i" +
                "  on i.prd_id=d.itm_id   WHERE " + HEAD_ID + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("itm_NameArabic")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableDeliveryHold")));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setLiHQty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLiLQty(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHUom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdjHQty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdjLQty(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setFinHQty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinLQty(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setFinHUom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setFinLUom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setVatAmount(cursor.getString(cursor.getColumnIndex(VATAMOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setIs_partially_delivered(cursor.getString(cursor.getColumnIndex(IS_PARTIAL)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setHead_id(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));
                data.setSpec((("B")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getPDFInvoiceDetails(String Head_ID) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_DELIVERY_DETAILS + " WHERE " + HEAD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Head_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void deleteDeliveryVoid(String dspId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_DELIVERY_DETAILS,DSP_ID + " = "+ dspId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<DeliveryDetailNewDataModel> getNewDeliveryDetailsForPDF(String head_ID) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM tb_New_Delivery_Details a inner join   tb_cus_map_detail b ON  b.prd_id = a.itm_id WHERE " + HEAD_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
//        String selectQuery = "SELECT * FROM tb_New_Delivery_Details WHERE " + HEAD_ID + " = ? ";
//        String selectQuery = " SELECT d.*, r.prd_name AS item_name,r.prd_code AS itm_Code FROM tb_New_Delivery_Details d INNER JOIN tb_Route_Items r ON r.prd_id = d.itm_id WHERE d.head_id = '?'";
        String selectQuery =
                "SELECT d.*, " +
                        "r.prd_name AS item_name, " +
                        "r.prd_code AS itm_Code " +
                        "FROM tb_New_Delivery_Details d " +
                        "INNER JOIN tb_Route_Items r ON r.prd_id = d.itm_id " +
                        "WHERE d." + HEAD_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{head_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("item_name")));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setLo_qty(cursor.getString(cursor.getColumnIndex(LO_CASE_QTY)));
                data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(LO_PIECE_QTY)));
                data.setLiHUom(cursor.getString(cursor.getColumnIndex(LI_H_UOM)));
                data.setLiLUom(cursor.getString(cursor.getColumnIndex(LI_L_UOM)));
                data.setAdj_qty(cursor.getString(cursor.getColumnIndex(ADJ_CASE_QTY)));
                data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(ADJ_PIECE_QTY)));
                data.setAdjHUom(cursor.getString(cursor.getColumnIndex(ADJ_H_UOM)));
                data.setAdjLUom(cursor.getString(cursor.getColumnIndex(ADJ_L_UOM)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(FINAL_CASE_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(FINAL_PIECE_QTY)));
                data.setH_uom(cursor.getString(cursor.getColumnIndex(H_UOM)));
                data.setL_uom(cursor.getString(cursor.getColumnIndex(L_UOM)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setVatAmount(cursor.getString(cursor.getColumnIndex(VATAMOUNT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISCOUNT_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VATPERC)));
                data.setIs_partially_delivered(cursor.getString(cursor.getColumnIndex(IS_PARTIAL)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setUom(cursor.getString(cursor.getColumnIndex(UOM)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                data.setHead_id(cursor.getString(cursor.getColumnIndex(HEAD_ID)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setPayment_type(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setLoseInTransit(cursor.getString(cursor.getColumnIndex(LOSEIN_TRANSIT)));
                data.setReasonCode(cursor.getString(cursor.getColumnIndex(REASON_CODE)));
                data.setPriceUpdateFlag(cursor.getString(cursor.getColumnIndex(PRICE_UPDATE_FLAG)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}

