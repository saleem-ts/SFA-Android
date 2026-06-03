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
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import java.util.ArrayList;

public class NewCollectionDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_COLLECTION_REQ_DETAILS = "tb_New_Collection_Req_Details";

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
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_ID= "h_uom_id";
    private static final String L_UOM_ID= "l_uom_id";
    private static final String H_UOM_UPC= "h_uom_upc";
    private static final String L_UOM_UPC= "l_uom_upc";
    private static final String LINE_TOTAL= "line_total";
    private static final String TOTAL_QTY= "total_qty";
    private static final String VAT_PERCENT= "vat_percent";
    private static final String DISCOUNT= "discount";
    private static final String VAT_AMT= "vat_amt";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String DISC_PERCENTAGE = "disc_percentage";

    private static final String TYPE = "type";
    private static final String HIGHER_SPL_PRICE_ID = "higher_spl_price_Id";
    private static final String LOWER_SPL_PRICE_ID = "lower_spl_price_Id";


    //Create table query
    private static final String CREATE_NEW_COLLECTION_REQ_DETAILS_TABLE = "CREATE TABLE " + TABLE_NEW_COLLECTION_REQ_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CLD_PRICE + " TEXT,"
            + CLD_QTY + " TEXT,"
            + CASE_QTY + " TEXT,"
            + PIECE_QTY + " TEXT,"
            + CASE_PRICE + " TEXT,"
            + PIECE_PRICE + " TEXT,"
            + STD_CASE_PRICE + " TEXT,"
            + STD_PIECE_PRICE + " TEXT,"
            + SELLING_CASE_PRICE + " TEXT,"
            + SELLING_PIECE_PRICE + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + HIGHER_SPL_PRICE_ID + " TEXT,"
            + LOWER_SPL_PRICE_ID + " TEXT,"
            //+ UPC + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + VAT_AMT + " DOUBLE,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + TYPE + " TEXT"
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

    public static void insertAllNewCollectionReqDetails(ArrayList<CollectionReqDetailsDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(CLD_PRICE, model.get(i).getPrice());
                values.put(CLD_QTY, model.get(i).getQty());
                values.put(CASE_QTY, model.get(i).getCaseQty());
                values.put(PIECE_QTY, model.get(i).getPieceQty());
                values.put(CASE_PRICE, model.get(i).getCasePrice());
                values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                values.put(STD_CASE_PRICE, model.get(i).getStdCasePiece());
                values.put(STD_PIECE_PRICE, model.get(i).getStdPiecePrice());
                values.put(SELLING_CASE_PRICE, model.get(i).getSellingCasePrice());
                values.put(SELLING_PIECE_PRICE, model.get(i).getSellingPiecePrice());
                values.put(H_UOM_ID, model.get(i).getSelectedHigherUom());
                values.put(L_UOM_ID, model.get(i).getSelectedLowerUom());
                values.put(H_UOM_UPC, model.get(i).getHigherUpc());
                values.put(L_UOM_UPC, model.get(i).getLowerUpc());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(VAT_AMT, model.get(i).getVat_amt());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(TYPE, model.get(i).getType());
                values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                db.insert(TABLE_NEW_COLLECTION_REQ_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void insertAllNewCollectionReqDetailsDb(SQLiteDatabase dbOuter, ArrayList<CollectionReqDetailsDataModel> model) {
        final SQLiteDatabase db = dbOuter;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(CLD_PRICE, model.get(i).getPrice());
                values.put(CLD_QTY, model.get(i).getQty());
                values.put(CASE_QTY, model.get(i).getCaseQty());
                values.put(PIECE_QTY, model.get(i).getPieceQty());
                values.put(CASE_PRICE, model.get(i).getCasePrice());
                values.put(PIECE_PRICE, model.get(i).getPiecePrice());
                values.put(STD_CASE_PRICE, model.get(i).getStdCasePiece());
                values.put(STD_PIECE_PRICE, model.get(i).getStdPiecePrice());
                values.put(SELLING_CASE_PRICE, model.get(i).getSellingCasePrice());
                values.put(SELLING_PIECE_PRICE, model.get(i).getSellingPiecePrice());
                values.put(H_UOM_ID, model.get(i).getSelectedHigherUom());
                values.put(L_UOM_ID, model.get(i).getSelectedLowerUom());
                values.put(H_UOM_UPC, model.get(i).getHigherUpc());
                values.put(L_UOM_UPC, model.get(i).getLowerUpc());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                values.put(VAT_PERCENT, model.get(i).getVatPercent());
                values.put(DISCOUNT, model.get(i).getDiscount());
                values.put(VAT_AMT, model.get(i).getVat_amt());
                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(TYPE, model.get(i).getType());
                values.put(HIGHER_SPL_PRICE_ID, model.get(i).getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, model.get(i).getLowerSpclPriceId());
                db.insert(TABLE_NEW_COLLECTION_REQ_DETAILS, null, values);
            }
            

    }

    public static double getCollectionTotalDiscAmount(int key) {
        double amount = 0;

        String sumQuery = "SELECT sum(ifnull(discount,0.0)) as  TOTAL" + " FROM "
                + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE cld_clr_id="+key+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsforupload(String pkey) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        //String selectQuery = "SELECT * FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE  " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)"; //cmnted by arya for passing promotion tag
//        String selectQuery = " SELECT a.*, (pdq.itm_ID IS NOT NULL) AS PromoFlag FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id = b.prd_id LEFT JOIN tb_PromotionDetailQualification pdq ON pdq.Col_ID = a.cld_clr_id AND pdq.itm_ID = a.cld_itm_id WHERE a.cld_clr_id = ? order by CAST(ifnull(b.sort_id,0) as INT)";//cmnted by arya for removing duplictin when same item is there in  multiple promotion
        String selectQuery = " SELECT a.*, (pdq.itm_ID IS NOT NULL) AS PromoFlag FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id = b.prd_id LEFT JOIN ( SELECT DISTINCT Col_ID, itm_ID FROM tb_PromotionDetailQualification ) pdq ON pdq.Col_ID = a.cld_clr_id AND pdq.itm_ID = a.cld_itm_id WHERE a.cld_clr_id = ? ORDER BY CAST(IFNULL(b.sort_id,0) AS INTEGER)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TransType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setStdCasePiece(cursor.getString(cursor.getColumnIndex(STD_CASE_PRICE)));
                data.setStdPiecePrice(cursor.getString(cursor.getColumnIndex(STD_PIECE_PRICE)));
                data.setSellingCasePrice(cursor.getString(cursor.getColumnIndex(SELLING_CASE_PRICE)));
                data.setSellingPiecePrice(cursor.getString(cursor.getColumnIndex(SELLING_PIECE_PRICE)));
                data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndex(HIGHER_SPL_PRICE_ID)));
                data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndex(LOWER_SPL_PRICE_ID)));
                data.setIsPromo(
                        cursor.getString(cursor.getColumnIndexOrThrow("PromoFlag"))
                );
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsActionHistory(String pkey) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT * FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TransType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetails(String pkey,String cusid) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT a.*,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_New_Collection_Req_Details a inner join " +
                "tb_New_Collection_Header h on h.id=a.cld_clr_id " +
                "  INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id " +
                " inner join tb_cus_map_detail cm ON  cm.prd_id = b.prd_id " +
                "  inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id and c.cus_id=h.cus_id " +
                " inner join tb_Customer d on d.Customer_id=h.cus_id" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=b.prd_id "+
                "  WHERE a.TYPE='OR' AND " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TransType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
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



    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsfordraft(String pkey,String cusid) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT a.*,cm.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_New_Collection_Req_Details a inner join " +
                "tb_New_Collection_Header h on h.id=a.cld_clr_id " +
                "  INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id " +
                " inner join tb_cus_map_detail cm ON  cm.prd_id = b.prd_id " +
                "  inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id and c.cus_id=h.cus_id " +
                " inner join tb_Customer d on d.Customer_id=h.cus_id" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusid+") PRM on PRM.promotion=b.prd_id "+
                "  WHERE  " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TransType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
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

    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsItem(String pkey,String Itm_ID) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ? AND " + CLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey,Itm_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateCollectionDetail(int pkey, ArrayList<CollectionReqDetailsDataModel> model) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CASE_QTY, model.get(i).getCaseQty());
                values.put(PIECE_QTY, model.get(i).getPieceQty());
                values.put(LINE_TOTAL, model.get(i).getLineTotal());
                values.put(TOTAL_QTY, model.get(i).getOdd_TotalQty());
                db.update(TABLE_NEW_COLLECTION_REQ_DETAILS, values, CLD_CLR_ID + " = " + pkey + " and " + CLD_ITM_ID + " = " + model.get(i).getCld_itm_id(), null);

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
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
    public static ArrayList<CollectionReqDetailsDataModel> getFilteredCollectionItems(String Query) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + Query;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsFilter(String pkey,int count,String query,String cusId) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
