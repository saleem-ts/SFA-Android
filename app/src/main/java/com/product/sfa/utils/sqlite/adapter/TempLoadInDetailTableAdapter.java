package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class TempLoadInDetailTableAdapter {

    private static final String TAG = "DBTempLoadDetailsAdapters";

    //Table Name
    private static final String TABLE_TEMP_LOAD_IN_DETAILS = "tb_Temp_Load_In_Details";

    //Columns
    private static final String ID = "id";
    private static final String LID_PRD_ID = "lid_prd_id";
    private static final String PRD_NAME = "prd_name";
    private static final String PRD_NAME_ARABIC = "prd_name_arabic";
    private static final String PRD_CODE = "prd_code";
    private static final String LID_ID = "lid_id";
    private static final String END_STOCK_HUOM = "end_stock_huom";
    private static final String LOD_END_STOCK_H_QTY = "lod_end_stock_h_qty";
    private static final String END_STOCK_L_UOM = "end_stock_luom";
    private static final String LOD_END_STOCK_L_QTY = "lod_end_stock_l_qty";
    private static final String FRESH_H_UOM = "fresh_huom";
    private static final String FRESH_HIGHER_QTY = "fresh_higher_qty";
    private static final String FRESH_L_UOM = "fresh_luom";
    private static final String FRESH_LOWER_QTY = "fresh_lower_qty";
    private static final String FINAL_H_UOM = "final_huom";
    private static final String FINAL_H_QTY = "final_h_qty";
    private static final String FINAL_L_UOM = "final_luom";
    private static final String FINAL_L_QTY = "final_l_qty";
    private static final String ADJ_H_UOM = "adj_h_uom";
    private static final String ADJ_L_UOM = "adj_l_uom";
    private static final String LID_ADJ_HIGHER_QTY = "lid_adj_higher_qty";
    private static final String LID_ADJ_LOWER_QTY = "lid_adj_lower_qty";
    private static final String LI_H_UOM = "li_huom";
    private static final String LI_H_QTY = "li_h_qty";
    private static final String LI_L_UOM = "li_luom";
    private static final String LI_L_QTY = "li_l_qty";
    private static final String CAT_ID = "cat_id";
    private static final String SUBCAT_ID = "subcat_id";
    private static final String INDEX = "indx";

    //Create table query
    private static final String CREATE_TEMP_LOADIN_DETAILS_TABLE = "CREATE TABLE " + TABLE_TEMP_LOAD_IN_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LID_PRD_ID + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_NAME_ARABIC + " TEXT,"
            + PRD_CODE + " TEXT,"
            + LID_ID + " TEXT,"
            + END_STOCK_HUOM + " TEXT,"
            + LOD_END_STOCK_H_QTY + " TEXT,"
            + END_STOCK_L_UOM + " TEXT,"
            + LOD_END_STOCK_L_QTY + " TEXT,"
            + FRESH_H_UOM + " TEXT,"
            + FRESH_HIGHER_QTY+ " TEXT,"
            + FRESH_L_UOM + " TEXT,"
            + FRESH_LOWER_QTY + " TEXT,"
            + FINAL_H_UOM + " TEXT,"
            + FINAL_H_QTY + " TEXT,"
            + FINAL_L_UOM + " TEXT,"
            + FINAL_L_QTY + " TEXT,"
            + ADJ_H_UOM + " TEXT,"
            + ADJ_L_UOM + " TEXT,"
            + LID_ADJ_HIGHER_QTY + " TEXT,"
            + LID_ADJ_LOWER_QTY + " TEXT,"
            + LI_H_UOM + " TEXT,"
            + LI_H_QTY + " TEXT,"
            + LI_L_UOM + " TEXT,"
            + LI_L_QTY + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUBCAT_ID + " TEXT,"
            + INDEX + " TEXT"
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
        db.execSQL(CREATE_TEMP_LOADIN_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_LOAD_IN_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_LOAD_IN_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_LOAD_IN_DETAILS);
    }
    public static  void deleteDetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_LOAD_IN_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertData(String json) {

        int counter = 0,i=0;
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

                    values.put(LID_PRD_ID, object.get("lid_prd_ID") == null || object.get("lid_prd_ID").isJsonNull() ? "" : object.get("lid_prd_ID").getAsString());
                    values.put(PRD_NAME, object.get("prd_Name") == null || object.get("prd_Name").isJsonNull() ? "" : object.get("prd_Name").getAsString());
                    values.put(PRD_NAME_ARABIC, object.get("prd_NameArabic") == null || object.get("prd_NameArabic").isJsonNull() ? "" : object.get("prd_NameArabic").getAsString());
                    values.put(PRD_CODE, object.get("prd_Code") == null || object.get("prd_Code").isJsonNull() ? "" : object.get("prd_Code").getAsString());
                    values.put(LID_ID, object.get("lid_ID") == null || object.get("lid_ID").isJsonNull() ? "" : object.get("lid_ID").getAsString());
                    values.put(END_STOCK_HUOM, object.get("EndStock_H_UOM") == null || object.get("EndStock_H_UOM").isJsonNull() ? "" : object.get("EndStock_H_UOM").getAsString());
                    values.put(LOD_END_STOCK_H_QTY, object.get("lod_EndStock_H_Qty") == null || object.get("lod_EndStock_H_Qty").isJsonNull() ? "" : object.get("lod_EndStock_H_Qty").getAsString());
                    values.put(END_STOCK_L_UOM, object.get("EndStock_L_UOM") == null || object.get("EndStock_L_UOM").isJsonNull() ? "" : object.get("EndStock_L_UOM").getAsString());
                    values.put(LOD_END_STOCK_L_QTY, object.get("lod_EndStock_L_Qty") == null || object.get("lod_EndStock_L_Qty").isJsonNull() ? "" : object.get("lod_EndStock_L_Qty").getAsString());
                    values.put(FRESH_H_UOM, object.get("Fresh_H_UOM") == null || object.get("Fresh_H_UOM").isJsonNull() ? "" : object.get("Fresh_H_UOM").getAsString());
                    values.put(FRESH_HIGHER_QTY, object.get("lid_HigherQty") == null || object.get("lid_HigherQty").isJsonNull() ? "" : object.get("lid_HigherQty").getAsString());
                    values.put(FRESH_L_UOM, object.get("Fresh_L_UOM") == null || object.get("Fresh_L_UOM").isJsonNull() ? "" : object.get("Fresh_L_UOM").getAsString());
                    values.put(FRESH_LOWER_QTY, object.get("lid_LowerQty") == null || object.get("lid_LowerQty").isJsonNull() ? "" : object.get("lid_LowerQty").getAsString());
                    values.put(FINAL_H_UOM, object.get("Final_H_UOM") == null || object.get("Final_H_UOM").isJsonNull() ? "" : object.get("Final_H_UOM").getAsString());
                    values.put(FINAL_H_QTY, object.get("Final_H_Qty") == null || object.get("Final_H_Qty").isJsonNull() ? "" : object.get("Final_H_Qty").getAsString());
                    values.put(FINAL_L_UOM, object.get("Final_L_UOM") == null || object.get("Final_L_UOM").isJsonNull() ? "" : object.get("Final_L_UOM").getAsString());
                    values.put(FINAL_L_QTY, object.get("Final_L_Qty") == null || object.get("Final_L_Qty").isJsonNull() ? "" : object.get("Final_L_Qty").getAsString());
                    values.put(ADJ_H_UOM, object.get("Adj_H_UOM") == null || object.get("Adj_H_UOM").isJsonNull() ? "" : object.get("Adj_H_UOM").getAsString());
                    values.put(ADJ_L_UOM, object.get("Adj_L_UOM") == null || object.get("Adj_L_UOM").isJsonNull() ? "" : object.get("Adj_L_UOM").getAsString());
                    values.put(LID_ADJ_HIGHER_QTY, object.get("lid_AdjHigherQty") == null || object.get("lid_AdjHigherQty").isJsonNull() ? "" : object.get("lid_AdjHigherQty").getAsString());
                    values.put(LID_ADJ_LOWER_QTY, object.get("lid_AdjLowerQty") == null || object.get("lid_AdjLowerQty").isJsonNull() ? "" : object.get("lid_AdjLowerQty").getAsString());
                    values.put(LI_H_UOM, object.get("LI_H_UOM") == null || object.get("LI_H_UOM").isJsonNull() ? "" : object.get("LI_H_UOM").getAsString());
                    values.put(LI_H_QTY, object.get("LI_H_Qty") == null || object.get("LI_H_Qty").isJsonNull() ? "" : object.get("LI_H_Qty").getAsString());
                    values.put(LI_L_UOM, object.get("LI_L_UOM") == null || object.get("LI_L_UOM").isJsonNull() ? "" : object.get("LI_L_UOM").getAsString());
                    values.put(LI_L_QTY, object.get("LI_L_Qty") == null || object.get("LI_L_Qty").isJsonNull() ? "" : object.get("LI_L_Qty").getAsString());
                    values.put(CAT_ID, object.get("prd_cat_ID") == null || object.get("prd_cat_ID").isJsonNull() ? "" : object.get("prd_cat_ID").getAsString());
                    values.put(SUBCAT_ID, object.get("prd_sct_ID") == null || object.get("prd_sct_ID").isJsonNull() ? "" : object.get("prd_sct_ID").getAsString());
                    values.put(INDEX, String.valueOf(i));
                    i++;

//                    int updatedCount = db.update(TABLE_TEMP_LOAD_IN_DETAILS, values, "lid_prd_id = " + object.get("lid_prd_ID")  + "", null);
//
//                    if(updatedCount <= 0){
                        db.insert(TABLE_TEMP_LOAD_IN_DETAILS, null, values);
//                    }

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

    public static ArrayList<LoadInDetailsArrayList> getAllBatchData() {

        ArrayList<LoadInDetailsArrayList> model = new ArrayList<>();
//        String selectQuery = "SELECT DISTINCT number,exp_date,base_uom,order_qty,pick_qty,new_batch_status,ReasonId,sales_man,eligible_qty FROM " + TB_ORDER_PICKING_BATCH_SERIAL_DETAIL + " WHERE " + ITM_ID + " = ?";
        String selectQuery = "SELECT \n" +
                "    i.lid_prd_id,prd_name,prd_name_arabic,prd_code,lid_id,\n" +
                "\tifnull(i.end_stock_huom,'0') as end_stock_huom, ifnull(uom_end_high.uom_name,'0') AS huomname_end,\n" +
                "    ifnull(i.end_stock_luom,'0') as end_stock_luom , ifnull(uom_end_low.uom_name,'0') AS luomname_end,\n" +
                "    i.lod_end_stock_h_qty, i.lod_end_stock_l_qty,\n" +
                "\tifnull(i.fresh_huom,'0') as fresh_huom, ifnull(uom_fresh_high.uom_name,'0') AS huomname_fresh,\n" +
                "    ifnull(i.fresh_luom,'0') as fresh_luom , ifnull(uom_fresh_low.uom_name,'0') AS luomname_fresh,\n" +
                "    i.fresh_higher_qty, i.fresh_lower_qty,\n" +
                "    ifnull(i.final_huom,'0') as final_huom, ifnull(uom_final_high.uom_name,'0') AS huomname_final,\n" +
                "    ifnull(i.final_luom,'0') as final_luom , ifnull(uom_final_low.uom_name,'0') AS luomname_final,\n" +
                "    i.final_h_qty, i.final_l_qty,\n" +
                "    ifnull(i.adj_h_uom,'0') as adj_h_uom, ifnull(uom_adj_high.uom_name,'0') AS huomname_adj,\n" +
                "    ifnull(i.adj_l_uom,'0') as adj_l_uom, ifnull(uom_adj_low.uom_name,'0') AS luomname_adj,\n" +
                "    i.lid_adj_higher_qty, i.lid_adj_lower_qty,\n" +
                "    ifnull(i.li_huom,'0') as li_huom , ifnull(uom_li_high.uom_name,'0') AS huomname_li,\n" +
                "    ifnull(i.li_luom,'0') as li_luom, ifnull(uom_li_low.uom_name,'0') AS luomname_li,\n" +
                "    i.li_h_qty, i.li_l_qty,cat_id,subcat_id,indx\n" +
                "FROM \n" +
                "    tb_Temp_Load_In_Details i\n" +
                "\tLEFT JOIN \n" +
                "    tb_itemuom uom_end_high ON i.end_stock_huom = uom_end_high.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_end_low ON i.end_stock_luom = uom_end_low.uom_id\n" +
                "\tLEFT JOIN \n" +
                "    tb_itemuom uom_fresh_high ON i.fresh_huom = uom_fresh_high.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_fresh_low ON i.fresh_luom = uom_fresh_low.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_final_high ON i.final_huom = uom_final_high.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_final_low ON i.final_luom = uom_final_low.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_adj_high ON i.adj_h_uom = uom_adj_high.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_adj_low ON i.adj_l_uom = uom_adj_low.uom_id\n" +
                "LEFT JOIN \n" +
                "    tb_itemuom uom_li_high ON i.li_huom = uom_li_high.uom_id\n" +
                "LEFT JOIN\n" +
                "    tb_itemuom uom_li_low ON i.li_luom = uom_li_low.uom_id ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadInDetailsArrayList data = new LoadInDetailsArrayList();


                data.setLid_prd_ID(cursor.getString(cursor.getColumnIndex("lid_prd_id")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_NameArabic(cursor.getString(cursor.getColumnIndex("prd_name_arabic")));
                data.setPrd_Code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setLid_ID(cursor.getString(cursor.getColumnIndex("lid_id")));


                data.setEndStock_H_UOM(cursor.getString(cursor.getColumnIndex("end_stock_huom")));
                data.setEndStock_H_UOM_name(cursor.getString(cursor.getColumnIndex("huomname_end")));
                data.setLod_EndStock_H_Qty(cursor.getString(cursor.getColumnIndex("lod_end_stock_h_qty")));
                data.setEndStock_L_UOM(cursor.getString(cursor.getColumnIndex("end_stock_luom")));
                data.setEndStock_L_UOM_Name(cursor.getString(cursor.getColumnIndex("luomname_end")));
                data.setLod_EndStock_L_Qty(cursor.getString(cursor.getColumnIndex("lod_end_stock_l_qty")));


                data.setFresh_H_UOM(cursor.getString(cursor.getColumnIndex("fresh_huom")));
                data.setFresh_H_UOM_Name(cursor.getString(cursor.getColumnIndex("huomname_fresh")));
                data.setFresh_HigherQty(cursor.getString(cursor.getColumnIndex("fresh_higher_qty")));
                data.setFresh_L_UOM(cursor.getString(cursor.getColumnIndex("fresh_luom")));
                data.setFresh_L_UOM_Name(cursor.getString(cursor.getColumnIndex("luomname_fresh")));
                data.setFresh_LowerQty(cursor.getString(cursor.getColumnIndex("fresh_lower_qty")));


                data.setFinal_H_UOM(cursor.getString(cursor.getColumnIndex("final_huom")));
                data.setFinal_H_UOM_Name(cursor.getString(cursor.getColumnIndex("huomname_final")));
                data.setFinal_H_Qty(cursor.getString(cursor.getColumnIndex("final_h_qty")));
                data.setFinal_L_UOM(cursor.getString(cursor.getColumnIndex("final_luom")));
                data.setFinal_L_UOM_Name(cursor.getString(cursor.getColumnIndex("luomname_final")));
                data.setFinal_L_Qty(cursor.getString(cursor.getColumnIndex("final_l_qty")));


                data.setAdj_H_UOM(cursor.getString(cursor.getColumnIndex("adj_h_uom")));
                data.setAdj_L_UOM(cursor.getString(cursor.getColumnIndex("adj_l_uom")));
                data.setAdj_H_UOM_Name(cursor.getString(cursor.getColumnIndex("huomname_adj")));
                data.setAdj_L_UOM_Name(cursor.getString(cursor.getColumnIndex("luomname_adj")));
                data.setLid_AdjHigherQty(cursor.getString(cursor.getColumnIndex("lid_adj_higher_qty")));
                data.setLid_AdjLowerQty(cursor.getString(cursor.getColumnIndex("lid_adj_lower_qty")));


                data.setLI_H_UOM(cursor.getString(cursor.getColumnIndex("li_huom")));
                data.setLI_H_UOM_Name(cursor.getString(cursor.getColumnIndex("huomname_li")));
                data.setLI_H_Qty(cursor.getString(cursor.getColumnIndex("li_h_qty")));
                data.setLI_L_UOM(cursor.getString(cursor.getColumnIndex("li_luom")));
                data.setLI_L_UOM_Name(cursor.getString(cursor.getColumnIndex("luomname_li")));
                data.setLI_L_Qty(cursor.getString(cursor.getColumnIndex("li_l_qty")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("subcat_id")));
                data.setIndex(cursor.getString(cursor.getColumnIndex("indx")));

                model.add(data);


                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

}
