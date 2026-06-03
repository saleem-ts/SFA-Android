package com.product.sfa.lmd.Inventory.loadin.loadinDetail;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailNewDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;

import java.util.ArrayList;

public class DeliveryDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_DELIVERY_DETAILS = "tb_Delivery_Details";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";

    private static final String DSD_FINAL_H_QTY = "dsd_final_h_qty";
    private static final String DSD_FINAL_L_QTY = "dsd_final_l_qty";
    private static final String ODD_HIGHER_PRICE = "odd_higher_price";
    private static final String ODD_LOWER_PRICE = "odd_lower_price";
    private static final String DSD_FINAL_H_UOM = "dsd_final_h_uom";
    private static final String DSD_FINAL_L_UOM = "dsd_final_l_uom";
    private static final String DSD_ID = "dsd_id";
    private static final String DSP_ID = "dsp_id";
    private static final String DSP_ORD_ID = "dsp_ord_id";
    private static final String REQ_QTY = "req_qty";
    private static final String COLLECTED = "collected";
    private static final String DSD_TRANS_TYPE = "dsd_trans_type";
    private static final String PRE_DELIVERED = "pre_delivered";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String ITM_UPC = "itm_upc";
    private static final String DSP_PRICE = "dsp_price";
    private static final String DSP_STATUS = "dsp_status";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String SPEC = "spec";
    private static final String LINE_NUMBER = "line_number";
    private static final String ITEM_PRICE = "item_price";
    private static final String DISC_AMT = "disc_amt";
    private static final String DISC_PERCENTAGE = "disc_percentage";
    private static final String VAT_PERCENTAGE = "vat_percentage";
    private static final String HIGHER_PRICE = "HigherPrice";
    private static final String LOWER_PRICE = "LowerPrice";
    private static final String IS_PROMO = "is_promo";





    //Create table query
    private static final String CREATE_DELIVERY_DETAILS_TABLE = "CREATE TABLE " + TABLE_DELIVERY_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"

            + DSD_FINAL_H_QTY + " TEXT,"
            + DSD_FINAL_L_QTY + " TEXT,"
            + ODD_HIGHER_PRICE + " TEXT,"
            + ODD_LOWER_PRICE + " TEXT,"
            + DSD_FINAL_H_UOM + " TEXT,"
            + DSD_FINAL_L_UOM + " TEXT,"
            + DSD_ID + " TEXT,"
            + DSP_ID + " TEXT,"
            + DSP_ORD_ID + " TEXT,"
            + REQ_QTY + " TEXT,"
            + COLLECTED + " TEXT,"
            + DSD_TRANS_TYPE + " TEXT,"
            + PRE_DELIVERED + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + ITM_UPC + " TEXT,"
            + DSP_PRICE + " TEXT,"
            + DSP_STATUS + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + SPEC + " TEXT,"
            + LINE_NUMBER + " TEXT,"
            + ITEM_PRICE + " TEXT,"
            + DISC_AMT + " TEXT,"
            + DISC_PERCENTAGE + " TEXT,"
            + VAT_PERCENTAGE + " TEXT,"
            + HIGHER_PRICE + " TEXT,"
            + LOWER_PRICE + " TEXT,"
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

        db.execSQL(CREATE_DELIVERY_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DELIVERY_DETAILS);
        onCreate(db);
    }


    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_DELIVERY_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_DELIVERY_DETAILS);
    }

    public static int insertAllDeliveryDetails(ArrayList<DeliveryDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //db.execSQL("delete from "+ TABLE_DELIVERY_DETAILS);

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.delete(TABLE_DELIVERY_DETAILS,DSP_ID + " = ? "  + "AND " + ITM_ID + " = ? and  " + DSD_TRANS_TYPE + " = ? " ,
//                        new String[]{model.get(i).getDsp_ID(),model.get(i).getItem_id(),"LD"});
                db.delete(TABLE_DELIVERY_DETAILS,DSP_ID + " = ? "  + "AND " + ITM_ID + " = ? and "+DSD_TRANS_TYPE + " =?",
                        new String[]{model.get(i).getDsp_ID(),model.get(i).getItem_id(),model.get(i).getTrans_type()});
                values.put(DSP_ID, model.get(i).getDsp_ID());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(DSD_FINAL_H_QTY, model.get(i).getFinal_qty());
                values.put(DSD_FINAL_H_UOM,  model.get(i).getFinalHuom());
                values.put(DSD_FINAL_L_QTY,  model.get(i).getFinal_qty_Piece());
                values.put(DSD_FINAL_L_UOM,  model.get(i).getFinalLuom());
                values.put(DSP_STATUS, "LD");
                values.put(DSD_TRANS_TYPE,  model.get(i).getTrans_type());
                values.put(DISC_PERCENTAGE,  model.get(i).getDiscPercent());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(SPEC, model.get(i).getSpec());
                values.put(HIGHER_PRICE, model.get(i).getHigherPrice());
                values.put(LOWER_PRICE, model.get(i).getLowerPrice());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());

                values.put(VAT_PERCENTAGE, model.get(i).getVat_percentage());
                values.put(IS_PROMO, model.get(i).getPromoFlag());
                db.insert(TABLE_DELIVERY_DETAILS, null, values);
//                }
                //  }
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllDeliveryDetail exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static String getSingleDspID(String dspid, SQLiteDatabase db) {

        String id = "0";
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_DETAILS + " WHERE " + DSP_ID + " = ?";

        //  final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getString(cursor.getColumnIndex(DSP_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return id;
    }
    public static String getSingleItmID(String itmId, SQLiteDatabase db) {

        String id = "0";
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_DETAILS + " WHERE " + ITM_ID + " = ?";

        //  final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getString(cursor.getColumnIndex(ITM_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return id;
    }
    public static String getSingleType(String type, SQLiteDatabase db) {

        String dsdType = "";
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_DETAILS + " WHERE " + DSD_TRANS_TYPE + " = ?";

        //  final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dsdType = cursor.getString(cursor.getColumnIndex(DSD_TRANS_TYPE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return dsdType;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getAllDeliverDetails(String dsp_id) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,i.EnableSalesHold FROM tb_Delivery_Details dd inner join tb_Route_Items i" +
//                " on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id inner join tb_cus_map_header mh" +
//                " on mh.cus_id=dh.cus_id inner join  tb_cus_map_detail md ON  md.prd_id = dd.itm_id and mh.cpm_pmg_id=md.cpm_pmg_id" +
//                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id " +
//                //" left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +"
//                " WHERE dd.dsd_trans_type in('OR','SL','FG','TD')  and dh.dsp_id = "+dsp_id;
      /*  String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,\n" +
                "i.EnableSalesHold,sg.sct_name as subCatName,cg.cat_name as catName FROM tb_Delivery_Details dd \n" +
                "inner join tb_Route_Items i on i.prd_id=dd.itm_id \n" +
                " inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id\n" +
                " inner join tb_category cg on cg.cat_id = i.prd_cat_id\n" +
                " inner join tb_sub_category sg on sg.sct_id = i.prd_sct_id and sg.sct_cat_id = i.prd_cat_id"+
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id  WHERE dh.dsp_id = "+dsp_id;
Cmnted by arya for takes only OR type data */
        String selectQuery = "SELECT dd.is_promo,dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,\n" +
                "i.EnableSalesHold,sg.sct_name as subCatName,cg.cat_name as catName FROM tb_Delivery_Details dd \n" +
                "inner join tb_Route_Items i on i.prd_id=dd.itm_id \n" +
                " inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id\n" +
                " inner join tb_category cg on cg.cat_id = i.prd_cat_id\n" +
                " inner join tb_sub_category sg on sg.sct_id = i.prd_sct_id and sg.sct_cat_id = i.prd_cat_id"+
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id and dd.dsd_trans_type='OR' WHERE dh.dsp_id = "+dsp_id;


        Log.d("selectQuery Dispatch",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
                data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.setLo_qty(cursor.getString(cursor.getColumnIndex(DLD_LO_CASE_QTY)));
                //data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_LO_PIECE_QTY)));
                //data.setAdj_qty(cursor.getString(cursor.getColumnIndex(DLD_ADJ_CASE_QTY)));
                //data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_ADJ_PIECE_QTY)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_QTY)));
                data.setFinal_h_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_UOM)));
                data.setFinal_l_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_UOM)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(ODD_HIGHER_PRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(ODD_LOWER_PRICE)));
                data.setDsd_ID(cursor.getString(cursor.getColumnIndex(DSD_ID)));
                data.setDsp_ID(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setReqQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setCollected(cursor.getString(cursor.getColumnIndex(COLLECTED)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(DSP_PRICE)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(ITM_UPC)));
                data.setPrevDelivered(cursor.getString(cursor.getColumnIndex(PRE_DELIVERED)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(DSD_TRANS_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percentage")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("catName")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("subCatName")));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex("dsd_trans_type")));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setIs_promo(cursor.getString(cursor.getColumnIndex("is_promo")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getAllDeliverDetailsFGData(String dsp_id) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,i.EnableSalesHold FROM tb_Delivery_Details dd inner join tb_Route_Items i" +
//                " on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id inner join tb_cus_map_header mh" +
//                " on mh.cus_id=dh.cus_id inner join  tb_cus_map_detail md ON  md.prd_id = dd.itm_id and mh.cpm_pmg_id=md.cpm_pmg_id" +
//                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id " +
//                //" left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +"
//                " WHERE dd.dsd_trans_type in('OR','SL','FG','TD')  and dh.dsp_id = "+dsp_id;
      /*  String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,\n" +
                "i.EnableSalesHold,sg.sct_name as subCatName,cg.cat_name as catName FROM tb_Delivery_Details dd \n" +
                "inner join tb_Route_Items i on i.prd_id=dd.itm_id \n" +
                " inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id\n" +
                " inner join tb_category cg on cg.cat_id = i.prd_cat_id\n" +
                " inner join tb_sub_category sg on sg.sct_id = i.prd_sct_id and sg.sct_cat_id = i.prd_cat_id"+
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id  WHERE dh.dsp_id = "+dsp_id;
Cmnted by arya for takes only OR type data */
        String selectQuery = "SELECT dd.is_promo,dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,\n" +
                "i.EnableSalesHold,sg.sct_name as subCatName,cg.cat_name as catName FROM tb_Delivery_Details dd \n" +
                "inner join tb_Route_Items i on i.prd_id=dd.itm_id \n" +
                " inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id\n" +
                " inner join tb_category cg on cg.cat_id = i.prd_cat_id\n" +
                " inner join tb_sub_category sg on sg.sct_id = i.prd_sct_id and sg.sct_cat_id = i.prd_cat_id"+
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id and dd.dsd_trans_type='FG' WHERE dh.dsp_id = "+dsp_id;


        Log.d("selectQuery Dispatch",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
                data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.setLo_qty(cursor.getString(cursor.getColumnIndex(DLD_LO_CASE_QTY)));
                //data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_LO_PIECE_QTY)));
                //data.setAdj_qty(cursor.getString(cursor.getColumnIndex(DLD_ADJ_CASE_QTY)));
                //data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_ADJ_PIECE_QTY)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_QTY)));
                data.setFinal_h_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_UOM)));
                data.setFinal_l_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_UOM)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(ODD_HIGHER_PRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(ODD_LOWER_PRICE)));
                data.setDsd_ID(cursor.getString(cursor.getColumnIndex(DSD_ID)));
                data.setDsp_ID(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setReqQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setCollected(cursor.getString(cursor.getColumnIndex(COLLECTED)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(DSP_PRICE)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(ITM_UPC)));
                data.setPrevDelivered(cursor.getString(cursor.getColumnIndex(PRE_DELIVERED)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(DSD_TRANS_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percentage")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("catName")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("subCatName")));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex("dsd_trans_type")));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setIs_promo(cursor.getString(cursor.getColumnIndex("is_promo")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
     public static ArrayList<DeliveryDetailNewDataModel> getAllDeliverDetailsFGDataItem(String dsp_id,String item_id) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT dd.is_promo,dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,cust.rcs_IsVAT,\n" +
                "i.EnableSalesHold,sg.sct_name as subCatName,cg.cat_name as catName FROM tb_Delivery_Details dd \n" +
                "inner join tb_Route_Items i on i.prd_id=dd.itm_id \n" +
                " inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id\n" +
                " inner join tb_category cg on cg.cat_id = i.prd_cat_id\n" +
                " inner join tb_sub_category sg on sg.sct_id = i.prd_sct_id and sg.sct_cat_id = i.prd_cat_id"+
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id and dd.dsd_trans_type='FG' WHERE dh.dsp_id = "+dsp_id + " and dd.itm_id = "+ item_id;


        Log.d("selectQuery Dispatch",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
                data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.setLo_qty(cursor.getString(cursor.getColumnIndex(DLD_LO_CASE_QTY)));
                //data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_LO_PIECE_QTY)));
                //data.setAdj_qty(cursor.getString(cursor.getColumnIndex(DLD_ADJ_CASE_QTY)));
                //data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_ADJ_PIECE_QTY)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_QTY)));
                data.setFinal_h_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_UOM)));
                data.setFinal_l_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_UOM)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(ODD_HIGHER_PRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(ODD_LOWER_PRICE)));
                data.setDsd_ID(cursor.getString(cursor.getColumnIndex(DSD_ID)));
                data.setDsp_ID(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setReqQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setCollected(cursor.getString(cursor.getColumnIndex(COLLECTED)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(DSP_PRICE)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(ITM_UPC)));
                data.setPrevDelivered(cursor.getString(cursor.getColumnIndex(PRE_DELIVERED)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(DSD_TRANS_TYPE)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setLineNumber(cursor.getString(cursor.getColumnIndex(LINE_NUMBER)));
                data.setItemPrice(cursor.getString(cursor.getColumnIndex(ITEM_PRICE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percentage")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnableDeliveryHold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("catName")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("subCatName")));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex("dsd_trans_type")));
                data.setDisc_percentage(cursor.getString(cursor.getColumnIndex(DISC_PERCENTAGE)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setIs_promo(cursor.getString(cursor.getColumnIndex("is_promo")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getAllDeliverDetailsForPriceUpdate(String dsp_id) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id FROM tb_Delivery_Details dd inner join tb_Route_Items i" +
//                " on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id inner join tb_cus_map_header mh" +
//                " on mh.cus_id=dh.cus_id inner join  tb_cus_map_detail md ON  md.prd_id = dd.itm_id and mh.cpm_pmg_id=md.cpm_pmg_id" +
//                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id " + dd.LowerPrice
//                //" left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +"
//                " dh.dsp_id = "+dsp_id+" order by CAST(ifnull(md.id,0) as INT)";

//        String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code, i.prd_id,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,dd.HigherPrice AS uomPrice,dd.dsd_final_h_uom AS uom FROM tb_Delivery_Details dd " +
//                "inner join tb_Route_Items i on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id WHERE  dh.dsp_id = "+dsp_id+" UNION ALL " +
//                "SELECT dh.qtychanged,dd.*,i.prd_code, i.prd_id,i.prd_name,i.prd_item_long_desc,i.prd_NameArabic,i.prd_cat_id,i.prd_sct_id,dd.LowerPrice AS uomPrice,dd.dsd_final_l_uom AS uom FROM tb_Delivery_Details dd " +
//                "inner join tb_Route_Items i on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id WHERE  dh.dsp_id = "+dsp_id+"";


        String selectQuery = "SELECT dh.qtychanged, dd.itm_id,dd.dsd_trans_type, i.prd_code, i.prd_id, i.prd_name, i.prd_item_long_desc, " +
                "i.prd_NameArabic, i.prd_cat_id, i.prd_sct_id, dd.HigherPrice AS uomPrice, dd.dsd_final_h_uom AS uom " +
                "FROM tb_Delivery_Details dd " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = dd.itm_id " +
                "INNER JOIN tb_Delivery_Header dh ON dh.dsp_id = dd.dsp_id " +
                "WHERE dh.dsp_id = " + dsp_id + " AND dd.dsd_trans_type <> 'FG'"+

                " UNION ALL " +

                "SELECT dh.qtychanged, dd.itm_id,dd.dsd_trans_type, i.prd_code, i.prd_id, i.prd_name, i.prd_item_long_desc, " +
                "i.prd_NameArabic, i.prd_cat_id, i.prd_sct_id, dd.LowerPrice AS uomPrice, dd.dsd_final_l_uom AS uom " +
                "FROM tb_Delivery_Details dd " +
                "INNER JOIN tb_Route_Items i ON i.prd_id = dd.itm_id " +
                "INNER JOIN tb_Delivery_Header dh ON dh.dsp_id = dd.dsp_id " +
                "WHERE dh.dsp_id = " + dsp_id +" AND dd.dsd_trans_type <> 'FG' ORDER BY dd.itm_id, uomPrice DESC";



        // Open database for Read / Write
        Log.d("selectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {


            DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();

            data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
            data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
            data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
            data.setItem_id(cursor.getString(cursor.getColumnIndex("prd_id")));
            data.setItemDesc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
            data.setCat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
            data.setSub_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
            data.setFinal_h_uom(cursor.getString(cursor.getColumnIndex("uom")));
            data.setHigherPrice(cursor.getString(cursor.getColumnIndex("uomPrice")));
            data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
            data.setTrans_type(cursor.getString(cursor.getColumnIndex("dsd_trans_type")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryDetailNewDataModel> getAllDeliverDetailsFG(String dsp_id) {

        ArrayList<DeliveryDetailNewDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT dh.qtychanged,dd.*,i.prd_code,i.prd_name,cust.rcs_IsVAT FROM tb_Delivery_Details dd inner join tb_Route_Items i" +
                " on i.prd_id=dd.itm_id  inner join tb_Delivery_Header  dh on dh.dsp_id=dd.dsp_id inner join tb_cus_map_header mh" +
                " on mh.cus_id=dh.cus_id inner join  tb_cus_map_detail md ON  md.prd_id = dd.itm_id and mh.cpm_pmg_id=md.cpm_pmg_id" +
                " inner join tb_Customer cust on cust.Customer_id=dh.cus_id " +
                //" left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +"
                " WHERE dd.dsd_trans_type='FG'  and dh.dsp_id = "+dsp_id;
        // Open database for Read / Write
        Log.d("selectQuery",selectQuery);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryDetailNewDataModel data = new DeliveryDetailNewDataModel();
                data.setItemCode(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setItem_id(cursor.getString(cursor.getColumnIndex("itm_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setQtychanged(cursor.getString(cursor.getColumnIndex("qtychanged")));
                //data.setLo_qty(cursor.getString(cursor.getColumnIndex(DLD_LO_CASE_QTY)));
                //data.setLo_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_LO_PIECE_QTY)));
                //data.setAdj_qty(cursor.getString(cursor.getColumnIndex(DLD_ADJ_CASE_QTY)));
                //data.setAdj_qty_Piece(cursor.getString(cursor.getColumnIndex(DLD_ADJ_PIECE_QTY)));
                data.setFinal_qty(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_QTY)));
                data.setFinal_qty_Piece(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_QTY)));
                data.setFinal_h_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_H_UOM)));
                data.setFinal_l_uom(cursor.getString(cursor.getColumnIndex(DSD_FINAL_L_UOM)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(ODD_HIGHER_PRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(ODD_LOWER_PRICE)));
                data.setDsd_ID(cursor.getString(cursor.getColumnIndex(DSD_ID)));
                data.setDsp_ID(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setReqQty(cursor.getString(cursor.getColumnIndex(REQ_QTY)));
                data.setCollected(cursor.getString(cursor.getColumnIndex(COLLECTED)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(DSP_PRICE)));
                data.setItem_upc(cursor.getString(cursor.getColumnIndex(ITM_UPC)));
                data.setPrevDelivered(cursor.getString(cursor.getColumnIndex(PRE_DELIVERED)));
                data.setTrans_type(cursor.getString(cursor.getColumnIndex(DSD_TRANS_TYPE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percentage")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("customer_is_vat_enable")));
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

}

