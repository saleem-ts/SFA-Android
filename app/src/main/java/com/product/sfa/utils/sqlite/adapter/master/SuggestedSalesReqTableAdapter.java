package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import java.util.ArrayList;

public class SuggestedSalesReqTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_ITEMS = "tb_SuggestedSalesReq";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String CUS_ID = "cus_id";
    private static final String H_QTY = "h_qty";
    private static final String L_QTY = "l_qty";
    private static final String H_UOM = "h_uom";
    private static final String L_UOM = "l_uom";
    private static final String TOT_PIECE = "tot_piece";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_CUSTOMER_ITEM_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + H_QTY + " TEXT,"
            + L_QTY + " TEXT,"
            + H_UOM + " TEXT,"
            + L_UOM + " TEXT,"
            + TOT_PIECE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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

        db.execSQL(CREATE_CUSTOMER_ITEM_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_ITEMS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_ITEMS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER_ITEMS);
    }

    public static void deleteSuggestedSalesReqItems() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUSTOMER_ITEMS, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllSuggestSalesReqItems(String[][] response) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //int prdId = IsItemExits(strings[0], db);   //strings[7]
                //if (prdId == 0) {

                values.put(PRD_ID, strings[2]);
                values.put(CUS_ID, strings[7]);
                values.put(TOT_PIECE, strings[1]);

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(getUomForSinglePrd(strings[2]));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(strings[1]));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[0];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[0];


                values.put(H_QTY,String.valueOf(higheruomqty));
                values.put(L_QTY, String.valueOf(hloweruomqty));
                values.put(H_UOM, HigherUOMname);
                values.put(L_UOM, LowerUOMname);

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                } else {
//                    values.put(CUS_ID, strings[1]);
//                    values.put(H_QTY, strings[2]);
//                    values.put(L_QTY, strings[3]);
//                    values.put(H_UOM, strings[4]);
//                    values.put(L_UOM, strings[5]);
//                    values.put(TOT_PIECE, strings[6]);
//                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//                }


                //if (prdId == 0) {
                insertNo = (int)   db.insert(TABLE_CUSTOMER_ITEMS, null, values);

                //} else {
                //    db.update(TABLE_CUSTOMER_ITEMS, values, PRD_ID + " = ?"
                //            , new String[]{strings[0]});
                //}

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static String getHUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = '"+itmID+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getLUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = '"+itmID+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getHUom(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = '"+itmID+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getLUom(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = '"+itmID+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static int IsItemExits(String prdID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + PRD_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static ArrayList<RouteItemDataModel> getSuggestedOrderItemsTemp(String cusId) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
        String selectQuery = "SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom) as l_uom_id," +
                "ifnull(ot.h_uom_price,ifnull(h_price,0.00)) as prd_case_price,ifnull(ot.l_uom_price,ifnull(l_price,0.00)) as prd_piece_price,ifnull(ot.h_uom_upc,ifnull(h_pru_upc,0)) as h_uom_upc," +
                "ifnull(ot.l_uom_upc,ifnull(l_pru_upc,0)) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as " +
                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_SuggestedOrderReq b " +
                " inner join tb_Route_Items a ON  a.prd_id = b.prd_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  AND c.Cus_id="+cusId+
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=b.prd_id and " +
                " tmphigher.pru_uom_id=b.h_uom" +
                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
                "  tmplower on  tmplower.rop_prd_id=b.prd_id and" +
                " tmplower.pru_uom_id=b.l_uom" +
                " where (h_qty>0 || l_qty>0) and d.enable_suggest_or = 'Y' and  a.EnableOrderHold='N'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new  RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                //data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setSortorder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getSuggestedOrderItems_Mustell(int count, String query, String cusId) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id," +
//                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id," +
//                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
//                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat " +
//                "as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_SuggestedSalesReq b " +
//                "inner join tb_Route_Items a ON  a.prd_id = b.prd_id " +
//                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id="+cusId+
//                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id " +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                " WHERE (h_qty>0 || l_qty>0) and  a.EnableSalesHold='N' and c.cus_id = "+cusId+query+
//                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0)" +
//                " as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as " +
//                " prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc as vat_percent, ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic," +
//                " a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id FROM tb_Route_Items a  " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
//                " inner  JOIN tb_Stock g ON g.itm_id=a.prd_id " +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
//                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq))A  " +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id,a.weighing_item," +
                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id," +
                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat " +
                "as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',ifnull(promotion,'0') as Ispromotion FROM tb_SuggestedSalesReq b " +
                "inner join tb_Route_Items a ON  a.prd_id = b.prd_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE ot.IsMustSellItem='Y' AND a.EnableSalesHold='N' and c.cus_id = "+cusId+query+
                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0)" +
                " as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as " +
                " prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc as vat_percent, ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic," +
                " a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
                " inner  JOIN tb_Stock g ON g.itm_id=a.prd_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE b.IsMustSellItem='Y' and  a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq where cus_id = "+cusId+"))A  " +
                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new  RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setSortorder(cursor.getInt(cursor.getColumnIndex("sort_id")));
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

    public static ArrayList<RouteItemDataModel> getSuggestedOrderItems(int count, String query, String cusId) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id," +
//                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id," +
//                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
//                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat " +
//                "as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_SuggestedSalesReq b " +
//                "inner join tb_Route_Items a ON  a.prd_id = b.prd_id " +
//                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id="+cusId+
//                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id " +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                " WHERE (h_qty>0 || l_qty>0) and  a.EnableSalesHold='N' and c.cus_id = "+cusId+query+
//                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0)" +
//                " as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as " +
//                " prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc as vat_percent, ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic," +
//                " a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id FROM tb_Route_Items a  " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
//                " inner  JOIN tb_Stock g ON g.itm_id=a.prd_id " +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
//                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq))A  " +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id,a.weighing_item," +
                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id," +
                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price," +
                "ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,0 as vat_percent,ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic,a.prd_Code,d.rcs_isvat " +
                "as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',ifnull(promotion,'0') as Ispromotion FROM tb_SuggestedSalesReq b " +
                "inner join tb_Route_Items a ON  a.prd_id = b.prd_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
        "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+
                " union SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0)" +
                " as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as " +
                " prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc as vat_percent, ifnull(g.quantity,0) as quantity,a.prd_name,a.prd_NameArabic," +
                " a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id, a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id  " +
                " inner  JOIN tb_Stock g ON g.itm_id=a.prd_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                       " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
        "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq where cus_id = "+cusId+"))A  " +
                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+"- 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new  RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setSortorder(cursor.getInt(cursor.getColumnIndex("sort_id")));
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
    public static ArrayList<RouteItemDataModel> getSuggestedOrderItemsNew(int count, String query, String cusId,String payType,String query2,String query3) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";

//        String newQuery = "CREATE TABLE TEMPSpecialPrice AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h " +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
        String newQuery =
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


        String secondQuery =  "CREATE TABLE FinalItemPrice AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPrice B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

        //        String finalQuery = "select *,quantity/h_uom_upc as h_van_stock,quantity % l_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id,\n" +
//                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id,\n" +
//                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,\n" +
//                " ifnull(g.quantity,0) as quantity,\n" +
//                " a.prd_name,\n" +
//                "a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',\n" +
//                "ifnull(promotion,'0') as Ispromotion FROM tb_SuggestedSalesReq b\n" +
//                " inner join tb_Route_Items a ON  a.prd_id = b.prd_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  inner join tb_Customer d on d.Customer_id="+cusId+
//                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id, pru_price as h_pru_price  ,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc  as \n" +
//                " l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU  \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = "+cusId+query+query2+
//                " union\n" +
//                " SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as  prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,\n" +
//                " b.pmd_VATPerc as vat_percent, \n" +
//                "  ifnull(g.quantity,0) as quantity,\n" +
//                " a.prd_name,a.prd_NameArabic, a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,\n" +
//                " a.prd_sct_id, a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a  \n" +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id   inner  JOIN tb_Stock g ON g.itm_id=a.prd_id\n" +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id, pru_price as h_pru_price  ,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc  as \n" +
//                " l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU  \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = "+cusId+query+query3+" and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq where cus_id = "+cusId+"))A  \n" +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+"- 1) * 300)B";
//        String finalQuery = "select *,ifnull(quantity/h_uom_upc,'0.00') as h_van_stock,ifnull(quantity % h_uom_upc,'0.00') as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_Image,\n" +
//                "a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id,\n" +
//                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id,\n" +
//                "ifnull(ot.l_uom_id,ifnull(b.l_uom,'0')) as l_uom_id,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "ifnull((select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id),'0.00') as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,ifnull(RT2.l_pru_upc,'0') as l_uom_upc,RT1.h_uom_name as h_uom_name,ifnull(RT2.l_uom_name,'0') as l_uom_name,0 as vat_percent,\n" +
//                " ifnull(g.quantity,0) as quantity,\n" +
//                " a.prd_name,\n" +
//                "a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',\n" +
//                "ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_SuggestedSalesReq b\n" +
//                " inner join tb_Route_Items a ON  a.prd_id = b.prd_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  inner join tb_Customer d on d.Customer_id=" + cusId + " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id=" + cusId + ") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                " left outer join (  select IU.id as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id )\n" +
//                " RT1 on RT1.rop_prd_id= a.prd_id  and RT1.h_pru_uom_id= b.h_uom\n" +
//                " \n" +
//                " left outer join (select IU.id  as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,\n" +
//                " pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " ) RT2 on RT2.rop_prd_id= a.prd_id  and RT2.l_pru_uom_id= b.l_uom\n" +
//                " \n" +
//                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = " + cusId + " union\n" +
//                " SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,RT1.h_pru_uom_id as h_uom_id,RT2.l_pru_uom_id as l_uom_id,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as  prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,\n" +
//                " b.pmd_VATPerc as vat_percent, \n" +
//                "  ifnull(g.quantity,0) as quantity,\n" +
//                " a.prd_name,a.prd_NameArabic, a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,\n" +
//                " a.prd_sct_id, a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_Route_Items a  \n" +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id   inner  JOIN tb_Stock g ON g.itm_id=a.prd_id\n" +
//                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id=" + cusId + ") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id, pru_price as h_pru_price  ,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc  as \n" +
//                " l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU  \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = " + cusId + " and a.prd_id  not in(select prd_id from tb_SuggestedSalesReq where cus_id = " + cusId + "))A  \n" +
//                " order by CAST(ifnull(A.sort_id,0) as INT)) B LIMIT 300 OFFSET ((" + count + " - 1)* 300)";

        String finalQuery = " SELECT *, " +
                " IFNULL(quantity / h_uom_upc, '0.00') AS h_van_stock, " +
                " IFNULL(quantity % h_uom_upc, '0.00') AS l_van_stock " +
                " FROM ( " +
                "  SELECT A.* FROM ( " +
                "    SELECT a.prd_id, a.prd_Image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, " +
                "           d.Customer_id AS cus_id, " +
                "           IFNULL(ot.h_uom_qty, IFNULL(b.h_qty, 0)) AS h_uom_qty, " +
                "           IFNULL(ot.l_uom_qty, IFNULL(b.l_qty, 0)) AS l_uom_qty, " +
                "           IFNULL(ot.h_uom_id, IFNULL(b.h_uom, 0)) AS h_uom_id, " +
                "           IFNULL(ot.l_uom_id, IFNULL(b.l_uom, 0)) AS l_uom_id, " +
                "           (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = IFNULL(ot.h_uom_id, IFNULL(b.h_uom, 0))) AS prd_case_price, " +
                "           IFNULL((SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = IFNULL(ot.l_uom_id, IFNULL(b.l_uom, 0))), '0.00') AS prd_piece_price, " +
                "           RT1.h_pru_upc AS h_uom_upc, IFNULL(RT2.l_pru_upc, '0') AS l_uom_upc, " +
                "           RT1.h_uom_name AS h_uom_name, IFNULL(RT2.l_uom_name, '0') AS l_uom_name, " +
                "           0 AS vat_percent, IFNULL(g.quantity, 0) AS quantity, " +
                "           a.prd_name, a.prd_NameArabic, a.prd_Code, d.rcs_isvat AS rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, " +
                "           -1 AS sort_id, IFNULL(ot.IsMustSellItem, 'N') AS 'IsMustSellItem', " +
                "           IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                "           CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "    FROM tb_SuggestedSalesReq b " +
                "    INNER JOIN tb_Route_Items a ON a.prd_id = b.prd_id " +
                "    INNER JOIN tb_cus_map_detail cm ON cm.prd_id = a.prd_id " +
                "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                "    INNER JOIN tb_Customer d ON d.Customer_id = " + cusId + " " +
                "    INNER JOIN tb_Stock g ON g.itm_id = b.prd_id " +
                "    LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                "      FROM tb_promotion p " +
                "      INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                "      WHERE p.rcp_cus_id = " + cusId + " " +
                "    ) PRM ON PRM.promotion = a.prd_id " +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = d.Customer_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT IU.id AS hid, pru_upc AS h_pru_upc, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, " +
                "             u.uom_name AS h_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "    ) RT1 ON RT1.rop_prd_id = a.prd_id AND RT1.h_pru_uom_id = IFNULL(b.h_uom, 0) " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT IU.id AS lid, pru_upc AS l_pru_upc, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "    ) RT2 ON RT2.rop_prd_id = a.prd_id AND RT2.l_pru_uom_id = IFNULL(b.l_uom, 0) " +
                "    WHERE a.EnableSalesHold = 'N' AND quantity > 0 AND c.cus_id = " + cusId + " " + query2 + " " +
                "    UNION " +
                "    SELECT a.prd_id, a.prd_Image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, c.cus_id, " +
                "           IFNULL(ot.h_uom_qty, 0) AS h_uom_qty, IFNULL(ot.l_uom_qty, 0) AS l_uom_qty, " +
                "           RT1.h_pru_uom_id AS h_uom_id, RT2.l_pru_uom_id AS l_uom_id, " +
                "           (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = RT1.h_pru_uom_id) AS prd_case_price, " +
                "           (SELECT pru_price FROM FinalItemPrice X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = RT2.l_pru_uom_id) AS prd_piece_price, " +
                "           RT1.h_pru_upc AS h_uom_upc, RT2.l_pru_upc AS l_uom_upc, RT1.h_uom_name AS h_uom_name, RT2.l_uom_name AS l_uom_name, " +
                "           b.pmd_VATPerc AS vat_percent, IFNULL(g.quantity, 0) AS quantity, " +
                "           a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat AS rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, a.sort_id, " +
                "           b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                "           CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "    FROM tb_Route_Items a " +
                "    INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "    INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                "    INNER JOIN tb_Stock g ON g.itm_id = a.prd_id " +
                "    LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                "      FROM tb_promotion p " +
                "      INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                "      WHERE p.rcp_cus_id = " + cusId + " " +
                "    ) PRM ON PRM.promotion = a.prd_id " +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID = a.prd_id AND FREQ2.cus_ID = d.Customer_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT MIN(CAST(IU.id AS INTEGER)) AS hid, pru_upc AS h_pru_upc, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, u.uom_name AS h_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "      GROUP BY rop_prd_id " +
                "    ) RT1 ON RT1.rop_prd_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT MAX(CAST(IU.id AS INTEGER)) AS lid, pru_upc AS l_pru_upc, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "      GROUP BY rop_prd_id " +
                "    ) RT2 ON RT2.rop_prd_id = a.prd_id " +
                "    WHERE a.EnableSalesHold = 'N' AND quantity > 0 AND c.cus_id = " + cusId + " AND a.prd_id NOT IN (SELECT prd_id FROM tb_SuggestedSalesReq WHERE cus_id = " + cusId + ") " + query3 + " " +
                "  ) A " +
                " order by CAST(ifnull(A.sort_id,0) as INT)) B LIMIT 300 OFFSET ((" + count + " - 1)* 300)";

