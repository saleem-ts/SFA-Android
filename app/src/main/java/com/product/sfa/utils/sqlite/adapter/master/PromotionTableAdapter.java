package com.product.sfa.utils.sqlite.adapter.master;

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
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class PromotionTableAdapter {

    private static final String TAG = "DBPromotionAdapters";

    //Table Name
    private static final String TABLE_PROMOTION = "tb_Promotion";

    //Columns
    private static final String ID = "id";
    private static final String TYPE = "type";
    private static final String PRM_ID = "prd_id";
    private static final String RCP_ROT_ID = "rcp_rot_ID";
    private static final String RCP_CUS_ID = "rcp_cus_ID";
    private static final String PRM_NUMBER = "prm_Number";
    private static final String PRM_NAME = "prm_Name";
    private static final String PRM_QLH_ID = "prm_qlh_ID";
    private static final String PRM_ASH_ID = "prm_ash_ID";
    private static final String PRM_PRT_ID = "prm_prt_ID";
    private static final String PRM_REPEATRANGE = "prm_RepeatRange";
    private static final String STARTDATE = "StartDate";
    private static final String ENDDATE = "EndDate";
    private static final String PRT_VALUE = "prt_value";
    private static final String PRM_ARABIC_NAME = "prm_Arabic_Name";
    private static final String PRM_ITEM_TYPE = "prm_ItemType";
    private static final String PRM_ELIGIBLITY = "prm_Eligibility";
    private static final String PRM_APPLICABLE_ON = "prm_ApplicableOn";
    private static final String PRM_RESTRICTED = "prm_Restricted";

    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";


    //Create table query
    private static final String CREATE_PROMOTION_TABLE = "CREATE TABLE " + TABLE_PROMOTION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TYPE + " INTEGER,"
            + PRM_ID + " TEXT,"
            + RCP_ROT_ID + " TEXT,"
            + RCP_CUS_ID + " TEXT,"
            + PRM_NUMBER + " TEXT,"
            + PRM_NAME + " TEXT,"
            + PRM_QLH_ID + " TEXT,"
            + PRM_ASH_ID + " TEXT,"
            + PRM_PRT_ID + " TEXT,"
            + PRM_REPEATRANGE + " TEXT,"
            + STARTDATE + " TEXT,"
            + ENDDATE + " TEXT,"
            + PRT_VALUE + " TEXT,"
            + PRM_ARABIC_NAME + " TEXT,"
            + PRM_ITEM_TYPE + " TEXT,"
            + PRM_ELIGIBLITY + " TEXT,"
            + PRM_APPLICABLE_ON + " TEXT,"
            + PRM_RESTRICTED + " TEXT,"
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
        db.execSQL(CREATE_PROMOTION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROMOTION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PROMOTION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PROMOTION);
    }
    public static void deletePromotionData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PROMOTION,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int deletePromotionDataById(String customerId) {

        final SQLiteDatabase db = open();
        int rows = 0;
        db.beginTransaction();
        try {
            rows = db.delete(TABLE_PROMOTION, RCP_CUS_ID + " = ?", new String[]{customerId});
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "deleteCusMapHeader exception : " + e.getMessage());

        } finally {
            db.endTransaction();
            db.close();
        }
        return rows;
    }

    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_PROMOTION,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(PRM_ID, object.get("prm_ID") == null || object.get("prm_ID").isJsonNull() ? "" : object.get("prm_ID").getAsString());
                    values.put(RCP_ROT_ID, object.get("rcp_rot_ID") == null || object.get("rcp_rot_ID").isJsonNull() ? "" : object.get("rcp_rot_ID").getAsString());
                    values.put(RCP_CUS_ID, object.get("rcp_cus_ID") == null || object.get("rcp_cus_ID").isJsonNull() ? "" : object.get("rcp_cus_ID").getAsString());
                    values.put(PRM_NUMBER, object.get("prm_Number") == null || object.get("prm_Number").isJsonNull() ? "" : object.get("prm_Number").getAsString());
                    values.put(PRM_NAME, object.get("prm_Name") == null || object.get("prm_Name").isJsonNull() ? "" : object.get("prm_Name").getAsString());
                    values.put(PRM_QLH_ID, object.get("prm_qlh_ID") == null || object.get("prm_qlh_ID").isJsonNull() ? "" : object.get("prm_qlh_ID").getAsString());
                    values.put(PRM_ASH_ID, object.get("prm_ash_ID") == null || object.get("prm_ash_ID").isJsonNull() ? "" : object.get("prm_ash_ID").getAsString());
                    values.put(PRM_PRT_ID, object.get("prm_prt_ID") == null || object.get("prm_prt_ID").isJsonNull() ? "" : object.get("prm_prt_ID").getAsString());
                    values.put(PRM_REPEATRANGE, object.get("prm_RepeatRange") == null || object.get("prm_RepeatRange").isJsonNull() ? "" : object.get("prm_RepeatRange").getAsString());
                    values.put(STARTDATE, object.get("rcp_FromDate") == null || object.get("rcp_FromDate").isJsonNull() ? "" : object.get("rcp_FromDate").getAsString());
                    values.put(ENDDATE, object.get("rcp_EndDate") == null || object.get("rcp_EndDate").isJsonNull() ? "" : object.get("rcp_EndDate").getAsString());
                    values.put(PRT_VALUE, object.get("prt_Value") == null || object.get("prt_Value").isJsonNull() ? "" : object.get("prt_Value").getAsString());
                    values.put(PRM_ARABIC_NAME, object.get("prm_ArabicName") == null || object.get("prm_ArabicName").isJsonNull() ? "" : object.get("prm_ArabicName").getAsString());
                    values.put(PRM_ITEM_TYPE, object.get("prm_ItemType") == null || object.get("prm_ItemType").isJsonNull() ? "" : object.get("prm_ItemType").getAsString());
                    values.put(PRM_ELIGIBLITY, object.get("prm_Eligibility") == null || object.get("prm_Eligibility").isJsonNull() ? "" : object.get("prm_Eligibility").getAsString());
                    values.put(PRM_APPLICABLE_ON, object.get("prm_ApplicableOn") == null || object.get("prm_ApplicableOn").isJsonNull() ? "" : object.get("prm_ApplicableOn").getAsString());
                    values.put(PRM_RESTRICTED, object.get("prm_Restricted") == null || object.get("prm_Restricted").isJsonNull() ? "" : object.get("prm_Restricted").getAsString());


                    if(object.get("prt_Value") != null && !(object.get("prt_Value").isJsonNull())) {
                        if (object.get("prt_Value").getAsString().toString().equals("FG")) {
                            values.put(TYPE, 1);
                        } else if (object.get("prt_Value").getAsString().toString().equals("PLI-Q")) {
                            values.put(TYPE, 2);
                        } else if (object.get("prt_Value").getAsString().toString().equals("PLI")) {
                            values.put(TYPE, 3);
                        } else if (object.get("prt_Value").getAsString().toString().equals("ALI-Q")) {
                            values.put(TYPE, 4);
                        } else if (object.get("prt_Value").getAsString().toString().equals("ALI")) {
                            values.put(TYPE, 5);
                        } else if (object.get("prt_Value").getAsString().toString().equals("POI")) {
                            values.put(TYPE, 6);
                        } else if (object.get("prt_Value").getAsString().toString().equals("AOI")) {
                            values.put(TYPE, 7);
                        }
                    }
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());


                    db.insert(TABLE_PROMOTION, null, values);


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
            // Remove this to prevent deleting all promotions
            // db.delete(TABLE_PROMOTION, null, null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    String prmId = object.get("prm_ID") == null || object.get("prm_ID").isJsonNull() ? "" : object.get("prm_ID").getAsString();

                    if (!prmId.isEmpty()) {
                        // Check if prm_ID exists
                        Cursor cursor = db.query(
                                TABLE_PROMOTION,
                                new String[]{PRM_ID},
                                PRM_ID + " = ?",
                                new String[]{prmId},
                                null, null, null
                        );

                        if (cursor != null && cursor.moveToFirst()) {
                            // Delete existing record with same prm_ID
                            db.delete(TABLE_PROMOTION, PRM_ID + " = ?", new String[]{prmId});
                        }

                        if (cursor != null) {
                            cursor.close();
                        }
                    }

                    values.put(PRM_ID, prmId);
                    values.put(RCP_ROT_ID, object.get("rcp_Rot_ID") == null || object.get("rcp_Rot_ID").isJsonNull() ? "" : object.get("rcp_Rot_ID").getAsString());
                    values.put(RCP_CUS_ID, object.get("rcp_Cus_ID") == null || object.get("rcp_Cus_ID").isJsonNull() ? "" : object.get("rcp_Cus_ID").getAsString());
                    values.put(PRM_NUMBER, object.get("prm_Number") == null || object.get("prm_Number").isJsonNull() ? "" : object.get("prm_Number").getAsString());
                    values.put(PRM_NAME, object.get("prm_Name") == null || object.get("prm_Name").isJsonNull() ? "" : object.get("prm_Name").getAsString());
                    values.put(PRM_QLH_ID, object.get("prm_qlh_ID") == null || object.get("prm_qlh_ID").isJsonNull() ? "" : object.get("prm_qlh_ID").getAsString());
                    values.put(PRM_ASH_ID, object.get("prm_ash_ID") == null || object.get("prm_ash_ID").isJsonNull() ? "" : object.get("prm_ash_ID").getAsString());
                    values.put(PRM_PRT_ID, object.get("prm_prt_ID") == null || object.get("prm_prt_ID").isJsonNull() ? "" : object.get("prm_prt_ID").getAsString());
                    values.put(PRM_REPEATRANGE, object.get("prm_RepeatRange") == null || object.get("prm_RepeatRange").isJsonNull() ? "" : object.get("prm_RepeatRange").getAsString());
                    values.put(STARTDATE, object.get("rcp_FromDate") == null || object.get("rcp_FromDate").isJsonNull() ? "" : object.get("rcp_FromDate").getAsString());
                    values.put(ENDDATE, object.get("rcp_EndDate") == null || object.get("rcp_EndDate").isJsonNull() ? "" : object.get("rcp_EndDate").getAsString());
                    values.put(PRT_VALUE, object.get("prt_Value") == null || object.get("prt_Value").isJsonNull() ? "" : object.get("prt_Value").getAsString());
                    values.put(PRM_ARABIC_NAME, object.get("prm_ArabicName") == null || object.get("prm_ArabicName").isJsonNull() ? "" : object.get("prm_ArabicName").getAsString());
                    values.put(PRM_ITEM_TYPE, object.get("prm_ItemType") == null || object.get("prm_ItemType").isJsonNull() ? "" : object.get("prm_ItemType").getAsString());
                    values.put(PRM_ELIGIBLITY, object.get("prm_Eligibility") == null || object.get("prm_Eligibility").isJsonNull() ? "" : object.get("prm_Eligibility").getAsString());
                    values.put(PRM_APPLICABLE_ON, object.get("prm_ApplicableOn") == null || object.get("prm_ApplicableOn").isJsonNull() ? "" : object.get("prm_ApplicableOn").getAsString());
                    values.put(PRM_RESTRICTED, object.get("prm_Restricted") == null || object.get("prm_Restricted").isJsonNull() ? "" : object.get("prm_Restricted").getAsString());


                    if(object.get("prt_Value") != null && !(object.get("prt_Value").isJsonNull())) {
                        if (object.get("prt_Value").getAsString().toString().equals("FG")) {
                            values.put(TYPE, 1);
                        } else if (object.get("prt_Value").getAsString().toString().equals("PLI-Q")) {
                            values.put(TYPE, 2);
                        } else if (object.get("prt_Value").getAsString().toString().equals("PLI")) {
                            values.put(TYPE, 3);
                        } else if (object.get("prt_Value").getAsString().toString().equals("ALI-Q")) {
                            values.put(TYPE, 4);
                        } else if (object.get("prt_Value").getAsString().toString().equals("ALI")) {
                            values.put(TYPE, 5);
                        } else if (object.get("prt_Value").getAsString().toString().equals("POI")) {
                            values.put(TYPE, 6);
                        } else if (object.get("prt_Value").getAsString().toString().equals("AOI")) {
                            values.put(TYPE, 7);
                        }
                    }

                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());

                    db.insert(TABLE_PROMOTION, null, values);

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
            db.close();
        }
    }



    public static void insertAllPromotions(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //int promoId = IsPromotionExits(strings[0],strings[2], db);
                //if (promoId == 0) {

                    values.put(PRM_ID, strings[0]);
                    values.put(RCP_ROT_ID, strings[1]);
                    values.put(RCP_CUS_ID, strings[2]);
                    values.put(PRM_NUMBER, strings[3]);
                    values.put(PRM_NAME, strings[4]);
                    values.put(PRM_QLH_ID, strings[5]);
                    values.put(PRM_ASH_ID, strings[6]);
                    values.put(PRM_PRT_ID, strings[7]);
                    if (strings[11].toString().equals("FG"))
                    {
                        values.put(TYPE, 1);
                    }
                    else if (strings[11].toString().equals("PLI-Q"))
                    {
                        values.put(TYPE, 2);
                    }
                    else if (strings[11].toString().equals("PLI"))
                    {
                        values.put(TYPE, 3);

                    }
                    else if (strings[11].toString().equals("ALI-Q"))
                    {
                        values.put(TYPE, 4);
                    }
                    else if (strings[11].toString().equals("ALI"))
                    {
                        values.put(TYPE, 5);

                    }
                    else if (strings[11].toString().equals("POI"))
                    {
                        values.put(TYPE, 6);
                    }
                    else if (strings[11].toString().equals("AOI"))
                    {
                        values.put(TYPE, 7);
                    }

                    values.put(PRM_REPEATRANGE, strings[8]);
                    values.put(STARTDATE, strings[9]);
                    values.put(ENDDATE, strings[10]);
                    values.put(PRT_VALUE, strings[11]);
                    values.put(PRM_ARABIC_NAME, strings[12]);
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
//                }
//                else {
//
//
//                    values.put(RCP_ROT_ID, strings[1]);
//                    values.put(RCP_CUS_ID, strings[2]);
//                    values.put(PRM_NUMBER, strings[3]);
//                    values.put(PRM_NAME, strings[4]);
//                    values.put(PRM_QLH_ID, strings[5]);
//                    values.put(PRM_ASH_ID, strings[6]);
//                    values.put(PRM_PRT_ID, strings[7]);
//                    if (strings[11].toString().equals("FG"))
//                    {
//                        values.put(TYPE, 1);
//                    }
//                    else if (strings[11].toString().equals("PLI-Q"))
//                    {
//                        values.put(TYPE, 2);
//                    }
//                    else if (strings[11].toString().equals("PLI"))
//                    {
//                        values.put(TYPE, 3);
//
//                    }
//                    else if (strings[11].toString().equals("ALI-Q"))
//                    {
//                        values.put(TYPE, 4);
//                    }
//                    else if (strings[11].toString().equals("ALI"))
//                    {
//                        values.put(TYPE, 5);
//
//                    }
//                    else if (strings[11].toString().equals("POI"))
//                    {
//                        values.put(TYPE, 6);
//                    }
//                    else if (strings[11].toString().equals("AOI"))
//                    {
//                        values.put(TYPE, 7);
//                    }
//
//                    values.put(PRM_REPEATRANGE, strings[8]);
//                    values.put(STARTDATE, strings[9]);
//                    values.put(ENDDATE, strings[10]);
//                    values.put(PRT_VALUE, strings[11]);
//                    values.put(PRM_ARABIC_NAME, strings[12]);
//                values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
//                values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
//                }
//
//                if (promoId == 0) {
                    db.insert(TABLE_PROMOTION, null, values);
//                }else{
//                    db.update(TABLE_PROMOTION,values,PRM_ID + " = ?"
//                            ,new String[]{strings[0]});
//                    db.update(TABLE_PROMOTION, values, "prd_id = "+promoId+" and rcp_cus_ID="+strings[2]+" ", null);
//                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String GetPrm_number(String PromoID) {

        String isExits = "0";


        String selectQuery = "SELECT prm_Number FROM " + TABLE_PROMOTION + " WHERE " + PRM_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{PromoID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = cursor.getString(cursor.getColumnIndex("prm_Number"));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }


    public static int IsPromotionExits(String PromoID,String CustID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_PROMOTION + " WHERE " + PRM_ID + " = ?" +
                " AND " + RCP_CUS_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{PromoID,CustID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PromoID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static int GetType(String PromoID) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_PROMOTION + " WHERE " + PRM_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{PromoID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(TYPE)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static String GetPrm_item_type(String PromoID) {

        String isExits = "Q";


        String selectQuery = "SELECT ifnull(prm_ItemType,'Q') as prm_ItemType FROM " + TABLE_PROMOTION + " WHERE " + PRM_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{PromoID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = cursor.getString(cursor.getColumnIndex("prm_ItemType"));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static ArrayList<PromotionListDataModel> GetAllPromotionsWithqualificationitemexist(String cusID,String prdid) {

        ArrayList<PromotionListDataModel> model = new ArrayList<>();
        String selectQuery = "select distinct * from tb_promotion p inner join tb_Promo_Qualification pq on pq.qlh_id=p.prm_qlh_id where p.rcp_cus_id="+cusID+"  and pq.qld_prd_id="+prdid+"  order by type asc";//Prt_value='FG' AND
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromotionListDataModel data = new PromotionListDataModel();
                data.setKeyID(String.valueOf(key));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setPrmNumber(cursor.getString(cursor.getColumnIndex(PRM_NUMBER)));
                data.setPrmDescription(cursor.getString(cursor.getColumnIndex(PRM_NAME)));
                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(STARTDATE)));
                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(ENDDATE)));
                data.setPromoQualID(cursor.getString(cursor.getColumnIndex(PRM_QLH_ID)));
                data.setPrm_prt_id(cursor.getString(cursor.getColumnIndex(PRM_PRT_ID)));
                data.setPromoAssignID(cursor.getString(cursor.getColumnIndex(PRM_ASH_ID)));
                data.setPrmRepeatRange(cursor.getString(cursor.getColumnIndex(PRM_REPEATRANGE)));
                data.setPrt_value(cursor.getString(cursor.getColumnIndex(PRT_VALUE)));
                data.setType(cursor.getInt(cursor.getColumnIndex(TYPE)));
                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
                data.setPrm_ItemType(cursor.getString(cursor.getColumnIndex(PRM_ITEM_TYPE)));
                data.setPrm_Eligibility(cursor.getString(cursor.getColumnIndex(PRM_ELIGIBLITY)));
                data.setPrm_ApplicableOn(cursor.getString(cursor.getColumnIndex(PRM_APPLICABLE_ON)));
                data.setPrm_isrestricted(cursor.getString(cursor.getColumnIndex(PRM_RESTRICTED)));

                key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<PromotionListDataModel> GetAllPromotions(String cusID) {

        ArrayList<PromotionListDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PROMOTION +  " WHERE  " + RCP_CUS_ID + " = ? " + "   order by type asc";//Prt_value='FG' AND

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});
        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromotionListDataModel data = new PromotionListDataModel();
                data.setKeyID(String.valueOf(key));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setPrmNumber(cursor.getString(cursor.getColumnIndex(PRM_NUMBER)));
                data.setPrmDescription(cursor.getString(cursor.getColumnIndex(PRM_NAME)));
                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(STARTDATE)));
                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(ENDDATE)));
                data.setPromoQualID(cursor.getString(cursor.getColumnIndex(PRM_QLH_ID)));
                data.setPrm_prt_id(cursor.getString(cursor.getColumnIndex(PRM_PRT_ID)));
                data.setPromoAssignID(cursor.getString(cursor.getColumnIndex(PRM_ASH_ID)));
                data.setPrmRepeatRange(cursor.getString(cursor.getColumnIndex(PRM_REPEATRANGE)));
                data.setPrt_value(cursor.getString(cursor.getColumnIndex(PRT_VALUE)));
                data.setType(cursor.getInt(cursor.getColumnIndex(TYPE)));
                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
                data.setPrm_ItemType(cursor.getString(cursor.getColumnIndex(PRM_ITEM_TYPE)));
                data.setPrm_Eligibility(cursor.getString(cursor.getColumnIndex(PRM_ELIGIBLITY)));
                data.setPrm_ApplicableOn(cursor.getString(cursor.getColumnIndex(PRM_APPLICABLE_ON)));
                data.setPrm_isrestricted(cursor.getString(cursor.getColumnIndex(PRM_RESTRICTED)));

                key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PromotionListDataModel> GetPromotionDetails(String prmID) {

        ArrayList<PromotionListDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PROMOTION +  " WHERE " + PRM_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID});
        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromotionListDataModel data = new PromotionListDataModel();
                data.setKeyID(String.valueOf(key));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setPrmNumber(cursor.getString(cursor.getColumnIndex(PRM_NUMBER)));
                data.setPrmDescription(cursor.getString(cursor.getColumnIndex(PRM_NAME)));
                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(STARTDATE)));
                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(ENDDATE)));
                data.setPromoQualID(cursor.getString(cursor.getColumnIndex(PRM_QLH_ID)));
                data.setPromoAssignID(cursor.getString(cursor.getColumnIndex(PRM_ASH_ID)));
                data.setPrmRepeatRange(cursor.getString(cursor.getColumnIndex(PRM_REPEATRANGE)));
                data.setPrt_value(cursor.getString(cursor.getColumnIndex(PRT_VALUE)));
                data.setType(cursor.getInt(cursor.getColumnIndex(TYPE)));
                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
                data.setPrm_ItemType(cursor.getString(cursor.getColumnIndex(PRM_ITEM_TYPE)));
                data.setPrm_Eligibility(cursor.getString(cursor.getColumnIndex(PRM_ELIGIBLITY)));
                data.setPrm_ApplicableOn(cursor.getString(cursor.getColumnIndex(PRM_APPLICABLE_ON)));
                data.setPrm_isrestricted(cursor.getString(cursor.getColumnIndex(PRM_RESTRICTED)));

                key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PromotionListDataModel> GetPromotionDetailsNew(String prmID) {

        ArrayList<PromotionListDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_PROMOTION +  " WHERE " + PRM_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID});
        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromotionListDataModel data = new PromotionListDataModel();
                data.setKeyID(String.valueOf(key));
                data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setPrmNumber(cursor.getString(cursor.getColumnIndex(PRM_NUMBER)));
                data.setPrmDescription(cursor.getString(cursor.getColumnIndex(PRM_NAME)));
                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(STARTDATE)));
                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(ENDDATE)));
                data.setPromoQualID(cursor.getString(cursor.getColumnIndex(PRM_QLH_ID)));
                data.setPromoAssignID(cursor.getString(cursor.getColumnIndex(PRM_ASH_ID)));
                data.setPrmRepeatRange(cursor.getString(cursor.getColumnIndex(PRM_REPEATRANGE)));
                data.setPrt_value(cursor.getString(cursor.getColumnIndex(PRT_VALUE)));
                data.setType(cursor.getInt(cursor.getColumnIndex(TYPE)));
                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
                data.setPrm_ItemType(cursor.getString(cursor.getColumnIndex(PRM_ITEM_TYPE)));
                data.setPrm_Eligibility(cursor.getString(cursor.getColumnIndex(PRM_ELIGIBLITY)));
                data.setPrm_ApplicableOn(cursor.getString(cursor.getColumnIndex(PRM_APPLICABLE_ON)));

                data.setPrm_isrestricted(cursor.getString(cursor.getColumnIndex(PRM_RESTRICTED)));
                key=key+1;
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
public static ArrayList<PromotionListDataModel> GetAllKPiPromotions() {

    ArrayList<PromotionListDataModel> model = new ArrayList<>();
    String selectQuery = "SELECT Distinct prm_Name,prm_Number,prm_prt_ID,prd_id,prm_qlh_ID,prm_ash_ID,prm_Arabic_Name From " + TABLE_PROMOTION +  "  order by type asc";//Prt_value='FG' AND

    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery,null);
    int key=0;
    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            PromotionListDataModel data = new PromotionListDataModel();
