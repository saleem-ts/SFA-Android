package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import java.util.ArrayList;

public class RecentSalesTableAdapter {
    private static final String TAG = "RecentSalesAdapter";

    //Table Name
    private static final String TABLE_RECENT_SALES = "tb_recent_sales";

    //Columns
    private static final String ID = "id";
    private static final String SAL_TXN_ID = "sal_txn_ID";
    private static final String SAL_ID = "sal_ID";
    private static final String SAL_CUS_ID = "sal_cus_ID";
    private static final String SLD_ITM_ID = "sld_itm_ID";
    private static final String SLD_CASEQTY = "sld_CaseQty";
    private static final String SLD_H_UOM_ID = "h_uom_id";
    private static final String SLD_PIECEQTY= "sld_PieceQty";
    private static final String SLD_L_UOM_ID= "l_uom_id";
    private static final String SLD_DATE= "sld_date";
    private static final String SLD_TIME= "sld_time";
    private static final String DATE= "date";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_RECENT_SALES_TABLE = "CREATE TABLE " + TABLE_RECENT_SALES
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SAL_ID + " TEXT,"
            + SAL_TXN_ID + " TEXT,"
            + SLD_ITM_ID + " TEXT,"
            + SLD_CASEQTY + " TEXT,"
            + SLD_H_UOM_ID + " TEXT,"
            + SLD_PIECEQTY + " TEXT,"
            + SLD_L_UOM_ID + " TEXT,"
            + SAL_CUS_ID + " TEXT,"
            + SLD_DATE + " TEXT,"
            + SLD_TIME + " TEXT,"
            + DATE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_RECENT_SALES_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECENT_SALES);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RECENT_SALES + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RECENT_SALES);
    }

    public static void insertRecentSalesData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_SALES,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(SAL_TXN_ID, strings[0]);
                values.put(SAL_ID, strings[1]);
                values.put(SAL_CUS_ID, strings[2]);
                values.put(SLD_ITM_ID, strings[3]);
                values.put(SLD_CASEQTY, strings[4]);
                values.put(SLD_H_UOM_ID, strings[5]);
                values.put(SLD_PIECEQTY, strings[6]);
                values.put(SLD_L_UOM_ID, strings[7]);
                values.put(SLD_DATE, strings[8]);
                values.put(SLD_TIME, strings[9]);
                values.put(DATE, strings[10]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_SALES, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<RecentSalesHomeModel> getAllRecentSalesHeaderData(String customerID) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
//        String selectQuery = "SELECT id,sal_cus_ID,sal_txn_ID,sal_ID,sld_date,sld_time,date,'PV' as typee from tb_recent_sales where sal_cus_ID= "+ customerID +"  GROUP BY  sal_ID "+
//                "union "+
//                 "select ih.id,ih.cus_id as sal_cus_ID,ih.sales_number as sal_txn_ID,ih.id as sal_ID,ih.transaction_date as sld_date,ih.transaction_time as sld_time,ih.created_date as date,'CR' as typee from tb_invoiceheader ih inner join tb_invoicedetail id " +
//                "on ih.id=id.cld_clr_id   where ih.void_flag=0 and id.trans_type='SL' and ih.cus_id="+ customerID +" GROUP BY  ih.id order by date desc"; Cmnted By ARYA (only online data is need to show)
        String selectQuery = "SELECT id,sal_cus_ID,sal_txn_ID,sal_ID,sld_date,sld_time,date,'PV' as typee from tb_recent_sales where sal_cus_ID= "+ customerID +"  GROUP BY  sal_ID order by date desc";// +
Log.d("select",selectQuery);
Log.d("select",customerID);
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new RecentSalesHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setSalTxnId(cursor.getString(cursor.getColumnIndex("sal_txn_ID")));
                data.setSalID(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSalesDate(cursor.getString(cursor.getColumnIndex("sld_date")));
                data.setSalesTime(cursor.getString(cursor.getColumnIndex("sld_time")));
                data.setRecentType(cursor.getString(cursor.getColumnIndex("typee")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentSalesHomeModel> getRecentSalesItems(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                                "SELECT a.sld_itm_ID,a.sal_cus_ID,a.sld_CaseQty,ifnull(a.sld_PieceQty,0) as sld_PieceQty,b.sort_id ," +
                "c.pmd_VATPerc,b.prd_name,b.prd_code,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,a.h_uom_id,a.l_uom_id FROM tb_recent_sales a " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.sld_itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = a.sal_cus_ID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "inner  JOIN tb_Stock g ON g.itm_id=a.sld_itm_ID WHERE b.EnableSalesHold='N' and   a.sal_ID ='"+salId+"' group by sld_itm_ID "+
                "union "+
                "select id.cld_itm_id as sld_itm_ID ,ih.cus_id as sal_cus_ID,id.case_qty as sld_CaseQty,id.piece_qty as sld_PieceQty,b.sort_id," +
                "c.pmd_VATPerc,b.prd_name,b.prd_code,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,id.h_uom_id,id.l_uom_id from tb_invoiceheader ih " +
                "inner join tb_invoicedetail id on ih.id=id.cld_clr_id " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = id.cld_itm_id " +
                "inner join tb_cus_map_detail c ON c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = sal_cus_ID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "inner  JOIN tb_Stock g ON g.itm_id=id.cld_itm_id where b.EnableSalesHold='N' and  ih.void_flag=0 and id.trans_type='SL' and ih.id = "+salId+"  group by id.cld_itm_id) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex(SAL_CUS_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(SLD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(SLD_PIECEQTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getRecentSalesItemsNew(String salId, String cusId,int count,String query){

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT A.* FROM(" +
                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,a.weighing_item,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                " ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) " +
                " as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,0 as vat_percent,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
                " e.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,c.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM   tb_invoiceheader ih " +
                " inner join tb_invoicedetail b on ih.id=b.cld_clr_id " +
                " INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id" +
                " inner join tb_cus_map_detail c ON c.prd_id = a.prd_id" +
                " inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id ="+cusId+
                " inner join tb_Customer e on e.Customer_id="+cusId+
                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and e.customer_id = f.rcs_cus_ID " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  " +
                " tmphigher.rop_prd_id=b.cld_itm_id and tmphigher.pru_uom_id=b.h_uom_id  " +
                " inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM)   " +
                " tmplower on  tmplower.rop_prd_id=b.cld_itm_id and tmplower.pru_uom_id=b.l_uom_id " +
                " inner  JOIN tb_Stock g ON g.itm_id=b.cld_itm_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "where a.EnableSalesHold='N' and  ih.void_flag=0 and b.trans_type='SL' and ih.id ="+salId+"  and " +
                " quantity>0 "+ query +" group by b.cld_itm_id" +
                " UNION\n" +
                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty," +
                "ifnull(ot.h_uom_id,(\n" +
                "                      SELECT pru_uom_id\n" +
                "                      FROM tb_Route_Items_Sel_UOM \n" +
                "                      WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc DESC\n" +
                "                       LIMIT 1 \n" +
                "                    )) as h_uom_id,\n" +
                "\t\t\t\t\tifnull(ot.l_uom_id,(\n" +
                "                       SELECT pru_uom_id \n" +
                "                       FROM tb_Route_Items_Sel_UOM \n" +
                "                     WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc ASC \n" +
                "                       LIMIT 1 \n" +
                "                   )) as l_uom_id,"+
                "ifnull(ot.h_uom_price,0.00) as" +
                " prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc, ifnull(ot.l_uom_upc,0) as l_uom_upc," +
                " b.pmd_VATPerc,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                " a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +" and  a.prd_id "+
                " not in(select cld_itm_id from tb_invoicedetail where cld_clr_id ="+salId+") and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                // data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                // data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getRecentSalesItemsNew_must_sell(String salId, String cusId,int count,String query){

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
//        String selectQuery = "SELECT X.* FROM(" +
//                "SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.sld_CaseQty) as h_uom_qty," +
//                "ifnull(ot.l_uom_qty,b.Sld_PieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
//                "ifnull(ot.h_uom_price,ifnull(h_price,0.00)) as prd_case_price,ifnull(ot.l_uom_price,ifnull(l_price,0.00)) as prd_piece_price,ifnull(ot.h_uom_upc,ifnull(h_pru_upc,0.00)) as h_uom_upc," +
//                "ifnull(ot.l_uom_upc,ifnull(l_pru_upc,0.00)) as l_uom_upc,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_IsVAT as " +
//                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_recent_sales b" +
//                //" inner join tb_New_Collection_Header h ON  a.prd_id = b.cld_itm_id " +
//                " inner join tb_Route_Items a ON  a.prd_id = b.sld_itm_id " +
//                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  AND c.Cus_id="+cusId+
//                " inner join tb_Customer d on d.Customer_id="+cusId+
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=b.sld_itm_id and" +
//                " tmphigher.pru_uom_id=b.h_uom_id " +
//                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
//                "  tmplower on  tmplower.rop_prd_id=b.sld_itm_id and" +
//                " tmplower.pru_uom_id=b.l_uom_id " +
//                "inner  JOIN tb_Stock g ON g.itm_id=b.sld_itm_id WHERE a.EnableSalesHold='N' and   b.sal_ID ='"+salId+"' group by b.sld_itm_id "+
//                " union "+
//                "SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
//                "ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
//                "ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc," +
//                "ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,0 as vat_percent,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,e.rcs_IsVAT as " +
//                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM   tb_invoiceheader ih " +
//                "inner join tb_invoicedetail b on ih.id=b.cld_clr_id " +
//                "INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id " +
//                "inner join tb_cus_map_detail c ON c.prd_id = a.prd_id " +
//                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id ="+cusId+
//                " inner join tb_Customer e on e.Customer_id="+cusId+
//                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and e.customer_id = f.rcs_cus_ID " +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=b.cld_itm_id and" +
//                " tmphigher.pru_uom_id=b.h_uom_id " +
//                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
//                "  tmplower on  tmplower.rop_prd_id=b.cld_itm_id and" +
//                " tmplower.pru_uom_id=b.l_uom_id" +
//                " inner  JOIN tb_Stock g ON g.itm_id=b.cld_itm_id where a.EnableSalesHold='N' and  ih.void_flag=0 and b.trans_type='SL' and ih.id = "+salId+" and quantity>0 group by b.cld_itm_id) AS X " +
//                "order by CAST(ifnull(X.sort_id,0) as INT)";
        String selectQuery = "SELECT A.* FROM(" +
                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                " ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) " +
                " as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,0 as vat_percent,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
                " e.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,c.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM   tb_invoiceheader ih " +
                " inner join tb_invoicedetail b on ih.id=b.cld_clr_id " +
                " INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id" +
                " inner join tb_cus_map_detail c ON c.prd_id = a.prd_id" +
                " inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id ="+cusId+
                " inner join tb_Customer e on e.Customer_id="+cusId+
                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and e.customer_id = f.rcs_cus_ID " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  " +
                " tmphigher.rop_prd_id=b.cld_itm_id and tmphigher.pru_uom_id=b.h_uom_id  " +
                " inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM)   " +
                " tmplower on  tmplower.rop_prd_id=b.cld_itm_id and tmplower.pru_uom_id=b.l_uom_id " +
                " inner  JOIN tb_Stock g ON g.itm_id=b.cld_itm_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "where c.IsMustSellItem='Y' AND a.EnableSalesHold='N' and  ih.void_flag=0 and b.trans_type='SL' and ih.id ="+salId+"  and " +
                " quantity>0 "+ query +" group by b.cld_itm_id" +
                " UNION\n" +
                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id, ifnull(ot.h_uom_price,0.00) as" +
                " prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc, ifnull(ot.l_uom_upc,0) as l_uom_upc," +
                " b.pmd_VATPerc,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                " a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id" +
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                "WHERE b.IsMustSellItem='Y' AND a.EnableSalesHold='N' and c.cus_id = "+cusId + query +" and  a.prd_id "+
                " not in(select cld_itm_id from tb_invoicedetail where cld_clr_id ="+salId+") and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
//                SalesDetailDataModel data = new  SalesDetailDataModel();
//
//                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
//                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
//                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
//                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
//                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
//                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
//                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
//                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
//                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
//
//                //data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
//                //data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
//                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
//                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
//                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
//                model.add(data);
//
//                cursor.moveToNext();
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                // data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                // data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<RecentSalesHomeModel> getFilteredRecentSalesItems(String Query) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b INNER JOIN tb_Route_Items c ON a.sld_itm_id=b.prd_id=c.prd_id WHERE " + Query;
        String selectQuery = "SELECT a.sld_itm_ID,a.sal_cus_ID,a.sld_CaseQty,a.sld_PieceQty,b.pld_CasePrice,b.pld_PiecePrice,b.pld_vatPerc,ifnull(c.quantity,0) as quantity,d.prd_name,d.prd_upc,e.rcs_IsVAT FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID left  JOIN tb_Stock c ON c.itm_id=a.sld_itm_ID inner join tb_Route_Items d on d.prd_id=a.sld_itm_ID inner join  tb_Customer e on e.Customer_id=a.sal_cus_ID  WHERE " + Query + "group by sld_itm_ID";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(SLD_ITM_ID)));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex(SAL_CUS_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(SLD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(SLD_PIECEQTY)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pld_CasePrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("pld_PiecePrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pld_vatPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SalesDetailDataModel> getRecentSalesDataNew(String salId, String cusId,int count,String query,String payType,String query2,String query3){

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";

//        String firstQuery = "CREATE TABLE TEMPSpecialPrice AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE TABLE FinalItemPrice AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPrice B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

//        String selectQuery = "select *,quantity/h_uom_upc as h_van_stock,quantity % h_uom_upc as l_van_stock from (SELECT A.* FROM( SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) \n" +
//                "as h_uom_qty, ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,\n" +
//                " ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc)  \n" +
//                " as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,ifnull(quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,\n" +
//                " e.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,c.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM   tb_invoiceheader ih \n" +
//                " inner join tb_invoicedetail b on ih.id=b.cld_clr_id  INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id\n" +
//                " inner join tb_cus_map_detail c ON c.prd_id = a.prd_id inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id =683 \n" +
//                " inner join tb_Customer e on e.Customer_id="+cusId+
//                " left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and e.customer_id = f.rcs_cus_ID  \n" +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  \n" +
//                " \n" +
//                " inner  JOIN tb_Stock g ON g.itm_id=b.cld_itm_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p inner join tb_Promo_Qualification pq on \n" +
//                " pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
//                "\n" +
//                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid',pru_uom_id as h_pru_uom_id\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid',pru_uom_id as l_pru_uom_id,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " \n" +
//                " where a.EnableSalesHold='N' and  ih.void_flag=0 and \n" +
//                " b.trans_type='SL' and ih.id ="+salId+"  and  quantity>0 "+ query +query2+" group by b.cld_itm_id \n" +
//                " UNION\n" +
//                " SELECT a.prd_image,a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, \n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty, RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name, b.pmd_VATPerc,ifnull(quantity,0) as quantity,\n" +
//                "\t\t\t\t   a.prd_name,a.prd_NameArabic,a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on d.Customer_id=c.cus_id   \n" +
//                "\t\t\t\t   left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id inner  JOIN tb_Stock g ON g.itm_id=b.prd_id   \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id\n" +
//                "\t\t\t\t   \n" +
//                "\t\t\t\t   \t\t\t\t   \n" +
//                "  left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,\n" +
//                " \n" +
//                " pru_price as h_pru_price\n" +
//                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc \n" +
//                " as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \tgroup BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                "\t\t\t\t   WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId + query +query3+" and  a.prd_id  \n" +
//                "\t\t\t\t   not in(select cld_itm_id from tb_invoicedetail where cld_clr_id ="+salId+") and quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT)\n" +
//                "\t\t\t\t   LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

        String selectQuery =
                "SELECT *, quantity/h_uom_upc as h_van_stock, quantity % h_uom_upc as l_van_stock, " +
                        "       CASE WHEN FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "FROM (" +
                        "  SELECT A.* " +
                        "  FROM (" +
                        "    SELECT a.prd_image, a.prd_id, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, " + cusId + " as cus_id, " +
                        "           ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty, ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty, " +
                        "           ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id, ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id, " +
                        "           ifnull(ot.h_uom_price,b.case_price) as prd_case_price, ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price, " +
                        "           ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc, ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc, " +
                        "           RT1.h_uom_name as h_uom_name, RT2.l_uom_name as l_uom_name, 0 as vat_percent, ifnull(quantity,0) as quantity, " +
                        "           a.prd_name, a.prd_NameArabic, a.prd_code, e.rcs_IsVAT as rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, -1 as sort_id, " +
                        "           c.IsMustSellItem, ifnull(promotion,'0') as Ispromotion, a.weighing_item, FREQ.prd_ID " +
                        "    FROM tb_invoiceheader ih " +
                        "    INNER JOIN tb_invoicedetail b ON ih.id=b.cld_clr_id " +
                        "    INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id " +
                        "    INNER JOIN tb_cus_map_detail c ON c.prd_id = a.prd_id " +
                        "    INNER JOIN tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id AND d.cus_id = " + cusId + " " +
                        "    INNER JOIN tb_Customer e ON e.Customer_id=" + cusId + " " +
                        "    LEFT JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                        "    INNER JOIN tb_Stock g ON g.itm_id=b.cld_itm_id " +
                        "    LEFT JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "               INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM " +
                        "           ON PRM.promotion=a.prd_id " +
                        "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=e.Customer_id " +
                        "    LEFT OUTER JOIN (SELECT MIN(CAST(IU.id AS INTEGER)) as hid, pru_uom_id as h_pru_uom_id, u.uom_name as h_uom_name, rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT1 " +
                        "           ON RT1.rop_prd_id= a.prd_id " +
                        "    LEFT OUTER JOIN (SELECT MAX(CAST(IU.id AS INTEGER)) as lid, pru_uom_id as l_pru_uom_id, u.uom_name as l_uom_name, rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT2 " +
                        "           ON RT2.rop_prd_id= a.prd_id " +
                        "    WHERE a.EnableSalesHold='N' AND ih.void_flag=0 AND b.trans_type='SL' AND ih.id=" + salId + " AND quantity>0 " + query + query2 +
                        "    GROUP BY b.cld_itm_id " +
                        "    UNION " +
                        "    SELECT a.prd_image, a.prd_id, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, c.cus_id, " +
                        "           ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty, RT1.h_pru_uom_id as h_uom_id, " +
                        "           RT2.l_pru_uom_id as l_uom_id, " +
                        "           (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = h_pru_uom_id) as prd_case_price, " +
                        "           (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = l_pru_uom_id) as prd_piece_price, " +
                        "           RT1.h_pru_upc as h_uom_upc, RT2.l_pru_upc as l_uom_upc, RT1.h_uom_name as h_uom_name, RT2.l_uom_name as l_uom_name, " +
                        "           b.pmd_VATPerc, ifnull(quantity,0) as quantity, a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat as rcs_IsVAT, " +
                        "           a.prd_cat_id, a.prd_sct_id, a.sort_id, b.IsMustSellItem, ifnull(promotion,'0') as Ispromotion, a.weighing_item, FREQ.prd_ID " +
                        "    FROM tb_Route_Items a " +
                        "    INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "    INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id " +
                        "    LEFT JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                        "    INNER JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                        "    LEFT JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "               INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM " +
                        "           ON PRM.promotion=a.prd_id " +
                        "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
                        "    LEFT OUTER JOIN (SELECT MIN(CAST(IU.id AS INTEGER)) as hid, pru_upc as h_pru_upc, pru_uom_id as h_pru_uom_id, " +
                        "                     pru_price as h_pru_price, u.uom_name as h_uom_name, rop_prd_id FROM tb_Route_Items_Sel_UOM IU " +
                        "                     INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "    LEFT OUTER JOIN (SELECT MAX(CAST(IU.id AS INTEGER)) as lid, pru_upc as l_pru_upc, pru_uom_id as l_pru_uom_id, " +
                        "                     pru_price as l_pru_price, u.uom_name as l_uom_name, rop_prd_id FROM tb_Route_Items_Sel_UOM IU " +
                        "                     INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "    WHERE a.EnableSalesHold='N' AND c.cus_id=" + cusId + query + query3 + " AND a.prd_id NOT IN (SELECT cld_itm_id FROM tb_invoicedetail WHERE cld_clr_id=" + salId + ") " +
                        "          AND quantity>0 )A order by CAST(ifnull(A.sort_id,0) as INT)\n" +
                        " \t\t\t\t   LIMIT 300 OFFSET ("+count+" - 1) * 300)B";

//                        "  ) A " +
//                        ") B " +
//                        "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(B.sort_id,0) AS INT) " +
//                        "LIMIT 300 OFFSET (" + count + " - 1) * 300";


//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";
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
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setTransactionType("SL");
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                // data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                // data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setStockqty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought"))); // 🔹 new field
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }

        db.close();
        return model;
    }

    public static int getRecentSalesDataNewCount(String salId, String cusId,int count,String query,String payType,String query2,String query3){

        int totalCount=0;
        SQLiteDatabase db = open();
        Cursor cursor = null;

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";
//        String firstQuery = "CREATE TABLE TEMPSpecialPriceCount AS\n" +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id \n" +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price";
        String firstQuery =
                "CREATE TABLE TEMPSpecialPrice AS " +
                        "WITH RankedPrices AS ( " +
                        "    SELECT " +
                        "        ci.prd_id, " +
                        "        ci.pld_uom_ID, " +
                        "        h.prh_paymode, " +
                        "        ci.pld_returnprice, " +
                        "        ci.pld_price, " +
                        "        h.StartDate_new, " +
                        "        h.prh_id, " +
                        "        ROW_NUMBER() OVER ( " +
                        "            PARTITION BY ci.prd_id, ci.pld_uom_ID " +
                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "        ) AS rn " +
                        "    FROM tb_cus_secial_price_header h " +
                        "    INNER JOIN tb_cus_special_price_detail ci " +
                        "        ON ci.crp_prh_id = h.prh_id " +
                        "    WHERE h.rcs_cus_id = " + cusId + " " +
                        "      AND h.prh_paymode = '" + payType + "' " +
                        ") " +
                        "SELECT " +
                        "    prd_id, " +
                        "    pld_uom_ID, " +
                        "    prh_paymode, " +
                        "    pld_returnprice, " +
                        "    pld_price, " +
                        "    StartDate_new,prh_id " +
                        "FROM RankedPrices " +
                        "WHERE rn = 1";


        String secondQuery = "CREATE TABLE FinalItemPriceCount AS\n" +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   \n" +
                "from\n" +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price\n" +
                " \n" +
                " from\n" +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM \n" +
                " ) A \n" +
                " left outer join TEMPSpecialPriceCount B\n" +
                " ON B.prd_id=A.rop_prd_id \n" +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM \n" +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id \t\t\n" +
                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

        String selectQuery =
                "SELECT COUNT(*) AS total_count FROM (" +
                        "SELECT *, quantity/h_uom_upc AS h_van_stock, quantity % h_uom_upc AS l_van_stock, " +
                        "       CASE WHEN FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "FROM (" +
                        "  SELECT A.* " +
                        "  FROM (" +
                        "    SELECT a.prd_image, a.prd_id, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, " + cusId + " as cus_id, " +
                        "           ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty, ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty, " +
                        "           ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id, ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id, " +
                        "           ifnull(ot.h_uom_price,b.case_price) as prd_case_price, ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price, " +
                        "           ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc, ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc, " +
                        "           RT1.h_uom_name as h_uom_name, RT2.l_uom_name as l_uom_name, 0 as vat_percent, ifnull(quantity,0) as quantity, " +
                        "           a.prd_name, a.prd_NameArabic, a.prd_code, e.rcs_IsVAT as rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, -1 as sort_id, " +
                        "           c.IsMustSellItem, ifnull(promotion,'0') as Ispromotion, a.weighing_item, FREQ.prd_ID " +
                        "    FROM tb_invoiceheader ih " +
                        "    INNER JOIN tb_invoicedetail b ON ih.id=b.cld_clr_id " +
                        "    INNER JOIN tb_Route_Items a ON a.prd_id = b.cld_itm_id " +
                        "    INNER JOIN tb_cus_map_detail c ON c.prd_id = a.prd_id " +
                        "    INNER JOIN tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id AND d.cus_id = " + cusId + " " +
                        "    INNER JOIN tb_Customer e ON e.Customer_id=" + cusId + " " +
                        "    LEFT JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                        "    INNER JOIN tb_Stock g ON g.itm_id=b.cld_itm_id " +
                        "    LEFT JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "               INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM " +
                        "           ON PRM.promotion=a.prd_id " +
                        "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=e.Customer_id " +
                        "    LEFT OUTER JOIN (SELECT MIN(CAST(IU.id AS INTEGER)) as hid, pru_uom_id as h_pru_uom_id, u.uom_name as h_uom_name, rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT1 " +
                        "           ON RT1.rop_prd_id= a.prd_id " +
                        "    LEFT OUTER JOIN (SELECT MAX(CAST(IU.id AS INTEGER)) as lid, pru_uom_id as l_pru_uom_id, u.uom_name as l_uom_name, rop_prd_id " +
                        "                     FROM tb_Route_Items_Sel_UOM IU INNER JOIN tb_ItemUOM u ON u.uom_id=IU.pru_uom_id GROUP BY rop_prd_id) RT2 " +
                        "           ON RT2.rop_prd_id= a.prd_id " +
                        "    WHERE a.EnableSalesHold='N' AND ih.void_flag=0 AND b.trans_type='SL' AND ih.id=" + salId + " AND quantity>0 " + query + query2 +
                        "    GROUP BY b.cld_itm_id " +
                        "    UNION " +
                        "    SELECT a.prd_image, a.prd_id, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, c.cus_id, " +
                        "           ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty, RT1.h_pru_uom_id as h_uom_id, " +
                        "           RT2.l_pru_uom_id as l_uom_id, " +
                        "           (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = h_pru_uom_id) as prd_case_price, " +
                        "           (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = l_pru_uom_id) as prd_piece_price, " +
                        "           RT1.h_pru_upc as h_uom_upc, RT2.l_pru_upc as l_uom_upc, RT1.h_uom_name as h_uom_name, RT2.l_uom_name as l_uom_name, " +
                        "           b.pmd_VATPerc, ifnull(quantity,0) as quantity, a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat as rcs_IsVAT, " +
                        "           a.prd_cat_id, a.prd_sct_id, a.sort_id, b.IsMustSellItem, ifnull(promotion,'0') as Ispromotion, a.weighing_item, FREQ.prd_ID " +
                        "    FROM tb_Route_Items a " +
                        "    INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "    INNER JOIN tb_Customer d ON d.Customer_id=c.cus_id " +
                        "    LEFT JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                        "    INNER JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                        "    LEFT JOIN (SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion FROM tb_promotion p " +
                        "               INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id=p.prm_qlh_id WHERE p.rcp_cus_id=" + cusId + ") PRM " +
                        "           ON PRM.promotion=a.prd_id " +
                        "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
                        "    LEFT OUTER JOIN (SELECT MIN(CAST(IU.id AS INTEGER)) as hid, pru_upc as h_pru_upc, pru_uom_id as h_pru_uom_id, " +
                        "                     pru_price as h_pru_price, u.uom_name as h_uom_name, rop_prd_id FROM tb_Route_Items_Sel_UOM IU " +
                        "                     INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT1 ON RT1.rop_prd_id=a.prd_id " +
                        "    LEFT OUTER JOIN (SELECT MAX(CAST(IU.id AS INTEGER)) as lid, pru_upc as l_pru_upc, pru_uom_id as l_pru_uom_id, " +
                        "                     pru_price as l_pru_price, u.uom_name as l_uom_name, rop_prd_id FROM tb_Route_Items_Sel_UOM IU " +
                        "                     INNER JOIN tb_ItemUOM u ON u.uom_id=iu.pru_uom_id GROUP BY rop_prd_id) RT2 ON RT2.rop_prd_id=a.prd_id " +
                        "    WHERE a.EnableSalesHold='N' AND c.cus_id=" + cusId + query + query3 + " AND a.prd_id NOT IN (SELECT cld_itm_id FROM tb_invoicedetail WHERE cld_clr_id=" + salId + ") " +
                        "          AND quantity>0 )A ORDER BY CAST(ifnull(A.sort_id,0) AS INT)" +
                        ")B" +
                        ") total_result";

//                        "  ) A " +
//                        ") B " +
//                        "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(B.sort_id,0) AS INT) " +
//                        "LIMIT 300 OFFSET (" + count + " - 1) * 300";


//        String dropQuery1 = "drop table TEMPSpecialPriceCount";
//        String dropQuery2 = "drop table FinalItemPriceCount";
        // Open database for Read / Write


        db.beginTransaction();
        try {
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            // Get total count first
            Cursor countCursor = db.rawQuery(selectQuery, null);
            if (countCursor.moveToFirst()) {
                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));
            }
                db.setTransactionSuccessful();

        }
        catch (Exception e){
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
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
        return totalCount;
    }

}