//                "  ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                ") B " +
//                "LIMIT 300 OFFSET ((" + count + " - 1) * 300)";

        // Open database for Read / Write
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

            db.execSQL(newQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(finalQuery, null);
//            db.execSQL(dropQuery1);
//            db.execSQL(dropQuery2);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

//            db.execSQL(dropQuery1);
//            db.execSQL(dropQuery2);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new  RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                // data.setPrd_code(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setSortorder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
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

    public static int getSuggestedOrderItemsNewCount(int count, String query, String cusId,String payType,String query2,String query3) {

        int totalCount =0;

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceCount";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceCount";

//        String newQuery = "CREATE TABLE TEMPSpecialPriceCount AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h " +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
        String newQuery =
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


        String secondQuery =  "CREATE TABLE FinalItemPriceCount AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceCount B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
               // " group by rop_prd_id,pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

        String finalQuery ="SELECT COUNT(*) AS total_count FROM ("+
                " SELECT *, " +
                " IFNULL(quantity / h_uom_upc, '0.00') AS h_van_stock, " +
                " IFNULL(quantity % h_uom_upc, '0.00') AS l_van_stock " +
                " FROM ( " +
                "  SELECT A.* FROM ( " +
                "    SELECT a.prd_id, a.prd_Image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, " +
                "           d.Customer_id AS cus_id, " +
                "           IFNULL(ot.h_uom_qty, IFNULL(b.h_qty, 0)) AS h_uom_qty, " +
                "           IFNULL(ot.l_uom_qty, IFNULL(b.l_qty, 0)) AS l_uom_qty, " +
                "           IFNULL(ot.h_uom_id, IFNULL(b.h_uom, 0)) AS h_uom_id, " +
                "           IFNULL(ot.l_uom_id, IFNULL(b.l_uom, 0)) AS l_uom_id, " +
                "           (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = IFNULL(ot.h_uom_id, IFNULL(b.h_uom, 0))) AS prd_case_price, " +
                "           IFNULL((SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = IFNULL(ot.l_uom_id, IFNULL(b.l_uom, 0))), '0.00') AS prd_piece_price, " +
                "           RT1.h_pru_upc AS h_uom_upc, IFNULL(RT2.l_pru_upc, '0') AS l_uom_upc, " +
                "           RT1.h_uom_name AS h_uom_name, IFNULL(RT2.l_uom_name, '0') AS l_uom_name, " +
                "           0 AS vat_percent, IFNULL(g.quantity, 0) AS quantity, " +
                "           a.prd_name, a.prd_NameArabic, a.prd_Code, d.rcs_isvat AS rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, " +
                "           -1 AS sort_id, IFNULL(ot.IsMustSellItem, 'N') AS 'IsMustSellItem', " +
                "           IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                "           CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "    FROM tb_SuggestedSalesReq b " +
                "    INNER JOIN tb_Route_Items a ON a.prd_id = b.prd_id " +
                "    INNER JOIN tb_cus_map_detail cm ON cm.prd_id = a.prd_id " +
                "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id " +
                "    INNER JOIN tb_Customer d ON d.Customer_id = " + cusId + " " +
                "    INNER JOIN tb_Stock g ON g.itm_id = b.prd_id " +
                "    LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                "      FROM tb_promotion p " +
                "      INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                "      WHERE p.rcp_cus_id = " + cusId + " " +
                "    ) PRM ON PRM.promotion = a.prd_id " +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = d.Customer_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT IU.id AS hid, pru_upc AS h_pru_upc, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, " +
                "             u.uom_name AS h_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "    ) RT1 ON RT1.rop_prd_id = a.prd_id AND RT1.h_pru_uom_id = IFNULL(b.h_uom, 0) " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT IU.id AS lid, pru_upc AS l_pru_upc, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "    ) RT2 ON RT2.rop_prd_id = a.prd_id AND RT2.l_pru_uom_id = IFNULL(b.l_uom, 0) " +
                "    WHERE a.EnableSalesHold = 'N' AND quantity > 0 AND c.cus_id = " + cusId + " " + query2 + " " +
                "    UNION " +
                "    SELECT a.prd_id, a.prd_Image, a.prd_NameArabic_Long_Description, a.prd_item_long_desc, c.cus_id, " +
                "           IFNULL(ot.h_uom_qty, 0) AS h_uom_qty, IFNULL(ot.l_uom_qty, 0) AS l_uom_qty, " +
                "           RT1.h_pru_uom_id AS h_uom_id, RT2.l_pru_uom_id AS l_uom_id, " +
                "           (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = RT1.h_pru_uom_id) AS prd_case_price, " +
                "           (SELECT pru_price FROM FinalItemPriceCount X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = RT2.l_pru_uom_id) AS prd_piece_price, " +
                "           RT1.h_pru_upc AS h_uom_upc, RT2.l_pru_upc AS l_uom_upc, RT1.h_uom_name AS h_uom_name, RT2.l_uom_name AS l_uom_name, " +
                "           b.pmd_VATPerc AS vat_percent, IFNULL(g.quantity, 0) AS quantity, " +
                "           a.prd_name, a.prd_NameArabic, a.prd_code, d.rcs_isvat AS rcs_IsVAT, a.prd_cat_id, a.prd_sct_id, a.sort_id, " +
                "           b.IsMustSellItem, IFNULL(promotion,'0') AS Ispromotion, a.weighing_item, " +
                "           CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "    FROM tb_Route_Items a " +
                "    INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                "    INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "    INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                "    INNER JOIN tb_Stock g ON g.itm_id = a.prd_id " +
                "    LEFT OUTER JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                "      FROM tb_promotion p " +
                "      INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                "      WHERE p.rcp_cus_id = " + cusId + " " +
                "    ) PRM ON PRM.promotion = a.prd_id " +
                "    LEFT JOIN tb_Frequently_Bought_Items FREQ2 ON FREQ2.prd_ID = a.prd_id AND FREQ2.cus_ID = d.Customer_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT MIN(CAST(IU.id AS INTEGER)) AS hid, pru_upc AS h_pru_upc, pru_uom_id AS h_pru_uom_id, pru_price AS h_pru_price, u.uom_name AS h_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "      GROUP BY rop_prd_id " +
                "    ) RT1 ON RT1.rop_prd_id = a.prd_id " +
                "    LEFT OUTER JOIN ( " +
                "      SELECT MAX(CAST(IU.id AS INTEGER)) AS lid, pru_upc AS l_pru_upc, pru_uom_id AS l_pru_uom_id, pru_price AS l_pru_price, u.uom_name AS l_uom_name, rop_prd_id " +
                "      FROM tb_Route_Items_Sel_UOM IU " +
                "      INNER JOIN tb_ItemUOM u ON u.uom_id = IU.pru_uom_id " +
                "      GROUP BY rop_prd_id " +
                "    ) RT2 ON RT2.rop_prd_id = a.prd_id " +
                "    WHERE a.EnableSalesHold = 'N' AND quantity > 0 AND c.cus_id = " + cusId + " AND a.prd_id NOT IN (SELECT prd_id FROM tb_SuggestedSalesReq WHERE cus_id = " + cusId + ") " + query3 + " " +
                "  ) A " +
                " order by CAST(ifnull(A.sort_id,0) as INT)) B "+
                " ) AS total_result";

