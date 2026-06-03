package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;

import java.util.ArrayList;

public class SalesOrderDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_COLLECTION_REQ_DETAILS = "tb_Sales_Order_Details";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CLD_PRICE = "cld_price";
    private static final String CLD_QTY = "cld_qty";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String STD_PIECE_PRICE = "std_piece_price";
    private static final String STD_CASE_PRICE = "std_case_price";
    private static final String SELLING_CASE_PRICE = "selling_case_price";
    private static final String SELLING_PIECE_PRICE = "selling_piece_price";
    private static final String H_UOM_PRICE = "h_uom_price";
    private static final String L_UOM_PRICE = "l_uom_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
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
    private static final String VAT_AMT= "vat_amt";
    private static final String DISCOUNT= "discount";
    private static final String CAT_ID= "cat_id";
    private static final String SUB_CAT_ID= "sub_cat_id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String TYPE = "type";
    private static final String HIGHER_SPL_PRICE_ID = "higher_spl_price_Id";
    private static final String LOWER_SPL_PRICE_ID = "lower_spl_price_Id";


    //Create table query
    private static final String CREATE_NEW_COLLECTION_REQ_DETAILS_TABLE = "CREATE TABLE " + TABLE_NEW_COLLECTION_REQ_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            //+ CLD_PRICE + " TEXT,"
            //+ CLD_QTY + " TEXT,"
            //+ CASE_QTY + " TEXT,"
            //+ PIECE_QTY + " TEXT,"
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
            + STD_CASE_PRICE + " TEXT,"
            + STD_PIECE_PRICE + " TEXT,"
            + SELLING_CASE_PRICE + " TEXT,"
            + SELLING_PIECE_PRICE + " TEXT,"
            + HIGHER_SPL_PRICE_ID + " TEXT,"
            + LOWER_SPL_PRICE_ID + " TEXT,"
            //+ UPC + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUB_CAT_ID + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + VAT_AMT + " DOUBLE,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + TYPE + " TEXT,"
            + "UNIQUE("+CLD_CLR_ID+","+CLD_ITM_ID+","+TYPE+")"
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

        db.execSQL(CREATE_NEW_COLLECTION_REQ_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_COLLECTION_REQ_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_COLLECTION_REQ_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllNewCollectionReqDetails(ArrayList<SalesOrderDetailsDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                long tranid = IsSalesDetailExits(model.get(i).getCld_itm_id(), model.get(i).getType(), db);
                if (tranid == 0) {
                    values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                    values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                    values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                    values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                    values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                    values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                    values.put(H_UOM_ID, model.get(i).getH_uom_id());
                    values.put(L_UOM_ID, model.get(i).getL_uom_id());
                    values.put(STD_CASE_PRICE, model.get(i).getStdCasePiece());
                    values.put(STD_PIECE_PRICE, model.get(i).getStdPiecePrice());
                    values.put(SELLING_CASE_PRICE, model.get(i).getSellingCasePrice());
                    values.put(SELLING_PIECE_PRICE, model.get(i).getSellingPiecePrice());
                    //values.put(CASE_PRICE, model.get(i).getCasePrice());
                    //values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                    values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                    values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                    values.put(TYPE, model.get(i).getType());
                    values.put(LINE_TOTAL, model.get(i).getLineTotal());
                    values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                    values.put(VAT_PERCENT, model.get(i).getVatPercent());
                    values.put(DISCOUNT, model.get(i).getDiscount());
                    values.put(VAT_AMT, 0.00);
                    values.put(CAT_ID, model.get(i).getCatId());
                    values.put(SUB_CAT_ID, model.get(i).getSubCatId());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(STATUS, "Y");
                    if (model.get(i).getHigherSpclPriceId() == null || model.get(i).getHigherSpclPriceId().equals("null")) {
                        values.put(HIGHER_SPL_PRICE_ID, "0");
                    } else {
                        values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                    }
                    if (model.get(i).getLowerSpclPriceId() == null || model.get(i).getLowerSpclPriceId().equals("null")) {
                        values.put(LOWER_SPL_PRICE_ID, "0");
                    } else {
                        values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                    }
                    db.insert(TABLE_NEW_COLLECTION_REQ_DETAILS, null, values);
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

    public static long IsSalesDetailExits(String item_id,String type, SQLiteDatabase db)
    {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT 1 as id FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " where cld_itm_id='"+item_id+"' and type='"+type+"' ";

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
    public static ArrayList<SalesOrderDetailsDataModel> getNewCollectionDetails(String pkey) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Sales_Order_Details a " +
                "inner join tb_Route_Items b ON  b.prd_id = a.cld_itm_id " +
                " WHERE " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setVat_amt(cursor.getDouble(cursor.getColumnIndex(VAT_AMT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setCatId(cursor.getString(cursor.getColumnIndex(C)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesOrderDetailsDataModel> getdetaildata(String transid) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Sales_Order_Details a " +
                "inner join tb_Route_Items b ON  b.prd_id = a.cld_itm_id " +
                " WHERE " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transid});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setVat_amt(cursor.getDouble(cursor.getColumnIndex(VAT_AMT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setVat_amt(cursor.getDouble(cursor.getColumnIndex(VAT_AMT)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
//                data.setCatId(cursor.getString(cursor.getColumnIndex(C)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesOrderDetailsDataModel> getCollectionDetails(String clrID) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setReqQty(cursor.getString(cursor.getColumnIndex(CLD_QTY)));
                data.setQty(cursor.getString(cursor.getColumnIndex(CLD_QTY)));
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(CLD_PRICE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesOrderDetailsDataModel> getNewOrderRequestData(String pkey,String cusId,int count,String query) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();

        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
                "FROM tb_temp_order_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                //"on d.Customer_id="+cusId+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE d.Customer_id="+cusId+query+
                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty,"+
                "(\n" +
                "                       SELECT pru_uom_id \n" +
                "                      FROM tb_Route_Items_Sel_UOM \n" +
                "                       WHERE rop_prd_id = a.prd_id \n" +
                "                       ORDER BY pru_upc DESC \n" +
                "                       LIMIT 1 \n" +
                "                   ) as h_uom_id, \n" +
                "                   (\n" +
                "                     SELECT pru_uom_id \n" +
                "                     FROM tb_Route_Items_Sel_UOM \n" +
                "                      WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc ASC \n" +
                "                      LIMIT 1 \n" +
                "                   ) as l_uom_id,"+
                "0.00 as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id "+
                "not in(select ifnull(cld_itm_id,'') from tb_temp_order_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_Code")));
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
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdImage(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesOrderDetailsDataModel> getNewOrderRequestData_Must_sell(String pkey,String cusId,int count,String query) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();

        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, "+
                "ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price "+
                "as prd_piece_price,ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.vat_percent, "+
                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
                "FROM tb_temp_order_request ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                //"on d.Customer_id="+cusId+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE ot.IsMustSellItem='Y' and  d.Customer_id="+cusId+query+
                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,0 as l_uom_qty,0 as h_uom_id,0 as l_uom_id, "+
                "0.00 as prd_case_price,0.00 as prd_piece_price,0 "+
                "as h_uom_upc,0 as l_uom_upc,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE  b.IsMustSellItem='Y' and a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id "+
                "not in(select ifnull(cld_itm_id,'') from tb_temp_order_request))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_Code")));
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
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdImage(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }




    public static ArrayList<SalesOrderDetailsDataModel> getAllSalesOrderDetails(String id) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                //data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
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

    public static ArrayList<SalesOrderDetailsDataModel> getSalesOrderDetails(String pkey) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesOrderDetailsDataModel> getSalesOrderDetailsDb(SQLiteDatabase dbOuter,String pkey) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setH_uom_price(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setL_uom_price(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setL_uom_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }



    public static ArrayList<SalesOrderDetailsDataModel> getNewCollectionDetailsItem(String pkey,String Itm_ID) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ? AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey,Itm_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SalesOrderDetailsDataModel> getNewCollectionDetailsAllItem(String pkey) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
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
            db.delete(TABLE_NEW_COLLECTION_REQ_DETAILS,CLD_CLR_ID + " = "+ clrId,null);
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
            db.delete(TABLE_NEW_COLLECTION_REQ_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static  void deletetrxndetail(SQLiteDatabase dbOuter){
        final SQLiteDatabase db = dbOuter;

            db.delete(TABLE_NEW_COLLECTION_REQ_DETAILS,null,null);
        
    }

    public static ArrayList<SalesOrderDetailsDataModel> getFilteredCollectionItems(String Query) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + Query;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SalesOrderDetailsDataModel> getPDFNewCollectionDetails(String pkey) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String GetFinalQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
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

    public static String GetHUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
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
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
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
        String selectQuery = "select uom.uom_name from tb_Sales_Order_Details dt inner join tb_ItemUOM uom" +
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
        String selectQuery = "select uom.uom_name from tb_Sales_Order_Details dt inner join tb_ItemUOM uom" +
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


    public static void updateDiscount(double disc,String itmID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(DISCOUNT,disc);

            db.update(TABLE_NEW_COLLECTION_REQ_DETAILS,values,CLD_ITM_ID + " = "+ itmID,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static Double GetLineItemAmt(String itmID) {
        Double amt = 0.0;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS +  " WHERE " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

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
    public static ArrayList<SalesOrderDetailsDataModel> getOrderRequestEditData(String pkey,String cusId,int count,String query,String payType,String query2,String query3) {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder";

        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS " +
                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
                "WHERE h.rcs_cus_id = "+cusId+
                " AND prh_paymode = '"+payType+"' "+
                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
        String secondQuery = "CREATE TABLE FinalItemPriceOrder AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
//                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";

        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,17 as cus_id, ot.h_uom_qty as h_uom_qty,\n" +
                "ot.l_uom_qty as l_uom_qty,ot.h_uom_id as h_uom_id, ot.l_uom_id as l_uom_id,ot.h_uom_price as prd_case_price,ot.l_uom_price as prd_piece_price,\n" +
                "ot.h_uom_upc as h_uom_upc,ot.l_uom_upc as l_uom_upc,ot.h_uom_name as h_uom_name,ot.l_uom_name as l_uom_name,ot.vat_percent, 0 as quantity,a.weighing_item,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,\n" +
                "a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +

                "FROM tb_temp_order_request ot \n" +
                "inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d  \n" +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                "inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                "\n" +
                "  left join tb_Frequently_Bought_Items_Order FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
                //"left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc," +
                "left outer join ( select max(cast( pru_upc as INTEGER)) as h_pru_upc,  IU.id as  'hid', "+
                "pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                //" left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,
                " left outer join (select min(cast(pru_upc  as INTEGER)) as l_pru_upc , IU.id as 'lid', "+
                " pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                " \n" +
                " WHERE d.Customer_id="+cusId+query+query2+
                " union\n" +
                " SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 as h_uom_qty,0 as l_uom_qty,RT1.h_pru_uom_id as h_uom_id, \n" +
                "                   RT2.l_pru_uom_id as l_uom_id,\n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,\n" +
                "\t\t\t\t   RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,0 as quantity,\n" +
                "\t\t\t\t   a.weighing_item,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,\n" +
                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion, " +
                " CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                " FROM tb_Route_Items a inner join tb_cus_map_detail b ON b.prd_id = a.prd_id \n" +
                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                "\t\t\t\t   left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id\n" +
                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                "\t\t\t\t   \n" +
//                "\t\t\t\t   left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
                " left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +

                " left outer join (  select max(cast( pru_upc as INTEGER)) as h_pru_upc,  IU.id as  'hid',ifnull(ot.h_uom_id,pru_uom_id) as h_pru_uom_id,\n" +
                " pru_price as h_pru_price,ifnull(ot.h_uom_name,u.uom_name) as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU\n" +
                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id\n" +
                " left outer join tb_temp_order_request ot on ot.cld_itm_id = iu.rop_prd_id\n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                " \n" +
                " left outer join (select min(cast(pru_upc  as INTEGER)) as l_pru_upc , IU.id as 'lid',ifnull(ot.l_uom_id,pru_uom_id) as l_pru_uom_id,pru_price as l_pru_price,\n" +
                " ifnull(ot.l_uom_name,u.uom_name) as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " left outer join tb_temp_order_request ot on ot.cld_itm_id = iu.rop_prd_id\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id " +

                "\t\t\t\t   WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query3+" and a.prd_id not in(select ifnull(cld_itm_id,'') from tb_temp_order_request))A \n" +
                "\t\t\t\t   order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET  ("+count+" - 1) * 50";



//        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
//        String dropQuery2 = "drop table FinalItemPriceOrder";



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
//            db.execSQL(dropQuery1);
//            db.execSQL(dropQuery2);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_Code")));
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
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdImage(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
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
        return model;
    }
    public static  void deleteRejectedItem(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            String whereClause = "cld_itm_id IN (SELECT cld_itm_id FROM tb_temp_order_request WHERE IsApproval = ?)";
            String[] whereArgs = {"Rejected"};
            db.delete(TABLE_NEW_COLLECTION_REQ_DETAILS, whereClause, whereArgs);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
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

        int x= db.update(TABLE_NEW_COLLECTION_REQ_DETAILS, values, CLD_ITM_ID + " = ? AND " + TYPE + " = ?  ", new String[]{itemId,transType});
        Log.d("Hai",String.valueOf(x)) ;
        Log.d("TOTAL_QTY",  String.valueOf(totqty)) ;
        Log.d("H_UOM_QTY", String.valueOf(totqty)) ;
        Log.d("L_UOM_QTY", String.valueOf(totqty)) ;
        Log.d("TYPE",transType) ;
        Log.d("CLD_ITM_ID",itemId) ;
        db.close();
        //return status;
    }

}
