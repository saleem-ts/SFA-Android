package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.ItemDataList;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestDetail.ReturnRequestDetailDataModel;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceDataModel;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.RouteDataResult;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class RouteItemsTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_ROUTE_ITEMS = "tb_Route_Items";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String PRD_NAME = "prd_name";
    //private static final String PRD_UPC = "prd_upc";
    private static final String PRD_CAT_ID = "prd_cat_id";
    private static final String PRD_SCT_ID = "prd_sct_id";
    private static final String PRD_BRD_ID = "prd_brd_id";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_ITEM_LONG_DESC = "prd_item_long_desc";
    private static final String SORT_ID = "sort_id";
    //private static final String PRD_CASE_PRICE = "prd_case_price";
    //private static final String PRD_PIECE_PRICE = "prd_piece_price";
    private static final String PRD_NAME_ARABIC = "prd_NameArabic";
    private static final String ENABLE_ORDER_HOLD = "EnableOrderHold";
    private static final String ENABLE_SALES_HOLD = "EnableSalesHold";
    private static final String ENABLE_RETURN_HOLD = "EnableReturnHold";
    private static final String H_LIMIT_PERCENTAGE= "HLimitPercentage";
    private static final String L_LIMIT_PERCENTAGE= "LLimitPercentage";
    private static final String PRD_NAME_ARABIC_LONG_DESCRIPTION = "prd_NameArabic_Long_Description";
    private static final String PRD_IMAGE = "prd_Image ";
    private static final String PRD_ENABLERB = "prd_EnableRb ";
    private static final String BASE_UOM = "base_uom";
    private static final String SPEC = "Spec";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String PRD_TYPE = "prd_Type";
    private static final String PRD_ENABLE_SECURITYDEPOSIT = "prd_EnableSecurityDeposit";
    private static final String PRD_SECURITY_DEPOSIT_AMOUNT = "prd_SecurityDepositAmount";
    //private static final String IS_CHARGABLE = "is_chargable";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String PRD_ENABLE_BATCH_ITEM_EDIT = "prd_EnableBatchitemEdit";




    //Create table query
    private static final String CREATE_ROUTE_ITEM_TABLE = "CREATE TABLE " + TABLE_ROUTE_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT NOT NULL UNIQUE,"
            + PRD_NAME + " TEXT,"
            //+ PRD_UPC + " TEXT,"
            + PRD_CAT_ID + " TEXT,"
            + PRD_SCT_ID + " TEXT,"
            + PRD_BRD_ID + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_ITEM_LONG_DESC + " TEXT,"
            + SORT_ID + " TEXT,"
            //+ PRD_CASE_PRICE+ " TEXT,"
            //+ PRD_PIECE_PRICE+ " TEXT,"
            + PRD_NAME_ARABIC+ " TEXT,"
            + ENABLE_ORDER_HOLD+ " TEXT,"
            + ENABLE_SALES_HOLD+ " TEXT,"
            + ENABLE_RETURN_HOLD+ " TEXT,"
            + H_LIMIT_PERCENTAGE+ " TEXT,"
            + L_LIMIT_PERCENTAGE+ " TEXT,"
            //+ IS_CHARGABLE+ " TEXT,"
            + PRD_NAME_ARABIC_LONG_DESCRIPTION+ " TEXT,"
            + PRD_IMAGE+ " TEXT,"
            + PRD_ENABLERB+ " TEXT,"
            + BASE_UOM+ " TEXT,"
            + SPEC+ " TEXT,"
            + WEIGHING_ITEM+ " TEXT,"
            + PRD_ENABLE_BATCH_ITEM_EDIT+ " TEXT,"
            + PRD_TYPE+ " TEXT,"

            + PRD_ENABLE_SECURITYDEPOSIT+ " TEXT,"

            + PRD_SECURITY_DEPOSIT_AMOUNT+ " TEXT,"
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

        db.execSQL(CREATE_ROUTE_ITEM_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ROUTE_ITEMS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ROUTE_ITEMS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_ROUTE_ITEMS);
    }

    public static void deleteRouteItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_ROUTE_ITEMS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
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
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(PRD_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());
                    values.put(PRD_NAME, object.get("prd_Name") == null || object.get("prd_Name").isJsonNull() ? "" : object.get("prd_Name").getAsString());
                    values.put(PRD_CAT_ID, object.get("prd_cat_ID") == null || object.get("prd_cat_ID").isJsonNull() ? "" : object.get("prd_cat_ID").getAsString());
                    values.put(PRD_SCT_ID, object.get("prd_sct_ID") == null || object.get("prd_sct_ID").isJsonNull() ? "" : object.get("prd_sct_ID").getAsString());
                    values.put(PRD_BRD_ID, object.get("prd_brd_ID") == null || object.get("prd_brd_ID").isJsonNull() ? "" : object.get("prd_brd_ID").getAsString());
                    values.put(PRD_CODE, object.get("prd_Code") == null || object.get("prd_Code").isJsonNull() ? "" : object.get("prd_Code").getAsString());
                    values.put(PRD_ITEM_LONG_DESC, object.get("prd_ItemLongDesc") == null || object.get("prd_ItemLongDesc").isJsonNull() ? "" : object.get("prd_ItemLongDesc").getAsString());
                    values.put(SORT_ID, object.get("rop_SortID") == null || object.get("rop_SortID").isJsonNull() ? "" : object.get("rop_SortID").getAsString());
                    values.put(PRD_NAME_ARABIC,object.get("prd_NameArabic") == null || object.get("prd_NameArabic").isJsonNull() ? "" : object.get("prd_NameArabic").getAsString());
                    values.put(PRD_ENABLERB,object.get("prd_EnableRb") == null || object.get("prd_EnableRb").isJsonNull() ? "" : object.get("prd_EnableRb").getAsString());
                    values.put(PRD_ENABLE_BATCH_ITEM_EDIT,object.get("prd_EnableBatchitemEdit") == null || object.get("prd_EnableBatchitemEdit").isJsonNull() ? "" : object.get("prd_EnableBatchitemEdit").getAsString());
                    if(object.get("EnableOrderHold") == null || object.get("EnableOrderHold").isJsonNull()){
                        values.put(ENABLE_ORDER_HOLD, "N");
                    } else {
                        values.put(ENABLE_ORDER_HOLD, object.get("EnableOrderHold").getAsString());
                    }
                    if(object.get("EnableSalesHold") == null || object.get("EnableSalesHold").isJsonNull()){
                        values.put(ENABLE_SALES_HOLD, "N");
                    } else {
                        values.put(ENABLE_SALES_HOLD, object.get("EnableSalesHold").getAsString());
                    }
                    if(object.get("EnableReturnHold") == null || object.get("EnableReturnHold").isJsonNull()){
                        values.put(ENABLE_RETURN_HOLD, "N");
                    } else {
                        values.put(ENABLE_RETURN_HOLD, object.get("EnableReturnHold").getAsString());
                    }
                    values.put(PRD_NAME_ARABIC_LONG_DESCRIPTION,object.get("ArabicItemLongDesc") == null || object.get("ArabicItemLongDesc").isJsonNull() ? "" : object.get("ArabicItemLongDesc").getAsString());
                    values.put(PRD_IMAGE, object.get("prd_Image") == null || object.get("prd_Image").isJsonNull() ? "" : object.get("prd_Image").getAsString());
                    values.put(H_LIMIT_PERCENTAGE, object.get("HLimitPercentage") == null || object.get("HLimitPercentage").isJsonNull() ? "" : object.get("HLimitPercentage").getAsString());
                    values.put(L_LIMIT_PERCENTAGE, object.get("LLimitPercentage") == null || object.get("LLimitPercentage").isJsonNull() ? "" : object.get("LLimitPercentage").getAsString());
                    values.put(BASE_UOM, object.get("BaseUOM") == null || object.get("BaseUOM").isJsonNull() ? "" : object.get("BaseUOM").getAsString());
                    values.put(SPEC, object.get("Spec") == null || object.get("Spec").isJsonNull() ? "" : object.get("Spec").getAsString());
                    values.put(WEIGHING_ITEM, object.get("prd_WeighingItem") == null || object.get("prd_WeighingItem").isJsonNull() ? "" : object.get("prd_WeighingItem").getAsString());
                    values.put(PRD_TYPE, object.get("prd_Type") == null || object.get("prd_Type").isJsonNull() ? "" : object.get("prd_Type").getAsString());

                    values.put(PRD_ENABLE_SECURITYDEPOSIT, object.get("prd_EnableSecurityDeposit") == null || object.get("prd_EnableSecurityDeposit").isJsonNull() ? "" : object.get("prd_EnableSecurityDeposit").getAsString());

                    values.put(PRD_SECURITY_DEPOSIT_AMOUNT, object.get("prd_SecurityDepositAmount") == null || object.get("prd_SecurityDepositAmount").isJsonNull() ? "" : object.get("prd_SecurityDepositAmount").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());

                    int updatedCount = db.update(TABLE_ROUTE_ITEMS,values,"prd_id = " + object.get("prd_ID"), null);

                    if(updatedCount <= 0){
                        db.insert(TABLE_ROUTE_ITEMS, null, values);
                    }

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

    public static void insertAllRouteItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int prdId = IsItemExits(strings[0], db);
                if (prdId == 0) {
                    values.put(PRD_ID, strings[0]);
                    values.put(PRD_NAME, strings[1]);
                    //values.put(PRD_UPC, strings[2]);
                    values.put(PRD_CAT_ID, strings[2]);
                    values.put(PRD_SCT_ID, strings[3]);
                    values.put(PRD_BRD_ID, strings[4]);
                    values.put(PRD_CODE, strings[5]);
                    values.put(PRD_ITEM_LONG_DESC, strings[6]);
                    values.put(SORT_ID, strings[7]);
                    //values.put(PRD_CASE_PRICE, strings[9]);
                    // values.put(PRD_PIECE_PRICE, strings[10]);
                    values.put(PRD_NAME_ARABIC, strings[8]);
                    if (strings[9].equals("") || strings[9].equals(null)) {
                        values.put(ENABLE_ORDER_HOLD, "N");
                    } else {
                        values.put(ENABLE_ORDER_HOLD, strings[9]);
                    }

                    if (strings[10].equals("") || strings[10].equals(null)) {
                        values.put(ENABLE_SALES_HOLD, "N");
                    } else {
                        values.put(ENABLE_SALES_HOLD, strings[10]);
                    }

                    if (strings[11].equals("") || strings[11].equals(null)) {
                        values.put(ENABLE_RETURN_HOLD, "N");
                    } else {
                        values.put(ENABLE_RETURN_HOLD, strings[11]);
                    }
                    values.put(PRD_NAME_ARABIC_LONG_DESCRIPTION, strings[12]);
                    values.put(PRD_IMAGE, strings[13]);
                    values.put(H_LIMIT_PERCENTAGE, strings[14]);
                    values.put(L_LIMIT_PERCENTAGE, strings[15]);
//                    if(strings[0].equals("1")) {
//                        values.put(ENABLE_ORDER_HOLD, "Y");
//                        values.put(ENABLE_SALES_HOLD, "Y");
//                        values.put(ENABLE_RETURN_HOLD, "Y");
//                    }
//                    else
//                    {
//                        values.put(ENABLE_ORDER_HOLD, "N");
//                        values.put(ENABLE_SALES_HOLD, "N");
//                        values.put(ENABLE_RETURN_HOLD, "N");
//                    }
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //   values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    //   values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                else {
                    //values.put(PRD_ID, strings[0]);
                    values.put(PRD_NAME, strings[1]);
                    //values.put(PRD_UPC, strings[2]);
                    values.put(PRD_CAT_ID, strings[2]);
                    values.put(PRD_SCT_ID, strings[3]);
                    values.put(PRD_BRD_ID, strings[4]);
                    values.put(PRD_CODE, strings[5]);
                    values.put(PRD_ITEM_LONG_DESC, strings[6]);
                    values.put(SORT_ID, strings[7]);
                    //values.put(PRD_CASE_PRICE, strings[9]);
                    //values.put(PRD_PIECE_PRICE, strings[10]);
                    values.put(PRD_NAME_ARABIC, strings[8]);
                    if (strings[9].equals("") || strings[9].equals(null)) {
                        values.put(ENABLE_ORDER_HOLD, "N");
                    } else {
                        values.put(ENABLE_ORDER_HOLD, strings[9]);
                    }

                    if (strings[10].equals("") || strings[10].equals(null)) {
                        values.put(ENABLE_SALES_HOLD, "N");
                    } else {
                        values.put(ENABLE_SALES_HOLD, strings[10]);
                    }

                    if (strings[11].equals("") || strings[11].equals(null)) {
                        values.put(ENABLE_RETURN_HOLD, "N");
                    } else {
                        values.put(ENABLE_RETURN_HOLD, strings[11]);
                    }
                    values.put(PRD_NAME_ARABIC_LONG_DESCRIPTION, strings[12]);
                    values.put(PRD_IMAGE, strings[13]);
                    values.put(H_LIMIT_PERCENTAGE, strings[14]);
                    values.put(L_LIMIT_PERCENTAGE, strings[15]);
//                    if(strings[0].equals("1")) {
//                        values.put(ENABLE_ORDER_HOLD, "Y");
//                        values.put(ENABLE_SALES_HOLD, "Y");
//                        values.put(ENABLE_RETURN_HOLD, "Y");
//                    }
//                    else
//                    {
//                        values.put(ENABLE_ORDER_HOLD, "N");
//                        values.put(ENABLE_SALES_HOLD, "N");
//                        values.put(ENABLE_RETURN_HOLD, "N");
//                    }
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }


                if (prdId == 0) {
                    db.insert(TABLE_ROUTE_ITEMS, null, values);
                }else{
                    //db.update(TABLE_ROUTE_ITEMS,values,prdId + " = ?", new String[]{strings[0]});
                    db.update(TABLE_ROUTE_ITEMS,values,"prd_id = "+prdId+"", null);
                    //db.setTransactionSuccessful();
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllRouteItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<RouteItemDataModel> getAllRouteItemData(String cusID) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT b.IsMustSellItem,a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N' and c.cus_id = ? order by CAST(ifnull(a.sort_id,0) as INT)" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    @SuppressLint("Range")
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayType(String cusID, String type) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT b.IsMustSellItem, a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSales(String cusID,String type) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE ifnull(a.EnableSalesHold,'N')='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
        // ifnull(a.EnableSalesHold,'N')='N' and
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSalesWithSuggrested(String cusID, String type) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "inner join tb_SuggestedSalesReq sug on sug.prd_id=a.prd_id "+
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE (h_qty>0 || l_qty>0) and a.EnableSalesHold='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
//    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForSpinner(int count,String query,String cusid) {
//        ArrayList<RouteItemDataModel> model = new ArrayList<>();
////        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id, " +
////                " a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) " +
////                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
////                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
////                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
////                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
////                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
////                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
////                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
////                "tb_promotion p inner join tb_Promo_Qualification "+
////                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
////                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
////                "WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
//        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  a.prd_sct_id,a.prd_name," +
//                "a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) " +
//                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty," +
//                "ifnull(ot.h_uom_id,(" +
//                "        SELECT pru_uom_id " +
//                "        FROM tb_Route_Items_Sel_UOM " +
//                "        WHERE rop_prd_id = a.prd_id " +
//                "        ORDER BY pru_upc DESC " +
//                "        LIMIT 1 " +
//                "    )) as h_uom_id, " +
//                " ifnull(ot.l_uom_id,(" +
//                "        SELECT pru_uom_id " +
//                "        FROM tb_Route_Items_Sel_UOM " +
//                "        WHERE rop_prd_id = a.prd_id " +
//                " AND pru_uom_id NOT IN " +
//                " (SELECT pru_uom_id " +
//                " FROM tb_Route_Items_Sel_UOM " +
//                " WHERE rop_prd_id = a.prd_id " +
//                " ORDER BY pru_upc DESC "+
//                " LIMIT 1) " +
//                "        ORDER BY pru_upc ASC " +
//                "        LIMIT 1 " +
//                "    )) as l_uom_id," +
//                "ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc," +
//                "ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p " +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id " +
//                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                RouteItemDataModel data = new RouteItemDataModel();
//                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
//                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
//                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
//                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
//                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
//                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
//                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
//                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
//
//                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
//                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
//                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
//                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
//                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForSpinner(int count,String query,String cusid) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id,RT1.h_pru_price,RT1.h_uom_name,RT2.l_pru_upc," +
                "RT2.l_pru_uom_id,RT2.l_pru_price,RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
                "Ispromotion FROM tb_Route_Items a  "+
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                "left outer join (  "+

                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
                "tb_Route_Items_Sel_UOM IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
                "on RT1.rop_prd_id= a.prd_id "+


                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
                "IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                "	group BY rop_prd_id) RT2 "+
                "on RT2.rop_prd_id= a.prd_id "+
                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 100 " ;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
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
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrder(int count,String cusid) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id, " +
                " a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) " +
                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N' and  order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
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
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForSpinner_must_sell(int count,String query,String cusid) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id, " +
                " a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) " +
                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N' and b.IsMustSellItem='Y' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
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

