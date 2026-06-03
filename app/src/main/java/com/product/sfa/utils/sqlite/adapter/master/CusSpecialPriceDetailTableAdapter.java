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
import com.product.sfa.KPIs.SpecialPricing.KPISpecialPricingDataModel;
import com.product.sfa.KPIs.SpecialPricing.SpecialPricingDetail.KPISpPricingDetailDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class CusSpecialPriceDetailTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_DETAIL = "tb_cus_special_price_detail";

    //Columns
    private static final String ID = "id";
    private static final String CRP_PRH_ID = "crp_prh_id";
    private static final String PRD_ID = "prd_id";
    private static final String PLD_UOM_ID = "pld_uom_id";
    private static final String PLD_PRICE = "pld_price";
    private static final String PLD_RETURNPRICE = "pld_returnprice";
    private static final String STARTDATE = "StartDate";
    private static final String ENDDATE = "EndDate";

    public static void deleteCustomerItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_DETAIL, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    //Create table query
    private static final String CREATE_CUS_MAP_DETAIL= "CREATE TABLE " + TABLE_CUS_MAP_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CRP_PRH_ID + " TEXT,"
            + PRD_ID + " TEXT,"
            + PLD_UOM_ID + " TEXT,"
            + PLD_PRICE + " TEXT,"
            + PLD_RETURNPRICE + " TEXT,"
            + STARTDATE + " TEXT,"
            + ENDDATE + " TEXT"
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
        db.execSQL(CREATE_CUS_MAP_DETAIL);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUS_MAP_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUS_MAP_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUS_MAP_DETAIL);
    }

    public static void deleteCusMapHeader(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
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
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CRP_PRH_ID, object.get("crp_prh_ID") == null || object.get("crp_prh_ID").isJsonNull() ? "" : object.get("crp_prh_ID").getAsString());
                    values.put(PRD_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());
                    values.put(PLD_UOM_ID, object.get("pld_uom_ID") == null || object.get("pld_uom_ID").isJsonNull() ? "" : object.get("pld_uom_ID").getAsString());
                    values.put(PLD_PRICE, object.get("pld_Price") == null || object.get("pld_Price").isJsonNull() ? "" : object.get("pld_Price").getAsString());
                    values.put(PLD_RETURNPRICE, object.get("pld_ReturnPrice") == null || object.get("pld_ReturnPrice").isJsonNull() ? "" : object.get("pld_ReturnPrice").getAsString());
                    values.put(STARTDATE, object.get("StartDate") == null || object.get("StartDate").isJsonNull() ? "" : object.get("StartDate").getAsString());
                    values.put(ENDDATE, object.get("EndDate") == null || object.get("EndDate").isJsonNull() ? "" : object.get("EndDate").getAsString());

                    db.insert(TABLE_CUS_MAP_DETAIL, null, values);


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
            // Remove this if you only want to delete specific records
            // db.delete(TABLE_CUS_MAP_DETAIL, null, null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    String crpPrhId = object.get("crp_prh_ID") == null || object.get("crp_prh_ID").isJsonNull() ? "" : object.get("crp_prh_ID").getAsString();

                    // If ID is valid, check for existence and delete if found
                    if (!crpPrhId.isEmpty()) {
                        Cursor cursor = db.query(
                                TABLE_CUS_MAP_DETAIL,
                                new String[]{CRP_PRH_ID},
                                CRP_PRH_ID + " = ?",
                                new String[]{crpPrhId},
                                null, null, null
                        );

                        if (cursor != null && cursor.moveToFirst()) {
                            db.delete(TABLE_CUS_MAP_DETAIL, CRP_PRH_ID + " = ?", new String[]{crpPrhId});
                        }

                        if (cursor != null) {
                            cursor.close();
                        }
                    }

                    values.put(CRP_PRH_ID, crpPrhId);
                    values.put(PRD_ID, object.get("prd_ID") == null || object.get("prd_ID").isJsonNull() ? "" : object.get("prd_ID").getAsString());
                    values.put(PLD_UOM_ID, object.get("pld_uom_ID") == null || object.get("pld_uom_ID").isJsonNull() ? "" : object.get("pld_uom_ID").getAsString());
                    values.put(PLD_PRICE, object.get("pld_Price") == null || object.get("pld_Price").isJsonNull() ? "" : object.get("pld_Price").getAsString());
                    values.put(PLD_RETURNPRICE, object.get("pld_ReturnPrice") == null || object.get("pld_ReturnPrice").isJsonNull() ? "" : object.get("pld_ReturnPrice").getAsString());
                    values.put(STARTDATE, object.get("StartDate") == null || object.get("StartDate").isJsonNull() ? "" : object.get("StartDate").getAsString());
                    values.put(ENDDATE, object.get("EndDate") == null || object.get("EndDate").isJsonNull() ? "" : object.get("EndDate").getAsString());

                    db.insert(TABLE_CUS_MAP_DETAIL, null, values);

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

    public static void insertAllCusMapDetail(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUS_MAP_DETAIL,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(PRD_ID, strings[1]);
                values.put(CRP_PRH_ID, strings[0]);
                values.put(PLD_UOM_ID, strings[2]);
                values.put(PLD_PRICE, strings[3]);
                values.put(PLD_RETURNPRICE, strings[4]);
                db.insert(TABLE_CUS_MAP_DETAIL, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<KPISpPricingDetailDataModel> GetSpecialPricingItems(String prhId) {

        ArrayList<KPISpPricingDetailDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT ifnull(stk.itm_id,0) as stkdata,RT.sort_id,IM.rop_prd_id as prd_id, " +
                "                RT.prd_code,RT.prd_name,RT.prd_NameArabic,RT.prd_cat_id,RT.prd_sct_id, " +
                "                IM.pru_uom_id,B.uom_name,IM.pru_IsDefault,IM.pld_price as pld_price,IM.pru_price as pru_price,IM.pld_return_price as pld_return_price " +
                "                ,IM.pru_return_price as pru_return_price,IM.pru_upc, " +
                "               IM.StartDate,IM.EndDate   from( " +
                "                select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,ci.pld_price,A.pru_return_price,ci.pld_returnprice as pld_return_price,ci.StartDate,ci.EndDate from( " +
                "                select rop_prd_id,pru_uom_id,'HC' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM   UNION " +
                "                select rop_prd_id,pru_uom_id,'POS' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM UNION " +
                "                select rop_prd_id,pru_uom_id,'OP' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  UNION " +
                "                select rop_prd_id,pru_uom_id,'CR' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM  ) A " +
                "                  left outer join (tb_cus_secial_price_header h " +
                " inner join tb_cus_special_price_detail ci on ci.crp_prh_id=h.prh_id " +
                "            and prh_id="+prhId+" )B ON " +
                "                B.prd_id=A.rop_prd_id and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype " +
                "                  " +
                "                )IM " +
                "                inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                "                inner join  tb_Route_Items RT  ON  RT.prd_id = IM.rop_prd_id " +
                "                left join tb_Stock stk on stk.itm_id = IM.rop_prd_id\n" +
                "                 where   ifnull(IM.pld_price,0)<>0 " +
                "               order by CAST(RT.sort_id as INT)";//Prt_value='FG' AND

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{});
//        int key=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                KPISpPricingDetailDataModel data = new KPISpPricingDetailDataModel();
//            data.setKeyID(String.valueOf(key));
                data.setItemCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setHUOM(cursor.getString(cursor.getColumnIndex("uom_name")));
                data.setHstdPrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setHSpclPrice(cursor.getString(cursor.getColumnIndex("pld_price")));
                data.setHRetPrice(cursor.getString(cursor.getColumnIndex("pld_return_price")));

//                data.setPrm_arabic_name(cursor.getString(cursor.getColumnIndex(PRM_ARABIC_NAME)));
//            key=key+1;
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