//        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
//                "ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
//                "ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price," +
//                "ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,b.vat_percent,0 as quantity,a.prd_name," +
//                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion" +
//                " FROM tb_New_Collection_Req_Details b " +
//                " inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id " +
//                " inner join tb_cus_map_detail md ON "+
//                " md.prd_id = a.prd_id  inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id "+
//                " inner join tb_Customer d on d.Customer_id="+cusId+
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
//                " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query +
//                " union " +
//                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
//                " ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id," +
//                " ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc," +
//                " ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
//                " d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
//                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
//                "tb_promotion p inner join tb_Promo_Qualification "+
//                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
//                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
                "ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,\n" +
                "ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) \n" +
                "as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,b.vat_percent,\n" +
                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,\n" +
                "ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_New_Collection_Req_Details b  \n" +
                "inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id  \n" +
                "inner join tb_cus_map_detail md ON  md.prd_id = a.prd_id  \n" +
                "inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id\n" +
                "  inner join tb_Customer d on d.Customer_id="+cusId +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id left outer join \n" +
                " (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
                " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query +
                " union\n" +
                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,\n" +
                " c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty," +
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
                "                   )) as l_uom_id, ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,\n" +
                " ifnull(ot.h_uom_upc,0) as h_uom_upc, ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,\n" +
                " a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion \n" +
                " FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setItmImage(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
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
    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsFilter_Must_sell(String pkey,int count,String query,String cusId) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price," +
                "ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,b.vat_percent,0 as quantity,a.prd_name," +
                "a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,ot.IsMustSellItem,ifnull(promotion,'0') as Ispromotion" +
                " FROM tb_New_Collection_Req_Details b " +
                " inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id " +
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE ot.IsMustSellItem='Y' and b.cld_clr_id="+pkey+" and TYPE='OR'" + query +
                " union " +
                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty," +
                " ifnull(ot.l_uom_qty,0) as l_uom_qty,ifnull(ot.h_uom_id,0) as h_uom_id,ifnull(ot.l_uom_id,0) as l_uom_id," +
                " ifnull(ot.h_uom_price,0.00) as prd_case_price,ifnull(ot.l_uom_price,0.00) as prd_piece_price,ifnull(ot.h_uom_upc,0) as h_uom_upc," +
                " ifnull(ot.l_uom_upc,0) as l_uom_upc,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code," +
                " d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_Route_Items a " +
                " inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                " inner join tb_Customer d on d.Customer_id=c.cus_id " +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from " +
                "tb_promotion p inner join tb_Promo_Qualification "+
                "pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id "+
                " WHERE b.IsMustSellItem='Y' and a.EnableOrderHold='N' and c.cus_id = "+cusId+query+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setItmImage(cursor.getString(cursor.getColumnIndex("prd_image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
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

    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsTemp(String pkey,String cusId) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        String selectQuery = "SELECT cm.IsMustSell,Itema.prd_id,a.prd_Image,a.prd_NameArabic_Long_Description,a.prd_NameArabic, a.prd_item_long_desc ,"+cusId+" as cus_id,ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty," +
                "ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id," +
                "ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc," +
                "ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc,0 as vat_percent,0 as quantity,a.prd_name,a.prd_code,d.rcs_isvat as " +
                "rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id FROM tb_New_Collection_Req_Details b" +
                " inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id " +
                "inner join tb_cus_map_detail cm ON  cm.prd_id = a.prd_id  " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = cm.cpm_pmg_id  AND c.Cus_id="+cusId+
                " inner join tb_Customer d on d.Customer_id="+cusId+
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id " +
                " inner  join (select pru_price as h_price,rop_prd_id,pru_uom_id,pru_upc as h_pru_upc from tb_Route_Items_Sel_UOM ) tmphigher on  tmphigher.rop_prd_id=b.cld_itm_id and" +
                " tmphigher.pru_uom_id=b.h_uom_id " +
                "  inner  join (select pru_price as l_price,rop_prd_id,pru_uom_id,pru_upc as l_pru_upc from tb_Route_Items_Sel_UOM) " +
                "  tmplower on  tmplower.rop_prd_id=b.cld_itm_id and" +
                " tmplower.pru_uom_id=b.l_uom_id" +
                "  WHERE  b.cld_clr_id = '"+pkey+"' and TYPE='OR'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setItmImage(cursor.getString(cursor.getColumnIndex("prd_Image")));
                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
                data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<CollectionReqDetailsDataModel> getPDFNewCollectionDetails(String pkey) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pkey});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<RouteItemDataModel> getAllRouteItemDataWithPayTypeOrderForSpinner(int count, String query) {
        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_NEW_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(count)});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
              //  data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
              //  data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
            //   data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
             //   data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
               // data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                //data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                //data.setPrd_item_long_desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
                //data.set(cursor.getString(cursor.getColumnIndex("itm_DescArabic")));
               // data.setPrd_Image(cursor.getString(cursor.getColumnIndex("prd_Image")));

                //data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CollectionReqDetailsDataModel> getNewCollectionDetailsNew(String pkey,String query) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        String selectQuery ="";
        // Select All Query
