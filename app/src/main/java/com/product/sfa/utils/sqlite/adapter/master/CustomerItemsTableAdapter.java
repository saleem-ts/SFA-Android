package com.product.sfa.utils.sqlite.adapter.master;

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
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockDBModel;

import java.util.ArrayList;

public class CustomerItemsTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_ITEMS = "tb_Customer_Items";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String RCS_CUS_ID = "rcs_cus_ID";
    //private static final String PLD_CASEPRICE = "pld_CasePrice";
    //private static final String PLD_PIECEPRICE = "pld_PiecePrice";
    //private static final String PLD_VATPERC = "pld_vatPerc";
    private static final String PLD_UOM_ID = "pld_uom_ID";
    private static final String PLD_PRICE = "pld_price";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String PLD_RETURN_PRICE = "pld_return_price";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_CUSTOMER_ITEM_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + RCS_CUS_ID + " TEXT,"
            //+ PLD_CASEPRICE + " TEXT,"
            //+ PLD_PIECEPRICE + " TEXT,"
            //+ PLD_VATPERC + " TEXT,"
            + PLD_UOM_ID + " TEXT,"
            + PLD_PRICE + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + PLD_RETURN_PRICE + " TEXT,"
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

    public static void deleteCustomerItemsData() {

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

    public static void insertCustomerItemsSpecialPrice(ArrayList<CustomerItemDataModel>  model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();

            values.put(PRD_ID, model.get(i).getPrd_id());
            values.put(RCS_CUS_ID, model.get(i).getRcs_cus_ID());
            values.put(PLD_UOM_ID, model.get(i).getUom_id());
            values.put(PLD_PRICE, model.get(i).getPld_price());
            values.put(PAYMENT_TYPE, model.get(i).getPaymode());
            values.put(PLD_RETURN_PRICE, model.get(i).getReturnPrice());
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());

            pKey = (int) db.insert(TABLE_CUSTOMER_ITEMS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllCustomerItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int prdId = IsItemExits(strings[0], strings[1], db);   //strings[7]
                if (prdId == 0) {
                    values.put(PRD_ID, strings[0]);
                    values.put(RCS_CUS_ID, strings[1]);
                    values.put(PLD_PRICE, strings[3]);
                    values.put(PLD_UOM_ID, strings[2]);
                    values.put(PLD_RETURN_PRICE, strings[4]);
                    values.put(PAYMENT_TYPE, strings[5]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                } else {
                    values.put(RCS_CUS_ID, strings[1]);
                    values.put(PLD_PRICE, strings[3]);
                    values.put(PLD_UOM_ID, strings[2]);
                    values.put(PLD_RETURN_PRICE, strings[4]);
                    values.put(PAYMENT_TYPE, strings[5]);
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }


                if (prdId == 0) {
                    db.insert(TABLE_CUSTOMER_ITEMS, null, values);
                } else {
                    db.update(TABLE_CUSTOMER_ITEMS, values, PRD_ID + " = ? AND " + RCS_CUS_ID + " = ?"
                            , new String[]{strings[0], strings[1]});
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<CustomerItemDataModel> getData() {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
        String selectQuery = "select prd_id,h.rcs_cus_id,pld_uom_id,pld_price,prh_paymode,pld_returnprice from tb_cus_secial_price_header h inner join tb_cus_special_price_detail d\n" +
                "on  d.crp_prh_id=h.prh_id" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("rcs_cus_id")));
                data.setPld_price(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pld_uom_id")));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex("pld_returnprice")));
                data.setPaymode(cursor.getString(cursor.getColumnIndex("prh_paymode")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerItemDataModel> getAllItemData(String cusID) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,a.rcs_cus_ID,a.pld_CasePrice,a.pld_PiecePrice,a.pld_vatPerc,ifnull(b.quantity,0) as quantity,c.prd_name,c.prd_upc,d.rcs_IsVAT,c.prd_cat_id,c.prd_sct_id FROM tb_Customer_Items a " +
                "left  JOIN tb_Stock b ON b.itm_id=a.prd_id " +
                "inner join tb_Route_Items c on c.prd_id=a.prd_id inner join  " +
                "tb_Customer d on d.Customer_id=a.rcs_cus_ID  " +
                "WHERE " + RCS_CUS_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                //data.setCasePrice(cursor.getString(cursor.getColumnIndex(PLD_CASEPRICE)));
                data.setPld_price(cursor.getString(cursor.getColumnIndex(PLD_PRICE)));
                data.setUom_id(cursor.getString(cursor.getColumnIndex(PLD_UOM_ID)));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_upc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerItemDataModel> getAllItemDataForFoc(String cusID) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,a.rcs_cus_ID,a.pld_CasePrice,a.pld_PiecePrice,a.pld_vatPerc,ifnull(b.quantity,0) as quantity," +
                "c.prd_name,c.prd_upc,d.rcs_IsVAT,ifnull(f.quantity,0) as focquantity,c.prd_cat_id,c.prd_sct_id FROM tb_Customer_Items a " +
                "left  JOIN tb_Stock b ON b.itm_id=a.prd_id " +
                "inner join tb_Route_Items c on c.prd_id=a.prd_id" +
                " inner join  tb_Customer d on d.Customer_id=a.rcs_cus_ID  " +
                "left join tb_Foc f on f.itm_id= a.prd_id and f.customer_code=a.rcs_cus_ID " +
                "WHERE " + RCS_CUS_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                data.setPld_price(cursor.getString(cursor.getColumnIndex(PLD_PRICE)));
                data.setUom_id(cursor.getString(cursor.getColumnIndex(PLD_UOM_ID)));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_upc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<CustomerItemDataModel> getAllItemDataForFocFilter(String Query) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,a.rcs_cus_ID,a.pld_CasePrice,a.pld_PiecePrice,a.pld_vatPerc,ifnull(b.quantity,0) as quantity,c.prd_name,c.prd_upc,d.rcs_IsVAT,ifnull(f.quantity,0) as focquantity FROM tb_Customer_Items a left  JOIN tb_Stock b ON b.itm_id=a.prd_id inner join tb_Route_Items c on c.prd_id=a.prd_id inner join  tb_Customer d on d.Customer_id=a.rcs_cus_ID  left join tb_Foc f on f.itm_id= a.prd_id and f.customer_code=a.rcs_cus_ID WHERE " + Query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                data.setPld_price(cursor.getString(cursor.getColumnIndex(PLD_PRICE)));
                data.setUom_id(cursor.getString(cursor.getColumnIndex(PLD_UOM_ID)));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_upc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                data.setFocqty(cursor.getString(cursor.getColumnIndex("focquantity")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getSingleItemPrice(String cusID, String prdID) {
        String itmPrice = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?" +
                " AND " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                itmPrice = cursor.getString(cursor.getColumnIndex(PLD_PRICE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return itmPrice;
    }

//    public static String getItemCasePrice(String cusID, String prdID) {
//        String itmPrice = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?" +
//                " AND " + PRD_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmPrice = cursor.getString(cursor.getColumnIndex(PLD_CASEPRICE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmPrice;
//    }
//
//    public static String getItemPiecePrice(String cusID, String prdID) {
//        String itmPrice = "0";
//
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?" +
//                " AND " + PRD_ID + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdID});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                itmPrice = cursor.getString(cursor.getColumnIndex(PLD_PIECEPRICE));
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return itmPrice;
//    }


    public static int IsItemExits(String prdID, String cusID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + PRD_ID + " = ?" +
                " AND " + RCS_CUS_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID, cusID});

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

    public static ArrayList<CustomerItemDataModel> getFilteredItems(String Query) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT a.prd_id,a.rcs_cus_ID,a.pld_CasePrice,a.pld_PiecePrice,a.pld_vatPerc,ifnull(b.quantity,0) as quantity,c.prd_name,c.prd_upc,d.rcs_IsVAT FROM tb_Customer_Items a left  JOIN tb_Stock b ON b.itm_id=a.prd_id inner join tb_Route_Items c on c.prd_id=a.prd_id inner join  tb_Customer d on d.Customer_id=a.rcs_cus_ID  WHERE " + Query;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                data.setPld_price(cursor.getString(cursor.getColumnIndex(PLD_PRICE)));
                data.setUom_id(cursor.getString(cursor.getColumnIndex(PLD_UOM_ID)));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_upc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerItemDataModel> getAllSpecialPriceItemList(String Customer_id) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata from tb_Customer_Items ci inner join " +
//       " tb_Route_Items rt on ci.prd_id = rt.prd_id left join tb_Stock stk on stk.itm_id = rt.prd_id " +
//       "inner join tb_Route_Items_Sel_UOM f ON f.rop_prd_id = ci.prd_id and f.pru_uom_id = ci.pld_uom_ID " +
//       "inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
//       "inner join tb_category C on C.cat_id = rt.prd_cat_id " +
//       "inner join tb_sub_category S on S.sct_id = rt.prd_sct_id " +
//       " where ci.rcs_cus_ID='"+ Customer_id +"'  order by CAST(rt.sort_id as INT)" ;

        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata from tb_Route_Items rt inner join " +
                " tb_Route_Items_Sel_UOM f on f.rop_prd_id = rt.prd_id left join tb_Stock stk on stk.itm_id = rt.prd_id" +
                " left join tb_Customer_Items ci ON f.rop_prd_id = ci.prd_id and f.pru_uom_id = ci.pld_uom_ID " +
                " inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
                "inner join tb_category C on C.cat_id = rt.prd_cat_id " +
                "inner join tb_sub_category S on S.sct_id = rt.prd_sct_id " +
                " where ci.rcs_cus_ID='"+ Customer_id +"'  order by CAST(rt.sort_id as INT)" ;





        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setStkdata(cursor.getString(cursor.getColumnIndex("stkdata")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setSplcasePrice(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerItemDataModel> getAllSpecialPriceItemListold(String Customer_id,String Cashtype) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();

//        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata from tb_Route_Items rt inner join " +
//                " tb_Route_Items_Sel_UOM f on f.rop_prd_id = rt.prd_id left join tb_Stock stk on stk.itm_id = rt.prd_id" +
//                " left join tb_Customer_Items ci ON f.rop_prd_id = ci.prd_id and f.pru_uom_id = ci.pld_uom_ID " +
//                " inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
//                "inner join tb_category C on C.cat_id = rt.prd_cat_id " +
//                "inner join tb_sub_category S on S.sct_id = rt.prd_sct_id " +
//                " where ci.rcs_cus_ID='"+ Customer_id +"'  order by CAST(rt.sort_id as INT)" ;

//        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,
//        f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata
        String selectQuery = "SELECT ifnull(stk.itm_id,0) as stkdata,RT.sort_id,IM.rop_prd_id as prd_id," +
                "RT.prd_code,RT.prd_name,RT.prd_NameArabic,RT.prd_cat_id,RT.prd_sct_id, "+
                "IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,IM.pld_price as pld_price,IM.pru_price as pru_price,IM.pld_return_price as pld_return_price" +
                ",IM.pru_return_price as pru_return_price,IM.pru_upc, "+
                "IM.cashtype,IM.StartDate,IM.EndDate   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price,h.StartDate,h.EndDate from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+Customer_id+"' "+
                //"left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+Customer_id+"')B ON "+
                //"B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+Customer_id+"'" +
                "  " +
//                "and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
//                " WHERE RCS_CUS_id = '"+Customer_id+"' "+
//                "  "+
//                ")" +
                ")B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "  "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "inner join  tb_Route_Items RT  ON  RT.prd_id = IM.rop_prd_id "+
                "inner join tb_cus_map_detail MD ON  MD.prd_id = RT.prd_id " +
                " inner join tb_cus_map_header MH ON MH.cpm_pmg_id = MD.cpm_pmg_id and MH.cus_id='"+Customer_id+"' " +
                "left join tb_Stock stk on stk.itm_id = IM.rop_prd_id" +
                " where  IM.cashtype='"+Cashtype+"'	 and ifnull(IM.pld_price,0)<>0" +
                " 			  order by CAST(RT.sort_id as INT) ;";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setStkdata(cursor.getString(cursor.getColumnIndex("stkdata")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setSplcasePrice(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStartDate(cursor.getString(cursor.getColumnIndex("StartDate")));
                data.setEndDate(cursor.getString(cursor.getColumnIndex("EndDate")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CustomerItemDataModel> getAllSpecialPriceItemList(String Customer_id,String Cashtype) {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();

//        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata from tb_Route_Items rt inner join " +
//                " tb_Route_Items_Sel_UOM f on f.rop_prd_id = rt.prd_id left join tb_Stock stk on stk.itm_id = rt.prd_id" +
//                " left join tb_Customer_Items ci ON f.rop_prd_id = ci.prd_id and f.pru_uom_id = ci.pld_uom_ID " +
//                " inner join tb_ItemUOM i ON i.uom_id = f.pru_uom_id " +
//                "inner join tb_category C on C.cat_id = rt.prd_cat_id " +
//                "inner join tb_sub_category S on S.sct_id = rt.prd_sct_id " +
//                " where ci.rcs_cus_ID='"+ Customer_id +"'  order by CAST(rt.sort_id as INT)" ;

//        String selectQuery = "select rt.prd_id,rt.prd_code,rt.prd_name,rt.prd_NameArabic,rt.prd_cat_id,rt.prd_sct_id,ci.pld_price,
//        f.pru_price,f.pru_uom_id,i.uom_name, ifnull(stk.itm_id,0) as stkdata
        String selectQuery = "SELECT ifnull(stk.itm_id,0) as stkdata,RT.sort_id,IM.rop_prd_id as prd_id," +
                "RT.prd_code,RT.prd_name,RT.prd_NameArabic,RT.prd_cat_id,RT.prd_sct_id, "+
                "IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,IM.pld_price as pld_price,IM.pru_price as pru_price,IM.pld_return_price as pld_return_price" +
                ",IM.pru_return_price as pru_return_price,IM.pru_upc, "+
                "IM.cashtype,IM.StartDate,IM.EndDate   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price,h.StartDate,h.EndDate from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+Customer_id+"' "+
                //"left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+Customer_id+"')B ON "+
                //"B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+Customer_id+"'" +
                "  " +
//                "and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
//                " WHERE RCS_CUS_id = '"+Customer_id+"' "+
//                "  "+
//                ")" +
                ")B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "  "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "inner join  tb_Route_Items RT  ON  RT.prd_id = IM.rop_prd_id "+
                "inner join tb_cus_map_detail MD ON  MD.prd_id = RT.prd_id " +
                " inner join tb_cus_map_header MH ON MH.cpm_pmg_id = MD.cpm_pmg_id and MH.cus_id='"+Customer_id+"' " +
                "left join tb_Stock stk on stk.itm_id = IM.rop_prd_id" +
                " where  IM.cashtype='"+Cashtype+"'	 and ifnull(IM.pld_price,0)<>0" +
                " 			  order by CAST(RT.sort_id as INT) ;";




        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setStkdata(cursor.getString(cursor.getColumnIndex("stkdata")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setSplcasePrice(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setStartDate(cursor.getString(cursor.getColumnIndex("StartDate")));
                data.setEndDate(cursor.getString(cursor.getColumnIndex("EndDate")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }







    public static String getSingleVatPercent(String cusID, String prdId) {

        String vatPercent = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?" +
                " AND " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID, prdId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                //vatPercent = cursor.getString(cursor.getColumnIndex(PLD_VATPERC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return vatPercent;
    }
    public static ArrayList<CustomerItemDataModel> getAllCustomerProducts2(String customerId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery =
                "SELECT ci.prd_id, ci.rcs_cus_ID, rt.prd_id, rt.prd_code, rt.prd_NameArabic, rt.prd_name , rt.prd_brd_id, rt.prd_cat_id, rt.prd_sct_id," +
                        "B.brand_name, B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic "

          +" from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id "
        + " inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where ci.rcs_cus_ID ='"+ customerId +"' order by rcs_cus_ID DESC";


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
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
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

    public static ArrayList<String> getProductUomIDs(String customerId, String itemID) {

        ArrayList<String> uomList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT " + PLD_UOM_ID + " FROM " + TABLE_CUSTOMER_ITEMS + " WHERE "
                + RCS_CUS_ID + " = ? AND " + PRD_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId, itemID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                String data = cursor.getString(cursor.getColumnIndex(PLD_UOM_ID));
                uomList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomList;
    }

    public static ArrayList<OutOfStockDBModel> getAllProducts4OutOfStock(String customerId) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT ci.prd_id,ci.rcs_cus_ID,rt.prd_name,rt.prd_code,rt.prd_NameArabic,rt.prd_name,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id,B.brand_name, " +
                        "B.brd_NameArabic , C.cat_name, C.cat_NameArabic, S.sct_name, S.sct_NameArabic " +
                        "from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id"
                        + " inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where rcs_cus_ID = ? " +
                        "group by ci.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id,rt.prd_brd_id,rt.prd_code,ci.rcs_cus_ID order by CAST(ifnull(rt.sort_id,0) as INT)";

//        "SELECT P.prd_id,P.prd_name,P.prd_Name_Arabic,B.brd_Name_Arabic,P.cust_id,P.prd_brd_ID,P.prd_cat_ID,P.prd_sct_ID,P.prd_code,SC.sct_NameArabic,C.cat_NameArabic,C.cat_Code,SC.sct_Code,B.brd_Name " +
//                "from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id " +
//                "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID " +
//                "inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where cust_id = ? " +
//                "group by P.prd_id,P.prd_name,P.prd_cat_ID,P.prd_sct_ID,P.prd_brd_ID,P.prd_code,P.cust_id order by CAST(ifnull(P.sort_order,0) as INT)";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }

    public static ArrayList<OutOfStockDBModel> getFilterCustomerProducts2(String Query) {

        ArrayList<OutOfStockDBModel> customerProductsList = new ArrayList<>();
        // Select All Query
        String selectQuery =
                "SELECT ci.prd_id,ci.rcs_cus_ID,rt.prd_name,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id,rt.prd_code,C.cat_name,S.sct_name,B.brand_name " +
                        "from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id" +
                        " inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where " + Query +
                        " group by ci.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id,rt.prd_brd_id,rt.prd_code,ci.rcs_cus_ID";
//        "SELECT P.prd_id,P.prd_name,P.cust_id,P.prd_brd_ID,P.prd_cat_ID,P.prd_sct_ID,P.prd_code,C.cat_Code,SC.sct_Code,B.brd_name " +
//                "from tb_Customer_Products P inner join tb_Category C on P.prd_cat_ID = C.cat_id " +
//                "inner join tb_Sub_Category SC on SC.sct_ID = P.prd_sct_ID " +
//                "inner join tb_Brand B on B.brd_ID = P.prd_brd_ID where " + Query +
//                " group by P.prd_id,P.prd_name,P.prd_cat_ID,P.prd_sct_ID,P.prd_brd_ID,P.prd_code,P.cust_id";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockDBModel data = new OutOfStockDBModel();
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_Code")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
//                data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_Code")));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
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
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + CUST_ID + " = ? AND " + PRD_BRD_ID + " = ? order by CAST(ifnull(sort_order,0) as INT)";
        String selectQuery =
                "SELECT ci.prd_id,ci.rcs_cus_ID,ci.pld_price,ci.pld_uom_ID,rt.prd_name,rt.prd_NameArabic,rt.prd_code,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id" +
                        " from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id"
                        + " inner join tb_Brand B on B.brand_id=rt.prd_brd_id " +
                        "inner join tb_category C on C.cat_id=rt.prd_cat_id " +
                        "inner join tb_sub_category S on S.sct_id=rt.prd_sct_id where ci.rcs_cus_ID = '"+customerId+"' AND  B.brand_id = '"+brandId+"' "+
                        "order by CAST(ifnull(rt.sort_id,0) as INT)";

//        "SELECT ci.prd_id,ci.rcs_cus_ID,ci.pld_price,ci.pld_uom_ID,rt.prd_name,rt.prd_NameArabic,rt.prd_code,rt.prd_name,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id" +
//                "from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id where ci.rcs_cus_ID = '"+customerId+"' AND  B.brand_id = '"+brandId+"' "+
//                "order by CAST(ifnull(rt.sort_id,0) as INT)";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("rcs_cus_ID")));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setPld_price(cursor.getString(cursor.getColumnIndex("pld_price")));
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
    public static ArrayList<CustomerItemDataModel> getAllCustomerProducts(String customerId) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query

        String selectQuery ="SELECT ci.rcs_cus_ID,ci.prd_id ,ci.pld_uom_ID,ci.pld_price,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id, rt.prd_brd_id, rt.prd_code, rt.prd_NameArabic from tb_Customer_Items ci inner join tb_Route_Items rt " +
        "on ci.prd_id = rt.prd_id WHERE " + RCS_CUS_ID  + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex(RCS_CUS_ID)));
                data.setBrdId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pld_uom_ID")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pld_price")));
                customerProductsList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return customerProductsList;
    }

    public static String getSingleCustomerProductsName(String productID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT DISTINCT rt.prd_id, rt.prd_name FROM tb_Route_Items rt INNER JOIN tb_Customer_Items ci WHERE rt.prd_id = ?;";

                //"SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + PRD_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{productID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                name = cursor.getString(cursor.getColumnIndex("prd_name"));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getSingleCustomerType(String cusID) {

        String type = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                type = cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return type;
    }
    public static String getSingleCustomerProductsArabicName(String productID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT DISTINCT rt.prd_id, rt.prd_NameArabic FROM tb_Route_Items rt INNER JOIN tb_Customer_Items ci WHERE rt.prd_id = ?;";

        //"SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + PRD_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{productID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                name = cursor.getString(cursor.getColumnIndex("prd_NameArabic"));


                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }

    public static ArrayList<CustomerItemDataModel> getFilterCustomerProducts(String Query) {

        ArrayList<CustomerItemDataModel> customerProductsList = new ArrayList<>();
        // Select All Query
        //    String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCTS + " WHERE " + Query;
        String selectQuery = "SELECT ci.prd_id,ci.rcs_cus_ID,rt.prd_name,rt.prd_brd_id,rt.prd_cat_id,rt.prd_sct_id,rt.prd_code" +
                "from tb_Customer_Items ci inner join tb_Route_Items rt on ci.prd_id = rt.prd_id" +
                " where " + Query +
                " group by ci.prd_id,rt.prd_name,rt.prd_cat_id,rt.prd_sct_id,rt.prd_brd_id,rt.prd_code,ci.rcs_cus_ID";

                /*"SELECT DISTINCT " + PRD_ID + "," + PRD_NAME + "," + CUST_ID + "," +
                PRD_BRD_ID + "," + PRD_CAT_ID + "," + PRD_SCT_ID + "," + PRD_CODE + " FROM " +
                TABLE_CUSTOMER_PRODUCTS + " WHERE " + Query;*/

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("rcs_cus_ID")));
                data.setCat_ID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSct_ID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setBrd_ID(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                customerProductsList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return customerProductsList;
    }



}