//    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSalesForSpinner(int count,String query,String cusid) {
//
//        ArrayList<RouteItemDataModel> model = new ArrayList<>();
//
////        String selectQuery = "SELECT a.prd_id,c.cus_id," +
////                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
////                " as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, " +
////                " ifnull(ot.h_uom_qty,0) " +
////                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id," +
////                "ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
////                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)" +
////                " as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
////                "FROM tb_Route_Items a " +
////                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
////                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
////                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
////                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
////                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
////                " left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
////                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
////                "tb_promotion p inner join tb_Promo_Qualification "+
////                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
////                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
////                "WHERE ifnull(a.EnableSalesHold,'N')='N' "+
////                " and "+query+" and quantity > 0 order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
//        String selectQuery = "SELECT a.prd_id,c.cus_id," +
//                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
//                " as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, " +
//                " ifnull(ot.h_uom_qty,0) " +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty," +
//                "ifnull(ot.h_uom_id,(\n" +
//                "                      SELECT pru_uom_id\n" +
//                "                      FROM tb_Route_Items_Sel_UOM \n" +
//                "                      WHERE rop_prd_id = a.prd_id \n" +
//                "                      ORDER BY pru_upc DESC\n" +
//                "                       LIMIT 1 \n" +
//                "                    )) as h_uom_id,\n" +
//                "\t\t\t\t\tifnull(ot.l_uom_id,(\n" +
//                "                       SELECT pru_uom_id \n" +
//                "                       FROM tb_Route_Items_Sel_UOM \n" +
//                "                     WHERE rop_prd_id = a.prd_id \n" +
//                "                      ORDER BY pru_upc ASC \n" +
//                "                       LIMIT 1 \n" +
//                "                   )) as l_uom_id,"+
//                "ifnull(ot.h_uom_price,0) " +
//                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)" +
//                " as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
//                "FROM tb_Route_Items a " +
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
//                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
//                " left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
//                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
//                "WHERE ifnull(a.EnableSalesHold,'N')='N' "+
//                " and "+query+" and quantity > 0 order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                RouteItemDataModel data = new RouteItemDataModel();
//                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
//                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
//                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
//                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
//                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
//                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
//                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
//                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
//                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
//                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
//
//                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
//                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
//                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
//                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSalesForSpinner(int count,String query,String cusid) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT RT1.h_pru_upc,RT1.h_pru_uom_id,RT1.h_pru_price,RT1.h_uom_name,RT2.l_pru_upc,RT2.l_pru_uom_id,RT2.l_pru_price,RT2.l_uom_name,a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.weighing_item, " +
                " ifnull(ot.h_uom_qty,0) " +
                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty," +
                "ifnull(ot.h_uom_price,0) " +
                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)" +
                " as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
                "FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                " left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                "left outer join (  "+
                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
                "tb_Route_Items_Sel_UOM IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
                "on RT1.rop_prd_id= a.prd_id "+
                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
                "IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                "	group BY rop_prd_id) RT2 "+
                "on RT2.rop_prd_id= a.prd_id "+
                "WHERE ifnull(a.EnableSalesHold,'N')='N' "+
                " and "+query+" and quantity > 0 order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 100 " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));

                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));


                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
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

    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSalesForSpinnerMustell(int count,String query,String cusid) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.weighing_item " +
                " ifnull(ot.h_uom_qty,0) " +
                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id," +
                "ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)" +
                " as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion "+
                "FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                " left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE ifnull(a.EnableSalesHold,'N')='N' "+
                " and b.IsMustSellItem='Y' and "+query+" and quantity > 0 order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
        //and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)";
        // ifnull(a.EnableSalesHold,'N')='N' and
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));

                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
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

    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeSalesForSpinnersales(int count,String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String selectQuery = "SELECT a.prd_id,c.cus_id," +
//                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
//                " as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, " +
//                " ifnull(ot.h_uom_qty,0) " +
//                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,e.pru_uom_id) as h_uom_id," +
//                "ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
//                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)" +
//                " as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc "+
//                "FROM tb_Route_Items a " +
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                "inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id  " +
//                //"left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id
//                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
//                "left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
//                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
//                "WHERE ifnull(a.EnableSalesHold,'N')='N' "+
//                " and "+query+" and quantity > 0 order by CAST(ifnull(a.sort_id,0) as INT)" ;

        String selectQuery = "SELECT a.prd_id,c.cus_id,b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id," +
                "a.prd_sct_id,a.prd_brd_id,a.prd_NameArabic,a.prd_code,ifnull(e.pru_uom_id,0) as" +
                " h_uom_id,ifnull(e.pru_price,0)  as h_uom_price,ifnull(e.pru_upc,0)" +
                " as h_uom_upc,e.is_chargable FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                " inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id " +
                " WHERE ifnull(a.EnableSalesHold,'N')='N'  and "+query +
                " and quantity > 0 group by a.prd_id order by CAST(ifnull(a.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setIsChargable(cursor.getString(cursor.getColumnIndex("is_chargable")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));

                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataRequiredParts(String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id,a.prd_name,a.prd_cat_id," +
                "a.prd_sct_id,a.prd_brd_id,a.prd_NameArabic,a.prd_code,ifnull(e.pru_uom_id,0) as" +
                " h_uom_id" +
                " FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id " +
                " WHERE "+query +
                " group by a.prd_id order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 10";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }





    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrder(String cusID,String type) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT b.IsMustSellItem,a.prd_id,c.cus_id, " +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.prd_Image,a.prd_item_long_desc  FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForReturn(String cusID) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableReturnHold='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForReturnnew(String cusID,String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,a.Spec,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.weighing_item FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableReturnHold='N' and c.cus_id = ? " + query + "  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeWithSuggestedOrder(String cusID,String type) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.prd_Image,a.prd_item_long_desc FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "inner join tb_SuggestedOrderReq s on s.prd_id=a.prd_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE (h_qty>0 || l_qty>0) and  a.EnableOrderHold='N' and c.cus_id = ?  order by CAST(ifnull(a.sort_id,0) as INT)" ;
//and f.payment_type = ?

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getAllRouteItemDataNew(String cusID) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query


        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0)" +
                " as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE c.cus_id = ? order by CAST(ifnull(a.sort_id,0) as INT)" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String getvatpercentage(String cusID,String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";//ifnull(f.pld_CasePrice,a.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,a.prd_piece_price) prd_piece_price
        String selectQuery = "SELECT a.prd_id,c.cus_id,b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = ++++b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE c.cus_id = '"+cusID+"' and b.prd_id='"+itmiD+"'"  ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String vatperc="0";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                vatperc=cursor.getString(cursor.getColumnIndex("pmd_VATPerc"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return vatperc;
    }
    public static ArrayList<CustomerItemDataModel> getAllItemDataForFoc(String cusID) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,ifnull(g.quantity,0) as focquantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "left join tb_Foc g on g.itm_id= a.prd_id and g.customer_code=d.customer_id " +
                "WHERE c.cus_id = ? order by CAST(a.sort_id as INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerItemDataModel> getAllItemDataForFocWithPayType(String cusID) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT a.weighing_item,a.prd_code,a.prd_id,c.cus_id," +
                "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,ifnull(g.quantity,0) as focquantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "inner join tb_Foc g on g.itm_id= a.prd_id and g.customer_code=d.customer_id " +
                "WHERE  a.EnableSalesHold='N' and c.cus_id = ? order by CAST(a.sort_id as INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getItemCasePrice(String cusID, String prdID) {
        String itmPrice = "0";

        // Select All Query
        String selectQuery = "SELECT ifnull(f.pld_CasePrice,a.prd_case_price) prd_case_price FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = A.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE c.cus_id = ? and a.prd_id = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                itmPrice = cursor.getString(cursor.getColumnIndex("prd_case_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return itmPrice;
    }
    public static String getItemPiecePrice(String cusID, String prdID) {
        String itmPrice = "0";

        // Select All Query
        String selectQuery = "SELECT ifnull(f.pld_PiecePrice,a.prd_piece_price) prd_piece_price FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = A.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE c.cus_id = ? and a.prd_id = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                itmPrice = cursor.getString(cursor.getColumnIndex("prd_piece_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return itmPrice;
    }
    public static String getSingleItemName(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getCatIdByPrdId(String prdID) {
        String Catid = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                Catid = cursor.getString(cursor.getColumnIndex(PRD_CAT_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return Catid;
    }
    public static String getSubCatIdByPrdId(String prdID) {
        String subCatid = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                subCatid = cursor.getString(cursor.getColumnIndex(PRD_SCT_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return subCatid;
    }
    public static String getSingleArabicItemName(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getSingleArabicItemNameUsingCode(String prdCode) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_CODE + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getSingleItemCode(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_CODE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getSingleItemCode(SQLiteDatabase db,String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_CODE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return prdName;
    }

//    public static String getSingleItemPrice(String cusID, String itemID) {
//        String itmPrice = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + CUS_ID + " = ?" +
//                " AND " + ITEM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, itemID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmPrice = cursor.getString(cursor.getColumnIndex(CIP_PRICE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmPrice;
//    }
//    public static String getItemCasePrice(String cusID, String itemID) {
//        String itmPrice = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + CUS_ID + " = ?" +
//                " AND " + ITEM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, itemID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmPrice = cursor.getString(cursor.getColumnIndex(PHD_CASEPRICE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmPrice;
//    }
//    public static String getItemPiecePrice(String cusID, String itemID) {
//        String itmPrice = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + CUS_ID + " = ?" +
//                " AND " + ITEM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, itemID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmPrice = cursor.getString(cursor.getColumnIndex(PHD_PIECEPRICE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmPrice;
//    }

    public static String getPrdUpc(String prdID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //prdUPC = cursor.getString(cursor.getColumnIndex(PRD_UPC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdUPC;
    }

//    public static String getSingleItemSortOrder(String cusID, String itemID) {
//        String itmOrder = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + CUS_ID + " = ?" +
//                " AND " + ITEM_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, itemID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmOrder = cursor.getString(cursor.getColumnIndex(ITEM_SORT_ORDER));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmOrder;
//    }
//


    public static int IsItemExits(String prdID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;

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
    public static ArrayList<RouteItemDataModel> getFilteredItems(String Query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + Query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setPrd_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OutOfStockDBModel> getAllProducts4OutOfStock(String customerId) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT P.prd_id,P.prd_name,P.prd_brd_id,P.prd_cat_id,P.prd_sct_id,P.prd_code,C.cat_code,C.cat_name,SC.sct_code,SC.sct_name,B.brand_name,CI.rcs_cus_ID " +
                        "from tb_Route_Items P inner join tb_Category C on P.prd_cat_id = C.cat_id " +
                        "inner join tb_Sub_Category SC on SC.sct_id = P.prd_sct_id " +
                        "inner join tb_Customer_Items CI on CI.prd_id = P.prd_id " +
                        "inner join tb_Brand B on B.brand_id = P.prd_brd_id where CI.rcs_cus_ID = ? " +
                        "group by P.prd_id,P.prd_name,P.prd_cat_id,P.prd_sct_id,P.prd_brd_id,P.prd_code,CI.rcs_cus_ID";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("rcs_cus_ID")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItems() {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Route_Items order by CAST(ifnull(sort_id,0) as INT)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
//    public static ArrayList<RouteItemDataModel> getAllRouteItemsPagination(int count,String query) {
//
//        ArrayList<RouteItemDataModel> model = new ArrayList<>();
//        // Select All Query
////        String selectQuery = "SELECT prd_id,prd_name,prd_cat_id,prd_sct_id,prd_NameArabic FROM tb_Route_Items a" +
////                "  "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
//        String selectQuery = "SELECT prd_id,prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
//                "ifnull(ot.higher_uom_id,0) as higher_uom_id,ifnull(ot.lower_uom_id,0) as lower_uom_id," +
//                "ifnull(ot.lower_uom_upc,0) as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(ot.higher_uom_name,0) as higher_uom_name," +
//                "ifnull(ot.higher_uom_id,(" +
//                "        SELECT pru_uom_id " +
//                "        FROM tb_Route_Items_Sel_UOM " +
//                "        WHERE rop_prd_id = a.prd_id " +
//                "        ORDER BY pru_upc DESC " +
//                "        LIMIT 1 " +
//                "    )) as h_uom_id, " +
//                "ifnull(ot.lower_uom_id,(" +
//                "        SELECT pru_uom_id " +
//                "        FROM tb_Route_Items_Sel_UOM " +
//                "        WHERE rop_prd_id = a.prd_id " +
//                " AND pru_uom_id NOT IN " +
//                " (SELECT pru_uom_id " +
//                " FROM tb_Route_Items_Sel_UOM " +
//                " WHERE rop_prd_id = a.prd_id " +
//                " ORDER BY pru_upc DESC "+
//                 " LIMIT 1) " +
//                " ORDER BY pru_upc ASC " +
//                " LIMIT 1 " +
//                " )) as l_uom_id," +
//                "ifnull(ot.lower_uom_name,0) as lower_uom_name FROM tb_Route_Items a "+
//                "left outer join tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id " +query+
//                " order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  " ;
//
//        Log.d("select",selectQuery);
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                RouteItemDataModel data = new RouteItemDataModel();
//                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
//                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
//                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
//                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
//                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
//                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
//                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
//                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
////                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
////                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//
//                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
//                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
//                model.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return model;
//    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemsPagination(int count,String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT prd_id,prd_name,prd_cat_id,prd_sct_id,prd_NameArabic FROM tb_Route_Items a" +
//                "  "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
        String selectQuery = "SELECT  RT1.h_pru_upc,RT1.h_pru_uom_id,RT1.h_pru_price,RT1.h_uom_name,RT2.l_pru_upc, " +
                "RT2.l_pru_uom_id,RT2.l_pru_price,RT2.l_uom_name,prd_id,prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
                "ifnull(ot.higher_uom_id,0) as higher_uom_id,ifnull(ot.lower_uom_id,0) as lower_uom_id," +
                "ifnull(ot.lower_uom_upc,0) as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc " +
                " FROM tb_Route_Items a "+
                "left outer join tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id " +
                " left outer join (  "+
                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
                "tb_Route_Items_Sel_UOM IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
                "on RT1.rop_prd_id= a.prd_id "+
                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
                "IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                "	group BY rop_prd_id) RT2 "+
                "on RT2.rop_prd_id= a.prd_id "+
                " " +query+
                " order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 100  " ;

        //"and iu.pru_uom_id not in( " +
        //" select pru_uom_id from(select MAX(cast(pru_upc as INTEGER)) as h_pru_upc,pru_uom_id from " +
        //"                tb_Route_Items_Sel_UOM IU " +
        //"                inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id  group BY rop_prd_id )A )" +

        Log.d("select",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
               // data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
               // data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemsWithSuggestLoadReq() {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT rt.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id,rt.prd_NameArabic order by CAST(ifnull(sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getAllRouteItemsWithSuggestLoadReqNew(int count,String query1,String query2)  {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String selectQuery ="SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_name,a.prd_code,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,a.prd_NameArabic,-1 as sort_id,\n" +
//                "ifnull(ot.case_qty,slr.h_qty) as case_qty,ifnull(ot.piece_qty,slr.l_qty) as piece_qty,ifnull(ot.higher_uom_id,slr.h_uom) as higher_uom_id,\n" +
//                "ifnull(ot.lower_uom_id,slr.l_uom) as lower_uom_id,\n" +
//                "RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
//                "RT1.h_uom_name as higher_uom_name,RT2.l_uom_name  as lower_uom_name,RT1.h_pru_price as case_price,\n" +
//                "RT2.l_pru_price as piece_price,ifnull(e.quantity,0) as quantity FROM tb_SuggestedLoadREq slr  \n" +
//                "inner join tb_Route_Items a on slr.prd_id=a.prd_id \n" +
//                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = slr.prd_id   \n" +
//                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= a.prd_id\n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id " +query1+
//                " union   \n" +
//                " SELECT prd_id,prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,sort_id,ifnull(ot.case_qty,0) as case_qty,\n" +
//                " ifnull(ot.piece_qty,0) as piece_qty, \n" +
//                " RT1.h_pru_uom_id as higher_uom_id, RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
//                " RT1.h_uom_name as higher_uom_name,RT2.l_uom_name  as lower_uom_name,RT1.h_pru_price as case_price,\n" +
//                " RT2.l_pru_price as piece_price,ifnull(e.quantity,0) as quantity FROM tb_Route_Items a \n" +
//                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
//                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id   \n" +
//                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
//                " RT1.rop_prd_id= a.prd_id\n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
//                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " where prd_id not in(select prd_id from tb_SuggestedLoadREq ) "+query2+" )A order by CAST(ifnull(sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B ";
        String selectQuery = "SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock from (select A.* FROM (SELECT a.prd_id,a.prd_name,a.prd_code,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,a.prd_NameArabic,-1 as sort_id,\n" +
                "ifnull(ot.case_qty,slr.h_qty) as case_qty,ifnull(ot.piece_qty,slr.l_qty) as piece_qty,ifnull(ot.higher_uom_id,slr.h_uom) as higher_uom_id,\n" +
                "ifnull(ot.lower_uom_id,ifnull(slr.l_uom,'0')) as lower_uom_id,\n" +
                "ifnull(RT2.l_pru_upc,'0') as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "RT1.h_uom_name as higher_uom_name,ifnull(RT2.l_uom_name,'0') as lower_uom_name,RT1.h_pru_price as case_price,\n" +
                "ifnull(RT2.l_pru_price,'0.00') as piece_price,ifnull(e.quantity,0) as quantity,a.weighing_item  FROM tb_SuggestedLoadREq slr  \n" +
                "inner join tb_Route_Items a on slr.prd_id=a.prd_id \n" +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = slr.prd_id   \n" +
                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
                " \n" +
                " left outer join (  select IU.id as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id )\n" +
                " RT1 on RT1.rop_prd_id= a.prd_id  and RT1.h_pru_uom_id= slr.h_uom\n" +
                " \n" +
                " left outer join (select IU.id  as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,\n" +
                " pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " ) RT2 on RT2.rop_prd_id= a.prd_id  and RT2.l_pru_uom_id= slr.l_uom " +query1+
                " union   \n" +
                " SELECT prd_id,prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,sort_id,ifnull(ot.case_qty,0) as case_qty,\n" +
                " ifnull(ot.piece_qty,0) as piece_qty, \n" +
                " RT1.h_pru_uom_id as higher_uom_id, RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                " RT1.h_uom_name as higher_uom_name,RT2.l_uom_name  as lower_uom_name,RT1.h_pru_price as case_price,\n" +
                " RT2.l_pru_price as piece_price,ifnull(e.quantity,0) as quantity,a.weighing_item  FROM tb_Route_Items a \n" +
                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id   \n" +
                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= a.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                " where prd_id not in(select prd_id from tb_SuggestedLoadREq ) "+query2+"  )A order by CAST(ifnull(sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("piece_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<ItemDataModel> getAllRouteItems2() {

        ArrayList<ItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Route_Items order by CAST(ifnull(sort_id,0) as INT)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemDataModel data = new ItemDataModel();
                data.setItem_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<OutOfStockDBModel> getAllCustomerProductList(String customerId,String routeType) {
        // Decide which table to use for frequently bought items
        String freqTableName = "tb_Frequently_Bought_Items";
        if ("OR".equalsIgnoreCase(routeType) || "OA".equalsIgnoreCase(routeType) || "DL".equalsIgnoreCase(routeType)) {
            freqTableName = "tb_Frequently_Bought_Items_Order";
        }


        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();

        String selectQuery =
                " SELECT P.EnableSalesHold, P.EnableOrderHold, P.EnableReturnHold, " +
                        " P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_brd_id, P.prd_cat_id, " +
                        " P.prd_sct_id, P.prd_code, C.cat_code, C.cat_name, C.cat_NameArabic, " +
                        " SC.sct_code, SC.sct_name, SC.sct_NameArabic, " +
                        " B.brand_name, B.brd_NameArabic, d.customer_id, b.IsMustSellItem, " +
                        " IFNULL(PRM.promotion,'0') AS Ispromotion, " +
                        " CASE WHEN F.prd_ID IS NOT NULL THEN 1 ELSE 0 END AS rcs_freqbought " +
                        " FROM tb_Route_Items P " +
                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
                        " LEFT OUTER JOIN ( " +
                        "     SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                        "     FROM tb_promotion pr " +
                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
                        "     WHERE pr.rcp_cus_id = ? " +   // 1st parameter: cusid
                        " ) PRM ON PRM.promotion = P.prd_id " +
                        " LEFT JOIN " + freqTableName +" F ON F.prd_ID = P.prd_id AND F.cus_ID = d.customer_id " +
                        " INNER JOIN tb_Category C ON P.prd_cat_id = C.cat_id " +
                        " INNER JOIN tb_Sub_Category SC ON SC.sct_id = P.prd_sct_id " +
                        " INNER JOIN tb_Brand B ON B.brand_id = P.prd_brd_id " +
                        " WHERE d.customer_id = ? " +       // 2nd parameter: same cusid
                        " ORDER BY CAST(P.sort_id AS INT)";

        // Select All Query
//        String selectQuery =
//                " SELECT P.EnableSalesHold,P.EnableOrderHold,P.EnableReturnHold,P.prd_id,P.prd_name,P.prd_NameArabic,P.prd_brd_id,P.prd_cat_id,P.prd_sct_id,P.prd_code,C.cat_code,C.cat_name,C.cat_NameArabic,SC.sct_code," +
//                        "SC.sct_name,SC.sct_NameArabic,B.brand_name,B.brd_NameArabic,d.customer_id,b.IsMustSellItem " +
//                        " from tb_Route_Items P inner join " +
//                        "tb_cus_map_detail b ON  b.prd_id = P.prd_id " +
//                        " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                        " inner join tb_Customer d on d.customer_id=c.cus_id " +
//                        " inner join tb_Category C on P.prd_cat_id = C.cat_id " +
//                        " inner join tb_Sub_Category SC on SC.sct_id = P.prd_sct_id " +
//                        " inner join tb_Brand B on B.brand_id = P.prd_brd_id where d.customer_id = ? order by CAST(P.sort_id as INT)" ;
//        String selectQuery =
//                " SELECT P.EnableSalesHold, P.EnableOrderHold, P.EnableReturnHold, " +
//                        " P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_brd_id, P.prd_cat_id, " +
//                        " P.prd_sct_id, P.prd_code, C.cat_code, C.cat_name, C.cat_NameArabic, " +
//                        " SC.sct_code, SC.sct_name, SC.sct_NameArabic, " +
//                        " B.brand_name, B.brd_NameArabic, d.customer_id, b.IsMustSellItem, " +
//                        " ifnull(PRM.promotion,'0') as Ispromotion " +
//                        " FROM tb_Route_Items P " +
//                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
//                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
//                        " LEFT OUTER JOIN ( " +
//                        "     SELECT DISTINCT ifnull(pq.qld_prd_id,'0') AS promotion " +
//                        "     FROM tb_promotion pr " +
//                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
//                        "     WHERE pr.rcp_cus_id = ? " +   // 👈 pass cusid dynamically
//                        " ) PRM ON PRM.promotion = P.prd_id " +
//                        " INNER JOIN tb_Category C ON P.prd_cat_id = C.cat_id " +
//                        " INNER JOIN tb_Sub_Category SC ON SC.sct_id = P.prd_sct_id " +
//                        " INNER JOIN tb_Brand B ON B.brand_id = P.prd_brd_id " +
//                        " WHERE d.customer_id = ? " +       // 👈 second parameter
//                        " ORDER BY CAST(P.sort_id AS INT)";


        Log.d("selectquery",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCat_Name_arabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSub_Name_arabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnableOrderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnableReturnshold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setIs_must_sell(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setIsFreqBoughtitem(cursor.getString(cursor.getColumnIndex("rcs_freqbought")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static ArrayList<OutOfStockDBModel> getMustSellProductListByCusId(String customerId) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();

        String selectQuery =
                " SELECT P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_code , " +
                        "  d.customer_id, b.IsMustSellItem, " +
                        " IFNULL(PRM.promotion,'0') AS Ispromotion " +
                        " FROM tb_Route_Items P " +
                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
                        " LEFT OUTER JOIN ( " +
                        "     SELECT DISTINCT IFNULL(pq.qld_prd_id,'0') AS promotion " +
                        "     FROM tb_promotion pr " +
                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
                        "     WHERE pr.rcp_cus_id = ? " +   // 1st parameter: cusid
                        " ) PRM ON PRM.promotion = P.prd_id " +
                        " WHERE d.customer_id = ? " +       // 2nd parameter: same cusid
                        " ORDER BY CAST(P.sort_id AS INT)";


        Log.d("selectquery",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setIs_must_sell(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }


    public static ArrayList<OutOfStockDBModel> getAllInventoryItemDataNew(String cusID,String locid,String transid) {

        ArrayList<OutOfStockDBModel> model = new ArrayList<>();

        String selectQuery = "Select A.*,ifnull(B.total_qty,'0') as total_qty,ifnull(C.isdone,'N') as isdone from "+
        " (SELECT a.prd_id,c.cus_id,f.pru_uom_id,a.prd_name,br.brand_name,br.brd_NameArabic," +
                "a.prd_brd_id,a.prd_NameArabic,a.prd_code, "+
                "i.uom_name,a.prd_cat_id,a.prd_sct_id,a.prd_cat_id,a.sort_id FROM tb_Route_Items a "+
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Category C on a.prd_cat_id = C.cat_id " +
                "inner join tb_Sub_Category SC on SC.sct_id = a.prd_sct_id " +
                "inner join tb_Brand br on br.brand_id = a.prd_brd_id " +
                "inner join tb_Route_Items_Sel_UOM f ON f.rop_prd_id = a.prd_id " +
                "inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
                "WHERE c.cus_id = "+cusID+" ) A "+
        "left OUTER JOIN  "+
                "(select a.prd_id,a.uom_id,a.total_qty,a.location_id from tb_inventory_product_heder a " +
                        " where a.transaction_id = "+transid+" "+
                 "and  a.location_id = "+locid+" "+
                ") B on A.prd_id=B.prd_id and A.pru_uom_id=B.uom_id "+
                "left OUTER JOIN  (select d.prd_id,d.uom_id,d.quantity,d.exp_date,d.batch_code,IFNULL(d.loc_id,'N') AS isdone  from tb_inventory_product_detail d where " +
                "d.transaction_id = "+transid+" " +
                " and d.loc_id = "+locid+")C on   C.uom_id=B.uom_id  and C.prd_id =B.prd_id "+
        "order by CAST(ifnull(A.sort_id,0) as INT)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCpr_uom_ID(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setUom_name(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setTot_qty(cursor.getString(cursor.getColumnIndex("total_qty")));
                data.setIsdone(cursor.getString(cursor.getColumnIndex("isdone")));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<OutOfStockDBModel> getAllInventoryItemData(String cusID) {

        ArrayList<OutOfStockDBModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,c.cus_id,f.pru_uom_id,a.prd_name,br.brand_name,br.brd_NameArabic,a.prd_brd_id,a.prd_NameArabic,a.prd_code,i.uom_name,a.prd_cat_id,a.prd_sct_id,a.prd_cat_id FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Category C on a.prd_cat_id = C.cat_id " +
                "inner join tb_Sub_Category SC on SC.sct_id = a.prd_sct_id " +
                "inner join tb_Brand br on br.brand_id = a.prd_brd_id " +
                "inner join tb_Route_Items_Sel_UOM f ON f.rop_prd_id = a.prd_id " +
                "inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
                "WHERE c.cus_id = ? order by CAST(ifnull(a.sort_id,0) as INT)" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCpr_uom_ID(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setUom_name(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getSingleItemDesc(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_ITEM_LONG_DESC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getSingleItemDescArabic(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC_LONG_DESCRIPTION));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getItmImage(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("prd_Image"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static ArrayList<CustomerItemDataModel> getAllCustomerProductsItemPrice(String customerId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

//        String selectQuery ="SELECT DISTINCT c.cus_id,rt.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id, rt.prd_brd_id, rt.prd_code, rt.prd_NameArabic,br.brand_name,br.brd_NameArabic from tb_Route_Items rt " +
//                "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                "inner join tb_Brand br on br.brand_id = rt.prd_brd_id " +
//                "inner join tb_competitorBrand cb on  cb.com_brd_ID = br.brand_id   where c.cus_id = "+customerId+" ";
        String selectQuery ="SELECT DISTINCT c.cus_id,rt.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id, " +
                "rt.prd_brd_id, rt.prd_code, rt.prd_NameArabic,br.brand_name,br.brd_NameArabic," +
                "sct.sct_name,sct_NameArabic,ct.cat_name,ct.cat_NameArabic from tb_Route_Items rt " +
                "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Brand br on br.brand_id = rt.prd_brd_id " +
                "inner join tb_sub_category sct on sct.sct_id=rt.prd_sct_id "+
        "inner join tb_category ct on ct.cat_id=rt.prd_cat_id "+
                "where c.cus_id = "+customerId+" ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }

    public static ArrayList<CustomerItemDataModel> getAllCustomerProductsItemPriceForDbFilteration(String customerId,String query) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

//        String selectQuery ="SELECT DISTINCT c.cus_id,rt.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id, rt.prd_brd_id, rt.prd_code, rt.prd_NameArabic,br.brand_name,br.brd_NameArabic from tb_Route_Items rt " +
//                "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                "inner join tb_Brand br on br.brand_id = rt.prd_brd_id " +
//                "inner join tb_competitorBrand cb on  cb.com_brd_ID = br.brand_id   where c.cus_id = "+customerId+" ";
        String selectQuery ="SELECT DISTINCT c.cus_id,rt.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id, " +
                "rt.prd_brd_id, rt.prd_code, rt.prd_NameArabic,br.brand_name,br.brd_NameArabic," +
                "sct.sct_name,sct_NameArabic,ct.cat_name,ct.cat_NameArabic from tb_Route_Items rt " +
                "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Brand br on br.brand_id = rt.prd_brd_id " +
                "inner join tb_sub_category sct on sct.sct_id=rt.prd_sct_id "+
                "inner join tb_category ct on ct.cat_id=rt.prd_cat_id "+
                "where c.cus_id = "+customerId+" and "+query+" order by CAST(ifnull(rt.sort_id,0) as INT)" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }


    public static ArrayList<CustomerItemDataModel> getAllCustomerProducts2(String customerId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery =
                "SELECT  c.cus_id, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic from tb_Route_Items rt " +
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where c.cus_id ='"+ customerId +"' order by cus_id DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }
    public static ArrayList<CustomerItemDataModel> getAllCustomerProducts3(String customerId,String transactionid) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery =
                "SELECT  c.cus_id, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic "+"" +
                        ",ifnull(ia.is_available,'0') as 'is_available',ifnull(ia.remark,'') as 'remark',ifnull(ia.rsn_id,'') as 'rsn_id' from tb_Route_Items rt " +
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id "+
                        "left outer join tb_item_availability ia on ia.prd_id= rt.prd_id  and ia.transaction_id="+transactionid+" "+
                        " where c.cus_id ='"+ customerId +"' order by c.cus_id DESC";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));


                data.setIs_available(cursor.getString(cursor.getColumnIndex("is_available")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_id")));


                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }
    public static ArrayList<CustomerItemDataModel> getAllCustomerProductsIADbFilter(String customerId,String transactionid,String query,int count) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery =
                "SELECT  c.cus_id, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic "+"" +
                        ",ifnull(ia.is_available,'0') as 'is_available',ifnull(ia.remark,'') as 'remark',ifnull(ia.rsn_id,'') as 'rsn_id',ifnull(tb.stock,ia.stock) as 'stock' from tb_Route_Items rt " +
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id "+
                        "left outer join tb_item_availability ia on ia.prd_id= rt.prd_id  and ia.transaction_id="+transactionid+" "+
                        " left outer join tb_item_availability_temp tb on tb.prd_id=rt.prd_id\n"+
                        " where c.cus_id ='"+ customerId +"' "+query+" order by c.cus_id DESC LIMIT 50 OFFSET ("+count+" - 1) * 50 ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));


                data.setIs_available(cursor.getString(cursor.getColumnIndex("is_available")));
                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_id")));
                data.setStock(cursor.getString(cursor.getColumnIndex("stock")));


                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }
    public static ArrayList<CustomerItemDataModel> getAllCustomerProductsPricing(String customerId, String brandId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT c.cus_id,rt.prd_name,rt.prd_NameArabic,rt.prd_code,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id,rt.prd_id" +
                        " from  tb_Route_Items rt "+
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where c.cus_id = '"+customerId+"' AND  B.brand_id = '"+brandId+"' "+
                        "order by CAST(ifnull(rt.sort_id,0) as INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    @SuppressLint("Range")
    public static ArrayList<CustomerItemDataModel> getAllCustomerProductsPricingWithoutBrand(String customerId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT B.brand_name,B.brd_NameArabic,C.cat_name,C.cat_NameArabic,S.sct_name,S.sct_NameArabic,c.cus_id,rt.prd_name,rt.prd_NameArabic,rt.prd_code,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id,rt.prd_id" +
                        " from  tb_Route_Items rt "+
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where rt.EnableOrderHold = 'N' and c.cus_id = '"+customerId+"'  "+
                        "order by CAST(ifnull(rt.sort_id,0) as INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static float getItemAvailabilityCount(String cusId) {
        float amount = 0;

        String selectQuery =
                "SELECT P.prd_id,P.prd_name,P.prd_NameArabic,P.prd_brd_id,P.prd_cat_id,P.prd_sct_id,P.prd_code,c.cus_id,SC.sct_NameArabic,C.cat_NameArabic,C.cat_Code,SC.sct_Code  from tb_Route_Items P " +
                        "inner join tb_cus_map_detail b ON  b.prd_id = P.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Category C on P.prd_cat_id = C.cat_id " +
                        "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_id " +
                        "where c.cus_id = ? " +
                        "group by P.prd_id,P.prd_name,P.prd_cat_id,P.prd_sct_id,P.prd_brd_id,P.prd_code,P.prd_NameArabic";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusId});
        amount = cursor.getCount();
        cursor.close();
        db.close();
        return amount;


    }
    public static String isItemExits() {
        String item = "0";

        String sumQuery = "SELECT 1 from  tb_Route_Items";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                item = "1";
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return item;
    }
    public static int IsItemExistsInDb(String prdID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdID});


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

    public static ArrayList<CustomerItemDataModel> getAllCustomerProducts2ForAhHome() {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

//        String selectQuery =
//                "SELECT  c.cus_id, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
//                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic from tb_Route_Items rt " +
//                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
//                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
//                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
//                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id " ;

        String selectQuery =
                "SELECT   rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic from tb_Route_Items rt " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id " +
                        "group by rt.prd_id order by rt.prd_id ";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }

    public static Integer getmustsell_with_vanstk_with_qty(String cus_id) {
        Integer count1 = 0;
        // Select All Query
        String selectQuery = "select count(*) as count1 from  tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id \n" +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id \n" +
                "left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                " where d.Customer_id="+cus_id+" and b.IsMustSellItem='Y' and e.quantity>0 AND (ifnull(ot.l_uom_qty,'0')<>'0' " +
                " or  ifnull(ot.h_uom_qty,'0')<>'0')";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count1;
    }
    public static Integer getmustsell_with_vanstk_without_qty(String cus_id) {
        Integer count1 = 0;
        // Select All Query
        String selectQuery = "select count(*) as count1 from  tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                " where d.Customer_id="+cus_id+" and b.IsMustSellItem='Y' and e.quantity>0 AND (ifnull(ot.l_uom_qty,'0')='0' " +
                " and  ifnull(ot.h_uom_qty,'0')='0')";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count1;
    }
    public static Integer getmustsell_with_vanstk(String cus_id) {
        Integer count1 = 0;
        // Select All Query
        String selectQuery = "select count(*) as count1 from  tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                " where d.Customer_id="+cus_id+" and b.IsMustSellItem='Y' and e.quantity>0 ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count1;
    }
    public static Integer getmustsell_item_count(String cus_id) {
        Integer count1 = 0;
        // Select All Query
        String selectQuery = "select count(*) as count1 from  tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                "left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id  " +
                " where d.Customer_id="+cus_id+" and b.IsMustSellItem='Y' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return count1;
    }
    public static String getPrdHigherPercent(String prdID) {
        String higherPercent = "0";
        // Select All Query
        String selectQuery = "SELECT HLimitPercentage FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                higherPercent = cursor.getString(cursor.getColumnIndex("HLimitPercentage"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return higherPercent;
    }
    public static String getPrdLowerPercent(String prdID) {
        String lowerPercent = "0";
        // Select All Query
        String selectQuery = "SELECT LLimitPercentage FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                lowerPercent = cursor.getString(cursor.getColumnIndex("LLimitPercentage"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return lowerPercent;
    }
    @SuppressLint("Range")
    public static ArrayList<RouteItemDataModel> getAllRouteItemDataInvReconfirmation() {

        int k = 0;
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String selectQuery = "SELECT a.prd_id,c.cus_id,a.prd_item_long_desc,"+
//                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " ;
        String selectQuery = "SELECT a.prd_id,a.prd_item_long_desc,"+
                "a.prd_name,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.spec,a.weighing_item FROM tb_Route_Items a " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex(PRD_ITEM_LONG_DESC)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));

                data.setIndex(k);
                model.add(data);
                k++;
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnRequestDetailDataModel> getAllRouteItemDataForRetReq(String customer_id) {

        ArrayList<ReturnRequestDetailDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT a.prd_id,a.prd_id,c.cus_id,a.prd_item_long_desc,"+
                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID" +
                "  WHERE d.customer_id"+ "=?" ;
//        String selectQuery = "SELECT a.prd_id,a.prd_item_long_desc,"+
//                "a.prd_name,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code FROM tb_Route_Items a " ;
//        String selectQuery = "SELECT a.prd_id,c.cus_id," +
//                " b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code,a.prd_Image,a.prd_item_long_desc  FROM tb_Route_Items a " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id WHERE c.cus_id"+ "=?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{customer_id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnRequestDetailDataModel data = new ReturnRequestDetailDataModel();
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getAllRouteItemDataForReturn(int count,String query,String customer_id) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
//        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id, " +
//                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc," +
//                "a.prd_code,ifnull(ot.h_uom_qty,0)as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty," +
//                "ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id," +
//                "ifnull(ot.h_uom_price,0) as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price," +
//                " ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem" +
//                " FROM tb_Route_Items a inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join" +
//                " tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
//                "WHERE a.EnableOrderHold='N' AND d.Customer_id "+ "=?"  +
//                "order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;
        // Open database for Read / Write
        String selectQuery = "select a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id, " +
                " a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) " +
                " as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) " +
                " as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+customer_id+") PRM on PRM.promotion=a.prd_id "+
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE a.EnableOrderHold='N'  "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 " ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
            //    data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForSpinnerRet(int count,String query,String cusid) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id,RT1.h_pru_price,RT1.h_uom_name,RT2.l_pru_upc," +
                "RT2.l_pru_uom_id,RT2.l_pru_price,RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name,a.Spec," +
                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,a.weighing_item,  "+
                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,ifnull(ot.image_data,null) as image_data,ifnull(ot.reason,0) as reason,b.IsMustSellItem,ifnull(promotion,'0') as " +
                "Ispromotion FROM tb_Route_Items a  "+
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
                "left outer join tb_temp_ret_request ot on ot.cld_itm_id = a.prd_id "+
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                "left outer join (  "+

                "select max(cast(pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,pru_return_price as" +
                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
                "tb_Route_Items_Sel_UOM IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
                "on RT1.rop_prd_id= a.prd_id "+


                "left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc',IU.id  as lid ,pru_uom_id as l_pru_uom_id," +
                "pru_return_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
                "IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                "	group BY rop_prd_id) RT2 "+
                "on RT2.rop_prd_id= a.prd_id "+
                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 100 " ;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex("image_data")));
                data.setReasonId(cursor.getString(cursor.getColumnIndex("reason")));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllItemNewOrderold(int count,String query,String cusid,String payType) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusid+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
//        String secondQuery = "CREATE TABLE FinalItemPriceOrder AS " +
//                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
//                "from " +
//                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
//                " from " +
//                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
//                " ) A " +
//                " left outer join TEMPSpecialPriceOrder B " +
//                " ON B.prd_id=A.rop_prd_id " +
//                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
//                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
//                " group by pru_uom_id,pru_price "+
//                " order by cast(IM.pru_upc as int) desc";


//        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price," +
//                "RT1.h_uom_name,RT2.l_pru_upc," +
//                "RT2.l_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
//                "RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
//                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
//                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
//                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
//                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
//                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
//                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
//                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
//                "Ispromotion FROM tb_Route_Items a  "+
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
//                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
//                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
//                "left outer join (  "+
//
//                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
//                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
//                "tb_Route_Items_Sel_UOM IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
//                "on RT1.rop_prd_id= a.prd_id "+
//
//
//                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
//                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
//                "IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
//                "	group BY rop_prd_id) RT2 "+
//                "on RT2.rop_prd_id= a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 300 " ;


        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS  WITH MaxStartDates AS ( "+
                " SELECT prd_id,  pld_uom_ID,  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM tb_cus_secial_price_header h  INNER JOIN  tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id  WHERE  h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"'  GROUP BY  prd_id,  pld_uom_ID  ) "+
                " SELECT ci.prd_id,ci.pld_uom_ID,h.prh_paymode,ci.pld_returnprice,ci.pld_price,h.StartDate_new "+
                "FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id INNER JOIN MaxStartDates ms ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id AND ci.pld_uom_ID = ms.pld_uom_ID WHERE "+
                "h.rcs_cus_id = "+cusid+" AND h.prh_paymode = '"+payType+"'";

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
                " order by cast(IM.pru_upc as int) desc";


        String selectQuery = "select RT1.h_pru_upc,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id," +
                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price," +
                " COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name ,RT2.l_pru_upc," +
                "COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id," +
                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
                "COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name" +
                ",a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty," +
                //  "ifnull(ot.h_uom_id,0) as "+
                //"h_uom_id,ifnull(ot.h_uom_name,0) as h_name,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.l_uom_name,0) as l_name," +
                "ifnull(ot.h_uom_price,0) "+
                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
                "Ispromotion FROM tb_Route_Items a  "+
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
                "left outer join (  "+

                "select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc', IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as" +
                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
                "tb_Route_Items_Sel_UOM IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
                "on RT1.rop_prd_id= a.prd_id "+


                "left outer join (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc', IU.id as lid,pru_uom_id as l_pru_uom_id," +
                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
                "IU "+
                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                "	group BY rop_prd_id) RT2 "+
                "on RT2.rop_prd_id= a.prd_id "+
                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 200 OFFSET ("+count+" - 1) * 200 " ;



//        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price," +
//                "RT1.h_uom_name,RT2.l_pru_upc," +
//                "RT2.l_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
//                "RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
//                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
//                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
//                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
//                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
//                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
//                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
//                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
//                "Ispromotion FROM tb_Route_Items a  "+
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
//                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
//                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
//                "left outer join (  "+
//
//                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
//                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
//                "tb_Route_Items_Sel_UOM IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
//                "on RT1.rop_prd_id= a.prd_id "+
//
//
//                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
//                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
//                "IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
//                "	group BY rop_prd_id) RT2 "+
//                "on RT2.rop_prd_id= a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 100 OFFSET ("+count+" - 1) * 300 " ;


        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
        String dropQuery2 = "drop table FinalItemPriceOrder";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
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
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
//                data.setH_pru_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setL_pru_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
//                data.setH_name(cursor.getString(cursor.getColumnIndex("h_name")));
//                data.setL_name(cursor.getString(cursor.getColumnIndex("l_name")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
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
    public static ArrayList<RouteItemDataModel> getAllItemNewOrder(int count,String query,String cusid,String payType) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

//        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusid+
//                " AND prh_paymode = '"+payType+"' "+
//                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";

        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";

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
                " order by cast(IM.pru_upc as int) desc";

//        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price," +
//                "RT1.h_uom_name,RT2.l_pru_upc," +
//                "RT2.l_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
//                "RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
//                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
//                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
//                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
//                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
//                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
//                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
//                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
//                "Ispromotion FROM tb_Route_Items a  "+
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
//                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
//                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
//                "left outer join (  "+
//
//                "select max(cast( pru_upc as INTEGER)) as h_pru_upc,  IU.id as  'hid',pru_uom_id as h_pru_uom_id,pru_price as" +
//                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
//                "tb_Route_Items_Sel_UOM IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
//                "on RT1.rop_prd_id= a.prd_id "+
//
//
//                "left outer join (select min(cast(pru_upc  as INTEGER)) as l_pru_upc , IU.id as 'lid',pru_uom_id as l_pru_uom_id," +
//                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
//                "IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
//                "	group BY rop_prd_id) RT2 "+
//                "on RT2.rop_prd_id= a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 200 OFFSET ("+count+" - 1) * 200 " ;
        String selectQuery = "select a.weighing_item,RT1.h_pru_upc,RT1.h_pru_uom_id,(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                "X.pru_uom_id = h_pru_uom_id) h_pru_price,RT1.h_uom_name,RT2.l_pru_upc,RT2.l_pru_uom_id,(select pru_price from \n" +
                "FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price,RT2.l_uom_name,a.prd_id,c.cus_id,\n" +
                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,\n" +
                "a.prd_NameArabic_Long_Description,  a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as \n" +
                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) as h_uom_price,\n" +
                "ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,\n" +
                "ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a \n" +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                "inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id \n" +
                " \n" +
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
                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 200 OFFSET ("+count+" - 1) * 200 " ;

//        String selectQuery = "select RT1.h_pru_upc,RT1.h_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price," +
//                "RT1.h_uom_name,RT2.l_pru_upc," +
//                "RT2.l_pru_uom_id," +
//                "(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
//                "RT2.l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,a.prd_name," +
//                "d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  "+
//                "a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,a.prd_NameArabic_Long_Description,  "+
//                "a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) "+
//                "as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as "+
//                "h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) "+
//                "as h_uom_price,ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  "+
//                "as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as " +
//                "Ispromotion FROM tb_Route_Items a  "+
//                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id "+
//                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id "+
//                "inner join tb_Customer d on d.Customer_id=c.cus_id "+
//                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id "+
//                "left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from "+
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id "+
//                "left outer join (  "+
//
//                "select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as" +
//                " h_pru_price,u.uom_name as h_uom_name,rop_prd_id from "+
//                "tb_Route_Items_Sel_UOM IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 "+
//                "on RT1.rop_prd_id= a.prd_id "+
//
//
//                "left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id," +
//                "pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM "+
//                "IU "+
//                "inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
//                "	group BY rop_prd_id) RT2 "+
//                "on RT2.rop_prd_id= a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and "+query+" order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 200 OFFSET ("+count+" - 1) * 200 " ;


        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
        String dropQuery2 = "drop table FinalItemPriceOrder";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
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
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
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

    public static ArrayList<RouteItemDataModel>  getAllItemNewOrder1(int count,String query,String cusid,String payType) {
//        int totalCount = 0;

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder";


        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new,h.prh_id "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";

        String secondQuery = "CREATE TABLE FinalItemPriceOrder AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,ifnull(prh_id,'0') as prh_id " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price ,B.prh_id " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";

        String selectQuery = "select a.weighing_item,RT1.h_pru_upc,RT1.h_pru_uom_id,(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                "X.pru_uom_id = h_pru_uom_id) h_pru_price," +
                " (select prh_id from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
        "X.pru_uom_id = h_pru_uom_id) h_prh_id ,"+
                "RT1.h_uom_name,RT2.l_pru_upc,RT2.l_pru_uom_id,IFNULL(WS.Qty, 0) AS warehouse_stock_qty,(select pru_price from \n" +
                "FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
               " (select prh_id from \n" +
        " FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_prh_id, "+
                " RT2.l_uom_name,a.prd_id,c.cus_id,RT2.baseUom ,\n" +
                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,\n" +
                "a.prd_NameArabic_Long_Description,  a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as \n" +
                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) as h_uom_price,\n" +
                "ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,\n" +
                "ifnull(promotion,'0') as Ispromotion," +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought, " +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority " +
                " FROM tb_Route_Items a \n" +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                "inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id \n" +
                " \n" +
                " left outer join (  select max(cast( pru_upc as INTEGER)) as h_pru_upc,  IU.id as  'hid',ifnull(ot.h_uom_id,pru_uom_id) as h_pru_uom_id,\n" +
                " pru_price as h_pru_price,ifnull(ot.h_uom_name,u.uom_name) as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU\n" +
                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id\n" +
                " left outer join tb_temp_order_request ot on ot.cld_itm_id = iu.rop_prd_id\n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                " \n" +
                " left outer join (select min(cast(pru_upc  as INTEGER)) as l_pru_upc , IU.id as 'lid',ifnull(ot.l_uom_id,pru_uom_id) as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as baseUom ,\n" +
                " ifnull(ot.l_uom_name,u.uom_name) as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " left outer join tb_temp_order_request ot on ot.cld_itm_id = iu.rop_prd_id\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id " +
                "LEFT JOIN tb_Frequently_Bought_Items_Order FREQ " +
                "ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id LEFT JOIN tb_WarehouseStock WS\n" +
                "    ON WS.prd_ID = a.prd_id\n" +
                "WHERE a.EnableOrderHold = 'N' AND " + query + " " +
                " ORDER BY sort_priority ASC, CAST(IFNULL(a.sort_id,0) AS INT) " +
                "LIMIT 200 OFFSET (" + count + " - 1) * 200 ";


//        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
//        String dropQuery2 = "drop table FinalItemPriceOrder";


Log.d("First",firstQuery);
Log.d("secondQuery",secondQuery);
Log.d("selectQuery",selectQuery);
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
            // 1️⃣ Get total count first
//            Cursor countCursor = db.rawQuery(countQuery, null);
//            if (countCursor.moveToFirst()) {
//                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
//                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));
//
//            }
//            countCursor.close();
//            Log.d("TotalRecords", "Total available: " + totalCount);

            // 2️⃣ Now get paginated result

            cursor = db.rawQuery(selectQuery, null);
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

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setH_prh_id(cursor.getString(cursor.getColumnIndex("h_prh_id")));
                data.setL_prh_id(cursor.getString(cursor.getColumnIndex("l_prh_id")));
                data.setBaseUom(cursor.getString(cursor.getColumnIndex("baseUom")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("warehouse_stock_qty")));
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

    public static ArrayList<RouteItemDataModel>  getAllItemNewOrderOOS(int count,String query,String cusid,String payType) {
//        int totalCount = 0;

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder";


        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new,h.prh_id "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";

        String secondQuery = "CREATE TABLE FinalItemPriceOrder AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,ifnull(prh_id,'0') as prh_id " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price ,B.prh_id " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";

        String selectQuery = "select A.* from (select '0' as oos_item,a.sort_id,a.weighing_item,RT1.h_pru_upc,RT1.h_pru_uom_id,(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                "X.pru_uom_id = h_pru_uom_id) h_pru_price," +
                " (select prh_id from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                "X.pru_uom_id = h_pru_uom_id) h_prh_id ,"+
                "RT1.h_uom_name,RT2.l_pru_upc,RT2.l_pru_uom_id,(select pru_price from \n" +
                "FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
                " (select prh_id from \n" +
                " FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_prh_id, "+
                " RT2.l_uom_name,a.prd_id,c.cus_id,\n" +
                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,\n" +
                "a.prd_NameArabic_Long_Description,  a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as \n" +
                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) as h_uom_price,\n" +
                "ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,\n" +
                "ifnull(promotion,'0') as Ispromotion," +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought, " +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority " +
                " FROM tb_Route_Items a \n" +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                "inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id \n" +
                " \n" +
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
                "LEFT JOIN tb_Frequently_Bought_Items_Order FREQ " +
                "ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id " +
                " inner join tb_Order_OOS_ItemPricing_detail OOS on OOS.cust_id=c.cus_id and OOS.prd_id=a.prd_id and OOS.stock_type='Out' " +
                "WHERE  a.EnableOrderHold = 'N' AND " + query + "" +

                " UNION " +
                " select '1' as oos_item,a.sort_id,a.weighing_item,RT1.h_pru_upc,RT1.h_pru_uom_id,(select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                " X.pru_uom_id = h_pru_uom_id) h_pru_price," +
                " (select prh_id from FinalItemPriceOrder X where X.prd_ID = a.prd_id and \n" +
                "X.pru_uom_id = h_pru_uom_id) h_prh_id ,"+
                "RT1.h_uom_name,RT2.l_pru_upc,RT2.l_pru_uom_id,(select pru_price from \n" +
                "FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price," +
                " (select prh_id from \n" +
                " FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_prh_id, "+
                " RT2.l_uom_name,a.prd_id,c.cus_id,\n" +
                "b.pmd_VATPerc,a.prd_name,d.rcs_IsVAT as rcs_IsVAT,a.prd_cat_id,  a.prd_sct_id,a.prd_name,a.prd_NameArabic,a.prd_Image,\n" +
                "a.prd_NameArabic_Long_Description,  a.prd_item_long_desc,a.prd_code,ifnull(ot.h_uom_qty,0) as h_uom_qty,ifnull(ot.l_uom_qty,0) as \n" +
                "l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id,ifnull(ot.h_uom_price,0) as h_uom_price,\n" +
                "ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0)  as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,\n" +
                "ifnull(promotion,'0') as Ispromotion," +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought, " +
                "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority " +
                " FROM tb_Route_Items a \n" +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id \n" +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                "inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                "left outer join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id \n" +
                " \n" +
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
                "LEFT JOIN tb_Frequently_Bought_Items_Order FREQ " +
                "ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id " +
                "WHERE a.prd_id not in(select prd_id from tb_Order_OOS_ItemPricing_detail where stock_type='Out') and a.EnableOrderHold = 'N' AND " + query + "" +
                " )A  " +
                " ORDER BY CAST(IFNULL(A.oos_item,0) AS INT),A.sort_priority ASC, CAST(IFNULL(A.sort_id,0) AS INT) " +
                "LIMIT 200 OFFSET (" + count + " - 1) * 200 ";


//        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
//        String dropQuery2 = "drop table FinalItemPriceOrder";


        Log.d("First",firstQuery);
        Log.d("secondQuery",secondQuery);
        Log.d("selectQuery",selectQuery);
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
            // 1️⃣ Get total count first
//            Cursor countCursor = db.rawQuery(countQuery, null);
//            if (countCursor.moveToFirst()) {
//                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
//                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));
//
//            }
//            countCursor.close();
//            Log.d("TotalRecords", "Total available: " + totalCount);

            // 2️⃣ Now get paginated result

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
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setOos_item(cursor.getString(cursor.getColumnIndex("oos_item")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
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

    public static int getAllItemNewOrderCount(int count, String query, String cusid, String payType) {
        int totalCount = 0;

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder2";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder2";

        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder2 AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";

        String secondQuery = "CREATE TABLE FinalItemPriceOrder2 AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder2 B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";
            // Build your full query that only returns the count
            String countQuery =
                    "SELECT COUNT(*) AS total_count FROM (" +
                            "SELECT a.weighing_item, RT1.h_pru_upc, RT1.h_pru_uom_id, " +
                            "(SELECT pru_price FROM FinalItemPriceOrder2 X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = h_pru_uom_id) h_pru_price, " +
                            "RT1.h_uom_name, RT2.l_pru_upc, RT2.l_pru_uom_id, " +
                            "(SELECT pru_price FROM FinalItemPriceOrder2 X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = l_pru_uom_id) l_pru_price, " +
                            "RT2.l_uom_name, a.prd_id, c.cus_id, b.pmd_VATPerc, a.prd_name, d.rcs_IsVAT AS rcs_IsVAT, " +
                            "a.prd_cat_id, a.prd_sct_id, a.prd_name, a.prd_NameArabic, a.prd_Image, a.prd_NameArabic_Long_Description, " +
                            "a.prd_item_long_desc, a.prd_code, IFNULL(ot.h_uom_qty, 0) AS h_uom_qty, IFNULL(ot.l_uom_qty, 0) AS l_uom_qty, " +
                            "IFNULL(ot.h_uom_id, 0) AS h_uom_id, IFNULL(ot.l_uom_id, 0) AS l_uom_id, IFNULL(ot.h_uom_price, 0) AS h_uom_price, " +
                            "IFNULL(ot.l_uom_price, 0) AS l_uom_price, IFNULL(ot.h_uom_upc, 0) AS h_uom_upc, IFNULL(ot.l_uom_upc, 0) AS l_uom_upc, " +
                            "b.IsMustSellItem, IFNULL(promotion, '0') AS Ispromotion, " +
                            "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought, " +
                            "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority " +
                            "FROM tb_Route_Items a " +
                            "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                            "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                            "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                            "LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = a.prd_id " +
                            "LEFT OUTER JOIN ( " +
                            "   SELECT DISTINCT IFNULL(pq.qld_prd_id, '0') AS promotion FROM tb_promotion p " +
                            "   INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                            "   WHERE p.rcp_cus_id = " + cusid +
                            ") PRM ON PRM.promotion = a.prd_id " +
                            "LEFT OUTER JOIN ( " +
                            "   SELECT MAX(CAST(pru_upc AS INTEGER)) AS h_pru_upc, IU.id AS hid, " +
                            "   IFNULL(ot.h_uom_id, pru_uom_id) AS h_pru_uom_id, pru_price AS h_pru_price, " +
                            "   IFNULL(ot.h_uom_name, u.uom_name) AS h_uom_name, rop_prd_id " +
                            "   FROM tb_Route_Items_Sel_UOM IU " +
                            "   INNER JOIN tb_ItemUOM u ON u.uom_id = iu.pru_uom_id " +
                            "   LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = iu.rop_prd_id " +
                            "   GROUP BY rop_prd_id " +
                            ") RT1 ON RT1.rop_prd_id = a.prd_id " +
                            "LEFT OUTER JOIN ( " +
                            "   SELECT MIN(CAST(pru_upc AS INTEGER)) AS l_pru_upc, IU.id AS lid, " +
                            "   IFNULL(ot.l_uom_id, pru_uom_id) AS l_pru_uom_id, pru_price AS l_pru_price, " +
                            "   IFNULL(ot.l_uom_name, u.uom_name) AS l_uom_name, rop_prd_id " +
                            "   FROM tb_Route_Items_Sel_UOM IU " +
                            "   INNER JOIN tb_ItemUOM u ON u.uom_id = iu.pru_uom_id " +
                            "   LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = iu.rop_prd_id " +
                            "   GROUP BY rop_prd_id " +
                            ") RT2 ON RT2.rop_prd_id = a.prd_id " +
                            "LEFT JOIN tb_Frequently_Bought_Items_Order FREQ " +
                            "ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id " +
                            "WHERE a.EnableOrderHold = 'N' AND " + query +
                            ") AS total_result";


        SQLiteDatabase db = open();
        Cursor cursor = null;

        db.beginTransaction();
        try {
            // ✅ ALWAYS DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            // ✅ CREATE TEMP TABLES
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);

            // ✅ EXECUTE COUNT QUERY
            cursor = db.rawQuery(countQuery, null);

            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(
                        cursor.getColumnIndexOrThrow("total_count"));
            }

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Log.e("DB_ERROR", "getAllItemNewOrderCount()", e);

        } finally {
            if (cursor != null) cursor.close();
            db.endTransaction();

            // ✅ OPTIONAL CLEANUP (SAFE)
            try {
                db.execSQL(dropTempSpecialPrice);
                db.execSQL(dropFinalItemPrice);
            } catch (Exception ignored) {}
        }

        db.close();
        return totalCount;
    }
    public static int getAllItemNewOrderCountOOS(int count, String query, String cusid, String payType) {
        int totalCount = 0;

        ArrayList<RouteItemDataModel> model = new ArrayList<>();


        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder2";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder2";

        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder2 AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";

        String secondQuery = "CREATE TABLE FinalItemPriceOrder2 AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder2 B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype  )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";
        // Build your full query that only returns the count
        String countQuery =
                "SELECT COUNT(*) AS total_count FROM (" +
                        "SELECT a.weighing_item, RT1.h_pru_upc, RT1.h_pru_uom_id, " +
                        "(SELECT pru_price FROM FinalItemPriceOrder2 X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = h_pru_uom_id) h_pru_price, " +
                        "RT1.h_uom_name, RT2.l_pru_upc, RT2.l_pru_uom_id, " +
                        "(SELECT pru_price FROM FinalItemPriceOrder2 X WHERE X.prd_ID = a.prd_id AND X.pru_uom_id = l_pru_uom_id) l_pru_price, " +
                        "RT2.l_uom_name, a.prd_id, c.cus_id, b.pmd_VATPerc, a.prd_name, d.rcs_IsVAT AS rcs_IsVAT, " +
                        "a.prd_cat_id, a.prd_sct_id, a.prd_name, a.prd_NameArabic, a.prd_Image, a.prd_NameArabic_Long_Description, " +
                        "a.prd_item_long_desc, a.prd_code, IFNULL(ot.h_uom_qty, 0) AS h_uom_qty, IFNULL(ot.l_uom_qty, 0) AS l_uom_qty, " +
                        "IFNULL(ot.h_uom_id, 0) AS h_uom_id, IFNULL(ot.l_uom_id, 0) AS l_uom_id, IFNULL(ot.h_uom_price, 0) AS h_uom_price, " +
                        "IFNULL(ot.l_uom_price, 0) AS l_uom_price, IFNULL(ot.h_uom_upc, 0) AS h_uom_upc, IFNULL(ot.l_uom_upc, 0) AS l_uom_upc, " +
                        "b.IsMustSellItem, IFNULL(promotion, '0') AS Ispromotion, " +
                        "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought, " +
                        "CASE WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority " +
                        "FROM tb_Route_Items a " +
                        "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                        "LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = a.prd_id " +
                        "LEFT OUTER JOIN ( " +
                        "   SELECT DISTINCT IFNULL(pq.qld_prd_id, '0') AS promotion FROM tb_promotion p " +
                        "   INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = p.prm_qlh_id " +
                        "   WHERE p.rcp_cus_id = " + cusid +
                        ") PRM ON PRM.promotion = a.prd_id " +
                        "LEFT OUTER JOIN ( " +
                        "   SELECT MAX(CAST(pru_upc AS INTEGER)) AS h_pru_upc, IU.id AS hid, " +
                        "   IFNULL(ot.h_uom_id, pru_uom_id) AS h_pru_uom_id, pru_price AS h_pru_price, " +
                        "   IFNULL(ot.h_uom_name, u.uom_name) AS h_uom_name, rop_prd_id " +
                        "   FROM tb_Route_Items_Sel_UOM IU " +
                        "   INNER JOIN tb_ItemUOM u ON u.uom_id = iu.pru_uom_id " +
                        "   LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = iu.rop_prd_id " +
                        "   GROUP BY rop_prd_id " +
                        ") RT1 ON RT1.rop_prd_id = a.prd_id " +
                        "LEFT OUTER JOIN ( " +
                        "   SELECT MIN(CAST(pru_upc AS INTEGER)) AS l_pru_upc, IU.id AS lid, " +
                        "   IFNULL(ot.l_uom_id, pru_uom_id) AS l_pru_uom_id, pru_price AS l_pru_price, " +
                        "   IFNULL(ot.l_uom_name, u.uom_name) AS l_uom_name, rop_prd_id " +
                        "   FROM tb_Route_Items_Sel_UOM IU " +
                        "   INNER JOIN tb_ItemUOM u ON u.uom_id = iu.pru_uom_id " +
                        "   LEFT OUTER JOIN tb_temp_order_request ot ON ot.cld_itm_id = iu.rop_prd_id " +
                        "   GROUP BY rop_prd_id " +
                        ") RT2 ON RT2.rop_prd_id = a.prd_id " +
                        "LEFT JOIN tb_Frequently_Bought_Items_Order FREQ " +
                        "ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id " +
                        "WHERE a.EnableOrderHold = 'N' AND " + query +
                        ") AS total_result";

//        String dropQuery1 = "drop table TEMPSpecialPriceOrder2";
//        String dropQuery2 = "drop table FinalItemPriceOrder2";

        SQLiteDatabase db = open();
        Cursor cursor = null;

        db.beginTransaction();
        try {
            // ✅ ALWAYS DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);

            // ✅ CREATE TEMP TABLES
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);

            // ✅ EXECUTE COUNT QUERY
            cursor = db.rawQuery(countQuery, null);

            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(
                        cursor.getColumnIndexOrThrow("total_count"));
            }

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Log.e("DB_ERROR", "getAllItemNewOrderCount()", e);

        } finally {
            if (cursor != null) cursor.close();
            db.endTransaction();

            // ✅ OPTIONAL CLEANUP (SAFE)
            try {
                db.execSQL(dropTempSpecialPrice);
                db.execSQL(dropFinalItemPrice);
            } catch (Exception ignored) {}
        }

        db.close();
        return totalCount;
    }

    public static ArrayList<RouteItemDataModel> getAllDataNewOld(int count,String query,String cusid,String payType) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String newQuery = "CREATE TABLE TEMPSpecialPrice AS " +
                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h " +
                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
                "WHERE h.rcs_cus_id = "+cusid+
                " AND prh_paymode = '"+payType+"' "+
                "group by prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price ";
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
//
        String finalQuery = "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock from ( " +
                "SELECT RT1.h_pru_upc," +
                "COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id  ," +
                " (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) h_pru_price " +
                ", COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name ,RT2.l_pru_upc," +
                "COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id  ," +
                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) l_pru_price " +
                ",COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name  ,a.prd_id," +
                "c.cus_id,b.pmd_VATPerc,ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id," +
                "a.prd_NameArabic,a.prd_code,  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price," +
                "ifnull(ot.l_uom_price,0) as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem," +
                "ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " inner JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                " left outer join tb_temp_sales_request ot on ot.cld_itm_id = a.prd_id " +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p " +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id " +
                " left outer join (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id," +
                " pru_price as h_pru_price " +
                " ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id " +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id " +
                " left outer join (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id " +
                " as lid ,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU " +
                " inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id " +
                " WHERE ifnull(a.EnableSalesHold,'N')='N'  and "+query+" and quantity > 0  order by CAST(ifnull(a.sort_id,0) as INT) " +
                " LIMIT 300 OFFSET ("+count+" - 1) * 300 )A ";
        String dropQuery1 = "drop table TEMPSpecialPrice";
        String dropQuery2 = "drop table FinalItemPrice";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            db.execSQL(newQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(finalQuery, null);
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
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //   data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //  data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));


                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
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
    public static ArrayList<RouteItemDataModel> getAllRouteItemsForLoadRequest(int count,String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT  *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock from (select RT1.h_pru_upc, " +
                "COALESCE(ot.higher_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id  ,RT1.h_pru_price, " +
                "COALESCE(ot.higher_uom_name, RT1.h_uom_name)  AS h_uom_name,RT2.l_pru_upc, " +
                "COALESCE(ot.lower_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id  ,RT2.l_pru_price," +
                "COALESCE(ot.lower_uom_name, RT2.l_uom_name) AS l_uom_name,prd_id,\n" +
                "prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty,\n" +
                "ifnull(ot.higher_uom_id,0) as higher_uom_id,ifnull(ot.lower_uom_id,0) as lower_uom_id,ifnull(ot.lower_uom_upc,0) as lower_uom_upc,\n" +
                "ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(e.quantity,0) as quantity,a.weighing_item  FROM tb_Route_Items a\n" +
                " left outer join tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id  \n" +
                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= a.prd_id\n" +
                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id "+query+ " order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                // data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                // data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemsForOfftakesales(int count,String customer_id,String query) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT  *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock from (select RT1.h_pru_upc, " +
                "COALESCE(ot.higher_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id  ,RT1.h_pru_price, " +
                "COALESCE(ot.higher_uom_name, RT1.h_uom_name)  AS h_uom_name,RT2.l_pru_upc, " +
                "COALESCE(ot.lower_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id  ,RT2.l_pru_price," +
                "COALESCE(ot.lower_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,\n" +
                "prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty,\n" +
                "ifnull(ot.higher_uom_id,0) as higher_uom_id,ifnull(ot.lower_uom_id,0) as lower_uom_id,ifnull(ot.lower_uom_upc,0) as lower_uom_upc,\n" +
                "ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(e.quantity,0) as quantity,a.weighing_item  FROM tb_Route_Items a\n" +
                " inner join tb_cus_map_detail md ON " +
                 " md.prd_id = a.prd_id  inner join tb_cus_map_header mh " +
                "ON mh.cpm_pmg_id = md.cpm_pmg_id and mh.cus_id='"+customer_id+"'  \n" +
                " left outer join tb_temp_OffTakeSales_Detail ot on ot.item_ID = a.prd_id  \n" +
                " left outer join tb_Stock e ON e.itm_id=a.prd_id\n" +
                " left outer join (  select max(cast(pru_upc as INTEGER)) as  'h_pru_upc' , IU.id as hid,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= a.prd_id\n" +
                " left outer join (select min(cast(pru_upc as INTEGER)) as 'l_pru_upc', IU.id as hid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id "+query+ " order by CAST(ifnull(a.sort_id,0) as INT) LIMIT 300 OFFSET ("+count+" - 1) * 300)B " ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
//                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
//                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                // data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                // data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_uom_id")));

                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static  String getBaseUom(String prdId) {

        String uom = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uom = cursor.getString(cursor.getColumnIndex(BASE_UOM));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uom;
    }
    public static String getSpecValue(String prdID) {
        String specval= "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                specval = cursor.getString(cursor.getColumnIndex(SPEC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return specval;
    }
    public static  String getSpec(String prdId) {

        String uom = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uom = cursor.getString(cursor.getColumnIndex(SPEC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uom;
    }
    public static  String getSpec(SQLiteDatabase db, String prdId) {

        String uom = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uom = cursor.getString(cursor.getColumnIndex(SPEC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return uom;
    }

    public static  String getSpecFromCode(String prdId) {

        String uom = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uom = cursor.getString(cursor.getColumnIndex(SPEC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uom;
    }
    public static  String getIDFromCode(String prdId) {

        String uom = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uom = cursor.getString(cursor.getColumnIndex(PRD_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uom;
    }
    public static String getSpecUsingItemCode(String prdID) {
        String spec = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                spec = cursor.getString(cursor.getColumnIndex(SPEC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return spec;
    }

   public static ArrayList<RouteItemDataModel> getAllDataNew(int count,String query,String cusid,String payType) {
   // public static RouteDataResult getAllDataNew(int count, String query, String cusid, String payType) {

        int totalCount = 0;
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
       String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
       String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";

//        String newQuery = "CREATE TABLE TEMPSpecialPrice AS  WITH MaxStartDates AS ( "+
//                " SELECT "+
//                " prd_id, "+
//                "   pld_uom_ID, "+
//                "  MAX(h.StartDate_new) AS MaxStartDate "+
//                " FROM "+
//                " tb_cus_secial_price_header h "+
//                " INNER JOIN "+
//                " tb_cus_special_price_detail ci "+
//                " ON ci.crp_prh_id = h.prh_id "+
//                " WHERE "+
//                " h.rcs_cus_id = "+cusid+" "+
//                " AND prh_paymode = '"+payType+"' "+
//                " GROUP BY "+
//                " prd_id, "+
//                " pld_uom_ID "+
//                " ) "+
//                " SELECT  "+
//                " ci.prd_id, "+
//                "       ci.pld_uom_ID, "+
//                "      h.prh_paymode, "+
//                "     ci.pld_returnprice, "+
//                "    ci.pld_price, "+
//                "   h.StartDate_new ,h.prh_id "+
//                "FROM "+
//                "tb_cus_secial_price_header h "+
//                "INNER JOIN "+
//                "tb_cus_special_price_detail ci "+
//                "ON ci.crp_prh_id = h.prh_id "+
//                "INNER JOIN "+
//                "MaxStartDates ms "+
//                "ON h.StartDate_new = ms.MaxStartDate "+
//                "AND ci.prd_id = ms.prd_id "+
//                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
//                "WHERE "+
//                "h.rcs_cus_id = "+cusid+" "+
//                "AND h.prh_paymode = '"+payType+"'";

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
                       "    WHERE h.rcs_cus_id = " + cusid + " " +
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
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,ifnull(prh_id,'0') as prh_id  " +  //,ifnull(prh_id,prh_id_zero) as prh_id
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price,B.prh_id " +//
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price  from tb_Route_Items_Sel_UOM " + //,'0' as prh_id_zero
                " ) A " +
                " left outer join TEMPSpecialPrice B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype   )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

//        String finalQuery = "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc" +
//                "\n" +
//                " from \n" +
//                "( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,\n" +
//                "  ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) \n" +
//                "  as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, \n" +
//                "  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0)\n" +
//                "  as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item,a.Spec \n" +
//                "  FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
//                "  inner join tb_Customer d on d.Customer_id=c.cus_id  inner JOIN tb_Stock e ON e.itm_id=a.prd_id  left outer join tb_temp_sales_request ot \n" +
//                "  on ot.cld_itm_id = a.prd_id  left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p  \n" +
//                "  inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "  \n" +
//                "  WHERE ifnull(a.EnableSalesHold,'N')='N'   and "+query+" and quantity > 0 \n" +
//                " order by CAST(ifnull(a.sort_id,0) as INT)  LIMIT 200 OFFSET ("+count+" - 1) * 200 )A ";


        String finalQuery = "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock,\n" +
                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc" +
                "\n" +
                " from \n" +
                "( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
                " (select prh_id from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_prh_id, "+
                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_pru_price \n" +
                "  ,(select prh_id from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_prh_id \n" +
                "   ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,\n" +
                "  ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) \n" +
                "  as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,d.rcs_EnableFrequentlyBoughtItems,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, \n" +
                "  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0)\n" +
                "  as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item,a.Spec, \n" +
                " CASE WHEN FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority,\n" +
                " CASE \n" +
                "    WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL \n" +
                "    THEN '1' \n" +
                "    ELSE '0' \n" +
                " END AS IsFrequentlyBought "+
                "  FROM tb_Route_Items a  inner join tb_cus_map_detail b ON " +
                " b.prd_id = a.prd_id  inner join tb_cus_map_header c " +
                "ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
                "  inner join tb_Customer d on d.Customer_id=c.cus_id  inner JOIN tb_Stock e ON e.itm_id=a.prd_id  left outer join tb_temp_sales_request ot \n" +
                "  on ot.cld_itm_id = a.prd_id  left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p  \n" +
                "  inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id  \n" +
                "  left outer join \n" +
                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
                "  left outer join \n" +
                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                "  u.uom_name as l_uom_name,rop_prd_id \n" +
                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
                "  \n" +
                " LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id "+
                " WHERE IFNULL(a.EnableSalesHold, 'N') = 'N' and "+query+" and quantity > 0 \n" +
                " ORDER BY sort_priority ASC, CAST(IFNULL(a.sort_id, 0) AS INT) LIMIT 200 OFFSET ("+count+" - 1) * 200) A";


//        String dropQuery1 = "drop table TEMPSpecialPrice";
//        String dropQuery2 = "drop table FinalItemPrice";
        Log.d("Hai1",newQuery);
        Log.d("hAI2",secondQuery);
        Log.d("hAI3",finalQuery);
        Log.d("hAI3",finalQuery);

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
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception",String.valueOf(e));
        }
        finally {
            db.endTransaction();
        }
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_van_Upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_van_Upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
                data.setH_prh_id(cursor.getString(cursor.getColumnIndex("h_prh_id")));
                data.setL_prh_id(cursor.getString(cursor.getColumnIndex("l_prh_id")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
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
       // return new RouteDataResult(model, totalCount);

    }
    public static int getAllDataNewCount(int count, String query, String cusid, String payType) {
   // public static RouteDataResult getAllDataNew(int count, String query, String cusid, String payType) {
        SQLiteDatabase db = open();
        Cursor cursor = null;
        int totalCount = 0;
        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPrice";
        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPrice";
//        String newQuery = "CREATE TABLE TEMPSpecialPriceCount AS  WITH MaxStartDates AS ( "+
//                " SELECT  prd_id,    pld_uom_ID,   MAX(h.StartDate_new) AS MaxStartDate "+
//                " FROM  tb_cus_secial_price_header h "+
//                " INNER JOIN "+
//                " tb_cus_special_price_detail ci "+
//                " ON ci.crp_prh_id = h.prh_id "+
//                " WHERE "+
//                " h.rcs_cus_id = "+cusid+" "+
//                " AND prh_paymode = '"+payType+"' "+
//                " GROUP BY "+
//                " prd_id, "+
//                " pld_uom_ID "+
//                " ) "+
//                " SELECT   ci.prd_id, ci.pld_uom_ID, h.prh_paymode, "+
//                "     ci.pld_returnprice, "+
//                "    ci.pld_price, "+
//                "   h.StartDate_new ,h.prh_id "+
//                "FROM "+
//                "tb_cus_secial_price_header h "+
//                "INNER JOIN "+
//                "tb_cus_special_price_detail ci "+
//                "ON ci.crp_prh_id = h.prh_id "+
//                "INNER JOIN "+
//                "MaxStartDates ms "+
//                "ON h.StartDate_new = ms.MaxStartDate "+
//                "AND ci.prd_id = ms.prd_id "+
//                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
//                "WHERE "+
//                "h.rcs_cus_id = "+cusid+" "+
//                "AND h.prh_paymode = '"+payType+"'";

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
                        "    WHERE h.rcs_cus_id = " + cusid + " " +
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
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,ifnull(prh_id,'0') as prh_id  " +  //,ifnull(prh_id,prh_id_zero) as prh_id
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price,B.prh_id " +//
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price  from tb_Route_Items_Sel_UOM " + //,'0' as prh_id_zero
                " ) A " +
                " left outer join TEMPSpecialPriceCount B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype   )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";
        String countQuery =
                "SELECT COUNT(*) AS total_count FROM ("+
                "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock,\n" +
                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc" +
                "\n" +
                        " from \n" +
                        "( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
                        "(select pru_price from FinalItemPriceCount X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
                        " (select prh_id from FinalItemPriceCount X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_prh_id, "+
                        "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
                        "  (select pru_price from FinalItemPriceCount X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_pru_price \n" +
                        "  ,(select prh_id from FinalItemPriceCount X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_prh_id \n" +
                        "   ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,\n" +
                        "  ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) \n" +
                        "  as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,d.rcs_EnableFrequentlyBoughtItems,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, \n" +
                        "  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0)\n" +
                        "  as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item,a.Spec, \n" +
                        " CASE WHEN FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority,\n" +
                " CASE \n" +
                "    WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL \n" +
                "    THEN '1' \n" +
                "    ELSE '0' \n" +
                " END AS IsFrequentlyBought "+
                "  FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
                "  inner join tb_Customer d on d.Customer_id=c.cus_id  inner JOIN tb_Stock e ON e.itm_id=a.prd_id  left outer join tb_temp_sales_request ot \n" +
                "  on ot.cld_itm_id = a.prd_id  left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p  \n" +
                "  inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id  \n" +
                "  left outer join \n" +
                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
                "  left outer join \n" +
                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                "  u.uom_name as l_uom_name,rop_prd_id \n" +
                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
                "  \n" +
                " LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id "+
                " WHERE IFNULL(a.EnableSalesHold, 'N') = 'N' and "+query+" and quantity > 0 \n" +
                        ")) AS total_result";

//        String dropQuery1 = "drop table TEMPSpecialPriceCount";
//        String dropQuery2 = "drop table FinalItemPriceCount";
        Log.d("Hai1",newQuery);
        Log.d("hAI2",secondQuery);

        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor=null;
        db.beginTransaction();
        try {
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            db.execSQL(newQuery);
            db.execSQL(secondQuery);
           // Get total count first
            Cursor countCursor = db.rawQuery(countQuery, null);
            if (countCursor.moveToFirst()) {
                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));

            }
            countCursor.close();
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            // ✅ DROP FIRST
            db.execSQL(dropTempSpecialPrice);
            db.execSQL(dropFinalItemPrice);
            Log.d("exception1",String.valueOf(e));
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
            Log.d("exception1",String.valueOf(e));
        }
        db.close();
        return totalCount;
       // return new RouteDataResult(model, totalCount);

    }

    public static RouteDataResult getAllDataNewOfftakesales(int count, String query, String cusid, String payType) {

        int totalCount = 0;
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String newQuery = "CREATE TABLE TEMPSpecialPrice AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";


        String secondQuery =  "CREATE TABLE FinalItemPrice AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPrice B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype   )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";

//        String finalQuery = "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
//                "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
//                "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
//                "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc" +
//                "\n" +
//                " from \n" +
//                "( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
//                "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
//                "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
//                "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) \n" +
//                "  l_pru_price ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,\n" +
//                "  ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) \n" +
//                "  as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, \n" +
//                "  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0)\n" +
//                "  as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item,a.Spec \n" +
//                "  FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
//                "  inner join tb_Customer d on d.Customer_id=c.cus_id  inner JOIN tb_Stock e ON e.itm_id=a.prd_id  left outer join tb_temp_sales_request ot \n" +
//                "  on ot.cld_itm_id = a.prd_id  left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p  \n" +
//                "  inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
//                "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
//                "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
//                "  left outer join \n" +
//                "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                "  u.uom_name as l_uom_name,rop_prd_id \n" +
//                "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
//                "  \n" +
//                "  WHERE ifnull(a.EnableSalesHold,'N')='N'   and "+query+" and quantity > 0 \n" +
//                " order by CAST(ifnull(a.sort_id,0) as INT)  LIMIT 200 OFFSET ("+count+" - 1) * 200 )A ";
        String countQuery =
                "SELECT COUNT(*) AS total_count FROM ("+
                        "select *,quantity/h_pru_upc as h_van_stock,quantity % h_pru_upc as l_van_stock,\n" +
                        "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                        "IM.rop_prd_id=prd_id and IM.pru_upc=h_pru_upc) as h_van_uom_name,\n" +
                        "(select max(U.uom_name)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                        "IM.rop_prd_id=prd_id and IM.pru_upc=l_pru_upc) as l_van_uom_name,\n" +
                        "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                        "IM.rop_prd_id=prd_id and IM.pru_uom_id= h_pru_uom_id and U.uom_name = h_uom_name),'0') as h_upc,\n" +
                        "ifnull((select max(IM.pru_upc)  from tb_Route_Items_Sel_UOM IM inner join tb_ItemUOM U on U.uom_id=IM.pru_uom_id and \n" +
                        "IM.rop_prd_id=prd_id and IM.pru_uom_id= l_pru_uom_id AND U.uom_name = l_uom_name), '0')as l_upc" +
                        "\n" +
                        " from \n" +
                        "( SELECT RT1.h_pru_upc ,COALESCE(ot.h_uom_id, RT1.h_pru_uom_id) AS h_pru_uom_id, \n" +
                        "(select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_pru_price ,\n" +
                        " (select prh_id from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.h_uom_id, RT1.h_pru_uom_id)) h_prh_id, "+
                        "COALESCE(ot.h_uom_name, RT1.h_uom_name) AS h_uom_name,RT2.l_pru_upc,COALESCE(ot.l_uom_id, RT2.l_pru_uom_id) AS l_pru_uom_id ,\n" +
                        "  (select pru_price from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_pru_price \n" +
                        "  ,(select prh_id from FinalItemPrice X where X.prd_ID = a.prd_id and X.pru_uom_id = COALESCE(ot.l_uom_id, RT2.l_pru_uom_id)) l_prh_id \n" +
                        "   ,COALESCE(ot.l_uom_name, RT2.l_uom_name) AS l_uom_name,a.prd_id,c.cus_id,b.pmd_VATPerc,\n" +
                        "  ifnull(e.quantity - ifnull((select total_qty from tb_trxndetail where cld_itm_id = a.prd_id and trans_type in('FC','FG')),0),0) \n" +
                        "  as quantity,ifnull(a.prd_Image,'') as prd_Image,a.prd_name,d.rcs_IsVAT,d.rcs_EnableFrequentlyBoughtItems,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic,a.prd_code, \n" +
                        "  ifnull(ot.h_uom_qty,0)  as h_uom_qty,ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_price,0)  as h_uom_price,ifnull(ot.l_uom_price,0)\n" +
                        "  as l_uom_price,ifnull(ot.h_uom_upc,0) as h_uom_upc,ifnull(ot.l_uom_upc,0) as l_uom_upc,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion,a.weighing_item,a.Spec, \n" +
                        " CASE WHEN FREQ.prd_ID IS NOT NULL THEN 0 ELSE 1 END AS sort_priority,\n" +
                        " CASE \n" +
                        "    WHEN d.rcs_EnableFrequentlyBoughtItems = 'Y' AND FREQ.prd_ID IS NOT NULL \n" +
                        "    THEN '1' \n" +
                        "    ELSE '0' \n" +
                        " END AS IsFrequentlyBought "+
                        "  FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id  inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id  \n" +
                        "  inner join tb_Customer d on d.Customer_id=c.cus_id  inner JOIN tb_Stock e ON e.itm_id=a.prd_id  left outer join tb_temp_sales_request ot \n" +
                        "  on ot.cld_itm_id = a.prd_id  left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p  \n" +
                        "  inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=a.prd_id  \n" +
                        "  left outer join \n" +
                        "  (  select max(cast(IU.pru_upc as INTEGER)) as 'h_pru_upc',IU.id  as hid ,pru_uom_id as h_pru_uom_id,\n" +
                        "  pru_price as h_pru_price  ,u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u\n" +
                        "  on u.uom_id=iu.pru_uom_id  group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id  \n" +
                        "  left outer join \n" +
                        "  (select min(cast(IU.pru_upc as INTEGER)) as 'l_pru_upc',  IU.id   as lid,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                        "  u.uom_name as l_uom_name,rop_prd_id \n" +
                        "  from tb_Route_Items_Sel_UOM IU  inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id \n" +
                        "  \n" +
                        " LEFT JOIN tb_Frequently_Bought_Items FREQ ON FREQ.prd_ID = a.prd_id AND FREQ.cus_ID = c.cus_id "+
                        " WHERE IFNULL(a.EnableSalesHold, 'N') = 'N' and "+query+" and quantity > 0 \n" +
                        ")) AS total_result";

        String dropQuery1 = "drop table TEMPSpecialPrice";
        String dropQuery2 = "drop table FinalItemPrice";
        Log.d("Hai1",newQuery);
        Log.d("hAI2",secondQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            db.execSQL(newQuery);
            db.execSQL(secondQuery);
// 1️⃣ Get total count first
            Cursor countCursor = db.rawQuery(countQuery, null);
            if (countCursor.moveToFirst()) {
                // totalCount = countCursor.getInt(countCursor.getColumnIndex("totalCount"));
                totalCount = countCursor.getInt(countCursor.getColumnIndex("total_count"));

            }
            countCursor.close();
            Log.d("TotalRecords", "Total available: " + totalCount);

            // 2️⃣ Now get paginated result

            db.setTransactionSuccessful();

        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        finally {
            db.endTransaction();
        }
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_van_Upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_van_Upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_pru_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_pru_price")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setH_van_uom_name(cursor.getString(cursor.getColumnIndex("h_van_uom_name")));
                data.setL_van_uom_name(cursor.getString(cursor.getColumnIndex("l_van_uom_name")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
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
        //  return model;
        return new RouteDataResult(model, totalCount);

    }

    public static HashMap<String, String> getAllItemCodes() {
        HashMap<String, String> itemCodeMap = new HashMap<>();
        final SQLiteDatabase db = open();
              //  SQLiteDatabase db = DatabaseHelper.getInstance().getReadableDatabase();

        String query = "SELECT prd_id, prd_code FROM tb_Route_Items"; // Modify table name if needed
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String itemID = cursor.getString(cursor.getColumnIndex("prd_id"));  // First column (ItemID)
                String itemCode = cursor.getString(cursor.getColumnIndex("prd_code")); // Second column (ItemCode)
                itemCodeMap.put(itemCode, itemID); // Store in HashMap for quick lookup
            }
            cursor.close();
        }
        db.close();
        return itemCodeMap;
    }

    public static HashMap<String, String> getAllItemNames(String language) {
        HashMap<String, String> itemNameMap = new HashMap<>();
        SQLiteDatabase db = open();
              //  DatabaseHelper.getInstance().getReadableDatabase();

        // Choose column name based on language
        String nameColumn = language.equals("en") ? "prd_name" : "prd_NameArabic";

        String query = "SELECT prd_id,prd_name, prd_NameArabic " + " FROM tb_Route_Items"; // Modify table name if needed
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String itemCode = cursor.getString(cursor.getColumnIndex("prd_id"));
                String itemName="";
                if (language.equals("en"))// First column (ItemCode)
                    itemName = cursor.getString(cursor.getColumnIndex("prd_name")); // Second column (ItemName)
                else
                    itemName = cursor.getString(cursor.getColumnIndex("prd_NameArabic")); // Second column (ItemName)
                itemNameMap.put(itemCode, itemName); // Store in HashMap for quick lookup
            }
            cursor.close();
        }
        db.close();
        return itemNameMap;
    }

    public static HashMap<String, String> getAllCategories() {
        HashMap<String, String> itemCodeMap = new HashMap<>();
        final SQLiteDatabase db = open();
        //  SQLiteDatabase db = DatabaseHelper.getInstance().getReadableDatabase();

        String query = "SELECT prd_id, prd_cat_id FROM tb_Route_Items"; // Modify table name if needed
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String itemID = cursor.getString(cursor.getColumnIndex("prd_id"));  // First column (ItemID)
                String itemCode = cursor.getString(cursor.getColumnIndex("prd_cat_id")); // Second column (ItemCode)
                itemCodeMap.put(itemCode, itemID); // Store in HashMap for quick lookup
            }
            cursor.close();
        }
        db.close();
        return itemCodeMap;
    }
    public static HashMap<String, String> getAllSubCategories() {
        HashMap<String, String> itemCodeMap = new HashMap<>();
        final SQLiteDatabase db = open();
        //  SQLiteDatabase db = DatabaseHelper.getInstance().getReadableDatabase();

        String query = "SELECT prd_id, prd_sct_id FROM tb_Route_Items"; // Modify table name if needed
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            while (cursor.moveToNext()) {
                String itemID = cursor.getString(cursor.getColumnIndex("prd_id"));  // First column (ItemID)
                String itemCode = cursor.getString(cursor.getColumnIndex("prd_sct_id")); // Second column (ItemCode)
                itemCodeMap.put(itemCode, itemID); // Store in HashMap for quick lookup
            }
            cursor.close();
        }
        db.close();
        return itemCodeMap;
    }
    public static String getDeliveryHold(String prdId) {

        String upc = "0";
        //ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT EnableSalesHold from tb_Route_Items  WHERE prd_id = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                upc = cursor.getString(cursor.getColumnIndex("EnableSalesHold"));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return upc;
    }
    //lmd loadin insertion
    public static int insertAllRouteItemsFromLoadin(ArrayList<ItemDataList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int prdId = IsItemExits(model.get(i).getPrd_ID(), db);
                if (prdId == 0) {
                    values.put(PRD_ID, model.get(i).getPrd_ID());
                    values.put(PRD_NAME, model.get(i).getPrd_Name());
                    values.put(PRD_CODE, model.get(i).getPrd_code());
//                    values.put(PRD_ITEM_LONG_DESC, model.get(i).getPrd_Desc());
//                    values.put(PRD_ITEM_LONG_DESC, model.get(i).getPrd_long_Desc());
                    values.put(PRD_CAT_ID, model.get(i).getPrd_cat_id());
                    values.put(PRD_SCT_ID, model.get(i).getPrd_sct_id());
                    //values.put(PRD_BRD_ID,  model.get(i).GetPrd_brd_id());
                    values.put(ENABLE_ORDER_HOLD, model.get(i).getEnableOrderHold());
                    values.put(ENABLE_RETURN_HOLD, model.get(i).getEnableReturnHold());
                    values.put(ENABLE_SALES_HOLD, model.get(i).getEnableDeliveryHold());
                    values.put(PRD_NAME_ARABIC, model.get(i).getPrdNameArabic());
                    values.put(PRD_NAME_ARABIC, model.get(i).getItm_DescArabic());
//                    values.put(ITM_IMAGE, model.get(i).getItmImage());
                    values.put(SORT_ID, model.get(i).getSortOrder());
                    values.put(BASE_UOM, model.get(i).getBaseUom());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    insertNo = (int) db.insert(TABLE_ROUTE_ITEMS, null, values);
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static ArrayList<ItemDataList> getAllRouteItemsforloadinnew() {

        ArrayList<ItemDataList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Route_Items";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemDataList data = new ItemDataList();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int insertRouteItemsFromLoad(LoadDetailsDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
            int prdId = IsItemExits(model.getItem_id(), db);
            if (prdId == 0) {
                values.put(PRD_ID, model.getItem_id());
                values.put(PRD_NAME, model.getPrd_Name());
                values.put(PRD_CODE, model.getPrd_Code());
//                    values.put(PRD_ITEM_LONG_DESC, model.get(i).getPrd_Desc());
//                    values.put(PRD_ITEM_LONG_DESC, model.get(i).getPrd_long_Desc());
                values.put(PRD_CAT_ID, model.getCatId());
                values.put(PRD_SCT_ID, model.getSubCatId());
                //values.put(PRD_BRD_ID,  model.get(i).GetPrd_brd_id());
                values.put(ENABLE_ORDER_HOLD, model.getEnableOrderHold());
                values.put(ENABLE_RETURN_HOLD, model.getEnableReturnHold());
                values.put(ENABLE_SALES_HOLD, model.getEnableDeliveryHold());
                values.put(PRD_NAME_ARABIC, model.getPrd_NameArabic());

//                    values.put(ITM_IMAGE, model.get(i).getItmImage());
                values.put(SORT_ID, model.getSortOrder());
                values.put(BASE_UOM, model.getBaseUom());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                insertNo = (int) db.insert(TABLE_ROUTE_ITEMS, null, values);
            }
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }



    public static ArrayList<SpecialPriceDataModel> getAllCustomerProductsIADbFilterForSpPrice(String customerId,String transactionid,String query,int count) {

        ArrayList<SpecialPriceDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery =
                "SELECT DISTINCT c.cus_id, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic "+"" +
                        ",ifnull(ia.is_added,'0') as 'is_available'" +
                        // "ifnull(ia.remark,'') as 'remark',ifnull(ia.rsn_id,'') as 'rsn_id' " +
                        "from tb_Route_Items rt " +
                        "inner join tb_cus_map_detail b ON  b.prd_id = rt.prd_id " +
                        "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id "+
                        "left outer join tb_special_price_request ia on ia.prd_id= rt.prd_id  and ia.transaction_id="+transactionid+" "+
                        " where c.cus_id ='"+ customerId +"' "+query+" order by c.cus_id DESC ";//LIMIT 50 OFFSET ("+count+" - 1) * 50 ";

        Log.d("selectQuery",selectQuery);
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpecialPriceDataModel data = new SpecialPriceDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setBrdName(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setBrdNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCatName(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCatNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubCatName(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSubCatNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setIs_available(cursor.getString(cursor.getColumnIndex("is_available")));
//                data.setRemark(cursor.getString(cursor.getColumnIndex("remark")));
//                data.setRsn_id(cursor.getString(cursor.getColumnIndex("rsn_id")));
                data.setTransaction_id(transactionid);
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }


    public static String getprdcode(String prdID) {
        String prd_code = "";
        // Select All Query
        String selectQuery = "SELECT prd_code FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prd_code = cursor.getString(cursor.getColumnIndex("prd_code"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prd_code;
    }
    public static String getWeighingItem(String prdID) {
        String weighing = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                weighing = cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return weighing;
    }
    public static String getWeighingItem(SQLiteDatabase db,String prdID) {
        String weighing = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
       // final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                weighing = cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM));
                cursor.moveToNext();
            }
            cursor.close();
        }

       // db.close();
        return weighing;
    }
    public static String getBatchItemEnableEdit(String prdID) {
        String batchEdit = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                batchEdit = cursor.getString(cursor.getColumnIndex(PRD_ENABLE_BATCH_ITEM_EDIT));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batchEdit;
    }
    public static ArrayList<RouteItemDataModel> getAllItemRetRequestWO(int count,String query,String cusid) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();

        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS  WITH MaxStartDates AS ( "+
                " SELECT DISTINCT"+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" ";

        String secondQuery = "CREATE TABLE FinalItemPriceOrder AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id," +
                "pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPriceOrder B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                " order by cast(IM.pru_upc as int) desc";

        String selectQuery = "SELECT DISTINCT \n" +
                "    RT1.h_pru_upc,\n" +
                "    RT1.h_uom_name,\n" +
                "    RT2.l_uom_name," +
                "\tRT1.h_pru_uom_id,\n" +
                "    (SELECT pru_price \n" +
                "       FROM FinalItemPriceOrder X \n" +
                "      WHERE X.prd_ID = a.prd_id \n" +
                "        AND X.pru_uom_id = h_pru_uom_id) h_pru_price,\n" +
                "    RT1.h_uom_id,\n" +
                "    RT2.l_pru_upc,\n" +
                "    RT2.l_pru_uom_id,\n" +
                "    (SELECT pru_price \n" +
                "       FROM FinalItemPriceOrder X \n" +
                "      WHERE X.prd_ID = a.prd_id \n" +
                "        AND X.pru_uom_id = l_pru_uom_id) l_pru_price,\n" +
                "    RT2.l_uom_id,\n" +
                "    a.prd_id,\n" +
                "    c.cus_id,\n" +
                "    b.pmd_VATPerc,\n" +
                "    a.prd_name,\n" +
                "    d.rcs_IsVAT as rcs_IsVAT,\n" +
                "    a.prd_cat_id,\n" +
                "    a.prd_sct_id,\n" +
                "    a.prd_name,\n" +
                "    a.prd_NameArabic,\n" +
                "    a.prd_Image,\n" +
                "    a.weighing_item,\n" +
                "    a.Spec,\n" +
                "    a.prd_NameArabic_Long_Description,\n" +
                "    a.prd_item_long_desc,\n" +
                "    a.prd_code,\n" +
                "    ifnull(ot.h_uom_qty,0) as h_uom_qty,\n" +
                "    ifnull(ot.l_uom_qty,0) as l_uom_qty,\n" +
                "    ifnull(ot.h_uom_id,0) as h_uom_id,\n" +
                "    ifnull(ot.l_uom_id,0) as l_uom_id,\n" +
                "    ifnull(ot.reason,0) as reason,\n" +
                "    ifnull(ot.image_data,null) as image_data,\n" +
                "    COALESCE(ot.h_uom_price, sp_h.pld_returnprice, \n" +
                "    (SELECT pru_return_price \n" +
                "       FROM FinalItemPriceOrder X \n" +
                "      WHERE X.prd_ID = a.prd_id \n" +
                "        AND X.pru_uom_id = RT1.h_pru_uom_id)\n" +
                ") as h_uom_price,\n" +
                "    COALESCE(ot.l_uom_price, sp_l.pld_returnprice, \n" +
                "    (SELECT pru_return_price \n" +
                "       FROM FinalItemPriceOrder X \n" +
                "      WHERE X.prd_ID = a.prd_id \n" +
                "        AND X.pru_uom_id = RT2.l_pru_uom_id)\n" +
                ") as l_uom_price,\n" +
                "    ifnull(ot.h_uom_upc,0)  as h_uom_upc,\n" +
                "    ifnull(ot.l_uom_upc,0)  as l_uom_upc,\n" +
                "    b.IsMustSellItem,\n" +
                "    ifnull(promotion,'0') as Ispromotion\n" +
                "FROM tb_Route_Items a \n" +
                "INNER JOIN tb_cus_map_detail b \n" +
                "    ON b.prd_id = a.prd_id \n" +
                "INNER JOIN tb_cus_map_header c \n" +
                "    ON c.cpm_pmg_id = b.cpm_pmg_id \n" +
                "INNER JOIN tb_Customer d \n" +
                "    ON d.Customer_id=c.cus_id\n" +
                "LEFT OUTER JOIN tb_temp_ret_request ot \n" +
                "    ON ot.cld_itm_id = a.prd_id\n" +
                "LEFT OUTER JOIN (\n" +
                "    SELECT DISTINCT ifnull(pq.qld_prd_id,'0') as 'promotion'\n" +
                "    FROM tb_promotion p \n" +
                "    INNER JOIN tb_Promo_Qualification pq \n" +
                "        ON pq.qlh_id=p.prm_qlh_id \n" +
                "    WHERE p.rcp_cus_id="+cusid+"\n" +
                ") PRM \n" +
                "    ON PRM.promotion=a.prd_id \n" +
                "\n" +
                "LEFT OUTER JOIN (\n" +
                "    SELECT max(cast(pru_upc as INTEGER)) as h_pru_upc,  \n" +
                "           IU.id as 'hid',\n" +
                "           ifnull(ot.h_uom_id,pru_uom_id) as h_pru_uom_id,\n" +
                "           pru_price as h_pru_price,\n" +
                "           ifnull(ot.h_uom_id,u.uom_id) as h_uom_id,\n" +
                "           rop_prd_id , u.uom_name as h_uom_name" +
                "    FROM tb_Route_Items_Sel_UOM IU\n" +
                "    INNER JOIN tb_ItemUOM u \n" +
                "        ON u.uom_id=iu.pru_uom_id\n" +
                "    LEFT OUTER JOIN tb_temp_ret_request ot \n" +
                "        ON ot.cld_itm_id = iu.rop_prd_id\n" +
                "    GROUP BY rop_prd_id\n" +
                ") RT1 \n" +
                "    ON RT1.rop_prd_id= a.prd_id \n" +
                "\n" +
                "LEFT OUTER JOIN (\n" +
                "    SELECT min(cast(pru_upc  as INTEGER)) as l_pru_upc , \n" +
                "           IU.id as 'lid',\n" +
                "           ifnull(ot.l_uom_id,pru_uom_id) as l_pru_uom_id,\n" +
                "           pru_price as l_pru_price,\n" +
                "           ifnull(ot.l_uom_id,u.uom_id) as l_uom_id,\n" +
                "           rop_prd_id , u.uom_name as l_uom_name" +
                "    FROM tb_Route_Items_Sel_UOM IU \n" +
                "    INNER JOIN tb_ItemUOM u \n" +
                "        ON u.uom_id=iu.pru_uom_id \t\n" +
                "    LEFT OUTER JOIN tb_temp_ret_request ot \n" +
                "        ON ot.cld_itm_id = iu.rop_prd_id\n" +
                "    GROUP BY rop_prd_id\n" +
                ") RT2 \n" +
                "    ON RT2.rop_prd_id= a.prd_id  \n" +
                "\n" +
                "LEFT OUTER JOIN TEMPSpecialPriceOrder sp_h \n" +
                "    ON sp_h.prd_id = a.prd_id \n" +
                "   AND sp_h.pld_uom_ID = RT1.h_pru_uom_id\n" +
                "LEFT OUTER JOIN TEMPSpecialPriceOrder sp_l \n" +
                "    ON sp_l.prd_id = a.prd_id \n" +
                "   AND sp_l.pld_uom_ID = RT2.l_pru_uom_id\n" +
                "\n" +
                "WHERE a.EnableOrderHold='N' \n" +
                "  AND "+query+" \n" +
                "ORDER BY CAST(ifnull(a.sort_id,0) as INT) \n" +
                "LIMIT 200 OFFSET ("+count+" - 1) * 200;\n" ;


        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
        String dropQuery2 = "drop table FinalItemPriceOrder";

Log.d("firstQuery",firstQuery);
Log.d("secondQuery",secondQuery);
Log.d("selectQuery",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
//        try {
            db.execSQL(firstQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(selectQuery, null);

            db.setTransactionSuccessful();

//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//        }
//        finally {
            db.endTransaction();
//        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("h_pru_upc")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("l_pru_upc")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_pru_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("l_pru_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));

                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("h_uom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("l_uom_price")));

                data.setItem_img(cursor.getBlob(cursor.getColumnIndex("image_data")));
                data.setReasonId(cursor.getString(cursor.getColumnIndex("reason")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
//        try{
            db.execSQL(dropQuery1);
            db.execSQL(dropQuery2);
//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//        }

        db.close();
        return model;
    }
    public static ArrayList<OutOfStockDBModel> getAllCustomerVanStockProductList(String customerId,String routeType) {
        String freqTableName = "tb_Frequently_Bought_Items";
        if ("OR".equalsIgnoreCase(routeType) || "OA".equalsIgnoreCase(routeType) || "DL".equalsIgnoreCase(routeType)) {
            freqTableName = "tb_Frequently_Bought_Items_Order";
        }


        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                " SELECT P.EnableSalesHold, P.EnableOrderHold, P.EnableReturnHold, " +
                        " P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_brd_id, P.prd_cat_id, " +
                        " P.prd_sct_id, P.prd_code, C.cat_code, C.cat_name, C.cat_NameArabic, " +
                        " SC.sct_code, SC.sct_name, SC.sct_NameArabic, " +
                        " B.brand_name, B.brd_NameArabic, d.customer_id, b.IsMustSellItem, " +
                        " S.case_qty, S.piece_qty, S.quantity, " +
                        " ifnull(PRM.promotion,'0') as Ispromotion, " +
                        " CASE WHEN F.prd_ID IS NOT NULL THEN 1 ELSE 0 END AS rcs_freqbought " + // ✅ new column
                        " FROM tb_Route_Items P " +
                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
                        " INNER JOIN tb_Category C ON P.prd_cat_id = C.cat_id " +
                        " INNER JOIN tb_Sub_Category SC ON SC.sct_id = P.prd_sct_id " +
                        " INNER JOIN tb_Brand B ON B.brand_id = P.prd_brd_id " +
                        " INNER JOIN tb_Stock S ON S.itm_id = P.prd_id " +
                        " LEFT OUTER JOIN ( " +
                        "     SELECT DISTINCT ifnull(pq.qld_prd_id,'0') AS promotion " +
                        "     FROM tb_promotion pr " +
                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
                        "     WHERE pr.rcp_cus_id = ? " +   // 👈 promotion filter parameter
                        " ) PRM ON PRM.promotion = P.prd_id " +
                        " LEFT JOIN "+ freqTableName +" F ON F.prd_ID = P.prd_id AND F.cus_ID = d.customer_id " + // ✅ check if product exists for customer
                        " WHERE d.customer_id = ? " +       // 👈 customer filter parameter
                        " ORDER BY CAST(P.sort_id AS INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCat_Name_arabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSub_Name_arabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnableOrderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnableReturnshold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setIs_must_sell(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setIsFreqBoughtitem(cursor.getString(cursor.getColumnIndex("rcs_freqbought")));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<OutOfStockDBModel> getAllCustomerPromotionProductList(String customerId) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                " SELECT P.EnableSalesHold, P.EnableOrderHold, P.EnableReturnHold, " +
                        " P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_brd_id, P.prd_cat_id, " +
                        " P.prd_sct_id, P.prd_code, C.cat_code, C.cat_name, C.cat_NameArabic, " +
                        " SC.sct_code, SC.sct_name, SC.sct_NameArabic, " +
                        " B.brand_name, B.brd_NameArabic, d.customer_id, b.IsMustSellItem, " +
                        " ifnull(PRM.promotion,'0') as Ispromotion " +
                        " FROM tb_Route_Items P " +
                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
                        " INNER JOIN tb_Category C ON P.prd_cat_id = C.cat_id " +
                        " INNER JOIN tb_Sub_Category SC ON SC.sct_id = P.prd_sct_id " +
                        " INNER JOIN tb_Brand B ON B.brand_id = P.prd_brd_id " +
                        " INNER JOIN ( " +
                        "     SELECT DISTINCT pq.qld_prd_id AS promotion " +
                        "     FROM tb_promotion pr " +
                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
                        "     WHERE pr.rcp_cus_id = ? " +
                        " ) PRM ON PRM.promotion = P.prd_id " +
                        " WHERE d.customer_id = ? " +
                        " ORDER BY CAST(P.sort_id AS INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCat_Name_arabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSub_Name_arabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnableOrderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnableReturnshold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setIs_must_sell(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<OutOfStockDBModel> getAllCustomerNonVanStockProductList(String customerId,String routeType) {
        String freqTableName = "tb_Frequently_Bought_Items";
        if ("OR".equalsIgnoreCase(routeType) || "OA".equalsIgnoreCase(routeType) || "DL".equalsIgnoreCase(routeType)) {
            freqTableName = "tb_Frequently_Bought_Items_Order";
        }



        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                " SELECT P.EnableSalesHold, P.EnableOrderHold, P.EnableReturnHold, " +
                        " P.prd_id, P.prd_name, P.prd_NameArabic, P.prd_brd_id, P.prd_cat_id, " +
                        " P.prd_sct_id, P.prd_code, C.cat_code, C.cat_name, C.cat_NameArabic, " +
                        " SC.sct_code, SC.sct_name, SC.sct_NameArabic, " +
                        " B.brand_name, B.brd_NameArabic, d.customer_id, b.IsMustSellItem, " +
                        " ifnull(PRM.promotion,'0') as Ispromotion, " +
                        " CASE WHEN F.prd_ID IS NOT NULL THEN 1 ELSE 0 END AS rcs_freqbought " + // ✅ new column
                        " FROM tb_Route_Items P " +
                        " INNER JOIN tb_cus_map_detail b ON b.prd_id = P.prd_id " +
                        " INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        " INNER JOIN tb_Customer d ON d.customer_id = c.cus_id " +
                        " INNER JOIN tb_Category C ON P.prd_cat_id = C.cat_id " +
                        " INNER JOIN tb_Sub_Category SC ON SC.sct_id = P.prd_sct_id " +
                        " INNER JOIN tb_Brand B ON B.brand_id = P.prd_brd_id " +
                        " LEFT JOIN tb_Stock S ON S.itm_id = P.prd_id " +
                        " LEFT OUTER JOIN ( " +
                        "     SELECT DISTINCT ifnull(pq.qld_prd_id,'0') AS promotion " +
                        "     FROM tb_promotion pr " +
                        "     INNER JOIN tb_Promo_Qualification pq ON pq.qlh_id = pr.prm_qlh_id " +
                        "     WHERE pr.rcp_cus_id = ? " +  // promotion filter parameter
                        " ) PRM ON PRM.promotion = P.prd_id " +
                        " LEFT JOIN " +freqTableName+ " F ON F.prd_ID = P.prd_id AND F.cus_ID = d.customer_id " + // ✅ check if product exists for customer
                        " WHERE d.customer_id = ? " +       // customer filter parameter
                        "   AND S.itm_id IS NULL " +        // only non-vanstock items
                        " ORDER BY CAST(P.sort_id AS INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId,customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex(PRD_CODE)));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_Name_arabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setCat_Name_arabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setSub_Name_arabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex("customer_id")));
                data.setBrd_Name_arabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnableOrderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnableReturnshold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setIs_must_sell(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                data.setIsPromo(cursor.getString(cursor.getColumnIndex("Ispromotion")));
                data.setIsFreqBoughtitem(cursor.getString(cursor.getColumnIndex("rcs_freqbought")));

                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }
    public static Integer getFreqItemCount(String cus_id) {
        Integer count1 = 0;

        String selectQuery =
                "SELECT COUNT(DISTINCT a.prd_id) AS count1 " +
                        "FROM tb_Route_Items a " +
                        "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                        "INNER JOIN tb_Stock e ON e.itm_id = a.prd_id " +
                        "INNER JOIN tb_Frequently_Bought_Items f ON f.prd_ID = a.prd_id " +
                        "LEFT JOIN tb_temp_sales_request ot ON ot.cld_itm_id = a.prd_id " +
                        "WHERE d.Customer_id = " + cus_id + " " +
                        "AND d.rcs_EnableFrequentlyBoughtItems = 'Y' " +
                        "AND f.prd_ID IS NOT NULL " +
                        "AND e.itm_id IS NOT NULL " +
                        "AND ot.cld_itm_id IS NOT NULL " +
                        "AND ( " +
                        "       CAST(COALESCE(ot.h_uom_qty, '0') AS REAL) > 0 " +
                        "    OR CAST(COALESCE(ot.l_uom_qty, '0') AS REAL) > 0 " +
                        ")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
            }
            cursor.close();
        }
        db.close();
        return count1;
    }
    public static Integer getFreqItemCount1(String cus_id) {
        Integer count1 = 0;

        String selectQuery =
                "SELECT COUNT(DISTINCT a.prd_id) AS count1 " +
                        "FROM tb_Route_Items a " +
                        "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                        "INNER JOIN tb_Stock e ON e.itm_id = a.prd_id " +
                        "INNER JOIN tb_Frequently_Bought_Items f ON f.prd_ID = a.prd_id " +
                        "WHERE d.Customer_id = " + cus_id + " " +
                        "AND d.rcs_EnableFrequentlyBoughtItems = 'Y' " +
                        "AND f.prd_ID IS NOT NULL " +
                        "AND e.itm_id IS NOT NULL ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
            }
            cursor.close();
        }
        db.close();
        return count1;
    }
    public static Integer getFreqItemCountOrder(String cus_id) {
        Integer count1 = 0;

        String selectQuery =
                "SELECT COUNT(DISTINCT a.prd_id) AS count1 " +
                        "FROM tb_Route_Items a " +
                        "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                        "INNER JOIN tb_Frequently_Bought_Items_Order f ON f.prd_ID = a.prd_id " +
                        "LEFT JOIN tb_temp_order_request ot ON ot.cld_itm_id = a.prd_id " +
                        "WHERE d.Customer_id = " + cus_id + " " +
                        "AND d.rcs_EnableFrequentlyBoughtItems = 'Y' " +
                        "AND f.prd_ID IS NOT NULL " +
                        "AND ot.cld_itm_id IS NOT NULL " +
                        "AND ( " +
                        "       CAST(COALESCE(ot.h_uom_qty, '0') AS REAL) > 0 " +
                        "    OR CAST(COALESCE(ot.l_uom_qty, '0') AS REAL) > 0 " +
                        ")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
            }
            cursor.close();
        }
        db.close();
        return count1;
    }

    public static Integer getFreqItemCountOrder1(String cus_id) {
        Integer count1 = 0;

        String selectQuery =
                "SELECT COUNT(DISTINCT a.prd_id) AS count1 " +
                        "FROM tb_Route_Items a " +
                        "INNER JOIN tb_cus_map_detail b ON b.prd_id = a.prd_id " +
                        "INNER JOIN tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                        "INNER JOIN tb_Customer d ON d.Customer_id = c.cus_id " +
                        "INNER JOIN tb_Frequently_Bought_Items_Order f ON f.prd_ID = a.prd_id " +
                        "WHERE d.Customer_id = " + cus_id + " " +
                        "AND d.rcs_EnableFrequentlyBoughtItems = 'Y' " +
                        "AND f.prd_ID IS NOT NULL ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count1 = cursor.getInt(cursor.getColumnIndex("count1"));
            }
            cursor.close();
        }
        db.close();
        return count1;
    }

    public static String getItemName(String itemID) {

        String CusId = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                CusId = cursor.getString(cursor.getColumnIndex(PRD_NAME));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return CusId;
    }
    public static String getItemNameArabic(String itemID) {

        String CusId = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                CusId = cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return CusId;
    }
}
