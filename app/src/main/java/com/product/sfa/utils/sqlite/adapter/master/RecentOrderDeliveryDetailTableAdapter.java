package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class RecentOrderDeliveryDetailTableAdapter {
    private static final String TAG = "RecentOrderDeliveryDetailAdapter";

    //Table Name
    private static final String TABLE_RECENT_ORDERS = "tb_recent_order_delivery_detail";

    //Columns
    private static final String ID = "id";
    private static final String ORDERDETAILID = "orderdetail_ID";
    private static final String ORDERID = "OrderID";
    private static final String HIGHERUOM = "HigherUOM";
    private static final String LOWERUOM = "LowerUOM";
    private static final String HIGERQTY = "HigherQty";
    private static final String LOWERQTY = "LowerQty";
    private static final String ITM_ID = "itm_ID";
    private static final String HIGHERPRICE = "HigherPrice";
    private static final String LOWERPRICE = "LowerPrice";
    private static final String ODDPRICE = "odd_Price";
    private static final String VATPERCENT = "VATPercent";
    private static final String TOTALQTY = "TotalQty";
    private static final String VATAMOUNT = "VATAmount";
    private static final String SUBTOTAL = "SubTotal";
    private static final String DISCOUNT = "Discount";
    private static final String ODD_DISCOUNTPERCENTAGE = "odd_DiscountPercentage";
    private static final String TRANSTYPE = "transtype";
    private static final String SOLD_H_QTY = "Sold_H_Qty";
    private static final String SOLD_H_UOM = "Sold_H_Uom";
    private static final String SOLD_L_QTY = "Sold_L_Qty";
    private static final String SOLD_L_UOM = "Sold_L_Uom";
    private static final String SALE_H_QTY = "Sale_H_Qty";
    private static final String SALE_H_UOM = "Sale_H_UOM";
    private static final String SALE_L_QTY = "Sale_L_Qty";
    private static final String SALE_L_UOM = "Sale_L_UOM";
    private static final String IS_PROMO = "isPromo";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_SUB_CATEGORY_TABLE = "CREATE TABLE " + TABLE_RECENT_ORDERS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            //+ ORDERDETAILID + " TEXT,"
            + ORDERID + " TEXT,"
            + HIGHERUOM + " TEXT,"
            + LOWERUOM + " TEXT,"
            + HIGERQTY + " TEXT,"
            + LOWERQTY + " TEXT,"
            + ITM_ID + " TEXT,"
            + HIGHERPRICE + " TEXT,"
            + LOWERPRICE + " TEXT,"
            // + ODDPRICE + " TEXT,"
            + VATPERCENT + " TEXT,"
            + TOTALQTY + " TEXT,"
            + VATAMOUNT + " TEXT,"
            + SUBTOTAL + " TEXT,"
            + DISCOUNT + " TEXT,"
            + ODD_DISCOUNTPERCENTAGE + " TEXT,"
            + TRANSTYPE + " TEXT,"
            + SOLD_H_UOM + " TEXT,"
            + SOLD_H_QTY + " TEXT,"
            + SOLD_L_UOM + " TEXT,"
            + SOLD_L_QTY + " TEXT,"
            + SALE_H_UOM + " TEXT,"
            + SALE_H_QTY + " TEXT,"
            + SALE_L_UOM + " TEXT,"
            + SALE_L_QTY + " TEXT,"
            + IS_PROMO + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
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

    public static  void deletetrxndtlold(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            //db.delete(TABLE_RECENT_ORDERS, ORD_INSTANT + " = 'N'", null);
            int rowsAffected = db.delete(
                    TABLE_RECENT_ORDERS,
                    ORDERID + " IN (SELECT ord_id from tb_recent_order_delivery_header WHERE ord_instant = 'N')",
                    null
            );
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void deletetrxndtlnew(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("delete from tb_recent_order_delivery_detail where OrderID in(" +
                    " SELECT ord_id from tb_recent_order_delivery_header WHERE ord_instant = 'N')");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_RECENT_ORDERS,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(ORDERID, object.get("OrderID") == null || object.get("OrderID").isJsonNull() ? "" : object.get("OrderID").getAsString());
                    values.put(HIGHERUOM, object.get("HigherUOM") == null || object.get("HigherUOM").isJsonNull() ? "" : object.get("HigherUOM").getAsString());
                    values.put(LOWERUOM, object.get("LowerUOM") == null || object.get("LowerUOM").isJsonNull() ? "" : object.get("LowerUOM").getAsString());
                    values.put(HIGERQTY, object.get("HigherQty") == null || object.get("HigherQty").isJsonNull() ? "" : object.get("HigherQty").getAsString());
                    values.put(LOWERQTY, object.get("LowerQty") == null || object.get("LowerQty").isJsonNull() ? "" : object.get("LowerQty").getAsString());
                    values.put(ITM_ID, object.get("itm_ID") == null || object.get("itm_ID").isJsonNull() ? "" : object.get("itm_ID").getAsString());
                    values.put(HIGHERPRICE, object.get("HigherPrice") == null || object.get("HigherPrice").isJsonNull() ? "" : object.get("HigherPrice").getAsString());
                    values.put(LOWERPRICE, object.get("LowerPrice") == null || object.get("LowerPrice").isJsonNull() ? "" : object.get("LowerPrice").getAsString());
                    values.put(TOTALQTY, object.get("TotalQty") == null || object.get("TotalQty").isJsonNull() ? "" : object.get("TotalQty").getAsString());
                    values.put(VATAMOUNT, object.get("VATAmount") == null || object.get("VATAmount").isJsonNull() ? "" : object.get("VATAmount").getAsString());
                    values.put(VATPERCENT, object.get("VATPercent") == null || object.get("VATPercent").isJsonNull() ? "" : object.get("VATPercent").getAsString());
                    values.put(SUBTOTAL, object.get("SubTotal") == null || object.get("SubTotal").isJsonNull() ? "" : object.get("SubTotal").getAsString());
                    values.put(DISCOUNT, object.get("Discount") == null || object.get("Discount").isJsonNull() ? "" : object.get("Discount").getAsString());
                    values.put(ODD_DISCOUNTPERCENTAGE, object.get("odd_DiscountPercentage") == null || object.get("odd_DiscountPercentage").isJsonNull() ? "" : object.get("odd_DiscountPercentage").getAsString());

                    String transType = object.get("TransType") == null || object.get("TransType").isJsonNull() ? "" : object.get("TransType").getAsString();
                    if(transType.equals("OR")){
                        values.put(TRANSTYPE, "SL");
                    }else {
                        values.put(TRANSTYPE, object.get("TransType") == null || object.get("TransType").isJsonNull() ? "" : object.get("TransType").getAsString());
                    }
                    values.put(SOLD_H_UOM, object.get("Sold_H_UOM") == null || object.get("Sold_H_UOM").isJsonNull() ? "" : object.get("Sold_H_UOM").getAsString());
                    values.put(SOLD_H_QTY, object.get("Sold_H_Qty") == null || object.get("Sold_H_Qty").isJsonNull() ? "" : object.get("Sold_H_Qty").getAsString());
                    values.put(SOLD_L_UOM, object.get("Sold_L_UOM") == null || object.get("Sold_L_UOM").isJsonNull() ? "" : object.get("Sold_L_UOM").getAsString());
                    values.put(SOLD_L_QTY, object.get("Sold_L_Qty") == null || object.get("Sold_L_Qty").isJsonNull() ? "" : object.get("Sold_L_Qty").getAsString());
                    values.put(SALE_H_UOM, object.get("Sale_H_UOM") == null || object.get("Sale_H_UOM").isJsonNull() ? "" : object.get("Sale_H_UOM").getAsString());
                    values.put(SALE_H_QTY, object.get("Sale_H_Qty") == null || object.get("Sale_H_Qty").isJsonNull() ? "" : object.get("Sale_H_Qty").getAsString());
                    values.put(SALE_L_UOM, object.get("Sale_L_UOM") == null || object.get("Sale_L_UOM").isJsonNull() ? "" : object.get("Sale_L_UOM").getAsString());
                    values.put(SALE_L_QTY, object.get("Sale_L_Qty") == null || object.get("Sale_L_Qty").isJsonNull() ? "" : object.get("Sale_L_Qty").getAsString());
                    values.put(IS_PROMO, object.get("PromoFlag") == null || object.get("PromoFlag").isJsonNull() ? "" : object.get("PromoFlag").getAsString());
                    values.put(WEIGHING_ITEM, object.get("Weighingitem") == null || object.get("Weighingitem").isJsonNull() ? "" : object.get("Weighingitem").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    db.insert(TABLE_RECENT_ORDERS, null, values);


                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllNewCollectionReqDetails(ArrayList<CollectionReqDetailsDataModel> model, String orderdeliveryid) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(ORDERID, orderdeliveryid);
                values.put(HIGHERUOM, model.get(i).getSelectedHigherUom());
                values.put(LOWERUOM, model.get(i).getSelectedLowerUom());
                values.put(HIGERQTY, model.get(i).getCaseQty());
                values.put(LOWERQTY, model.get(i).getPieceQty());
                values.put(ITM_ID, model.get(i).getCld_itm_id());
                values.put(HIGHERPRICE, model.get(i).getCasePrice());
                values.put(LOWERPRICE, model.get(i).getPiecePrice());
                values.put(TOTALQTY, model.get(i).getOdd_TotalQty());
                values.put(VATAMOUNT, model.get(i).getVat_amt());
                values.put(VATPERCENT, model.get(i).getVatPercent());
                values.put(SUBTOTAL, model.get(i).getLineTotal());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(ODD_DISCOUNTPERCENTAGE, model.get(i).getDiscPercentage());
                values.put(TRANSTYPE, model.get(i).getType());
                values.put(SOLD_H_UOM, model.get(i).getSelectedHigherUom());
                values.put(SOLD_L_UOM, model.get(i).getSelectedLowerUom());
                values.put(SOLD_H_QTY, "0");
                values.put(SOLD_L_QTY,"0");

                values.put(SALE_H_UOM, model.get(i).getSelectedHigherUom());
                values.put(SALE_L_UOM, model.get(i).getSelectedLowerUom());
                values.put(SALE_H_QTY, model.get(i).getCaseQty());
                values.put(SALE_L_QTY, model.get(i).getPieceQty());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_ORDERS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void insertAllNewCollectionReqDetailsDb(SQLiteDatabase dbOuter, ArrayList<CollectionReqDetailsDataModel> model, String orderdeliveryid) {
        final SQLiteDatabase db = dbOuter;
        

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(ORDERID, orderdeliveryid);
                values.put(HIGHERUOM, model.get(i).getSelectedHigherUom());
                values.put(LOWERUOM, model.get(i).getSelectedLowerUom());
                values.put(HIGERQTY, model.get(i).getCaseQty());
                values.put(LOWERQTY, model.get(i).getPieceQty());
                values.put(ITM_ID, model.get(i).getCld_itm_id());
                values.put(HIGHERPRICE, model.get(i).getCasePrice());
                values.put(LOWERPRICE, model.get(i).getPiecePrice());
                values.put(TOTALQTY, model.get(i).getOdd_TotalQty());
                values.put(VATAMOUNT, model.get(i).getVat_amt());
                values.put(VATPERCENT, model.get(i).getVatPercent());
                values.put(SUBTOTAL, model.get(i).getLineTotal());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(ODD_DISCOUNTPERCENTAGE, model.get(i).getDiscPercentage());
                values.put(TRANSTYPE, model.get(i).getType());
                values.put(SOLD_H_UOM, model.get(i).getSelectedHigherUom());
                values.put(SOLD_L_UOM, model.get(i).getSelectedLowerUom());
                values.put(SOLD_H_QTY, "0");
                values.put(SOLD_L_QTY,"0");

                values.put(SALE_H_UOM, model.get(i).getSelectedHigherUom());
                values.put(SALE_L_UOM, model.get(i).getSelectedLowerUom());
                values.put(SALE_H_QTY, model.get(i).getCaseQty());
                values.put(SALE_L_QTY, model.get(i).getPieceQty());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_ORDERS, null, values);
            }
        
    }

    public static void insertRecentOrderDeliveryDetailData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_ORDERS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //values.put(ORDERDETAILID, strings[0]);
                values.put(ORDERID, strings[0]);
                values.put(HIGHERUOM, strings[1]);
                values.put(LOWERUOM, strings[2]);
                values.put(HIGERQTY, strings[3]);
                values.put(LOWERQTY, strings[4]);
                values.put(ITM_ID, strings[5]);
                values.put(HIGHERPRICE, strings[6]);
                values.put(LOWERPRICE, strings[7]);
                //  values.put(ODDPRICE, strings[8]);
                //values.put(VATPERCENT, strings[9]);
                values.put(TOTALQTY, strings[8]);
                values.put(VATAMOUNT, strings[9]);
                values.put(SUBTOTAL, strings[10]);
                values.put(DISCOUNT, strings[11]);
                values.put(TRANSTYPE, strings[12]);
                values.put(SOLD_H_UOM, strings[13]);
                values.put(SOLD_H_QTY, strings[14]);
                values.put(SOLD_L_UOM, strings[15]);
                values.put(SOLD_L_QTY, strings[16]);
                values.put(SALE_H_UOM, strings[17]);
                values.put(SALE_H_QTY, strings[18]);
                values.put(SALE_L_UOM, strings[19]);
                values.put(SALE_L_QTY, strings[20]);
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

    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsAllitem(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT h.status,b.prd_code, a.transtype,a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                "b.prd_name,b.prd_NameArabic,b.prd_cat_id,b.prd_sct_id,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id,b.weighing_item," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty " +
                " FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                //"inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                //"inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=h.ord_cusID " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "left OUTER join tb_Stock g ON g.itm_id=a.itm_ID WHERE b.EnableSalesHold='N' and a.OrderID ='"+salId+"'   "+
                " ) AS X  " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";

        //left outer join (select d.cld_itm_id,d.case_qty,d.piece_qty,h_uom_id,l_uom_id from tb_InvoiceDetail d inner join tb_InvoiceHeader h on" +
        //                "  h.id=d.cld.clr.id INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID  where h.void_flag=0)

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                //data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));
                data.setOrdDelstatus(cursor.getString(cursor.getColumnIndex("status")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsAllitem(SQLiteDatabase db, String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT h.status,b.prd_code, a.transtype,a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                "b.prd_name,b.prd_NameArabic,b.prd_cat_id,b.prd_sct_id,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id,b.weighing_item," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty " +
                " FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                //"inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                //"inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=h.ord_cusID " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "left OUTER join tb_Stock g ON g.itm_id=a.itm_ID WHERE b.EnableSalesHold='N' and a.OrderID ='"+salId+"'   "+
                " ) AS X  " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";

        //left outer join (select d.cld_itm_id,d.case_qty,d.piece_qty,h_uom_id,l_uom_id from tb_InvoiceDetail d inner join tb_InvoiceHeader h on" +
        //                "  h.id=d.cld.clr.id INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID  where h.void_flag=0)

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                //data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));
                data.setOrdDelstatus(cursor.getString(cursor.getColumnIndex("status")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsAllitemWithOrdvsDel(String salId,String orddelstatus) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = " select Z.*," +
                "ifnull(Y.ord_id,0) ord_id,ifnull(Y.status,'') as delstatus,ifnull(Y.DEltranstype,'') as DEltranstype, ifnull(Y.sld_itm_ID,'') as Delsld_itm_ID, " +
                " ifnull(Y.DelHQty,0) as DelHQty,ifnull(Y.DelLQty,0) as DelLQty " +
                " ,ifnull(Y.Delh_uom_id,'') as Delh_uom_id,ifnull(Y.Dell_uom_id,'') as Dell_uom_id  from (SELECT X.* FROM(" +
                "SELECT h.ord_id as ord_id,h.status,b.prd_code, case  when a.transtype='OR' then 'SL' else 'FG' end as transtype ,a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,ifnull(a.HigherQty,0) as HigherQty,ifnull(a.LowerQty,0) as LowerQty," +
                "b.sort_id ,b.prd_name,b.prd_NameArabic,b.prd_cat_id,b.prd_sct_id,ifnull(a.HigherUOM,0) as h_uom_id,ifnull(a.LowerUOM,0) as l_uom_id, " +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty " +
                "  FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                // "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "left OUTER join tb_Stock g ON g.itm_id=a.itm_ID WHERE b.EnableSalesHold='N' and a.OrderID ='"+salId+"'  "+
                " ) AS X ) Z " +
                " left outer join (select ord_ID as ord_id,  '"+orddelstatus+"' as status,d.trans_type as DEltranstype, d.cld_itm_id as sld_itm_ID, " +
                "ifnull(d.case_qty,0) DelHQty,ifnull(d.piece_qty,0) as DelLQty, " +
                "b.sort_id ,b.prd_name,b.prd_NameArabic,b.prd_cat_id,b.prd_sct_id,ifnull(d.h_uom_id,0) as Delh_uom_id,ifnull(d.l_uom_id,0)  as Dell_uom_id from tb_InvoiceDetail d " +
                "inner join tb_InvoiceHeader h on " +
                "h.id=d.cld_clr_id INNER JOIN tb_Route_Items b ON b.prd_id =d.cld_itm_ID  where h.void_flag=0) Y on Y.sld_itm_ID=Z.sld_itm_ID and" +
                " Y.ord_ID=Z.ord_id and Y.DEltranstype=Z.transtype  " +
                "order by CAST(ifnull(Z.sort_id,0) as INT)";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setDelcaseQty(cursor.getString(cursor.getColumnIndex("DelHQty")));
                data.setDelpieceQty(cursor.getString(cursor.getColumnIndex("DelLQty")));
                data.setDelh_uom_id(cursor.getString(cursor.getColumnIndex("Delh_uom_id")));
                data.setDell_uom_id(cursor.getString(cursor.getColumnIndex("Dell_uom_id")));


                //data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));
                data.setOrdDelstatus(cursor.getString(cursor.getColumnIndex("status")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getDeliverySalesItems(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT dd.itm_ID as prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc,h.ord_cusID   as cus_id,ifnull(dd.Sale_H_Qty,dd.Sale_H_Qty) as h_uom_qty," +
                "ifnull(dd.Sale_L_Qty,dd.Sale_L_Qty) as l_uom_qty,ifnull(ot.h_uom_id,dd.Sale_H_UOM) as h_uom_id,ifnull(ot.l_uom_id,dd.Sale_L_UOM) as l_uom_id," +
                "ifnull(ot.h_uom_price,ifnull(h_price,0.00)) as prd_case_price,ifnull(ot.l_uom_price,ifnull(l_price,0.00)) as prd_piece_price,ifnull(ot.h_uom_upc,ifnull(h_pru_upc,0)) as h_uom_upc," +
                "ifnull(ot.l_uom_upc,ifnull(l_pru_upc,0)) as l_uom_upc,0 as vat_percent,ifnull(quantity,0)  as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,e.rcs_IsVAT as " +
                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id as sort_id "+
                "  FROM tb_recent_order_delivery_detail dd " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = dd.OrderID " +
                "INNER JOIN tb_Route_Items a ON a.prd_id = dd.itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = a.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                " left OUTER join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=dd.itm_ID and" +
                " tmphigher.pru_uom_id=dd.Sale_H_UOM " +
                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
                "  tmplower on  tmplower.rop_prd_id=dd.itm_ID and" +
                " tmplower.pru_uom_id=dd.Sale_L_UOM " +
                " left outer join   tb_Stock g ON g.itm_id=dd.itm_ID WHERE a.EnableSalesHold='N'  and dd.OrderID ='"+salId+"' and dd.transtype='OR' group by dd.itm_ID "+


                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();

                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_image(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setItmNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));

                //data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                //data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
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
                "SELECT a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.TotalQty,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                "c.pmd_VATPerc,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty, " +
                "a.SubTotal as SubTotal_OD,a.VATAmount as VATAmount_OD,a.Discount as Discount_OD,b.prd_code  FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "inner  JOIN tb_Stock g ON g.itm_id=a.itm_ID WHERE b.EnableSalesHold='N' and   g.quantity>0 and a.OrderID ='"+salId+"' and a.transtype='OR' group by a.itm_ID "+
                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsNew(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT transtype,ifnull(a.HigherPrice,'0.00') as HigherPrice,ifnull(a.LowerPrice,'0.00') as LowerPrice,a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.TotalQty,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                " VATPercent AS pmd_VATPerc,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty, " +
                "a.SubTotal as SubTotal_OD,a.VATAmount as VATAmount_OD,a.Discount as Discount_OD,b.prd_code,a.weighing_item  FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                //"inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                //"inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                 "inner join tb_Customer e on e.Customer_id=h.ord_cusID " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "inner  JOIN tb_Stock g ON g.itm_id=a.itm_ID WHERE  orderNo ='"+salId+"'  group by a.itm_ID "+
                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("TotalQty")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsNewWithvanstock(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT transtype,ifnull(a.HigherPrice,'0.00') as HigherPrice,ifnull(a.LowerPrice,'0.00') as LowerPrice,a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.TotalQty,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                " VATPercent AS pmd_VATPerc,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty, " +
                "a.SubTotal as SubTotal_OD,a.VATAmount as VATAmount_OD,a.Discount as Discount_OD,b.prd_code  FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                //"inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                //"inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=h.ord_cusID " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "left OUTER  JOIN tb_Stock g ON g.itm_id=a.itm_ID WHERE  orderNo ='"+salId+"'  group by a.itm_ID "+
                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex("TotalQty")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("HigherPrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("LowerPrice")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setTransType(cursor.getString(cursor.getColumnIndex("transtype")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsWithoutStock(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                "c.pmd_VATPerc,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty, " +
                "a.SubTotal as SubTotal_OD,a.VATAmount as VATAmount_OD,a.Discount as Discount_OD,b.weighing_item FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                " WHERE b.EnableSalesHold='N' and a.OrderID ='"+salId+"' and a.transtype='OR' group by a.itm_ID "+
                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                //data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<RecentSalesHomeModel> getRecentSalesItemsFG(String salId) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_sales a INNER JOIN tb_Customer_Items b ON b.prd_id = a.sld_itm_ID INNER JOIN tb_Route_Items c ON a.sld_itm_ID=c.prd_id LEFT JOIN tb_stock d ON a.sld_itm_ID=d.itm_id inner join  tb_Customer e on e.Customer_id=b.rcs_cus_ID WHERE " + SAL_ID  + " = ? GROUP BY a.sld_itm_ID" ;
//        String selectQuery = "SELECT * FROM tb_recent_orders a inner join tb_Customer_Items b on b.prd_id=a.odd_itm_id and b.rcs_cus_ID=a.ord_cus_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE  " + ORDERID +  " = ? " ;
        String selectQuery = "SELECT X.* FROM(" +
                "SELECT a.itm_ID as sld_itm_ID,h.ord_cusID as sal_cus_ID,a.HigherQty,ifnull(a.LowerQty,0) as LowerQty,b.sort_id ," +
                "c.pmd_VATPerc,b.prd_name,b.prd_NameArabic,e.rcs_IsVAT,b.prd_cat_id,b.prd_sct_id,ifnull(g.quantity,0) as quantity,a.HigherUOM as h_uom_id,a.LowerUOM as l_uom_id," +
                "a.Sold_H_UOM,a.Sold_H_Qty,a.Sold_L_UOM,a.Sold_L_Qty,a.Sale_H_UOM,a.Sale_H_Qty,a.Sale_L_UOM,a.Sale_L_Qty, " +
                "a.SubTotal as SubTotal_OD,a.VATAmount as VATAmount_OD,a.Discount as Discount_OD,b.prd_code,b.weighing_item FROM tb_recent_order_delivery_detail a " +
                "INNER JOIN tb_recent_order_delivery_header h ON h.ord_id = a.OrderID " +
                "INNER JOIN tb_Route_Items b ON b.prd_id = a.itm_ID " +
                "inner join tb_cus_map_detail c ON  c.prd_id = b.prd_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = h.ord_cusID " +
                "inner join tb_Customer e on e.Customer_id=d.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = b.prd_id and e.customer_id = f.rcs_cus_ID " +
                "inner  JOIN tb_Stock g ON g.itm_id=a.itm_ID WHERE a.OrderID ='"+salId+"' and a.transtype='FG' group by a.itm_ID "+
                " ) AS X " +
                "order by CAST(ifnull(X.sort_id,0) as INT)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new  RecentSalesHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("HigherQty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("LowerQty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("VATAmount_OD")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("SubTotal_OD")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("Discount_OD")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setSold_h_uom_id(cursor.getString(cursor.getColumnIndex("Sold_H_UOM")));
                data.setSold_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_H_Qty")));
                data.setSold_l_uom_id(cursor.getString(cursor.getColumnIndex("Sold_L_UOM")));
                data.setSold_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sold_L_Qty")));

                data.setSale_h_uom_id(cursor.getString(cursor.getColumnIndex("Sale_H_UOM")));
                data.setSale_h_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_H_Qty")));
                data.setSale_l_uom_id(cursor.getString(cursor.getColumnIndex("Sale_L_UOM")));
                data.setSale_l_uom_qty(cursor.getString(cursor.getColumnIndex("Sale_L_Qty")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String Gterresvqty(String itm_id) {
        String amount = "0";

//        String sumQuery = "select s.itm_id,cast(s.quantity as INTEGER)-cast(ifnull(reservedqty,0) as INTEGER) as reservedqty from tb_Stock s\n" +
//                "left outer join " +
//                "(select itm_id,sum(ifnull(TotalQty,0)) as reservedqty from tb_recent_order_delivery_header h inner join " +
//                "tb_recent_order_delivery_detail d on d.OrderID=h.ord_id where h.status in('ND','OP','FD','PD') AND ord_is_delivered='N' " +
//                "group by  itm_id)A on s.itm_id=A.itm_id  where s.itm_id='"+itm_id+"'";

        String sumQuery = "select s.itm_id,cast(s.quantity as INTEGER)-cast(ifnull(reservedqty,0) as INTEGER) as reservedqty from tb_Stock s " +       //-cast(ifnull(totalqty,0) as INTEGER)
                " left outer join " +
                " (select itm_id,sum(ifnull(TotalQty,0)) as reservedqty from tb_recent_order_delivery_header h inner join " +
                " tb_recent_order_delivery_detail d on d.OrderID=h.ord_id where h.status in('ND','OP','FD') AND ord_is_delivered='N' " +
                " group by  itm_id)A on s.itm_id=A.itm_id " +
//        " left outer join " +
//                " (select d.cld_itm_id,sum(ifnull(total_qty,0)) as totalqty from tb_InvoiceHeader h inner join tb_invoicedetail d on h.id=d.cld_clr_id where h.ord_id in( " +
//                        " select distinct ord_id from tb_recent_order_delivery_header h inner join " +
//                        " tb_recent_order_delivery_detail d on d.OrderID=h.ord_id where h.status in('PD') AND ord_is_delivered='Y' " +
//                        " AND d.itm_ID="+itm_id+") AND d.cld_itm_id="+itm_id+" group by d.cld_itm_id " +
//                " )B on s.itm_id=B.cld_itm_id " +
                " where s.itm_id="+itm_id+" ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("reservedqty"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }

    public static int IsBatchExists(String itmId) {
        int isExists = 0;
        // String selectQuery = "SELECT COUNT(*) FROM " + TABLE_STOCK_SERIAL + " WHERE " + ITEM_ID + " = ? AND " + BATCH_NO + " = ?";
        String selectQuery = "SELECT COUNT(*) AS item_count FROM tb_recent_order_delivery_detail ro JOIN tb_Route_Items ri ON ro.itm_id = ri.prd_id WHERE ro.OrderID" + "= ? AND " + "  ri.spec IN ('Y', 'S')";
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{itmId});

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }
        } catch (SQLiteException e) {
            // Handle database exception
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            cursor.close();
        }
        return isExists;
    }

    public static boolean isStockAvailable(String orderId) {

        String selectQuery =
                "SELECT 1 " +
                        "FROM tb_recent_order_delivery_detail ro " +
                        "LEFT JOIN tb_stock stk ON ro.itm_id = stk.ITM_ID " +
                        "WHERE ro.OrderID = ? " +
                        "GROUP BY ro.itm_id " +
                        "HAVING IFNULL(SUM(stk.quantity),0) < SUM(ro.TotalQty) " +
                        "LIMIT 1";

        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{orderId});

            // If any row returned → stock insufficient
            if (cursor != null && cursor.moveToFirst()) {
                return false;   // �?� Not enough stock
            }

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        return true;   // ✅ Stock is sufficient for all items
    }
    public static String DelFgQty(String orderId) {
        String totalFGQty = " ";
        String selectQuery = "SELECT SUM(TotalQty) AS TotalFGQty FROM tb_recent_order_delivery_detail WHERE orderId = ? AND transtype='FG'";

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, new String[]{orderId});

            if (cursor != null && cursor.moveToFirst()) {
                int index = cursor.getColumnIndexOrThrow("TotalFGQty");
                if (!cursor.isNull(index)) {
                    totalFGQty = cursor.getString(index);
                }
            }
        } catch (SQLiteException e) {
            e.printStackTrace();
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }

        return totalFGQty;
    }


}