//                "  ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                ") B " +
//                "LIMIT 300 OFFSET ((" + count + " - 1) * 300)";

        // Open database for Read / Write
//        String dropQuery1 = "drop table TEMPSpecialPriceCount";
//        String dropQuery2 = "drop table FinalItemPriceCount";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            db.execSQL(newQuery);
            db.execSQL(secondQuery);
            Cursor countCursor = db.rawQuery(finalQuery, null);
            if (countCursor.moveToFirst()) {
                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));

            }
            countCursor.close();
            Log.d("TotalRecords", "Total available: " + totalCount);

//            db.execSQL(dropQuery1);
//            db.execSQL(dropQuery2);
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


    public static ArrayList<RouteItemDataModel> getSuggestedOrderItems_fore_cast(int count, String query, String cusId,String payType) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String firstQuery = "CREATE TABLE TEMPSpecialPrice AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusId+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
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


        String secondQuery = "CREATE TABLE FinalItemPrice AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPrice B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";
//        String selectQuery = "select *,quantity/h_uom_upc as h_van_stock,quantity % l_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,d.Customer_id as cus_id,\n" +
//                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id,\n" +
//                "ifnull(ot.l_uom_id,b.l_uom) as l_uom_id,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,0 as vat_percent,\n" +
//                " ifnull(g.quantity,0) as quantity,\n" +
//                " a.prd_name,\n" +
//                "a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',\n" +
//                "ifnull(promotion,'0') as Ispromotion FROM tb_SuggestedSalesReq b\n" +
//                " inner join tb_Route_Items a ON  a.prd_id = b.prd_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id \n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  inner join tb_Customer d on d.Customer_id="+cusId+" inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  \n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id, pru_price as h_pru_price  ,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc  as \n" +
//                " l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU  \n" +
//                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                " \n" +
//                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = "+cusId+query+")A  \n" +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+"- 1) * 300";
        String selectQuery = "select *,quantity/h_uom_upc as h_van_stock,quantity % l_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_Image,\n" +
                "a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,a.weighing_item,d.Customer_id as cus_id,\n" +
                "ifnull(ot.h_uom_qty,b.h_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.l_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom) as h_uom_id,\n" +
                "ifnull(ot.l_uom_id,ifnull(b.l_uom,'0')) as l_uom_id,\n" +
                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                "ifnull((select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id),'0.00') as prd_piece_price,\n" +
                " RT1.h_pru_upc as h_uom_upc,ifnull(RT2.l_pru_upc,'0') as l_uom_upc,RT1.h_uom_name as h_uom_name,ifnull(RT2.l_uom_name,'0') as l_uom_name,0 as vat_percent,\n" +
                " ifnull(g.quantity,0) as quantity,\n" +
                " a.prd_name,\n" +
                "a.prd_NameArabic,a.prd_Code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(ot.IsMustSellItem,'N') AS 'IsMustSellItem',\n" +
                "ifnull(promotion,'0') as Ispromotion,a.weighing_item FROM tb_SuggestedSalesReq b\n" +
                " inner join tb_Route_Items a ON  a.prd_id = b.prd_id inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id \n" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  inner join tb_Customer d on d.Customer_id="+cusId+
                " inner  JOIN tb_Stock g ON g.itm_id=b.prd_id  left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  \n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
                " \n" +
                " left outer join (  select IU.id as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id )\n" +
                " RT1 on RT1.rop_prd_id= a.prd_id  and RT1.h_pru_uom_id= b.h_uom\n" +
                " \n" +
                " left outer join (select IU.id  as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,\n" +
                " pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " ) RT2 on RT2.rop_prd_id= a.prd_id  and RT2.l_pru_uom_id= b.l_uom\n" +
                " \n" +
                " WHERE a.EnableSalesHold='N' and quantity>0 and c.cus_id = "+cusId+query+")A \n" +
                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+"- 1) * 300)B";
        // Open database for Read / Write
        String dropQuery1 = "drop table TEMPSpecialPrice";
        String dropQuery2 = "drop table FinalItemPrice";
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(selectQuery, null);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropQuery1);
            db.execSQL(dropQuery2);
            Log.d("exception",String.valueOf(e));
            //db.endTransaction();
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new  RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                // data.setPrd_code(cursor.getString(cursor.getColumnIndex("itm_Code")));
                data.setSortorder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropQuery1);
            db.execSQL(dropQuery2);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }

        db.close();
        return model;
    }


    private static String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private static String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrd(String prd) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(A.pru_upc AS INT) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex("pru_upc")) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex("pru_IsDefault")));
                data.setPrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setUpc(cursor.getString(cursor.getColumnIndex("pru_upc")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    @SuppressLint("Range")
    public static int IsForecastItemExits(String cusid) {

        int isExits = 0;


        String selectQuery = "select 1 as data  from tb_SuggestedSalesReq where cus_id="+cusid+" ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex("data")));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;

    }
    public static ArrayList<OutOfStockDBModel> getForcastedCustomerData() {

        ArrayList<OutOfStockDBModel> model = new ArrayList<>();



        String selectQuery = "SELECT ssr.prd_id\n" +
                "FROM tb_SuggestedSalesReq ssr\n" +
                "INNER JOIN tb_Stock stk\n" +
                "    ON ssr.prd_id = stk.itm_id;";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new  OutOfStockDBModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        return model;

    }
    public static ArrayList<OutOfStockDBModel> getForcastedPromotionItemsData(String cusid) {

        ArrayList<OutOfStockDBModel> model = new ArrayList<>();



        String selectQuery = "Select P.prd_id,ifnull(\tPRM.promotion,'0') AS Ispromotion from tb_SuggestedSalesReq P \n" +
               " INNER JOIN tb_Stock S ON S.itm_id = P.prd_id \n "+
                "INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id \n" +
                "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
                "INNER JOIN tb_Customer d ON d.customer_id = c.cus_id\n" +
                "LEFT OUTER JOIN (  SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion \n" +
                "FROM tb_promotion pr INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id \n" +
                " WHERE pr.rcp_cus_id = ? )\n" +
                " PRM ON PRM.promotion = P.prd_id \n" +
                "  WHERE d.customer_id = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid,cusid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new  OutOfStockDBModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        return model;

    }




}