//        String selectQuery = "SELECT b.prd_cat_id,b.prd_sct_id, FROM tb_New_Collection_Req_Details a INNER JOIN tb_Route_Items b ON a.cld_itm_id=b.prd_id WHERE " + CLD_CLR_ID + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        if (query.equals("")) {
            selectQuery = " SELECT b.cld_itm_id,b.case_price,b.piece_price,b.case_qty,b.piece_qty,b.line_total,b.total_qty,b.vat_percent,b.type,b.discount,b.created_date_time,b.h_uom_upc,b.l_uom_upc,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,a.prd_NameArabic FROM tb_New_Collection_Req_Details b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id where b.cld_clr_id = "+pkey+" order by CAST(ifnull(a.sort_id,0) as INT)";
        }else {
            selectQuery = " SELECT b.cld_itm_id,b.case_price,b.piece_price,b.case_qty,b.piece_qty,b.line_total,b.total_qty,b.vat_percent,b.type,b.discount,b.created_date_time,b.h_uom_upc,b.l_uom_upc,b.l_uom_id,b.h_uom_id,a.prd_cat_id,a.prd_name,a.prd_code,a.prd_sct_id,a.prd_NameArabic FROM tb_New_Collection_Req_Details b INNER JOIN tb_Route_Items a ON b.cld_itm_id = a.prd_id where b.cld_clr_id = "+pkey+" and  "+query+" order by CAST(ifnull(a.sort_id,0) as INT)";
        }
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(CASE_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(PIECE_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINE_TOTAL)));
                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercent(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setOdd_TransType(cursor.getString(cursor.getColumnIndex(TYPE)));
                data.setDiscount(cursor.getDouble(cursor.getColumnIndex(DISCOUNT)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex(H_UOM_UPC)));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex(L_UOM_UPC)));
                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