//            data.setKeyID(String.valueOf(key));
            data.setPrmId(cursor.getString(cursor.getColumnIndex(PRM_ID)));
            data.setPrmNumber(cursor.getString(cursor.getColumnIndex("prm_Number")));
            data.setPrmDescription(cursor.getString(cursor.getColumnIndex("prm_Name")));
//            data.setPrmStartDate(cursor.getString(cursor.getColumnIndex(STARTDATE)));
//            data.setPrmEndDate(cursor.getString(cursor.getColumnIndex(ENDDATE)));
            data.setPromoQualID(cursor.getString(cursor.getColumnIndex(PRM_QLH_ID)));
            data.setPrm_prt_id(cursor.getString(cursor.getColumnIndex("prm_prt_ID")));
            data.setPromoAssignID(cursor.getString(cursor.getColumnIndex(PRM_ASH_ID)));
//            data.setPrmRepeatRange(cursor.getString(cursor.getColumnIndex(PRM_REPEATRANGE)));
//            data.setPrt_value(cursor.getString(cursor.getColumnIndex(PRT_VALUE)));
//            data.setType(cursor.getInt(cursor.getColumnIndex(TYPE)));
            data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));

//            key=key+1;
            model.add(data);
            cursor.moveToNext();
        }
        cursor.close();
    }

    db.close();
    return model;
}

    public static ArrayList<PromotionListDataModel> GetAllKPiCustomerPromotion(String prm_prt_id) {

        ArrayList<PromotionListDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT Distinct rcp_cus_ID,StartDate,EndDate From " + TABLE_PROMOTION  +  " WHERE  " + PRM_PRT_ID + " = ? " + "  order by type asc";//Prt_value='FG' AND
//        String selectQuery ="SELECT Distinct a.rcp_cus_ID,a.StartDate, a.EndDate,c.customer_id,c.customer_name,c.customer_code,c.cus_NameArabic from tb_Promotion a \n" +
//                "INNER JOIN tb_Customer c on c.customer_id = a.rcp_cus_ID where a.prm_prt_ID="+prm_prt_id+"";

       String selectQuery ="SELECT Distinct a.rcp_cus_ID,a.StartDate, a.EndDate,c.customer_id,c.customer_name,c.customer_code,c.cus_NameArabic from tb_Promotion a \n" +
                "INNER JOIN tb_Customer c on c.customer_id = a.rcp_cus_ID where a.prm_Number=?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prm_prt_id});
        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromotionListDataModel data = new PromotionListDataModel();
//            data.setKeyID(String.valueOf(key));
                data.setCust_ID(cursor.getString(cursor.getColumnIndex("rcp_cus_ID")));
                data.setPrmStartDate(cursor.getString(cursor.getColumnIndex("StartDate")));
                data.setPrmEndDate(cursor.getString(cursor.getColumnIndex("EndDate")));
                data.setCust_name(cursor.getString(cursor.getColumnIndex("customer_name")));
                data.setCust_code(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCusNameArabic(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));

//            key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getPromotionCountByCustomerId(String customerId) {
        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = null;
        try {
            String query = "SELECT COUNT(*) AS promotion_count FROM " + TABLE_PROMOTION +
                    " WHERE " + RCP_CUS_ID + " = ?";
            cursor = db.rawQuery(query, new String[]{customerId});
            if (cursor.moveToFirst()) {
                count = cursor.getInt(cursor.getColumnIndexOrThrow("promotion_count"));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getPromotionCountByCustomerId exception : " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }
        return count;
    }


}
