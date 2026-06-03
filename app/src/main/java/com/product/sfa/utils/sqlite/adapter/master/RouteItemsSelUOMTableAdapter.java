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
import com.product.sfa.utils.spinner.ItemUOMDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

public class RouteItemsSelUOMTableAdapter   {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_ROUTE_ITEMS = "tb_Route_Items_Sel_UOM";
    private Context context;
    //Columns
    private static final String ID = "id";
    private static final String ROP_PRD_ID = "rop_prd_id";
    private static final String PRU_UOM_ID = "pru_uom_id";
    private static final String PRU_PRICE = "pru_price";
    private static final String PRU_IS_DEFAULT = "pru_IsDefault";
    private static final String PRU_UPC = "pru_upc";
    private static final String PRD_CODE = "prd_code";
    private static final String PRD_ITEM_LONG_DESC = "prd_ItemLongDesc";
    private static final String PRD_RETURN_PRICE = "pru_return_price";
    private static final String IS_CHARGABLE = "is_chargable";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";



    public void InsertDataTask(Context context) {
        this.context = context;
    }

    //Create table query
    private static final String CREATE_ROUTE_ITEM_TABLE = "CREATE TABLE " + TABLE_ROUTE_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ROP_PRD_ID + " TEXT,"
            + PRU_UOM_ID + " TEXT,"
            //+ PRD_UPC + " TEXT,"
            + PRU_PRICE + " TEXT,"
            + PRU_IS_DEFAULT + " TEXT,"
            + PRU_UPC + " TEXT,"
            + PRD_CODE + " TEXT,"
            + PRD_ITEM_LONG_DESC + " TEXT,"
            + PRD_RETURN_PRICE + " TEXT,"
            + IS_CHARGABLE + " TEXT,"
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

                    values.put(ROP_PRD_ID, object.get("rop_prd_ID") == null || object.get("rop_prd_ID").isJsonNull() ? "" : object.get("rop_prd_ID").getAsString());
                    values.put(PRU_UOM_ID, object.get("pru_uom_ID") == null || object.get("pru_uom_ID").isJsonNull() ? "" : object.get("pru_uom_ID").getAsString());
                    values.put(PRU_PRICE, object.get("pru_Price") == null || object.get("pru_Price").isJsonNull() ? "" : object.get("pru_Price").getAsString());
                    values.put(PRU_IS_DEFAULT, object.get("pru_IsDefault") == null || object.get("pru_IsDefault").isJsonNull() ? "" : object.get("pru_IsDefault").getAsString());
                    values.put(PRU_UPC, object.get("pru_UPC") == null || object.get("pru_UPC").isJsonNull() ? "" : object.get("pru_UPC").getAsString());
                    values.put(PRD_CODE, object.get("prd_Code") == null || object.get("prd_Code").isJsonNull() ? "" : object.get("prd_Code").getAsString());
                    values.put(PRD_ITEM_LONG_DESC, object.get("prd_ItemLongDesc") == null || object.get("prd_ItemLongDesc").isJsonNull() ? "" : object.get("prd_ItemLongDesc").getAsString());
                    values.put(PRD_RETURN_PRICE, object.get("pru_ReturnPrice") == null || object.get("pru_ReturnPrice").isJsonNull() ? "" : object.get("pru_ReturnPrice").getAsString());
                    values.put(IS_CHARGABLE, object.get("prd_Chargable") == null || object.get("prd_Chargable").isJsonNull() ? "" : object.get("prd_Chargable").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());