//    public static ArrayList<CollectionReqDetailsDataModel> getNewRecentOrderData(String pkey,int count,String query,String cusId,String payType,String query1, String query2, String query3) {
//
//        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
//
//        String dropTempSpecialPrice = "DROP TABLE IF EXISTS TEMPSpecialPriceOrder";
//        String dropFinalItemPrice  = "DROP TABLE IF EXISTS FinalItemPriceOrder";
//
//        String firstQuery = "CREATE TABLE TEMPSpecialPriceOrder AS " +
//                "SELECT prd_id , pld_uom_ID , prh_paymode , pld_returnprice , pld_price , MAX(h.StartDate_new)  FROM tb_cus_secial_price_header h \n" +
//                "INNER JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id " +
//                "WHERE h.rcs_cus_id = "+cusId+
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
//
//                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
//                " group by pru_uom_id,pru_price "+
//                " order by cast(IM.pru_upc as int) desc";
//
////        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
////                "ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,\n" +
////                "ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) \n" +
////                "as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc," +
////                "ifnull(ot.h_uom_name,RT1.h_uom_name) as h_uom_name,ifnull(ot.l_uom_name,RT2.l_uom_name) as  l_uom_name,b.vat_percent,\n" +
////                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,\n" +
////                "ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion FROM tb_New_Collection_Req_Details b  \n" +
////                "inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id  \n" +
////                "inner join tb_cus_map_detail md ON  md.prd_id = a.prd_id  \n" +
////                "inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id and mh.cus_id="+cusId+" \n" +
////                "  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id left outer join \n" +
////                " (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
////                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
////                " \n" +
////                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
////                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
////                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
////                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
////                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
////                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
////                " \n" +
////                " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query +query1+
////                "union " +
////                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,\n" +
////                " c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty,a.weighing_item as weighing_item,RT1.h_pru_uom_id as h_uom_id, \n" +
////                "                   RT2.l_pru_uom_id as l_uom_id, \n" +
////                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
////                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
////                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,\n" +
////                " a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion \n" +
////                " FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
////                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
////                " inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
////                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
////                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
////                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
////                " \n" +
////                " left outer join (select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
////                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
////                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
////                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
////                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
////                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
////                " \n" +
////                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
//
//
//        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
//                "ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,\n" +
//                "ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) \n" +
//                "as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc," +
//                "ifnull(ot.h_uom_name,RT1.h_uom_name) as h_uom_name,ifnull(ot.l_uom_name,RT2.l_uom_name) as  l_uom_name,b.vat_percent,\n" +
//                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,\n" +
//                "ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
//                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
//                "FROM tb_New_Collection_Req_Details b  \n" +
//                "inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id  \n" +
//                "inner join tb_cus_map_detail md ON  md.prd_id = a.prd_id  \n" +
//                "inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id and mh.cus_id="+cusId+" \n" +
//                "  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id left outer join \n" +
//                " (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
//                " \n" +
//                "  left join tb_Frequently_Bought_Items_Order FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
//
//                " left outer join (  select max(cast(IU.pru_upc as REAL)) as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select min(cast(IU.pru_upc as REAL)) as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
////                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
////                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
////                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
////                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
////                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
////                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " \n" +
//                " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query+query1+query3+
//                "union " +
//                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,\n" +
//                " c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty,a.weighing_item as weighing_item,RT1.h_pru_uom_id as h_uom_id, \n" +
//                "                   RT2.l_pru_uom_id as l_uom_id, \n" +
//                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
//                "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
//                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,\n" +
//                " a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, \n" +
//                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
//                " FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
//                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
//                " inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
//                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
//                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
//                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
//                " \n" +
//                "  left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
//                " left outer join (select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
//                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
//                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
//                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
//                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
//                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
//                " \n" +
//                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
////                "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
////                "LIMIT 50 OFFSET ("+count+" - 1) * 50";
//
////        String dropQuery1 = "drop table TEMPSpecialPriceOrder";
////        String dropQuery2 = "drop table FinalItemPriceOrder";
//
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor=null;
//        db.beginTransaction();
//        try {
//            // ✅ DROP FIRST
//            db.execSQL(dropTempSpecialPrice);
//            db.execSQL(dropFinalItemPrice);
//
//            db.execSQL(firstQuery);
//            db.execSQL(secondQuery);
//            cursor = db.rawQuery(selectQuery, null);
////            db.execSQL(dropQuery1);
////            db.execSQL(dropQuery2);
//            db.setTransactionSuccessful();
//
//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//            //db.endTransaction();
//        }
//        finally {
//            db.endTransaction();
//        }
//
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
//                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
//                data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
//                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
//                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
//                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
//                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
//                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
//                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
//                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
//                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
//                data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
//                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
//                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
//                data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
//                data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
//                data.setItmImage(cursor.getString(cursor.getColumnIndex("prd_image")));
//                data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
//                data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
//                data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
//                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
//                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
//                data.setIs_mus_sell_item(cursor.getString(cursor.getColumnIndex("IsMustSellItem")));
//                data.setIs_promotion(cursor.getString(cursor.getColumnIndex("Ispromotion")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("h_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("l_uom_name")));
//                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
//                data.setRcs_EnableFrequentlyBoughtItems(cursor.getString(cursor.getColumnIndex("IsFrequentlyBought")));
//                model.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//        try{
//            // ✅ DROP FIRST
//            db.execSQL(dropTempSpecialPrice);
//            db.execSQL(dropFinalItemPrice);
//        }
//        catch (Exception e){
//            Log.d("exception",String.valueOf(e));
//        }
//
//        db.close();
//        return model;
//    }
   public static ArrayList<CollectionReqDetailsDataModel> getNewRecentOrderData(String pkey,int count,String query,String cusId,String payType,String query1, String query2, String query3) {
    ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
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
            " group by pru_uom_id,pru_price "+
            " order by cast(IM.pru_upc as int) desc";

    // UPDATED SELECT QUERY
    String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
            "ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,\n" +
            "ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) \n" +
            "as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc," +

            // --- FIX START: Prioritize name from saved Record (b) via UB_H/UB_L, then RT1 ---
            "ifnull(ot.h_uom_name, ifnull(UB_H.uom_name, RT1.h_uom_name)) as h_uom_name, " +
            "ifnull(ot.l_uom_name, ifnull(UB_L.uom_name, RT2.l_uom_name)) as l_uom_name, " +
            // --- FIX END ---

            "b.vat_percent,\n" +
            "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,\n" +
            "ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
            "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
            "FROM tb_New_Collection_Req_Details b  \n" +
            "inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id  \n" +
            "inner join tb_cus_map_detail md ON  md.prd_id = a.prd_id  \n" +
            "inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id and mh.cus_id="+cusId+" \n" +
            "  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id left outer join \n" +
            " (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
            " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id \n" +
            " \n" +
            "  left join tb_Frequently_Bought_Items_Order FREQ ON FREQ.prd_ID=a.prd_id AND FREQ.cus_ID=d.Customer_id " +
            " left outer join (  select max(cast(IU.pru_upc as REAL)) as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
            " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
            " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
            " left outer join (select min(cast(IU.pru_upc as REAL)) as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
            " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
            " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
            // --- FIX START: Join tb_ItemUOM for the saved IDs in b ---
            " left outer join tb_ItemUOM UB_H on UB_H.uom_id = b.h_uom_id " +
            " left outer join tb_ItemUOM UB_L on UB_L.uom_id = b.l_uom_id " +
            // --- FIX END ---
            " \n" +
            " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query+query1+query3+
            "union " +
            " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,\n" +
            " c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty,a.weighing_item as weighing_item,RT1.h_pru_uom_id as h_uom_id, \n" +
            "                   RT2.l_pru_uom_id as l_uom_id, \n" +
            "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
            "\t\t\t\t   (select pru_price from FinalItemPriceOrder X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
            " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,\n" +
            " a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, \n" +
            "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
            " FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
            " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
            " inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
            " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
            " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
            " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
            " \n" +
            "  left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
            " left outer join (select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
            " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
            " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
            " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
            " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
            " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
            " \n" +
            " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50";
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
        // Log.d("exception",String.valueOf(e));
        //db.endTransaction();
    }
    finally {
        db.endTransaction();
    }
    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
            data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
            data.setCusId(cursor.getString(cursor.getColumnIndex("cus_id")));
            data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
            data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
            data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
            data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
            data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
            data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
            data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
            data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_uom_qty")));
            data.setVatPercent(cursor.getString(cursor.getColumnIndex("vat_percent")));
            data.setHigherUpc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
            data.setLowerUpc(cursor.getString(cursor.getColumnIndex("l_uom_upc")));
            data.setSelectedHigherUom(cursor.getString(cursor.getColumnIndex("h_uom_id")));
            data.setSelectedLowerUom(cursor.getString(cursor.getColumnIndex("l_uom_id")));
            data.setItmImage(cursor.getString(cursor.getColumnIndex("prd_image")));
            data.setPrd_nameArabicdesc(cursor.getString(cursor.getColumnIndex("prd_NameArabic_Long_Description")));
            data.setPrd_long_Desc(cursor.getString(cursor.getColumnIndex("prd_item_long_desc")));
            data.setSortOrder(cursor.getInt(cursor.getColumnIndex("sort_id")));
            data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
            data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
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
        // Log.d("exception",String.valueOf(e));
    }
    db.close();
    return model;
}
    public static int getNewRecentOrderDataCount(String pkey,int count,String query,String cusId,String payType,String query1, String query2, String query3) {
        int totalCount = 0;
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
        db.execSQL("DROP TABLE IF EXISTS FinalItemPriceOrder1");
        db.execSQL("DROP TABLE IF EXISTS TEMPSpecialPriceOrder1");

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
                " SELECT COUNT(*) AS total_count FROM (" +
                "select A.* FROM (SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+" as cus_id,\n" +
                "ifnull(ot.h_uom_qty,b.case_qty) as h_uom_qty,ifnull(ot.l_uom_qty,b.piece_qty) as l_uom_qty,a.weighing_item as weighing_item,ifnull(ot.h_uom_id,b.h_uom_id) as h_uom_id,\n" +
                "ifnull(ot.l_uom_id,b.l_uom_id) as l_uom_id,ifnull(ot.h_uom_price,b.case_price) as prd_case_price,ifnull(ot.l_uom_price,b.piece_price) \n" +
                "as prd_piece_price,ifnull(ot.h_uom_upc,b.h_uom_upc) as h_uom_upc,ifnull(ot.l_uom_upc,b.l_uom_upc) as l_uom_upc," +
                "ifnull(ot.h_uom_name,RT1.h_uom_name) as h_uom_name,ifnull(ot.l_uom_name,RT2.l_uom_name) as  l_uom_name,b.vat_percent,\n" +
                "0 as quantity,a.prd_name,a.prd_NameArabic,a.prd_code,d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,-1 as sort_id,\n" +
                "ifnull(md.IsMustSellItem,'N') as IsMustSellItem,ifnull(promotion,'0') as Ispromotion, " +
                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                "FROM tb_New_Collection_Req_Details b  \n" +
                "inner join tb_Route_Items a ON  a.prd_id = b.cld_itm_id  \n" +
                "inner join tb_cus_map_detail md ON  md.prd_id = a.prd_id  \n" +
                "inner join tb_cus_map_header mh ON mh.cpm_pmg_id = md.cpm_pmg_id and mh.cus_id="+cusId+" \n" +
                "  inner join tb_Customer d on d.Customer_id="+cusId+" left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id left outer join \n" +
                " (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p\n" +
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
                " WHERE b.cld_clr_id="+pkey+" and TYPE='OR'" + query+query1+query3+
                "union " +
                " SELECT a.prd_id,a.prd_image,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,\n" +
                " c.cus_id,ifnull(ot.h_uom_qty,0) as h_uom_qty, ifnull(ot.l_uom_qty,0) as l_uom_qty,a.weighing_item as weighing_item,RT1.h_pru_uom_id as h_uom_id, \n" +
                "                   RT2.l_pru_uom_id as l_uom_id, \n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = h_pru_uom_id) as prd_case_price,\n" +
                "\t\t\t\t   (select pru_price from FinalItemPriceOrder1 X where X.prd_ID = a.prd_id and X.pru_uom_id = l_pru_uom_id) as prd_piece_price,\n" +
                " RT1.h_pru_upc as h_uom_upc,RT2.l_pru_upc as l_uom_upc,RT1.h_uom_name as h_uom_name,RT2.l_uom_name as l_uom_name,b.pmd_VATPerc,0 as quantity,a.prd_name,a.prd_NameArabic,\n" +
                " a.prd_code, d.rcs_isvat as rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.sort_id,b.IsMustSellItem,ifnull(promotion,'0') as Ispromotion, \n" +
                "         CASE WHEN d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ2.prd_ID IS NOT NULL THEN '1' ELSE '0' END AS IsFrequentlyBought " +
                " FROM tb_Route_Items a  inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id\n" +
                " inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id\n" +
                " inner join tb_Customer d on d.Customer_id=c.cus_id\n" +
                " left OUTER join tb_temp_order_request ot on ot.cld_itm_id = a.prd_id\n" +
                " left outer join  (select  distinct ifnull(pq.qld_prd_id,'0') as 'promotion' from tb_promotion p \n" +
                " inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusId+") PRM on PRM.promotion=a.prd_id  \n" +
                " \n" +
                "  left join tb_Frequently_Bought_Items_Order FREQ2 ON FREQ2.prd_ID=a.prd_id AND FREQ2.cus_ID=d.Customer_id " +
                " left outer join (select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \n" +
                " group BY rop_prd_id) RT1 on RT1.rop_prd_id= a.prd_id \n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,\n" +
                " u.uom_name as l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= a.prd_id\n" +
                " \n" +
                " WHERE a.EnableOrderHold='N' and c.cus_id = "+cusId+query+query2+" and a.prd_id  not in(select cld_itm_id from tb_New_Collection_Req_Details where cld_clr_id = "+pkey+"))A ) AS total_result";
//                "ORDER BY CAST(IsFrequentlyBought AS INT) DESC, CAST(IFNULL(A.sort_id,0) AS INT) " +
//                "LIMIT 50 OFFSET ("+count+" - 1) * 50";

            cursor = db.rawQuery(countQuery, null);
            if (cursor != null && cursor.moveToFirst()) {
                totalCount = cursor.getInt(cursor.getColumnIndexOrThrow("total_count"));
            }

        } catch (Exception e) {
            Log.e("DBError", "Error in getRecentOrderItemsNewCount: " + e.getMessage());
        } finally {
            // 🔹 5�?⃣ Always drop temp tables after use to free memory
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
