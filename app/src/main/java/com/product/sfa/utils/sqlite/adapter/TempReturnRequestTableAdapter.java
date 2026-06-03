package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;

import java.util.ArrayList;

public class TempReturnRequestTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_TEMP_RET_REQUEST = "tb_temp_ret_request";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String H_UOM_PRICE = "h_uom_price";
    private static final String L_UOM_PRICE = "l_uom_price";
    private static final String HUOM_ACTUAL_PRICE = "huom_actual_price";
    private static final String LUOM_ACTUAL_PRICE = "luom_actual_price";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String L_UOM_QTY = "l_uom_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String H_UOM_UPC = "h_uom_upc";
    private static final String L_UOM_UPC = "l_uom_upc";
    private static final String LINE_TOTAL = "line_total";
    private static final String TOTAL_QTY = "total_qty";
    private static final String VAT_PERCENT = "vat_percent";
    private static final String IS_VAT_ENABLED = "is_vat_enabled";
    private static final String DISCOUNT = "discount";
    private static final String CAT_ID = "cat_id";
    private static final String SUB_CAT_ID = "sub_cat_id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String IS_MUST_SELL_ITEM = "IsMustSellItem";
    private static final String IMAGE_DATA = "image_data";
    private static final String REASON = "reason";
    private static final String IS_APPROVED = "is_approved";
    private static final String TOTAMT_WITHOUT_PRICECHANGE = "totamt_nopricechange";

    //Create table query
    private static final String CREATE_TEMP_ORDER_REQUEST = "CREATE TABLE " + TABLE_TEMP_RET_REQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + L_UOM_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + H_UOM_PRICE + " TEXT,"
            + L_UOM_PRICE + " TEXT,"
            + HUOM_ACTUAL_PRICE + " TEXT,"
            + LUOM_ACTUAL_PRICE + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUB_CAT_ID + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + IS_VAT_ENABLED + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + IMAGE_DATA + " BLOB,"
            + REASON + " TEXT,"
            + IS_APPROVED + " TEXT,"
            + TOTAMT_WITHOUT_PRICECHANGE + " TEXT,"
            + IS_MUST_SELL_ITEM + " TEXT"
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

        db.execSQL(CREATE_TEMP_ORDER_REQUEST);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_RET_REQUEST);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RET_REQUEST);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_RET_REQUEST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllTempOrderRequest(ArrayList<SalesOrderDetailsDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_TEMP_RET_REQUEST +" where cld_itm_id = "+model.get(i).getCld_itm_id());
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUB_CAT_ID, model.get(i).getSubCatId());
                values.put(IS_VAT_ENABLED, model.get(i).getIsVatEnabled());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_MUST_SELL_ITEM, model.get(i).getIs_mus_sell_item());


                db.insert(TABLE_TEMP_RET_REQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertRetRequest(ArrayList<SalesOrderDetailsDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_TEMP_RET_REQUEST +" where cld_itm_id = "+model.get(i).getCld_itm_id());
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(L_UOM_QTY, model.get(i).getL_uom_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(L_UOM_ID, model.get(i).getL_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getH_uom_price());
                values.put(L_UOM_PRICE, model.get(i).getL_uom_price());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUB_CAT_ID, model.get(i).getSubCatId());
                values.put(IS_VAT_ENABLED, model.get(i).getIsVatEnabled());
                values.put(IMAGE_DATA, model.get(i).getItem_img());
                values.put(REASON, model.get(i).getReasonId());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(IS_MUST_SELL_ITEM, model.get(i).getIs_mus_sell_item());


                db.insert(TABLE_TEMP_RET_REQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTempOrderRequestTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RET_REQUEST,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesOrderDetailsDataModel> getNewCollectionDetails() {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_ret_request";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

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
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(IMAGE_DATA)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));

//                data.setItem_img(cursor.getBlob(cursor.getColumnIndex("image_data")));
//                data.setReasonId(cursor.getString(cursor.getColumnIndex("reason")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsToSave() {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_temp_ret_request";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(H_UOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(L_UOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(IS_VAT_ENABLED)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex(SUB_CAT_ID)));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex(IS_MUST_SELL_ITEM)));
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


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RET_REQUEST + " WHERE " + CLD_ITM_ID + " = ?" ;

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
        return isExits;
    }
    public static ArrayList<CollectionReqDetailsDataModel> getNewItemDetails(String query) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        String selectQuery ="";
        // Select All Query
        if (query.equals("")) {
            selectQuery = " SELECT b.cld_itm_id,a.prd_name,a.prd_code,b.h_uom_qty,b.l_uom_qty,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id FROM tb_temp_ret_request b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id where (b.l_uom_qty <> 0 OR b.h_uom_qty <> 0) order by CAST(ifnull(a.sort_id,0) as INT)";
        }else {
            selectQuery = " SELECT b.cld_itm_id,a.prd_name,a.prd_code,b.h_uom_qty,b.l_uom_qty,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id FROM tb_temp_ret_request b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id where (b.l_uom_qty <> 0 OR b.h_uom_qty <> 0) and "+query+" order by CAST(ifnull(a.sort_id,0) as INT)";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));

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
            db.update(TABLE_TEMP_RET_REQUEST,values,CLD_ITM_ID + " = "+ itemId + " and " + H_UOM_ID + " = " + HuomId,null);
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
            db.update(TABLE_TEMP_RET_REQUEST,values,CLD_ITM_ID + " = "+ itemId + " and " + L_UOM_ID + " = " + LuomId,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateUploadStatus(byte[] byteArray,String reason,String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(IMAGE_DATA,byteArray);
            values.put(REASON,reason);
            db.update(TABLE_TEMP_RET_REQUEST,values,CLD_ITM_ID + " = "+ id,null);
            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesOrderDetailsDataModel> getDataForPriceChangeCheck() {

        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT cld_itm_id,h_uom_id,l_uom_id FROM tb_temp_ret_request";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesOrderDetailsDataModel data = new SalesOrderDetailsDataModel();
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
    public static void UpdateHUomPrice(String ItemId,String Price,String approved){

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_UOM_PRICE,Price);
        values.put(HUOM_ACTUAL_PRICE,Price);
        values.put(IS_APPROVED,approved);

        db.update(TABLE_TEMP_RET_REQUEST,values,CLD_ITM_ID +" = ?  ",new String[]{ItemId});
        db.close();
    }
    public static void UpdateLUomPrice(String ItemId,String Price,String approved){

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(L_UOM_PRICE,Price);
        values.put(LUOM_ACTUAL_PRICE,Price);
        values.put(IS_APPROVED,approved);

        db.update(TABLE_TEMP_RET_REQUEST,values,CLD_ITM_ID +" = ?  ",new String[]{ItemId});
        db.close();
    }
}