                    int updatedCount = db.update(TABLE_ROUTE_ITEMS, values, "rop_prd_id = " + object.get("rop_prd_ID") + " and pru_uom_id = " + object.get("pru_uom_ID") + "", null);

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
                int prdId = IsItemExits(strings[0],strings[1], db);
                if (prdId == 0) {

                    values.put(ROP_PRD_ID, strings[0]);
                    values.put(PRU_UOM_ID, strings[1]);
                    //values.put(PRD_UPC, strings[2]);
                    values.put(PRU_PRICE, strings[2]);
                    values.put(PRU_IS_DEFAULT, strings[3]);
                    values.put(PRU_UPC, strings[4]);
                    values.put(PRD_CODE, strings[5]);
                    values.put(PRD_ITEM_LONG_DESC, strings[6]);
                    values.put(PRD_RETURN_PRICE, strings[7]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else {
                    values.put(PRU_UOM_ID, strings[1]);
                    //values.put(PRD_UPC, strings[2]);
                    values.put(PRU_PRICE, strings[2]);
                    values.put(PRU_IS_DEFAULT, strings[3]);
                    values.put(PRU_UPC, strings[4]);
                    values.put(PRD_CODE, strings[5]);
                    values.put(PRD_ITEM_LONG_DESC, strings[6]);
                    values.put(PRD_RETURN_PRICE, strings[7]);
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }


                if (prdId == 0) {
                    db.insert(TABLE_ROUTE_ITEMS, null, values);
                }else{
                    // db.update(TABLE_ROUTE_ITEMS,values,prdId + " = ?", new String[]{strings[0]});
                    db.update(TABLE_ROUTE_ITEMS,values,"rop_prd_id = "+prdId+" and pru_uom_id = "+strings[1]+"", null);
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

    public static ArrayList<RouteItemDataModel> getAllRouteItemData(String cusID) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                //"ifnull(f.pld_CasePrice,a.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,a.prd_piece_price) prd_piece_price," +
                "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,a.prd_name,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                //"left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
                "WHERE c.cus_id = ? order by CAST(ifnull(a.sort_id,0) as INT)" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(ROP_PRD_ID)));
                //data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                //data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                //data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                //data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                //  data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setItm_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                //data.setIsVat(cursor.getString(cursor.getColumnIndex("rcs_IsVAT")));
                // data.setCatID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                // data.setSubCatID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                // data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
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
//        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRD_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,c.cus_id," +
                //"ifnull(f.pld_CasePrice,a.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,a.prd_piece_price) prd_piece_price," +
                "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,a.prd_name,a.prd_upc,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id FROM tb_Route_Items a " +
                "inner join tb_cus_map_detail b ON  b.prd_id = a.prd_id " +
                "inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id " +
                "inner join tb_Customer d on d.Customer_id=c.cus_id " +
                "left OUTER JOIN tb_Stock e ON e.itm_id=a.prd_id " +
                // "left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_ID " +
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
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + RCS_CUS_ID + " = ?";
//        String selectQuery = "SELECT a.prd_id,a.rcs_cus_ID,a.pld_CasePrice,a.pld_PiecePrice,a.pld_vatPerc,ifnull(b.quantity,0) as quantity," +
//                "c.prd_name,c.prd_upc,d.rcs_IsVAT,ifnull(f.quantity,0) as focquantity,c.prd_cat_id,c.prd_sct_id FROM tb_Customer_Items a " +
//                "left  JOIN tb_Stock b ON b.itm_id=a.prd_id " +
//                "inner join tb_Route_Items c on c.prd_id=a.prd_id" +
//                " inner join  tb
//                _Customer d on d.Customer_id=a.rcs_cus_ID  " +
//                "left join tb_Foc f on f.itm_id= a.prd_id and f.customer_code=a.rcs_cus_ID " +
//                "WHERE " + RCS_CUS_ID + " = ?";
        String selectQuery = "SELECT a.prd_id,c.cus_id,ifnull(f.pld_CasePrice,a.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,a.prd_piece_price) prd_piece_price," +
                "b.pmd_VATPerc,ifnull(e.quantity,0) as quantity,ifnull(g.quantity,0) as focquantity,a.prd_name,a.prd_upc,d.rcs_IsVAT,a.prd_cat_id,a.prd_sct_id,a.prd_NameArabic FROM tb_Route_Items a " +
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
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(ROP_PRD_ID)));
                data.setRcs_cus_ID(cursor.getString(cursor.getColumnIndex("cus_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setVatPerc(cursor.getString(cursor.getColumnIndex("pmd_VATPerc")));
                data.setStockquantity(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_upc(cursor.getString(cursor.getColumnIndex("prd_upc")));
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

    @SuppressLint("Range")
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

        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" ;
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
    public static String getSingleItemdesc(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" ;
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
    public static String getSingleArabicItemName(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                // prdName = cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC));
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
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" ;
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


//    public static ArrayList<SpinnerDataModelUOM> getPricefortwouom(String prd,String CusID,String Cashtype) {
//
//        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
//        // Select All Query
//        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
//        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
//        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   from( "+
//                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
//                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
//                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
//                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
//                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
//                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
//                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
//                " and prd_id='"+prd+"'  and  h.StartDate_new in(SELECT ifnull(MAX(h.StartDate_new),'0') FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
//                " WHERE RCS_CUS_id = '"+CusID+"' "+
//                " and d.prd_id='"+prd+"' "+
//                "))B ON "+
//                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
//                "where A.rop_prd_id = '"+prd+"' "+
//                ")IM " +
//                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
//                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
//                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
//                //String name = cursor.getString(cursor.getColumnIndex("uom_name"));
//                //data.setUomName(name);
//                //data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
//                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
//                //data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
//                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));
//
//                list.add(data);
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//
////        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
////            @Override
////            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
////                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
////            }
////        });
//
//        return list;
//    }

    public static ArrayList<SpinnerDataModelUOM> getPricefortwouom(String prd,String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prd+"'  and  h.StartDate_new in(SELECT ifnull(MAX(h.StartDate_new),'0') FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prd+"'   "+   //and h.prh_paymode='"+Cashtype+"'
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id   "+   //and B.prh_paymode=A.cashtype
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "	 order by cast(IM.pru_upc as int) desc";    //where IM.cashtype='"+Cashtype+"'

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                //String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                //data.setUomName(name);
                //data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }



    public static String getPrdUpc(String prdID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?";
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

    public static List<SpinnerDataModelUOM> getAllUomsForItem(String prdID) {
        List<SpinnerDataModelUOM> uomList = new ArrayList<>();

        String query = "SELECT PRU_UOM_ID, PRU_UPC FROM " + TABLE_ROUTE_ITEMS + " WHERE ROP_PRD_ID = ?";
        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, new String[]{prdID});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                SpinnerDataModelUOM model = new SpinnerDataModelUOM();
                model.setId(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                model.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                uomList.add(model);
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return uomList;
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


    public static int IsItemExits(String prdID,String uomID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" +
                " AND " + PRU_UOM_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,uomID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ROP_PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }


    public static String getUomPrdUpc  (String prdID,String uomID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" +
                " AND " + PRU_UOM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,uomID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdUPC = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdUPC;
    }
    public static String getUomPrdUpc  (SQLiteDatabase db,String prdID,String uomID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" +
                " AND " + PRU_UOM_ID + " = ?";
        // Open database for Read / Write
       // final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,uomID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdUPC = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();
            }
            cursor.close();
        }

       // db.close();
        return prdUPC;
    }

    public static String getUomPrdUpcLoad(SQLiteDatabase db,String prdID, String uomID) {

        // 🔴 شرط: if uomID is 0 → return "0"
        if (uomID == null || uomID.trim().equals("") || uomID.equals("0")) {
            return "0";
        }

        String prdUPC = "0";

        String selectQuery = "SELECT " + PRU_UPC + " FROM " + TABLE_ROUTE_ITEMS +
                " WHERE " + ROP_PRD_ID + " = ?" +
                " AND " + PRU_UOM_ID + " = ?";

//        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID, uomID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                prdUPC = cursor.getString(cursor.getColumnIndexOrThrow(PRU_UPC));
            }
            cursor.close();
        }

//        db.close();
        return prdUPC;
    }
    public static String getUomPrdUpcDb(SQLiteDatabase db, String itemId, String uom) {
        String upc = "0";
        Cursor cursor = null;
        try {
            cursor = db.rawQuery("SELECT pru_upc FROM tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?", new String[]{itemId, uom});
            if (cursor.moveToFirst()) {
                upc = cursor.getString(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (cursor != null) cursor.close();
        }
        return upc;
    }
    public static String getUomPrdUpcForTr_Out  (String prdID,String uomID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? AND A.pru_uom_id = ? order by CAST(A.pru_upc AS INT) desc" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,uomID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdUPC = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdUPC;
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
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex(ROP_PRD_ID)));
                // data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
//                data.setPrd_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                // data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                // data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                // data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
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
                // data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                //data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //data.setBrd_ID(cursor.getString(cursor.getColumnIndex(PRD_BRD_ID)));
                //data.setBrd_Name(cursor.getString(cursor.getColumnIndex("brand_name")));
                //data.setCat_ID(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                //data.setCat_Name(cursor.getString(cursor.getColumnIndex("cat_name")));
                //data.setSct_ID(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                //data.setSct_code(cursor.getString(cursor.getColumnIndex("sct_code")));
                //data.setSct_Name(cursor.getString(cursor.getColumnIndex("sct_name")));
                //data.setCus_ID(cursor.getString(cursor.getColumnIndex("rcs_cus_ID")));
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
                //data.setPrd_ID(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                //data.setPrd_Name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                //              data.setPrd_upc(cursor.getString(cursor.getColumnIndex(PRD_UPC)));
                //data.setPrd_cat_id(cursor.getString(cursor.getColumnIndex(PRD_CAT_ID)));
                //data.setPrd_sct_id(cursor.getString(cursor.getColumnIndex(PRD_SCT_ID)));
                //data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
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
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex(PRU_UPC)) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpc(String prd) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by cast(A.pru_upc as int) desc" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prd});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }


    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPEForCustomer(String prd,String CusID) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                "left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                " order by IM.pru_upc desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPEForCustomerWithoutItem(String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                "left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "  "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+Cashtype+"'				 order by IM.pru_upc desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPEForNormal(String prd) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,IM.pru_price as pru_price,IM.pru_return_price as pru_return_price,IM.pru_upc "+
                "   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price from( "+
                "select rop_prd_id,pru_uom_id,pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM    ) A "+
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                " order by IM.pru_upc desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }





    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPE(String prd,String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prd+"'  and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prd+"' "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }
    @SuppressLint("Range")
    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPEReturn(String prd, String CusID, String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();

        String selectQuery =
                "SELECT DISTINCT IM.pru_uom_id, B.uom_name, IM.pru_IsDefault, " +
                        "ifnull(IM.pld_price, IM.pru_price) as pru_price, " +
                        "ifnull(IM.pld_return_price, IM.pru_return_price) as pru_return_price, " +
                        "IM.pru_upc, IM.cashtype, ifnull(IM.crp_prh_id, 0) as crp_prh_id " +  // ✅ Added here
                        "from( " +
                        "select A.rop_prd_id, A.pru_uom_id, A.cashtype, A.pru_IsDefault, A.pru_upc, " +
                        "A.pru_price, ci.pld_price, A.pru_return_price, ci.pld_returnprice as pld_return_price, ci.crp_prh_id " +  // ✅ Include crp_prh_id
                        "from( " +
                        "select rop_prd_id, pru_uom_id, 'HC' as cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                        "select rop_prd_id, pru_uom_id, 'POS' as cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                        "select rop_prd_id, pru_uom_id, 'OP' as cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                        "select rop_prd_id, pru_uom_id, 'CR' as cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price from tb_Route_Items_Sel_UOM " +
                        ") A " +
                        "left outer join (tb_cus_secial_price_header h " +
                        "inner join tb_cus_special_price_detail ci on ci.crp_prh_id = h.prh_id " +
                        "and h.rcs_cus_id = '" + CusID + "' " +
                        "and prd_id = '" + prd + "' " +
                        "and prh_id in (SELECT ifnull(MAX(prh_id), 0) FROM tb_cus_secial_price_header h " +
                        "INNER JOIN tb_cus_special_price_detail d on h.prh_id = d.crp_prh_id " +
                        "WHERE RCS_CUS_id = '" + CusID + "' " +
                        "and d.prd_id = '" + prd + "')) B " +
                        "ON B.prd_id = A.rop_prd_id and B.pld_uom_ID = A.pru_uom_id and B.prh_paymode = A.cashtype " +
                        "where A.rop_prd_id = '" + prd + "' " +
                        ") IM " +
                        "inner join tb_ItemUOM B ON B.uom_id = IM.pru_uom_id " +
                        "where IM.cashtype = '" + Cashtype + "' " +
                        "order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));
                data.setSplPriceId(cursor.getString(cursor.getColumnIndex("crp_prh_id")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcPAYTYPERetReq(String prd,String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;

        String selectQuery = "SELECT \n" +
                "    IM.pru_uom_id,\n" +
                "    B.uom_name,\n" +
                "    MAX(IM.pru_IsDefault) AS pru_IsDefault,   -- or MIN, depending on your logic\n" +
                "    MAX(IFNULL(IM.pld_price, IM.pru_price)) AS pru_price,\n" +
                "    MAX(IFNULL(IM.pld_return_price, IM.pru_return_price)) AS pru_return_price,\n" +
                "    MAX(IM.pru_upc) AS pru_upc\n" +
                "FROM (\n" +
                "    -- your existing subquery\n" +
                "    select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,\n" +
                "           A.pru_price,ci.pld_price,A.pru_return_price,\n" +
                "           ci.pld_returnprice as pld_return_price \n" +
                "    from (\n" +
                "        select rop_prd_id,pru_uom_id,'HC' cashtype,pru_IsDefault,pru_upc,pru_price,pru_return_price \n" +
                "        from tb_Route_Items_Sel_UOM\n" +
                "        UNION ALL\n" +
                "        select rop_prd_id,pru_uom_id,'POS',pru_IsDefault,pru_upc,pru_price,pru_return_price \n" +
                "        from tb_Route_Items_Sel_UOM\n" +
                "        UNION ALL\n" +
                "        select rop_prd_id,pru_uom_id,'OP',pru_IsDefault,pru_upc,pru_price,pru_return_price \n" +
                "        from tb_Route_Items_Sel_UOM\n" +
                "        UNION ALL\n" +
                "        select rop_prd_id,pru_uom_id,'CR',pru_IsDefault,pru_upc,pru_price,pru_return_price \n" +
                "        from tb_Route_Items_Sel_UOM\n" +
                "    ) A \n" +
                "    LEFT JOIN (\n" +
                "        tb_cus_secial_price_header h\n" +
                "        INNER JOIN tb_cus_special_price_detail ci\n" +
                "          ON ci.crp_prh_id=h.prh_id\n" +
                "         AND h.rcs_cus_id='"+CusID+"'\n" +
                "         AND prd_id='"+prd+"'\n" +
                "         AND prh_id IN (\n" +
                "            SELECT IFNULL(MAX(PRH_id),0)\n" +
                "            FROM tb_cus_secial_price_header h \n" +
                "            INNER JOIN tb_cus_special_price_detail d \n" +
                "              ON h.prh_id=d.crp_prh_id\n" +
                "            WHERE RCS_CUS_id = '"+CusID+"' AND d.prd_id='"+prd+"'\n" +
                "         )\n" +
                "    ) B \n" +
                "      ON B.prd_id=A.rop_prd_id \n" +
                "     AND B.pld_uom_ID=A.pru_uom_id  \n" +
                "     AND B.prh_paymode=A.cashtype \n" +
                "    WHERE A.rop_prd_id = '"+prd+"'\n" +
                ") IM\n" +
                "INNER JOIN tb_ItemUOM B ON B.uom_id = IM.pru_uom_id\n" +
                "GROUP BY IM.pru_uom_id, B.uom_name\n" +
                "ORDER BY CAST(MAX(IM.pru_upc) AS INT) DESC;";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }


    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcForOrderDelivery(String salID,String prd,String HuomID,String LuomID,String paytype,String cusID) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
//        String selectQuery = "Select x.* from(SELECT A.pru_uom_id,B.uom_name,'N' as pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
//                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = "+prd+" " +
//                " and  A.pru_uom_id not in("+HuomID+","+LuomID+")   union " +
//                " SELECT OD.HigherUOM as pru_uom_id,B.uom_name,'Y' as pru_IsDefault,OD.HigherPrice as pru_price,A.pru_upc from tb_recent_order_delivery_detail OD inner join " +
//                " tb_Route_Items_Sel_UOM A on A.pru_uom_id=OD.HigherUOM and A.rop_prd_id=OD.itm_ID inner join tb_ItemUOM B ON  B.uom_id = "+HuomID+"  where OD.OrderID="+salID+" and OD.transtype='OR' and" +
//                " OD.HigherUOM in ("+HuomID+")   and  OD.itm_ID = "+prd+"  " +
//                "  union " +
//                "SELECT OD.LowerUOM as pru_uom_id,B.uom_name,'N' as pru_IsDefault,OD.LowerPrice as pru_price,A.pru_upc from tb_recent_order_delivery_detail OD inner join " +
//                " tb_Route_Items_Sel_UOM A on A.pru_uom_id=OD.LowerUOM and A.rop_prd_id=OD.itm_ID inner join tb_ItemUOM B ON  B.uom_id = "+LuomID+"  where OD.OrderID="+salID+" and OD.transtype='OR' and " +
//                " OD.LowerUOM in ("+LuomID+")   and  OD.itm_ID = "+prd+"   ) x order by x.pru_upc desc" ;

        String selectQuery="select x.* from( "+
                "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id="+cusID+" "+
               // "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusID+"')B ON "+
               // "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusID+"'" +
                " and prd_id='"+prd+"'  and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+cusID+"' "+
                " and d.prd_id='"+prd+"' "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "where A.rop_prd_id = "+prd+"    "+
                ")IM "+
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+paytype+"' and   IM.pru_uom_id not in("+HuomID+","+LuomID+") "+
                "union "+
                "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,'Y' as pru_IsDefault,A.pru_upc,A.pru_price,A.pru_price as pld_price from( "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_H_UOM as pru_uom_id,OD.HigherPrice as pru_price,RI.pru_upc,'HC' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_H_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_H_UOM in ("+HuomID+")   and  OD.itm_ID = "+prd+" UNION "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_H_UOM as pru_uom_id,OD.HigherPrice as pru_price,RI.pru_upc,'POS' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_H_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_H_UOM in ("+HuomID+")   and  OD.itm_ID = "+prd+" union "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_H_UOM as pru_uom_id,OD.HigherPrice as pru_price,RI.pru_upc,'CR' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_H_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_H_UOM in ("+HuomID+")   and  OD.itm_ID = "+prd+" union "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_H_UOM as pru_uom_id,OD.HigherPrice as pru_price,RI.pru_upc,'OP' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_H_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_H_UOM in ("+HuomID+")   and  OD.itm_ID =  "+prd+" )A "+
                ")IM "+
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+paytype+"' and   IM.pru_uom_id  in("+HuomID+") "+
                "union "+
                "SELECT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,'N' as pru_IsDefault,A.pru_upc,A.pru_price,A.pru_price as pld_price from( "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_L_UOM as pru_uom_id,OD.LowerPrice as pru_price,RI.pru_upc,'HC' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_L_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_L_UOM in ("+LuomID+")   and  OD.itm_ID = "+prd+" UNION "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_L_UOM as pru_uom_id,OD.LowerPrice as pru_price,RI.pru_upc,'POS' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_L_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_L_UOM in ("+LuomID+")   and  OD.itm_ID = "+prd+" union "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_L_UOM as pru_uom_id,OD.LowerPrice as pru_price,RI.pru_upc,'CR' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_L_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_L_UOM in ("+LuomID+")   and  OD.itm_ID = "+prd+" union "+
                "SELECT OD.itm_ID as rop_prd_id, OD.Sale_L_UOM as pru_uom_id,OD.LowerPrice as pru_price,RI.pru_upc,'OP' 'cashtype' from tb_recent_order_delivery_detail OD inner join "+
                "tb_Route_Items_Sel_UOM RI on RI.pru_uom_id=OD.Sale_L_UOM and RI.rop_prd_id=OD.itm_ID "+
                "where OD.OrderID="+salID+" and OD.transtype='OR' and OD.Sale_L_UOM in ("+LuomID+")   and  OD.itm_ID = "+prd+")A "+
                ")IM "+
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+paytype+"' and   IM.pru_uom_id  in ("+LuomID+")		) x "+
                "order by x.pru_upc desc ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }


    public static ArrayList<ItemUOMDataModel> getUomForAllPrd() {

        ArrayList<ItemUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT A.rop_prd_id,A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id  order by cast(A.rop_prd_id as int) asc,A.pru_upc desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ItemUOMDataModel data = new ItemUOMDataModel();
                data.setItemID(cursor.getString(cursor.getColumnIndex("rop_prd_id")));
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();


        return list;
    }


    public static  ArrayList<ItemsHigherLowerUOMDataModel> getHigherUom(String prd,int totunit) {

        String s="";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(ifnull(pru_upc,0) as INT ) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});
        int i=0;
        if (cursor != null) {
            cursor.moveToFirst();
            int rowcount=cursor.getCount();

            ItemsHigherLowerUOMDataModel data = new ItemsHigherLowerUOMDataModel();
            while (!cursor.isAfterLast()) {
                if(i<(rowcount-1)) {
                    int upc = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                    int reminder = totunit / upc;

                    if (i == 0) {
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf("0"));
                        data.setReminder(String.valueOf("0"));
                        list.add(data);
                    }
                    if (reminder > 0) {
                        list.clear();
                        int usedtotqty = reminder * upc;
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf(usedtotqty));
                        data.setReminder(String.valueOf(reminder));
                        list.add(data);
                        break;
                    }
                    i = i + 1;

                }
                else
                {
                    if(rowcount==1)
                    {
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf("0"));
                        data.setReminder(String.valueOf(totunit));
                        list.add(data);
                        break;
                    }
                }
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static  ArrayList<ItemsHigherLowerUOMDataModel> getHigherUom(String prd,double totunit) {

        String s="";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(ifnull(pru_upc,0) as INT ) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});
        int i=0;
        if (cursor != null) {
            cursor.moveToFirst();
            int rowcount=cursor.getCount();

            ItemsHigherLowerUOMDataModel data = new ItemsHigherLowerUOMDataModel();
            while (!cursor.isAfterLast()) {
                if(i<(rowcount-1)) {
                    int upc = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                    double reminder = totunit / upc;

                    if (i == 0) {
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf("0"));
                        data.setReminder(String.valueOf("0"));
                        list.add(data);
                    }
                    if (reminder > 0) {
                        list.clear();
                        double usedtotqty = reminder * upc;
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf(usedtotqty));
                        data.setReminder(String.valueOf(reminder));
                        list.add(data);
                        break;
                    }
                    i = i + 1;

                }
                else
                {
                    if(rowcount==1)
                    {
                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        data.setUsedtotqty(String.valueOf("0"));
                        data.setReminder(String.valueOf(totunit));
                        list.add(data);
                        break;
                    }
                }
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }




    public static  ArrayList<ItemsHigherLowerUOMDataModel> getLowerUom(String prd,int totunit) {

        String s="";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(ifnull(pru_upc,0) as INT) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});
        int i=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                if(i>0) {
                    int upc = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                    int reminder = totunit % upc;
                    if (reminder == 0) {
                        ItemsHigherLowerUOMDataModel data = new ItemsHigherLowerUOMDataModel();

                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        int qty = totunit / upc;
                        data.setUsedtotqty(String.valueOf(qty));
                        list.add(data);
                        break;
                    }
                }
                i++;
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static  ArrayList<ItemsHigherLowerUOMDataModel> getLowerUom(String prd,double totunit) {

        String s="";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(ifnull(pru_upc,0) as INT) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});
        int i=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                if(i>0) {
                    int upc = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                    double reminder = totunit % upc;
                    if (reminder == 0) {
                        ItemsHigherLowerUOMDataModel data = new ItemsHigherLowerUOMDataModel();

                        data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                        data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                        data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                        double qty = totunit / upc;
                        data.setUsedtotqty(String.valueOf(qty));
                        list.add(data);
                        break;
                    }
                }
                i++;
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return list;
    }





    public static  ArrayList<ItemsHigherLowerUOMDataModel> getLowerUomNew(String prd,int totunit) {

        String s="";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(ifnull(pru_upc,0) as INT) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});
        int i=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //if(i>0) {
                int upc = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                int reminder = totunit % upc;
                if (reminder == 0) {
                    ItemsHigherLowerUOMDataModel data = new ItemsHigherLowerUOMDataModel();

                    data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                    data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                    data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                    int qty = totunit / upc;
                    data.setUsedtotqty(String.valueOf(qty));
                    list.add(data);
                    break;
                }
                //}
                //i++;
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getUPC(String prdId,String uomId) {

        String upc="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT pru_upc from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                upc = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return upc;
    }
    public static String getUPC(SQLiteDatabase db, String prdId, String uomId) {

        String upc="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT pru_upc from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;


        // Open database for Read / Write
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                upc = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();

            }
            cursor.close();
        }

        return upc;
    }


    public static String getUomName(String prdId,String uomId) {

        String upc="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT distinct u.uom_name from tb_Route_Items_Sel_UOM r inner join tb_ItemUom u on u.uom_id=r.pru_uom_id WHERE r.rop_prd_id = ? AND r.pru_uom_id = ?" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                upc = cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return upc;
    }
    public static String getUomPrice(String prdId,String uomId) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT pru_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex(PRU_PRICE));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return uomPrice;
    }
    public static String getUomPriceDb(SQLiteDatabase dbOuter,String prdId,String uomId) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT pru_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;


        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex(PRU_PRICE));
                cursor.moveToNext();

            }
            cursor.close();
        }
        return uomPrice;
    }

    public static String getPiecePriceNew(String prdId,String cusid) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT pru_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;
        String selectQuery = "SELECT * "+
        " FROM ( "+
          "      SELECT DISTINCT "+
           "     u.rop_prd_id, "+
            "    IFNULL(d.pld_price, u.pru_price) AS pru_price, "+
            "    u.pru_upc, "+
            "    MAX(IFNULL(h.StartDate_new, '0')) AS MaxStartDate "+
            "    FROM "+
            "    tb_Route_Items_Sel_UOM u "+
            "    LEFT OUTER JOIN "+
             "   tb_cus_special_price_detail d ON u.rop_prd_id = d.prd_id "+
             "   LEFT OUTER JOIN "+
             "   tb_cus_secial_price_header h ON d.crp_prh_id = h.prh_id AND h.rcs_cus_id = '"+cusid+"' "+
             "   WHERE "+
             "   u.rop_prd_id = '"+prdId+"' "+
             "   GROUP BY "+
             "   u.rop_prd_id, "+
             "   pru_price, "+
             "   u.pru_upc)sub "+
        " WHERE sub.pru_upc = ( "+
          "      SELECT MIN(u2.pru_upc) "+
        " FROM tb_Route_Items_Sel_UOM u2 "+
        " WHERE u2.rop_prd_id = '"+prdId+"')";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return uomPrice;
    }

    public static String getPriceNew(String prdId,String cusid,String uom) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT pru_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;
        String selectQuery = "SELECT  \n" +
                "    u.rop_prd_id,  \n" +
                "    IFNULL(d.pld_price, u.pru_price) AS pru_price,  \n" +
                "    u.pru_upc,  \n" +
                "    u.pru_uom_id,                     \n" +
                "    d.pld_uom_id,                    \n" +
                "    MAX(IFNULL(h.StartDate_new, '0')) AS MaxStartDate\n" +
                "FROM tb_Route_Items_Sel_UOM u\n" +
                "LEFT OUTER JOIN tb_cus_special_price_detail d  \n" +
                "    ON u.rop_prd_id = d.prd_id  \n" +
                "   AND u.pru_uom_id = d.pld_uom_id   -- \n" +
                "LEFT OUTER JOIN tb_cus_secial_price_header h  \n" +
                "    ON d.crp_prh_id = h.prh_id  \n" +
                "   AND h.rcs_cus_id = '"+cusid+"'" +
                "WHERE u.rop_prd_id = '"+prdId+"'        \n" +
                "  AND u.pru_uom_id = '"+uom+"'        \n" +
                "GROUP BY  \n" +
                "    u.rop_prd_id,  \n" +
                "    pru_price,  \n" +
                "    u.pru_upc,  \n" +
                "    u.pru_uom_id,  \n" +
                "    d.pld_uom_id";


