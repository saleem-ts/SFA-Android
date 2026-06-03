package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class PromoAssignmentTableAdapter {

    private static final String TAG = "DBPromoAssignmentAdapters";

    //Table Name
    private static final String TABLE_PROMO_ASSIGNMENT = "tb_Promo_Assignment";

    //Columns
    private static final String ID = "id";
    private static final String ASH_ID = "ash_ID";
    private static final String ASH_NAME = "ash_Name";
    private static final String ASD_ASH_ID = "asd_ash_ID";
    private static final String ASD_LISTINGORDER = "asd_ListingOrder";
    private static final String ASH_ARABIC_NAME = "ash_Arabic_Name";
    private static final String CREATED_DATE = "created_date";
    private static final String ASH_NUMBER = "ash_Number";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_PROMO_ASSIGNMENT_TABLE = "CREATE TABLE " + TABLE_PROMO_ASSIGNMENT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASH_ID + " TEXT,"
            + ASH_NAME + " TEXT,"
            + ASD_ASH_ID + " TEXT,"
            + ASH_ARABIC_NAME + " TEXT,"
            + ASD_LISTINGORDER + " TEXT,"
            + ASH_NUMBER + " TEXT,"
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
        db.execSQL(CREATE_PROMO_ASSIGNMENT_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROMO_ASSIGNMENT);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PROMO_ASSIGNMENT + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PROMO_ASSIGNMENT);
    }
    public static void deletePromoAssignmentData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PROMO_ASSIGNMENT,null,null);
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
            db.delete(TABLE_PROMO_ASSIGNMENT,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    values.put(ASH_ID, object.get("ash_ID") == null || object.get("ash_ID").isJsonNull() ? "" : object.get("ash_ID").getAsString());
                    values.put(ASD_ASH_ID, object.get("asd_ash_ID") == null || object.get("asd_ash_ID").isJsonNull() ? "" : object.get("asd_ash_ID").getAsString());
                    values.put(ASH_NAME, object.get("ash_Name") == null || object.get("ash_Name").isJsonNull() ? "" : object.get("ash_Name").getAsString());
                    values.put(ASH_ARABIC_NAME, object.get("ash_ArabicName") == null || object.get("ash_ArabicName").isJsonNull() ? "" : object.get("ash_ArabicName").getAsString());
                    values.put(ASD_LISTINGORDER, object.get("asd_ListingOrder") == null || object.get("asd_ListingOrder").isJsonNull() ? "" : object.get("asd_ListingOrder").getAsString());
                    values.put(ASH_NUMBER, object.get("ash_Number") == null || object.get("ash_Number").isJsonNull() ? "" : object.get("ash_Number").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                    int updatedCount = db.update(TABLE_PROMO_ASSIGNMENT, values, "ash_ID = " + object.get("ash_ID") + " and asd_ash_ID = " + object.get("asd_ash_ID") + "", null);
                    if(updatedCount <= 0){
                        db.insert(TABLE_PROMO_ASSIGNMENT, null, values);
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
    public static void insertDataCusProfile(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_PROMO_ASSIGNMENT,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();
                    values.put(ASH_ID, object.get("AshID") == null || object.get("AshID").isJsonNull() ? "" : object.get("AshID").getAsString());
                    values.put(ASD_ASH_ID, object.get("Asd_ash_ID") == null || object.get("Asd_ash_ID").isJsonNull() ? "" : object.get("Asd_ash_ID").getAsString());
                    values.put(ASH_NAME, object.get("AshName") == null || object.get("AshName").isJsonNull() ? "" : object.get("AshName").getAsString());
                    values.put(ASH_ARABIC_NAME, object.get("AshArabicName") == null || object.get("AshArabicName").isJsonNull() ? "" : object.get("AshArabicName").getAsString());
                    values.put(ASD_LISTINGORDER, object.get("AsdListingOrder") == null || object.get("AsdListingOrder").isJsonNull() ? "" : object.get("AsdListingOrder").getAsString());
                    values.put(ASH_NUMBER, object.get("AshNumber") == null || object.get("AshNumber").isJsonNull() ? "" : object.get("AshNumber").getAsString());
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                    int updatedCount = db.update(TABLE_PROMO_ASSIGNMENT, values, "ash_ID = " + object.get("AshID") + " and asd_ash_ID = " + object.get("Asd_ash_ID") + "", null);
                    if(updatedCount <= 0){
                        db.insert(TABLE_PROMO_ASSIGNMENT, null, values);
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



    public static void insertAllPromoAssignmentItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int itemId = IsPromoAssignmentItemExits(strings[0],strings[1], db);
                if (itemId == 0) {
                    values.put(ASH_ID, strings[0]);
                    values.put(ASD_ASH_ID, strings[1]);
                    values.put(ASH_NAME, strings[2]);
                    values.put(ASH_ARABIC_NAME, strings[3]);
                    values.put(ASD_LISTINGORDER, strings[4]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else {
                    values.put(ASH_NAME, strings[2]);
                    values.put(ASH_ARABIC_NAME, strings[3]);
                    values.put(ASD_LISTINGORDER, strings[4]);
                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }

                if (itemId == 0) {
                    db.insert(TABLE_PROMO_ASSIGNMENT, null, values);
                }else{
                    db.update(TABLE_PROMO_ASSIGNMENT,values,ASH_ID + " = ? AND "+ ASD_ASH_ID + " = ?"
                            ,new String[]{strings[0],strings[1]});
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String getDesc(String GrpID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT DISTINCT ash_Name  FROM " + TABLE_PROMO_ASSIGNMENT + " WHERE " + ASH_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{GrpID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("ash_Name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getNumber(String GrpID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT DISTINCT ash_Number  FROM " + TABLE_PROMO_ASSIGNMENT + " WHERE " + ASH_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{GrpID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("ash_Number"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }
    public static String getDescArabic(String GrpID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT DISTINCT ash_Arabic_Name  FROM " + TABLE_PROMO_ASSIGNMENT + " WHERE " + ASH_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{GrpID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex("ash_Arabic_Name"));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }

    public static int IsPromoAssignmentItemExits(String Qlf_ID,String itmID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT + " WHERE " + ASH_ID + " = ?" +
                " AND " + ASD_ASH_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qlf_ID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ASD_ASH_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static ArrayList<PromoAssignmentDataModel> GetAllAssignmentItem(String cusID) {

        ArrayList<PromoAssignmentDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT +  " WHERE " + ASH_ID + " = ? " + "   order by asd_ash_ID asc";
        String selectQuery = "Select ash_Name,ash_Arabic_Name,prd_code,ash_ID,asd_ash_ID,prd_name,prd_NameArabic,ifnull(cat_name,'') as cat_name,ifnull(cat_NameArabic,'') as cat_NameArabic,ifnull(sct_name,'') as sct_name,ifnull(sct_NameArabic,'') as sct_NameArabic" +
            ",ifnull(brand_name,'') as brand_name,ifnull(brd_NameArabic,'') as brd_NameArabic,ifnull(asd_ListingOrder,'0') as asd_ListingOrder " +
            " from tb_Promo_Assignment pa inner join tb_Route_Items rt on rt.prd_id=pa.asd_ash_ID left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where pa.ash_id="+cusID+" order by CAST(ifnull(asd_ListingOrder,0) as INT) ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoAssignmentDataModel data = new PromoAssignmentDataModel();
                data.setAsh_ID(cursor.getString(cursor.getColumnIndex("ash_ID")));
                data.setAsh_Name(cursor.getString(cursor.getColumnIndex("ash_Name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setAsd_ash_ID(cursor.getString(cursor.getColumnIndex("asd_ash_ID")));
                data.setAsd_listingorder(cursor.getString(cursor.getColumnIndex("asd_ListingOrder")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setAsh_Name_Arabic(cursor.getString(cursor.getColumnIndex("ash_Arabic_Name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCategoryNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubcategoryNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setBrandNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PromoAssignmentDataModel> GetAllAssignmentItemAll(String cusID,String ashId) {

        ArrayList<PromoAssignmentDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT +  " WHERE " + ASH_ID + " = ? " + "   order by asd_ash_ID asc";
        String selectQuery = "Select DISTINCT ash_Name,ash_Arabic_Name,prd_code,ash_ID,asd_ash_ID,prd_name,prd_NameArabic,ifnull(cat_name,'') as cat_name,ifnull(cat_NameArabic,'') as cat_NameArabic,ifnull(sct_name,'') as sct_name,ifnull(sct_NameArabic,'') as sct_NameArabic,ifnull(asd_ListingOrder,'0') as asd_ListingOrder" +
                ",ifnull(brand_name,'') as brand_name,ifnull(brd_NameArabic,'') as brd_NameArabic " +
                " from tb_Promo_Assignment pa inner join tb_Route_Items rt on rt.prd_id=pa.asd_ash_ID " +
                "inner join tb_cus_map_detail cd ON  cd.prd_id = rt.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where  pa.ash_id="+ashId+" and d.customer_id ="+cusID+"  order by CAST(ifnull(asd_ListingOrder,0) as INT)  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoAssignmentDataModel data = new PromoAssignmentDataModel();
                data.setAsh_ID(cursor.getString(cursor.getColumnIndex("ash_ID")));
                data.setAsh_Name(cursor.getString(cursor.getColumnIndex("ash_Name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setAsd_ash_ID(cursor.getString(cursor.getColumnIndex("asd_ash_ID")));
                data.setAsd_listingorder(cursor.getString(cursor.getColumnIndex("asd_ListingOrder")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setAsh_Name_Arabic(cursor.getString(cursor.getColumnIndex("ash_Arabic_Name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCategoryNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubcategoryNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setBrandNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<PromoAssignmentDataModel> GetAllAssignmentItemOrder(String cusID,String ashId) {

        ArrayList<PromoAssignmentDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT +  " WHERE " + ASH_ID + " = ? " + "   order by asd_ash_ID asc";
        String selectQuery = "Select DISTINCT ash_Name,ash_Arabic_Name,prd_code,ash_ID,asd_ash_ID,prd_name,prd_NameArabic,ifnull(cat_name,'') as cat_name,ifnull(cat_NameArabic,'') as cat_NameArabic,ifnull(sct_name,'') as sct_name,ifnull(sct_NameArabic,'') as sct_NameArabic,ifnull(asd_ListingOrder,'0') as asd_ListingOrder" +
                ",ifnull(brand_name,'') as brand_name,ifnull(brd_NameArabic,'') as brd_NameArabic " +
                " from tb_Promo_Assignment pa inner join tb_Route_Items rt on rt.prd_id=pa.asd_ash_ID " +
                "inner join tb_cus_map_detail cd ON  cd.prd_id = rt.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where rt.EnableOrderHold='N' and pa.ash_id="+ashId+" and d.customer_id ="+cusID+"  order by CAST(ifnull(asd_ListingOrder,0) as INT)  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoAssignmentDataModel data = new PromoAssignmentDataModel();
                data.setAsh_ID(cursor.getString(cursor.getColumnIndex("ash_ID")));
                data.setAsh_Name(cursor.getString(cursor.getColumnIndex("ash_Name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setAsd_ash_ID(cursor.getString(cursor.getColumnIndex("asd_ash_ID")));
                data.setAsd_listingorder(cursor.getString(cursor.getColumnIndex("asd_ListingOrder")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setAsh_Name_Arabic(cursor.getString(cursor.getColumnIndex("ash_Arabic_Name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCategoryNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubcategoryNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setBrandNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<PromoAssignmentDataModel> GetAllAssignmentItemSales(String cusID,String ashId) {

        ArrayList<PromoAssignmentDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT +  " WHERE " + ASH_ID + " = ? " + "   order by asd_ash_ID asc";
        String selectQuery = "Select DISTINCT ash_Name,ash_Arabic_Name,prd_code,ash_ID,asd_ash_ID,prd_name,prd_NameArabic,ifnull(cat_name,'') as cat_name,ifnull(cat_NameArabic,'') as cat_NameArabic,ifnull(sct_name,'') as sct_name,ifnull(sct_NameArabic,'') as sct_NameArabic" +
                ",ifnull(brand_name,'') as brand_name,ifnull(brd_NameArabic,'') as brd_NameArabic,ifnull(asd_ListingOrder,'0') as asd_ListingOrder " +
                " from tb_Promo_Assignment pa inner join tb_Route_Items rt on rt.prd_id=pa.asd_ash_ID " +
                "inner join tb_cus_map_detail cd ON  cd.prd_id = rt.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where rt.EnableSalesHold='N' and pa.ash_id="+ashId+" and d.customer_id ="+cusID+" order by CAST(ifnull(asd_ListingOrder,0) as INT)";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoAssignmentDataModel data = new PromoAssignmentDataModel();
                data.setAsh_ID(cursor.getString(cursor.getColumnIndex("ash_ID")));
                data.setAsh_Name(cursor.getString(cursor.getColumnIndex("ash_Name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setAsd_ash_ID(cursor.getString(cursor.getColumnIndex("asd_ash_ID")));
                data.setAsd_listingorder(cursor.getString(cursor.getColumnIndex("asd_ListingOrder")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setAsh_Name_Arabic(cursor.getString(cursor.getColumnIndex("ash_Arabic_Name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCategoryNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubcategoryNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setBrandNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PromoAssignmentDataModel> GetAllAssignmentItemDelivery(String cusID,String ashId) {

        ArrayList<PromoAssignmentDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_ASSIGNMENT +  " WHERE " + ASH_ID + " = ? " + "   order by asd_ash_ID asc";
        String selectQuery = "Select DISTINCT ash_Name,ash_Arabic_Name,prd_code,ash_ID,asd_ash_ID,prd_name,prd_NameArabic,ifnull(cat_name,'') as cat_name,ifnull(cat_NameArabic,'') as cat_NameArabic,ifnull(sct_name,'') as sct_name,ifnull(sct_NameArabic,'') as sct_NameArabic" +
                ",ifnull(brand_name,'') as brand_name,ifnull(brd_NameArabic,'') as brd_NameArabic,ifnull(asd_ListingOrder,'0') as asd_ListingOrder " +
                " from tb_Promo_Assignment pa inner join tb_Route_Items rt on rt.prd_id=pa.asd_ash_ID " +

                "inner join tb_Customer d  " +
                "left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where rt.EnableSalesHold='N' and pa.ash_id="+ashId+" and d.customer_id ="+cusID+" order by CAST(ifnull(asd_ListingOrder,0) as INT)";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoAssignmentDataModel data = new PromoAssignmentDataModel();
                data.setAsh_ID(cursor.getString(cursor.getColumnIndex("ash_ID")));
                data.setAsh_Name(cursor.getString(cursor.getColumnIndex("ash_Name")));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setAsd_ash_ID(cursor.getString(cursor.getColumnIndex("asd_ash_ID")));
                data.setAsd_listingorder(cursor.getString(cursor.getColumnIndex("asd_ListingOrder")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
                data.setAsh_Name_Arabic(cursor.getString(cursor.getColumnIndex("ash_Arabic_Name")));
                data.setItemNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCategoryNameArabic(cursor.getString(cursor.getColumnIndex("cat_NameArabic")));
                data.setSubcategoryNameArabic(cursor.getString(cursor.getColumnIndex("sct_NameArabic")));
                data.setBrandNameArabic(cursor.getString(cursor.getColumnIndex("brd_NameArabic")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



/*
    public static ArrayList<FocDataModel> getAllItems(String CustID) {
        ArrayList<FocDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_FOC +  " WHERE  " + CUSTOMER_CODE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{CustID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                FocDataModel data = new FocDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getFinalQty(String itmID,String CustID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT  QUANTITY  FROM " + TABLE_FOC +  " WHERE  " + ITM_ID + " = ?" +" AND " + CUSTOMER_CODE + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,CustID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(0);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static void updateStockQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
/*

    public static ArrayList<SpinnerDataModel> getDeliveryNumber(String cusID, String itmID) {
        ArrayList<SpinnerDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + CUS_ID + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getSingleDeliveryNumber(String dlnId, String itmID) {
        String dlnName = "";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +
                " AND " + DLD_ITM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dlnId,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NUMBER));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }

    public static String getFinalQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_CASE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getFinalPieceQty(String dln_id,String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" +" AND " + DLD_ITM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(DLD_FINAL_PIECE_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getOrderID(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(ORD_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static String getModeType(String dln_id, String itmId) {
        String ord_id = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_DELIVERY_NUMBER + " = ?" + " AND " + DLD_ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dln_id,itmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ord_id = cursor.getString(cursor.getColumnIndex(MODE));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return ord_id;
    }

    public static void updateQty(String caseqty,String pieceqty,String itmId,String dlnId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DLD_FINAL_CASE_QTY, caseqty);
        contentValues.put(DLD_FINAL_PIECE_QTY, pieceqty);
        //db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_ID + " = ?",
        //        new String[]{itmId,dlnId});
        db.update(TABLE_RETURN_ITEMS, contentValues,DLD_ITM_ID + " = ?" + " AND " + DLN_DELIVERY_NUMBER + " = ?",
                new String[]{itmId,dlnId});
        db.close();

    }

     */

}
