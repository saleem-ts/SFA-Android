package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class RecentOrdersTableAdapter {
    private static final String TAG = "RecentOrdersAdapter";

    //Table Name
    private static final String TABLE_RECENT_ORDERS = "tb_recent_orders";

    //Columns
    private static final String ID = "id";
    private static final String ORD_NUMBER = "ord_number";
    private static final String ORDERID = "orderId";
    private static final String ODD_ITM_ID = "odd_itm_id";
    private static final String ODD_CASEQTY = "odd_caseQty";
    private static final String ODD_PIECEQTY = "odd_pieceQty";
    private static final String ODD_H_UOM_ID = "odd_h_uom_id";
    private static final String ODD_L_UOM_ID = "odd_l_uom_id";
    private static final String ORD_CUS_ID = "ord_cus_id";
    private static final String ORD_DATE = "ord_date";
    private static final String ORD_TIME = "ord_time";
    private static final String DATE = "date";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_SUB_CATEGORY_TABLE = "CREATE TABLE " + TABLE_RECENT_ORDERS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ORD_NUMBER + " TEXT,"
            + ORDERID + " TEXT,"
            + ODD_ITM_ID + " TEXT,"
            + ODD_CASEQTY + " TEXT,"
            + ODD_PIECEQTY + " TEXT,"
            + ODD_H_UOM_ID + " TEXT,"
            + ODD_L_UOM_ID + " TEXT,"
            + ORD_CUS_ID + " TEXT,"
            + ORD_DATE + " TEXT,"
            + ORD_TIME + " TEXT,"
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

        db.execSQL(CREATE_SUB_CATEGORY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECENT_ORDERS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RECENT_ORDERS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RECENT_ORDERS);
    }

    public static void insertRecentOrderData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_ORDERS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(ORD_NUMBER, strings[0]);
                values.put(ORDERID, strings[1]);
                values.put(ODD_ITM_ID, strings[2]);
                values.put(ODD_CASEQTY, strings[3]);
                values.put(ODD_H_UOM_ID, strings[4]);
                values.put(ODD_PIECEQTY, strings[5]);
                values.put(ODD_L_UOM_ID, strings[6]);
                values.put(ORD_CUS_ID, strings[7]);
                values.put(ORD_DATE, strings[8]);
                values.put(ORD_TIME, strings[9]);
                values.put(DATE, strings[10]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_ORDERS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<RecentOrderHomeModel> getAllRecentHeaderData() {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_RECENT_ORDERS + " WHERE " + ORD_CUS_ID + " = ? GROUP BY " + ORDERID ;

        String selectQuery = "SELECT id,orderId,ord_cus_id,'PV' as typee,ord_date,ord_time,date from tb_recent_orders where ord_cus_id GROUP BY orderId " +
                "union "+
                "select nh.id,nh.clr_collection_number as orderId,nh.cus_id as ord_cus_id,'CR' as typee,nh.collection_date as ord_date,nh.collection_time as ord_time,nh.created_date as date from tb_New_Collection_Header nh inner join tb_New_Collection_Req_Details nd " +
                "on nh.id=nd.cld_clr_id  GROUP BY nh.id order by date desc";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new RecentOrderHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(ORD_CUS_ID)));
                data.setOrderId(cursor.getString(cursor.getColumnIndex(ORDERID)));
                data.setOrderDate(cursor.getString(cursor.getColumnIndex(ORD_DATE)));
                data.setOrderTime(cursor.getString(cursor.getColumnIndex(ORD_TIME)));
               data.setTypee(cursor.getString(cursor.getColumnIndex("typee")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<RecentOrderHomeModel> getAllRecentHeaderDataNew(String cusID) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_RECENT_ORDERS + " WHERE " + ORD_CUS_ID + " = ? GROUP BY " + ORDERID ;

//        String selectQuery = "SELECT id,ord_number,orderId,ord_cus_id,'PV' as typee,ord_date,ord_time,date from tb_recent_orders where ord_cus_id='"+cusID+"' GROUP BY orderId " +
//                "union "+
//                "select nh.id,nh.clr_collection_number as ord_number,nh.clr_collection_number as orderId,nh.cus_id as ord_cus_id,'CR' as typee,nh.collection_date as ord_date,nh.collection_time as ord_time,nh.created_date as date from tb_New_Collection_Header nh inner join tb_New_Collection_Req_Details nd " +
//                "on nh.id=nd.cld_clr_id where nh.cus_id='"+cusID+"'  GROUP BY nh.id order by date desc";

        String selectQuery = "SELECT id,ord_number,orderId,ord_cus_id,typee,ord_date,ord_time,MAX(date) as date FROM (" +
                "SELECT id,ord_number,orderId,ord_cus_id,'PV' as typee,ord_date,ord_time,date from tb_recent_orders where ord_cus_id='"+cusID+"' GROUP BY orderId " +
                "union "+
                "select nh.id,nh.clr_collection_number as ord_number,nh.clr_collection_number as orderId,nh.cus_id as ord_cus_id,'CR' as typee,nh.collection_date as ord_date,nh.collection_time as ord_time,nh.created_date as date from tb_New_Collection_Header nh inner join tb_New_Collection_Req_Details nd " +
                "on nh.id=nd.cld_clr_id where nh.cus_id='"+cusID+"'  GROUP BY nh.id" +
                ") GROUP BY orderId order by date desc";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new RecentOrderHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setCusID(cursor.getString(cursor.getColumnIndex(ORD_CUS_ID)));
                data.setOrderNumber(cursor.getString(cursor.getColumnIndex(ORD_NUMBER)));
                data.setOrderId(cursor.getString(cursor.getColumnIndex(ORDERID)));
                data.setOrderDate(cursor.getString(cursor.getColumnIndex(ORD_DATE)));
                data.setOrderTime(cursor.getString(cursor.getColumnIndex(ORD_TIME)));
                data.setTypee(cursor.getString(cursor.getColumnIndex("typee")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentOrderHomeModel> getRecentOrderItems(String orderId,String payType) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
        String selectQuery = "SELECT c.IsMustSellItem,a.odd_caseQty,a.odd_pieceQty,a.odd_h_uom_id,a.odd_l_uom_id ,a.odd_itm_id,a.ord_cus_id,b.prd_name,b.prd_cat_id,b.prd_sct_id,b.prd_NameArabic,b.prd_Image,b.prd_item_long_desc FROM tb_recent_orders a " +
                "inner join tb_Route_Items b ON  b.prd_id = a.odd_itm_id " +
                "inner join tb_cus_map_detail c ON  c.prd_id = a.odd_itm_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = a.ord_cus_id " +
                "inner join tb_Customer e on e.Customer_id=a.ord_cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.odd_itm_id and e.customer_id = f.rcs_cus_ID " +
                "WHERE b.EnableOrderHold='N' and a.orderId = '"+orderId+"'  order by CAST(ifnull(b.sort_id,0) as INT)" ;
//and f.payment_type = '"+payType+"'
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(ODD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                //data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(ODD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                data.sethUomId(cursor.getString(cursor.getColumnIndex(ODD_H_UOM_ID)));
                data.setlUomId(cursor.getString(cursor.getColumnIndex(ODD_L_UOM_ID)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(".IsMustSellItem")));
//                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<RecentOrderHomeModel> getRecentOrderItemsFilter(String orderNo,int count,String query,String cusId) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
//        String selectQuery = "select A.* FROM (" +
//                "SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty," +
//                "ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id," +
//                "ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
//                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name," +
//                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
//                "-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_recent_orders b " +
//                "inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id " +
//                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
//                "inner join tb_Customer d on d.Customer_id="+cusId+
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
//                " WHERE b.ord_number='"+orderNo+"'"+query+
//                " union " +
//                "SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as " +
//                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price," +
//                "ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc," +
//                " 0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
//                " a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders where ord_number='"+orderNo+"' ))A " +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        String selectQuery = "select  A.* FROM (" +
                "SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name," +
                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                "-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_recent_orders b " +
                "inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE b.ord_number='"+orderNo+"'"+query+
                " union " +
                "SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as " +
                "l_uom_qty," +
                "ifnull(ot.h_uom_id,\n" +
                "                          (\n" +
                "                       SELECT pru_uom_id\n" +
                "                     FROM tb_Route_Items_Sel_UOM \n" +
                "                      WHERE rop_prd_id = a.prd_id \n" +
                "                      ORDER BY pru_upc DESC \n" +
                "                      LIMIT 1 \n" +
                "                   )) as h_uom_id,\n" +
                "\t\t\t\t   ifnull(ot.l_uom_id,\n" +
                "                          (\n" +
                "                       SELECT pru_uom_id " +
                "                     FROM tb_Route_Items_Sel_UOM " +
                "                      WHERE rop_prd_id = a.prd_id " +
                " AND pru_uom_id NOT IN " +
                " (SELECT pru_uom_id " +
                " FROM tb_Route_Items_Sel_UOM " +
                " WHERE rop_prd_id = a.prd_id " +
                " ORDER BY pru_upc DESC "+
                " LIMIT 1) " +
                "                      ORDER BY pru_upc ASC\n" +
                "                      LIMIT 1 \n" +
                "                   )) as l_uom_id,"+
                "ifnull(ot.h_uom_price,0.00) as prd_case_price," +
                "ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc," +
                " 0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                " a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders where ord_number='"+orderNo+"' ))A " +
                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.sethUomId(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setlUomId(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdcode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_DescArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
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
    public static ArrayList<RecentOrderHomeModel> getRecentOrderItemsFilter_must_sell(String orderNo,int count,String query,String cusId) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
        String selectQuery = "select A.* FROM (" +
                "SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name," +
                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                "-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_recent_orders b " +
                "inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE cm.IsMustSellItem='Y' and b.ord_number='"+orderNo+"'"+query+
                " union " +
                "SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as " +
                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price," +
                "ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc," +
                " 0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                " a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE  b.IsMustSellItem='Y' and a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders where ord_number='"+orderNo+"' ))A " +
                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.sethUomId(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setlUomId(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdcode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_DescArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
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

    public static ArrayList<RecentOrderHomeModel> getRecentOrderItemsTemp(String orderNo,String cusId) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
        String selectQuery = "SELECT cm.IsMustSellItem,a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,ifnull(h_price,0.00)) as prd_case_price,ifnull(ot.l_uom_price,ifnull(l_price,0.00)) as prd_piece_price,ifnull(ot.h_uom_upc,ifnull(h_pru_upc,0)) as h_uom_upc," +
                "ifnull(ot.l_uom_upc,ifnull(l_pru_upc,0)) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_IsVAT as " +
                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_recent_orders b inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  AND c.Cus_id="+cusId+
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=b.odd_itm_id and" +
                " tmphigher.pru_uom_id=b.odd_h_uom_id " +
                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
                "  tmplower on  tmplower.rop_prd_id=b.odd_itm_id and " +
                " tmplower.pru_uom_id=b.odd_l_uom_id " +
                " where b.ord_number='"+orderNo+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.sethUomId(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setlUomId(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdcode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                //data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));



                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<RecentOrderHomeModel> getFilteredRecentItems(String Query) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_DETAILS + " WHERE " + Query;
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Customer_Items b INNER JOIN tb_Route_Items c ON a.odd_itm_id=b.prd_id=c.prd_id WHERE " + Query;
        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Customer_Items b ON b.prd_id = a.odd_itm_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + Query  + "GROUP BY a.odd_itm_id" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(ODD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pld_CasePrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("pld_PiecePrice")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(ODD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
//                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int IsItemExits(String itmId) {

        int isExits = 0;


       // String selectQuery = "SELECT * FROM " + TABLE_RECENT_ORDERS + " WHERE " + ORD_CUS_ID + " = ?";
        String selectQuery = "SELECT id,orderId,ord_cus_id,'PV' as typee,ord_date,ord_time,date from tb_recent_orders where ord_cus_id='"+itmId+"' GROUP BY orderId " +
                "union "+
                "select nh.id,nh.clr_collection_number as orderId,nh.cus_id as ord_cus_id,'CR' as typee,nh.collection_date as ord_date,nh.collection_time as ord_time,nh.created_date as date from tb_New_Collection_Header nh inner join tb_New_Collection_Req_Details nd " +
                "on nh.id=nd.cld_clr_id where nh.cus_id='"+itmId+"'  GROUP BY nh.id order by date desc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ORD_CUS_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static ArrayList<RecentOrderHomeModel> getRecentOrderItemsNew(String orderNo,int count,String query,String cusId,String payType,String query1, String query2, String query3) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder";
        // Select All Query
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
                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";

//        String selectQuery = "select  A.* FROM (SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
//                "ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty,ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,a.weighing_item as weighing_item,,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,\n" +
//                "ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id,\n" +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                "RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,\n" +
//                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_recent_orders b\n" +
//                " inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id inner join tb_Customer d on d.Customer_id="+cusId+" \n" +
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                " \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " \n" +
//                " WHERE b.ord_number='"+orderNo+"'"+query+query1+
//                " union\n" +
//                " SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
//                "  a.weighing_item as weighing_item, RT1.h_pru_uom_id as h_uom_id, \n" +
//                "                   RT2.l_pru_uom_id as l_uom_id,\n" +
//                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc, 0 as quantity,a.prd_name,\n" +
//                "\t\t\t\t   a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,\n" +
//                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
//                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=c.cus_id  \n" +
//                "\t\t\t\t   left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
//                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                "\t\t\t\t   \n" +
//                "\t\t\t\t   left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " \n" +
//                "\t\t\t\t   WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders\n" +
//                "\t\t\t\t   where ord_number='"+orderNo+"' ))A  order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";

        String selectQuery = "select  A.* FROM (SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
                "ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty,ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,\n" +
                "ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id,\n" +
                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
                "RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,\n" +
                "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "FROM tb_recent_orders b\n" +
                " inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  \n" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id inner join tb_Customer d on d.Customer_id="+cusId+" \n" +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                " \n" +
                "  left join tb_Frequently_Bought_Items_Order FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +

                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                " \n" +
                " WHERE b.ord_number='"+orderNo+"'"+query+query1+query3+
                " union\n" +
                " SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
                "  a.weighing_item as weighing_item, RT1.h_pru_uom_id as h_uom_id, \n" +
                "                   RT2.l_pru_uom_id as l_uom_id,\n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
                "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc, 0 as quantity,a.prd_name,\n" +
                "\t\t\t\t   a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,\n" +
                "\t\t\t\t   ifnull(promotion,'0') as Ispromotion, " +
                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=c.cus_id  \n" +
                "\t\t\t\t   left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
                "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                "\t\t\t\t   \n" +
                "  left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
                "\t\t\t\t   left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                " \n" +
                "\t\t\t\t   WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders\n" +
                "\t\t\t\t   where ord_number='"+orderNo+"' ))A  order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";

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
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.sethUomId(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setlUomId(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdcode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItm_DescArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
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

    public static int getRecentOrderItemsNewCount(String orderNo,int count,String query,String cusId,String payType,String query1, String query2, String query3) {
        int totalCount = 0;
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
        db.execSQL("DROP TABLE IF EXISTS FinalItemPriceOrder1");
        db.execSQL("DROP TABLE IF EXISTS TEMPSpecialPriceOrder1");
        // Select All Query
        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder1 AS " +
                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
                "WHERE h.rcs_cus_id = "+cusId+
                " AND prh_paymode = '"+payType+"' "+
                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";

        db.execSQL(firstQuery);
        String secondQuery = "CREATE TABLE FinalItemPriceOrder1 AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder1 B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc";

        db.execSQL(secondQuery);



        String countQuery =
                "SELECT COUNT(*) AS total_count FROM ( " +
                        " select  A.* FROM (SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
                        "ifnull(ot.h_uom_qty,b.odd_caseQty) as h_uom_qty,ifnull(ot.l_uom_qty,b.odd_pieceQty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.odd_h_uom_id) as h_uom_id,\n" +
                        "ifnull(ot.l_uom_id,b.odd_l_uom_id) as l_uom_id,\n" +
                        "(select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                        "(select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
                        "RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,\n" +
                        "d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "FROM tb_recent_orders b\n" +
                        " inner join tb_Route_Items a ON  a.prd_id = b.odd_itm_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  \n" +
                        " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id inner join tb_Customer d on d.Customer_id="+cusId+" \n" +
                        " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
                        " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                        " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                        " \n" +
                        "  left join tb_Frequently_Bought_Items_Order FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +

                        " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                        " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                        " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                        " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                        " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                        " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                        " \n" +
                        " WHERE b.ord_number='"+orderNo+"'"+query+query1+query3+
                        " union\n" +
                        " SELECT  a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
                        " ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
                        "  a.weighing_item as weighing_item, RT1.h_pru_uom_id as h_uom_id, \n" +
                        "                   RT2.l_pru_uom_id as l_uom_id,\n" +
                        "\t\t\t\t   (select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                        "\t\t\t\t   (select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
                        "\t\t\t\t   RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc, 0 as quantity,a.prd_name,\n" +
                        "\t\t\t\t   a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,\n" +
                        "\t\t\t\t   ifnull(promotion,'0') as Ispromotion, " +
                        "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                        "FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                        "\t\t\t\t   inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=c.cus_id  \n" +
                        "\t\t\t\t   left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id \n" +
                        "\t\t\t\t   left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                        "\t\t\t\t   inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                        "\t\t\t\t   \n" +
                        "  left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
                        "\t\t\t\t   left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                        " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                        " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                        " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                        " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                        " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                        " \n" +
                        "\t\t\t\t   WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select odd_itm_id from tb_recent_orders\n" +
                        "\t\t\t\t   where ord_number='"+orderNo+"' ))A " +
                        " ) AS total_result";

            cursor = db.rawQuery(countQuery, null);
            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(cursor.getColumnIndexOrThrow("total_count"));
            }

        } catch (Exception e) {
            Log.e("DBError", "Error in getRecentOrderItemsNewCount: " + e.getMessage());
        } finally {
            // 🔹 5️⃣ Always drop temp tables after use to free memory
            try {
                db.execSQL("DROP TABLE IF EXISTS FinalItemPriceOrder1");
                db.execSQL("DROP TABLE IF EXISTS TEMPSpecialPriceOrder1");
            } catch (Exception ignored) {}

            if (cursor != null) cursor.close();
            db.close();
        }

        return totalCount;
    }

}