//
//                "SELECT * "+
//        " FROM ( "+
//          "      SELECT DISTINCT "+
//           "     u.rop_prd_id, "+
//            "    IFNULL(d.pld_price, u.pru_price) AS pru_price, "+
//            "    u.pru_upc, "+
//            "    MAX(IFNULL(h.StartDate_new, '0')) AS MaxStartDate "+
//            "    FROM "+
//            "    tb_Route_Items_Sel_UOM u "+
//            "    LEFT OUTER JOIN "+
//             "   tb_cus_special_price_detail d ON u.rop_prd_id = d.prd_id "+
//             "   LEFT OUTER JOIN "+
//             "   tb_cus_secial_price_header h ON d.crp_prh_id = h.prh_id AND h.rcs_cus_id = '"+cusid+"' "+
//             "   WHERE "+
//             "   u.rop_prd_id = '"+prdId+"' "+
//             "   GROUP BY "+
//             "   u.rop_prd_id, "+
//             "   pru_price, "+
//             "   u.pru_upc)sub "+
//        " WHERE sub.pru_upc = ( "+
//          "      SELECT MIN(u2.pru_upc) "+
//        " FROM tb_Route_Items_Sel_UOM u2 "+
//        " WHERE u2.rop_prd_id = '"+prdId+"')";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return uomPrice;
    }
    public static String getUomReturnPriceold(String prdId,String uomId,String cusId,String cashtype) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT pru_return_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;
        String selectQuery = "SELECT ifnull(IM.pld_returnprice,IM.pru_return_price) as pru_return_price from( "+
                "select A.pru_return_price,ci.pld_returnprice from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION " +
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION " +
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.rcs_cus_id='"+cusId+"' "+
                //"left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"')B ON "+
                //"B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"'" +
                " and prd_id='"+prdId+"'  and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+cusId+"' "+
                " and d.prd_id='"+prdId+"' "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "where A.rop_prd_id = '"+prdId+"' and A.pru_uom_id = '" + uomId+"' " +
                " and A.cashtype='"+cashtype+"' "+
                ")IM ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return uomPrice;
    }
    public static String getUomReturnPrice(String prdId,String uomId,String cusId,String cashtype) {

        String uomPrice="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT pru_return_price from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;
        String selectQuery = "SELECT ifnull(IM.pld_returnprice,IM.pru_return_price) as pru_return_price from( "+
                "select A.pru_return_price,ci.pld_returnprice from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION " +
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION " +
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.rcs_cus_id='"+cusId+"' "+
                //"left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"')B ON "+
                //"B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"'" +
                " and prd_id='"+prdId+"'  and StartDate_new in(SELECT ifnull(MAX(StartDate_new),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+cusId+"' "+
                " and d.prd_id='"+prdId+"' and h.prh_paymode= '"+cashtype+"'  "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "where A.rop_prd_id = '"+prdId+"' and A.pru_uom_id = '" + uomId+"' " +
                " and A.cashtype='"+cashtype+"' "+
                ")IM ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomPrice = cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return uomPrice;
    }
    public static String getMinUomName(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc),u.uom_name from tb_Route_Items_Sel_UOM r " +
                "inner join tb_ItemUOM u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }

    public static String getMinUom(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc),u.uom_name from tb_Route_Items_Sel_UOM r " +
                "inner join tb_Uom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    public static String getMinUomAR(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc),u.uomname_ar from tb_Route_Items_Sel_UOM r " +
                "inner join tb_Uom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uomname_ar"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }

    public static String getMinUomcode(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc),u.uom_name from tb_Route_Items_Sel_UOM r " +
                "inner join tb_ItemUom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }

    public static String getHigherUom(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT max(cast(pru_upc as int)) as pru_upc from tb_Route_Items_Sel_UOM r " +
                "inner join tb_Uom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("pru_upc"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    public static String getHUom(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT r.pru_upc, r.pru_uom_id "+
       " FROM tb_Route_Items_Sel_UOM r " +
                " INNER JOIN tb_Uom u "+
       " ON u.uom_id = r.pru_uom_id "+
        " WHERE r.rop_prd_id = '"+itmiD+"' " +
       " AND CAST(r.pru_upc AS INT) = (SELECT MAX(CAST(pru_upc AS INT)) " +
        "FROM tb_Route_Items_Sel_UOM WHERE rop_prd_id = '"+itmiD+"')";
        ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    public static String getLUom(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT r.pru_upc, r.pru_uom_id "+
       " FROM tb_Route_Items_Sel_UOM r " +
                " INNER JOIN tb_Uom u "+
       " ON u.uom_id = r.pru_uom_id "+
        " WHERE r.rop_prd_id = '"+itmiD+"' " +
       " AND CAST(r.pru_upc AS INT) = (SELECT MIN(CAST(pru_upc AS INT)) " +
        "FROM tb_Route_Items_Sel_UOM WHERE rop_prd_id = '"+itmiD+"')";
        ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    @SuppressLint("Range")
    public static ArrayList<SpinnerDataModel> getUomForSinglePrdwithoutpcPAYTYPEForNormalNew(String prd, String cusId, String cashtype) {
        //public static ArrayList<SpinnerDataModel> getUomForSinglePrdwithoutpcPAYTYPEForNormalNew(String prd) {

        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query


        String selectQuery = "SELECT IM.pru_uom_id,IM.uom_name,IM.pru_IsDefault,IM.pru_price,IM.pru_upc, ifnull(IM.pld_returnprice,IM.pru_return_price) as pru_return_price from( "+
                "select A.pru_return_price,ci.pld_returnprice ,A.pru_uom_id,U.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from( "+
                "select rop_prd_id,pru_uom_id,pru_uom_id,pru_IsDefault,pru_price,pru_upc,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,pru_uom_id,pru_IsDefault,pru_price,pru_upc,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,pru_uom_id,pru_IsDefault,pru_price,pru_upc,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,pru_uom_id,pru_IsDefault,pru_price,pru_upc,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price "+
                "from tb_Route_Items_Sel_UOM   ) A "+
                //"left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"')B ON "+
                //"B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"'" +
                " and prd_id='"+prd+"'  and StartDate_new in(SELECT ifnull(MAX(StartDate_new),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+cusId+"' "+
                " and d.prd_id='"+prd+"' and h.prh_paymode= '"+cashtype+"' "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+

                "INNER JOIN tb_ItemUOM U ON U.UOM_ID=A.pru_uom_id "+
                "where A.rop_prd_id = '"+prd+"'  " +
                " and A.cashtype='"+cashtype+"' "+
                "       )IM order by IM.pru_upc desc";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setName(name);
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex("pru_return_price")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }
    @SuppressLint("Range")
    public static ArrayList<SpinnerDataModel> getUomForSinglePrdwithoutpcPAYTYPEForNormalNewReturn(String prd, String cusId, String cashtype) {

        ArrayList<SpinnerDataModel> list = new ArrayList<>();

        String selectQuery =
                "SELECT IM.pru_uom_id, IM.uom_name, IM.pru_IsDefault, IM.pru_price, IM.pru_upc, " +
                        "ifnull(IM.pld_returnprice, IM.pru_return_price) AS pru_return_price, " +
                        // ✅ newly added field (your requested one)
                        "ifnull(IM.crp_prh_id, 0) AS crp_prh_id " +
                        "FROM ( " +
                        "   SELECT A.pru_return_price, ci.pld_returnprice, A.pru_uom_id, U.uom_name, " +
                        "          A.pru_IsDefault, A.pru_price, A.pru_upc, " +
                        "          ifnull(ci.crp_prh_id, 0) AS crp_prh_id " + // ✅ added inside subquery
                        "   FROM ( " +
                        "       SELECT rop_prd_id, pru_uom_id, pru_uom_id, pru_IsDefault, pru_price, pru_upc, 'HC' AS cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price FROM tb_Route_Items_Sel_UOM " +
                        "       UNION " +
                        "       SELECT rop_prd_id, pru_uom_id, pru_uom_id, pru_IsDefault, pru_price, pru_upc, 'POS' AS cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price FROM tb_Route_Items_Sel_UOM " +
                        "       UNION " +
                        "       SELECT rop_prd_id, pru_uom_id, pru_uom_id, pru_IsDefault, pru_price, pru_upc, 'OP' AS cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price FROM tb_Route_Items_Sel_UOM " +
                        "       UNION " +
                        "       SELECT rop_prd_id, pru_uom_id, pru_uom_id, pru_IsDefault, pru_price, pru_upc, 'CR' AS cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price FROM tb_Route_Items_Sel_UOM " +
                        "   ) A " +
                        "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+cusId+"'" +
                        " and prd_id='"+prd+"'  and h.prh_id = ( " +
                        "   SELECT h2.prh_id " +
                        "   FROM tb_cus_secial_price_header h2 " +
                        "   INNER JOIN tb_cus_special_price_detail d2 " +
                        "       ON h2.prh_id = d2.crp_prh_id " +
                        "   WHERE h2.RCS_CUS_id = '"+cusId+"' " +
                        "     AND d2.prd_id = '"+prd+"' " +
                        "     AND h2.prh_paymode = '"+cashtype+"' " +
                        "   ORDER BY h2.StartDate_new DESC, " +
                        "            h2.prh_id DESC " +
                        "   LIMIT 1 " +
                        "))B  ON B.prd_id = A.rop_prd_id " +
                        "   AND B.pld_uom_ID = A.pru_uom_id " +
                        "   AND B.prh_paymode = A.cashtype " +
                        "   INNER JOIN tb_ItemUOM U ON U.UOM_ID = A.pru_uom_id " +
                        "   WHERE A.rop_prd_id = '" + prd + "' " +
                        "   AND A.cashtype = '" + cashtype + "' " +
                        ") IM " +
                        "ORDER BY IM.pru_upc DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex("pru_return_price")));
                // ✅ set new field value
                data.setSplPriceId(cursor.getString(cursor.getColumnIndex("crp_prh_id")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static int IsUomExistsInDb(String uomID,String prdId) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ? and " + PRU_UOM_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId,uomID});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String getUomHigher(String itmId,String uomId) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT u.uom_name from tb_Route_Items_Sel_UOM r " +
                "inner join tb_Uom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmId+"' and r.pru_uom_id = '"+uomId +"'" ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    public static String getSellingPrice(String prdId,String uomId) {

        String sellingPrice="0";
        String selectQuery = "select ifnull(pld_price,pru_price) as pru_price from tb_Route_Items_Sel_UOM a " +
                "left outer join tb_cus_special_price_detail cs on cs.prd_id = a.rop_prd_id " +
                "where a.rop_prd_id = "+prdId+" and a.pru_uom_id = "+uomId;



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                sellingPrice=cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return sellingPrice;


    }
    public static String getSellingPriceNew(String prdId,String uomId,String CusID,String Cashtype) {

        String sellingPrice="0";
//        String selectQuery = "select ifnull(pld_price,pru_price) as pru_price from tb_Route_Items_Sel_UOM a " +
//                "left outer join tb_cus_special_price_detail cs on cs.prd_id = a.rop_prd_id " +
//                "where a.rop_prd_id = "+prdId+" and a.pru_uom_id = "+uomId;


        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prdId+"'  and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prdId+"' and d.pld_uom_id='"+uomId+"'  "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "where A.rop_prd_id = '"+prdId+"' and A.pru_uom_id='"+uomId+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                sellingPrice=cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return sellingPrice;


    }
    public static String getSellingPriceNewDb(SQLiteDatabase dbOuter,String prdId,String uomId,String CusID,String Cashtype) {

        String sellingPrice="0";
//        String selectQuery = "select ifnull(pld_price,pru_price) as pru_price from tb_Route_Items_Sel_UOM a " +
//                "left outer join tb_cus_special_price_detail cs on cs.prd_id = a.rop_prd_id " +
//                "where a.rop_prd_id = "+prdId+" and a.pru_uom_id = "+uomId;


        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prdId+"'  and prh_id in(SELECT ifnull(MAX(PRH_id),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prdId+"' and d.pld_uom_id='"+uomId+"'  "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "where A.rop_prd_id = '"+prdId+"' and A.pru_uom_id='"+uomId+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                sellingPrice=cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        return sellingPrice;


    }
    public static ArrayList<CustomerItemDataModel> getAllStandardPriceItemList() {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();

        String selectQuery =   "SELECT DISTINCT u.uom_name,R.prd_code, R.prd_name, B.pru_price, R.prd_NameArabic, B.pru_uom_id, R.prd_cat_id, R.prd_sct_id from tb_Route_Items R inner join tb_Route_Items_Sel_UOM B  on  R.prd_id = B.rop_prd_id " +
                " inner join tb_ItemUom u on u.uom_id=B.pru_uom_id order by cast(R.prd_id as int) asc,cast(B.pru_upc as int) desc " +
                "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerItemDataModel data = new CustomerItemDataModel();

                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pru_price")));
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



    public static String getPiecePrice(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT max(pru_price) as pru_price FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_price"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static String getPieceuomid(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT max(pru_uom_id) as pru_uom_id FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static String getUOMPrice(String prdID,String UOM) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" +
        " AND " + PRU_UOM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,UOM});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(PRU_PRICE));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getHighUpcId(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT B.pru_uom_id " +
                "FROM tb_Route_Items_Sel_UOM B " +
                "WHERE B.rop_prd_id = ? " +
                "GROUP BY B.pru_uom_id " +
                "ORDER BY MAX(B.pru_upc) ASC " +
                "LIMIT 1 OFFSET 1 ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getMinUpcId(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT B.pru_uom_id " +
                "FROM tb_Route_Items_Sel_UOM B " +
                "WHERE B.rop_prd_id = ? " +
                "GROUP BY B.pru_uom_id " +
                "ORDER BY MIN(B.pru_upc) ASC";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getMinUpcIdNew(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT B.pru_uom_id " +
                "FROM tb_Route_Items_Sel_UOM B " +
                "WHERE B.rop_prd_id = ? " +
                " and  B.pru_upc='1' ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getSecondUpcId(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT B.pru_uom_id " +
                "FROM tb_Route_Items_Sel_UOM B " +
                "WHERE B.rop_prd_id = ? " +
                "GROUP BY B.pru_uom_id " +
                "ORDER BY MAX(B.pru_upc) ASC " +
                "LIMIT 1 OFFSET 1 ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("pru_uom_id"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }


    public static ArrayList<SpinnerDataModelUOM> getUomForSingleItem(String prd) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
       // String selectQuery = "SELECT * from "+  TABLE_ROUTE_ITEMS  + " where "+ ROP_PRD_ID +"= ? ";
        String selectQuery = "SELECT DISTINCT u.uom_name, B.pru_uom_id, B.pru_price,B.pru_upc from tb_Route_Items_Sel_UOM B inner join tb_ItemUom u  on  u.uom_id = B.pru_uom_id"
                +" WHERE B.rop_prd_id "+"= ? ORDER BY B.pru_upc DESC";



        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setPrice(cursor.getString(cursor.getColumnIndex("pru_price")));
//                String name = ItemsUOMTableAdapter.getSingleUomName("uom_name");
//                data.setName(name);
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

        return list;
    }

    public static String getIsChargable(String uomID){
        String uomName = "";
        // Select All Query
        String selectQuery = "SELECT "+ IS_CHARGABLE +" FROM " + TABLE_ROUTE_ITEMS + " WHERE " + PRU_UOM_ID + " = ?";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{uomID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName = (cursor.getString(cursor.getColumnIndex(IS_CHARGABLE)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return uomName;
    }

    public static String getUpc(String prdId,String uomId) {

        String upc="0";
        ArrayList<ItemsHigherLowerUOMDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT pru_upc from tb_Route_Items_Sel_UOM WHERE rop_prd_id = ? AND pru_uom_id = ?" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdId,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                upc = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();

            }
            cursor.close();
        }

        db.close();
        return upc;
    }

    public static ArrayList<SpinnerDataModelUOM> getPricefortwouomnew(String prd,String CusID) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;




        String selectQuery = "SELECT DISTINCT B.uom_name,IM.pru_IsDefault,IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,IM.pru_upc,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prd+"'  and  h.StartDate_new in(SELECT ifnull(MAX(h.StartDate_new),'0') FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prd+"' "+
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  "+  // and B.prh_paymode=A.cashtype "+
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                //"where IM.cashtype='"+Cashtype+"'		" +
                "		 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex(PRU_UPC)) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    public static ArrayList<CustomerItemDataModel> getAllItemDataWithPrice() {

        ArrayList<CustomerItemDataModel> model = new ArrayList<>();

        String selectQuery = "SELECT t1.rop_prd_id,  t1.pru_uom_id,  t1.pru_price,  t1.pru_return_price,  t2.prd_name ,  t2.prd_code , t3.uom_name FROM tb_Route_Items_Sel_UOM t1 JOIN tb_Route_Items t2 ON t1.rop_prd_id = t2.prd_id JOIN tb_Uom t3 ON t1.pru_uom_id = t3.uom_id";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            cursor.moveToFirst();
            do {
                CustomerItemDataModel data = new CustomerItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(ROP_PRD_ID)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setUomName(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setUom_id(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setSplcasePrice(cursor.getString(cursor.getColumnIndex("pru_return_price")));
                model.add(data);
                cursor.moveToNext();
            }while (!cursor.isAfterLast());
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getMinUomUPC(String itmiD) {

        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc), pru_upc from tb_Route_Items_Sel_UOM r " +
                "inner join tb_Uom u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("pru_upc"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }
    public static String getPrdUomUpc(String prdID,String uomID) {
        String prdUPC = "0";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ?" +
                " AND " + PRU_UOM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID,uomID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdUPC = cursor.getString(cursor.getColumnIndex(PRU_UPC));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdUPC;
    }

    public static String getPruPriceForSinglePrd(String prd, String CusID, String Cashtype, String uomID) {
        String pruPrice = null;

        String selectQuery = "SELECT DISTINCT ifnull(IM.pld_price, IM.pru_price) as pru_price " +
                "FROM ( " +
                "  SELECT A.rop_prd_id, A.pru_uom_id, A.cashtype, A.pru_price, ci.pld_price " +
                "  FROM ( " +
                "    SELECT rop_prd_id, pru_uom_id, 'HC' as cashtype, pru_price FROM tb_Route_Items_Sel_UOM " +
                "    UNION " +
                "    SELECT rop_prd_id, pru_uom_id, 'POS' as cashtype, pru_price FROM tb_Route_Items_Sel_UOM " +
                "    UNION " +
                "    SELECT rop_prd_id, pru_uom_id, 'OP' as cashtype, pru_price FROM tb_Route_Items_Sel_UOM " +
                "    UNION " +
                "    SELECT rop_prd_id, pru_uom_id, 'CR' as cashtype, pru_price FROM tb_Route_Items_Sel_UOM " +
                "  ) A " +
                "  LEFT OUTER JOIN ( " +
                "    SELECT d.prd_id, d.pld_uom_ID, d.pld_price " +
                "    FROM tb_cus_secial_price_header h " +
                "    INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
                "    WHERE h.rcs_cus_id = ? AND d.prd_id = ? AND d.pld_uom_ID = ? " +
                "  ) ci ON ci.prd_id = A.rop_prd_id AND ci.pld_uom_ID = A.pru_uom_id " +
                "  WHERE A.rop_prd_id = ? AND A.pru_uom_id = ? " +
                ") IM " +
                "WHERE IM.cashtype = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{CusID, prd, uomID, prd, uomID, Cashtype});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                pruPrice = cursor.getString(cursor.getColumnIndex("pru_price"));
            }
            cursor.close();
        }

        db.close();
        return pruPrice;
    }
    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithhuom(String prd,String huomid) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT distinct A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? and A.pru_uom_id=? order by A.pru_upc desc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd,huomid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex(PRU_UPC)) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithhuomLMD(String prd,String huomid) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT distinct A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? and A.pru_uom_id=? order by A.pru_upc desc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd,huomid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) ;//+ "(" + cursor.getString(cursor.getColumnIndex(PRU_UPC)) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcSpReqold(String prd,String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
        String selectQuery = "SELECT DISTINCT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
                "IM.cashtype ,   IFNULL(SP_REQ.req_Higher_Price, 0) AS requested_price   from( "+
                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
                " and prd_id='"+prd+"'  and StartDate_new in(SELECT ifnull(MAX(StartDate_new),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
                " WHERE RCS_CUS_id = '"+CusID+"' "+
                " and d.prd_id='"+prd+"' and h.prh_paymode= '"+Cashtype+"' " +
                "))B ON "+
                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
                "where A.rop_prd_id = '"+prd+"' "+
                ")IM " +
                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
                "LEFT JOIN tb_special_price_request SP_REQ " +
                " ON SP_REQ.prd_id = IM.rop_prd_id " +
                " AND SP_REQ.higher_uom_id = IM.pru_uom_id "+
                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex(PRD_RETURN_PRICE)));
                data.setUpdatePrice(cursor.getString(cursor.getColumnIndex("requested_price")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdwithoutpcSpReq(String prd,String CusID,String Cashtype) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
        //        "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by A.pru_upc desc" ;
//        String selectquery1 = "SELECT DISTINCT IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price,IM.pru_upc, "+
//                "IM.cashtype ,   IFNULL(SP_REQ.req_Higher_Price, 0) AS requested_price ,   IFNULL(SP_REQ.ConsQty, 0) AS ConsQty   from( "+
//                "select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price from( "+
//                "select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION "+
//                "select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION "+
//                "select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION "+
//                "select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A "+
//                //"left outer join tb_Customer_Items ci on ci.prd_id=A.rop_prd_id and ci.pld_uom_ID=A.pru_uom_id and ci.payment_type=A.cashtype and ci.rcs_cus_id='"+CusID+"' "+
//                "left outer join (tb_cus_secial_price_header h inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id and h.rcs_cus_id='"+CusID+"'" +
//                " and prd_id='"+prd+"'  and StartDate_new in(SELECT ifnull(MAX(StartDate_new),0) FROM tb_cus_secial_price_header h INNER JOIN tb_cus_special_price_detail d on h.prh_id=d.crp_prh_id "+
//                " WHERE RCS_CUS_id = '"+CusID+"' "+
//                " and d.prd_id='"+prd+"' and h.prh_paymode= '"+Cashtype+"' " +
//                "))B ON "+
//                "B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype "+
//                "where A.rop_prd_id = '"+prd+"' "+
//                ")IM " +
//                "inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id "+
//                "LEFT JOIN tb_special_price_request SP_REQ " +
//                " ON SP_REQ.prd_id = IM.rop_prd_id " +
//                " AND SP_REQ.higher_uom_id = IM.pru_uom_id "+
//                "where IM.cashtype='"+Cashtype+"'				 order by cast(IM.pru_upc as int) desc";

        // Open database for Read / Write

//        String selectQuery = "WITH RankedPrices AS (" +
//                " SELECT A.rop_prd_id, A.pru_uom_id, A.cashtype, A.pru_IsDefault, A.pru_upc, A.pru_price, " +
//                " ci.pld_price, A.pru_return_price, ci.pld_returnprice AS pld_return_price, " +
//                " ROW_NUMBER() OVER (PARTITION BY A.rop_prd_id, A.pru_uom_id ORDER BY h.StartDate_new DESC) AS rn " +
//                " FROM (" +
//                "   SELECT rop_prd_id, pru_uom_id, '" + Cashtype + "' AS cashtype, pru_IsDefault, pru_upc, pru_price, pru_return_price " +
//                "   FROM tb_Route_Items_Sel_UOM WHERE rop_prd_id = '" + prd + "'" +
//                " ) A " +
//                " LEFT JOIN tb_cus_secial_price_header h ON h.rcs_cus_id = '" + CusID + "' AND h.prh_paymode = '" + Cashtype + "'" +
//                " LEFT JOIN tb_cus_special_price_detail ci ON ci.crp_prh_id = h.prh_id AND ci.prd_id = A.rop_prd_id AND ci.pld_uom_id = A.pru_uom_id" +
//                ") " +
//                "SELECT DISTINCT IM.pru_uom_id, B.uom_name, IM.pru_IsDefault, " +
//                " IFNULL(IM.pld_price, IM.pru_price) AS pru_price, " +
//                " IFNULL(IM.pld_return_price, IM.pru_return_price) AS pru_return_price, " +
//                " IM.pru_upc, IM.cashtype, " +
//                " IFNULL(SP_REQ.req_Higher_Price, 0) AS requested_price, IFNULL(SP_REQ.ConsQty, 0) AS ConsQty " +
//                "FROM RankedPrices IM " +
//                "INNER JOIN tb_ItemUOM B ON B.uom_id = IM.pru_uom_id " +
//                "LEFT JOIN tb_special_price_request SP_REQ ON SP_REQ.prd_id = IM.rop_prd_id AND SP_REQ.higher_uom_id = IM.pru_uom_id " +
//                "WHERE IM.rn = 1 AND IM.cashtype = '" + Cashtype + "' " +
//                "ORDER BY CAST(IM.pru_upc AS INT) DESC";


//        String selectQuery =
//                "WITH RankedPrices AS ( " +
//                        " SELECT A.rop_prd_id, A.pru_uom_id, A.cashtype, A.pru_IsDefault, A.pru_upc, A.pru_price, " +
//                        "        ci.pld_price, A.pru_return_price, ci.pld_returnprice AS pld_return_price, " +
//                        "        ROW_NUMBER() OVER ( " +
//                        "            PARTITION BY A.rop_prd_id, A.pru_uom_id " +
//                        "            ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
//                        "        ) AS rn " +
//                        " FROM ( " +
//                        "    SELECT rop_prd_id, pru_uom_id, '" + Cashtype + "' AS cashtype, " +
//                        "           pru_IsDefault, pru_upc, pru_price, pru_return_price " +
//                        "    FROM tb_Route_Items_Sel_UOM " +
//                        "    WHERE rop_prd_id = '" + prd + "' " +
//                        " ) A " +
//                        " LEFT JOIN tb_cus_secial_price_header h " +
//                        "        ON h.rcs_cus_id = '" + CusID + "' " +
//                        "       AND h.prh_paymode = '" + Cashtype + "' " +
//                        " LEFT JOIN tb_cus_special_price_detail ci " +
//                        "        ON ci.crp_prh_id = h.prh_id " +
//                        "       AND ci.prd_id = A.rop_prd_id " +
//                        "       AND ci.pld_uom_id = A.pru_uom_id " +
//                        ") " +
//                        "SELECT DISTINCT IM.pru_uom_id, B.uom_name, IM.pru_IsDefault, " +
//                        "       IFNULL(IM.pld_price, IM.pru_price) AS pru_price, " +
//                        "       IFNULL(IM.pld_return_price, IM.pru_return_price) AS pru_return_price, " +
//                        "       IM.pru_upc, IM.cashtype, " +
//                        "       IFNULL(SP_REQ.req_Higher_Price, 0) AS requested_price, " +
//                        "       IFNULL(SP_REQ.ConsQty, 0) AS ConsQty " +
//                        "FROM RankedPrices IM " +
//                        "INNER JOIN tb_ItemUOM B ON B.uom_id = IM.pru_uom_id " +
//                        "LEFT JOIN tb_special_price_request SP_REQ " +
//                        "       ON SP_REQ.prd_id = IM.rop_prd_id " +
//                        "      AND SP_REQ.higher_uom_id = IM.pru_uom_id " +
//                        "WHERE IM.rn = 1 " +
//                        "  AND IM.cashtype = '" + Cashtype + "' " +
//                        "ORDER BY CAST(IM.pru_upc AS INT) DESC";

//        String selectQuery = "WITH RankedPrices AS ( SELECT A.rop_prd_id,  A.pru_uom_id,  A.cashtype, A.pru_IsDefault,\n" +
//                "        A.pru_upc,   A.pru_price,   ci.pld_price, A.pru_return_price, ci.pld_returnprice AS pld_return_price,\n" +
//                "        ROW_NUMBER() OVER (  PARTITION BY A.rop_prd_id, A.pru_uom_id ORDER BY h.StartDate_new DESC ) AS rn\n" +
//                "    FROM ( SELECT rop_prd_id, pru_uom_id, +"+Cashtype+" + AS cashtype, pru_IsDefault, pru_upc, pru_price, " +
//                "pru_return_price FROM tb_Route_Items_Sel_UOMWHERE rop_prd_id = '"+prd+"'" +
//                "    ) A LEFT JOIN tb_cus_secial_price_header h ON h.rcs_cus_id = '"+CusID+"'" +
//                " AND h.prh_paymode = +"+Cashtype+" + LEFT JOIN tb_cus_special_price_detail ci  ON ci.crp_prh_id = h.prh_id " +
//                "        AND ci.prd_id = A.rop_prd_id  AND ci.pld_uom_id = A.pru_uom_id ) SELECT DISTINCT \n" +
//                "    IM.pru_uom_id,  B.uom_name, IM.pru_IsDefault,IFNULL(IM.pld_price, IM.pru_price) AS pru_price,\n" +
//                "    IFNULL(IM.pld_return_price, IM.pru_return_price) AS pru_return_price,IM.pru_upc, IM.cashtype,\n" +
//                "    IFNULL(SP_REQ.req_Higher_Price, 0) AS requested_price, IFNULL(SP_REQ.ConsQty, 0) AS ConsQty\n" +
//                "FROM RankedPrices IM INNER JOIN tb_ItemUOM B ON B.uom_id = IM.pru_uom_id\n" +
//                "LEFT JOIN tb_special_price_request SP_REQ  ON SP_REQ.prd_id = IM.rop_prd_id  AND " +
//                "SP_REQ.higher_uom_id = IM.pru_uom_id" +
//                "WHERE IM.rn = 1 AND IM.cashtype =+"+Cashtype+" + ORDER BY CAST(IM.pru_upc AS INT) DESC";


//        String selectQuery =
//                " SELECT B.uom_name, rsu.pru_price,rsu.pru_upc, " +
//                        "        r.pru_uom_id AS uom_id, " +
//                        "        COALESCE(sp.pld_price, r.pru_price) AS final_price, " +
//                        "        COALESCE(sp.pld_returnprice, r.pru_return_price) AS final_return_price, " +
//                        "        COALESCE(spr.ConsQty, '0') AS ConsQty, " +
//                        "        COALESCE(spr.req_Higher_Price, '0') AS requested_price, " +
//                        "        sp.prh_id, " +
//                        "        sp.StartDate_new " +
//                        " FROM tb_Route_Items_Sel_UOM r " +
//
//                        " LEFT JOIN ( " +
//                        "     SELECT pld_uom_id, pld_price, pld_returnprice, prh_id, StartDate_new " +
//                        "     FROM ( " +
//                        "         SELECT d.pld_uom_id, d.pld_price, d.pld_returnprice, " +
//                        "                h.prh_id, h.StartDate_new " +
//                        "         FROM tb_cus_secial_price_header h " +
//                        "         JOIN tb_cus_special_price_detail d " +
//                        "              ON d.crp_prh_id = h.prh_id " +
//                        "         WHERE h.rcs_cus_id = '" + CusID + "' " +
//                        "           AND h.prh_paymode = '" + Cashtype + "' " +
//                        "           AND d.prd_id = '" + prd + "' " +
//                        "         ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
//                        "     ) GROUP BY pld_uom_id " +
//                        " ) sp ON sp.pld_uom_id = r.pru_uom_id " +
//
//                        " INNER JOIN tb_ItemUOM B ON B.uom_id = r.pru_uom_id " +
//
//                        " LEFT JOIN tb_Route_Items_Sel_UOM rsu " +
//                        "        ON rsu.rop_prd_id = r.rop_prd_id " +
//                        "       AND rsu.pru_uom_id = r.pru_uom_id " +
//
//                        " LEFT JOIN tb_special_price_request spr " +
//                        "        ON spr.prd_id = r.rop_prd_id " +
//                        "       AND spr.higher_uom_id = r.pru_uom_id " +
//
//                        " WHERE r.rop_prd_id = '" + prd + "'";

        String selectQuery =
                " SELECT B.uom_name, rsu.pru_price, rsu.pru_upc, " +
                        "        r.pru_uom_id AS uom_id, " +
                        "        COALESCE(sp.pld_price, r.pru_price) AS final_price, " +
                        "        COALESCE(sp.pld_returnprice, r.pru_return_price) AS final_return_price, " +
                //        "        --COALESCE(spr.ConsQty, '0') AS ConsQty, " +
                        "        COALESCE(spr.req_Higher_Price, '0') AS requested_price, " +
                        "        sp.prh_id, " +
                        "        sp.StartDate_new " +
                        " FROM tb_Route_Items_Sel_UOM r " +

                        " LEFT JOIN ( " +
                        "     SELECT pld_uom_id, pld_price, pld_returnprice, prh_id, StartDate_new " +
                        "     FROM ( " +
                        "         SELECT d.pld_uom_id, d.pld_price, d.pld_returnprice, " +
                        "                h.prh_id, h.StartDate_new, " +
                        "                ROW_NUMBER() OVER ( " +
                        "                   PARTITION BY d.pld_uom_id " +
                        "                   ORDER BY h.StartDate_new DESC, h.prh_id DESC " +
                        "                ) AS rn " +
                        "         FROM tb_cus_secial_price_header h " +
                        "         JOIN tb_cus_special_price_detail d " +
                        "              ON d.crp_prh_id = h.prh_id " +
                        "         WHERE h.rcs_cus_id = '" + CusID + "' " +
                        "           AND h.prh_paymode = '" + Cashtype + "' " +
                        "           AND d.prd_id = '" + prd + "' " +
                        "     ) WHERE rn = 1 " +
                        " ) sp ON sp.pld_uom_id = r.pru_uom_id " +

                        " INNER JOIN tb_ItemUOM B ON B.uom_id = r.pru_uom_id " +

                        " LEFT JOIN tb_Route_Items_Sel_UOM rsu " +
                        "        ON rsu.rop_prd_id = r.rop_prd_id " +
                        "       AND rsu.pru_uom_id = r.pru_uom_id " +

                        " LEFT JOIN tb_special_price_request spr " +
                        "        ON spr.prd_id = r.rop_prd_id " +
                        "       AND spr.higher_uom_id = r.pru_uom_id " +

                        " WHERE r.rop_prd_id = '" + prd + "' ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        Log.d("selectQuery",selectQuery);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
//
                data.setUomID(cursor.getString(cursor.getColumnIndex("uom_id")));
                String name = cursor.getString(cursor.getColumnIndex("uom_name"));
                data.setUomName(name);
                //   data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex("final_price")));
                data.setUpc(cursor.getString(cursor.getColumnIndex("pru_upc")));
                data.setReturnPrice(cursor.getString(cursor.getColumnIndex("final_price")));
                data.setUpdatePrice(cursor.getString(cursor.getColumnIndex("requested_price")));
                //data.setConsQty(cursor.getString(cursor.getColumnIndex("ConsQty")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }


    //LMD Changes
  // lmd loadin insertion
  public static void insertDataFromLoadin(String json) {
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

                  values.put(ROP_PRD_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());
                  values.put(PRU_UOM_ID, object.get("prd_uom_ID") == null || object.get("prd_uom_ID").isJsonNull() ? "" : object.get("prd_uom_ID").getAsString());
                  values.put(PRU_PRICE, object.get("pru_Price") == null || object.get("pru_Price").isJsonNull() ? "" : object.get("pru_Price").getAsString());
                  values.put(PRU_IS_DEFAULT, object.get("pru_IsDefault") == null || object.get("pru_IsDefault").isJsonNull() ? "" : object.get("pru_IsDefault").getAsString());
                  values.put(PRU_UPC, object.get("pru_UPC") == null || object.get("pru_UPC").isJsonNull() ? "" : object.get("pru_UPC").getAsString());
                  values.put(PRD_CODE, object.get("prd_Code") == null || object.get("prd_Code").isJsonNull() ? "" : object.get("prd_Code").getAsString());
                  // values.put(PRD_ITEM_LONG_DESC, object.get("prd_ItemLongDesc") == null || object.get("prd_ItemLongDesc").isJsonNull() ? "" : object.get("prd_ItemLongDesc").getAsString());
                  values.put(PRD_RETURN_PRICE, object.get("pru_ReturnPrice") == null || object.get("pru_ReturnPrice").isJsonNull() ? "" : object.get("pru_ReturnPrice").getAsString());
                  //values.put(IS_CHARGABLE, object.get("prd_Chargable") == null || object.get("prd_Chargable").isJsonNull() ? "" : object.get("prd_Chargable").getAsString());
                  values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                  values.put(CREATED_BY, LoginSharedPref.getUsrId());
                  values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                  values.put(MODIFIED_BY, LoginSharedPref.getUsrId());


                  int updatedCount = db.update(TABLE_ROUTE_ITEMS, values, "rop_prd_id = " + object.get("prd_ID") + " and pru_uom_id = " + object.get("prd_uom_ID") + "", null);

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
    public static String getSingleSellingPrice(String prd,String CusID,String uomID) {

        String pruPrice = null;

        String selectQuery = "SELECT DISTINCT ifnull(IM.pld_price, IM.pru_price) as pru_price " +
                "FROM ( " +
                "  SELECT A.rop_prd_id, A.pru_uom_id, A.pru_price, ci.pld_price " +
                "  FROM ( " +
                "    SELECT rop_prd_id, pru_uom_id, pru_price FROM tb_Route_Items_Sel_UOM " +
                "  ) A " +
                "  LEFT OUTER JOIN ( " +
                "    SELECT d.prd_id, d.pld_uom_ID, d.pld_price " +
                "    FROM tb_cus_secial_price_header h " +
                "    INNER JOIN tb_cus_special_price_detail d ON h.prh_id = d.crp_prh_id " +
                "    WHERE h.rcs_cus_id = ? AND d.prd_id = ? AND d.pld_uom_ID = ? " +
                "  ) ci ON ci.prd_id = A.rop_prd_id AND ci.pld_uom_ID = A.pru_uom_id " +
                "  WHERE A.rop_prd_id = ? AND A.pru_uom_id = ? " +
                ") IM";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{CusID, prd, uomID, prd, uomID});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                pruPrice = cursor.getString(cursor.getColumnIndex("pru_price"));
            }
            cursor.close();
        }

        db.close();
        return pruPrice;


    }
    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrdUom(String prd,String uomId) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT distinct A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? and A.pru_uom_id  = ? order by A.pru_upc desc";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd,uomId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex(PRU_UPC)) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex(PRU_IS_DEFAULT)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(PRU_PRICE)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(PRU_UPC)));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }
    public static int IsUomExistsInItem(String prdId) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_ROUTE_ITEMS + " WHERE " + ROP_PRD_ID + " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{prdId});


        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRU_UOM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static String getMinUomCode(String itmiD) {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT min(r.pru_upc),u.uom_name from tb_Route_Items_Sel_UOM r " +
                "inner join tb_ItemUOM u on u.uom_id=r.pru_uom_id   where  r.rop_prd_id='"+itmiD+"'"  ;
//

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        String uomName="";
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                uomName=cursor.getString(cursor.getColumnIndex("uom_name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return uomName;
    }

}
