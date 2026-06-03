package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class CouponMasterTableAdapter {

    private static final String TAG = "DBCouponMasterAdapters";

    //Table Name
    private static final String TABLE_COUPON_MASTER_TABLE = "tb_Coupon_Master";

    //Columns
    private static final String ID = "id";
//    private static final String CPH_ID = "cph_id";
//    private static final String CPD_ID = "cpd_id";
    private static final String CPM_ID = "cpm_id";
    private static final String CPM_CODE = "cpm_code";
    private static final String CPM_NAME = "cpm_Name";
    private static final String CPM_PRICE = "cpm_Price";
    private static final String LEAF_COUNT = "leaf_count";
    private static final String CPM_IMAGE = "cpm_Image";
    private static final String CPM_ARNAME = "cpm_ArName";
    private static final String CPM_LEAF_PRICE = "cpm_LeafPrice";
    //private static final String QTY = "qty";

    //Create table query
    private static final String CREATE_COUPON_MASTER_TABLE = "CREATE TABLE " + TABLE_COUPON_MASTER_TABLE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
          //  + CPH_ID + " TEXT,"
          //  + CPD_ID + " TEXT,"
            + CPM_ID + " TEXT,"
            + CPM_CODE + " TEXT,"
            + CPM_NAME + " TEXT,"
            + CPM_PRICE + " TEXT,"
            + LEAF_COUNT + " TEXT,"
            + CPM_IMAGE + " TEXT,"
            + CPM_ARNAME + " TEXT,"
            + CPM_LEAF_PRICE + " TEXT"
          //  + QTY + " INTERGER"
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
        db.execSQL(CREATE_COUPON_MASTER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_MASTER_TABLE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_MASTER_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COUPON_MASTER_TABLE);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_MASTER_TABLE,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertData(String json ) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_COUPON_MASTER_TABLE,null,null);
            db.delete("tb_Coupon_Item_Mapping",null,null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CPM_ID, object.get("cpm_ID") == null || object.get("cpm_ID").isJsonNull() ? "" : object.get("cpm_ID").getAsString());
                    values.put(CPM_CODE, object.get("cpm_Code") == null || object.get("cpm_Code").isJsonNull() ? "" : object.get("cpm_Code").getAsString());
                    values.put(CPM_NAME, object.get("cpm_Name") == null || object.get("cpm_Name").isJsonNull() ? "" : object.get("cpm_Name").getAsString());
                    values.put(CPM_PRICE, object.get("cpm_Price") == null || object.get("cpm_Price").isJsonNull() ? "" : object.get("cpm_Price").getAsString());
                    values.put(LEAF_COUNT, object.get("cpm_NoOfLeaf") == null || object.get("cpm_NoOfLeaf").isJsonNull() ? "" : object.get("cpm_NoOfLeaf").getAsString());
                    values.put(CPM_IMAGE, object.get("cpm_Image") == null || object.get("cpm_Image").isJsonNull() ? "" : object.get("cpm_Image").getAsString());
                    values.put(CPM_ARNAME, object.get("cpm_ArName") == null || object.get("cpm_ArName").isJsonNull() ? "" : object.get("cpm_ArName").getAsString());
                    values.put(CPM_LEAF_PRICE, object.get("cpm_LeafPrice") == null || object.get("cpm_LeafPrice").isJsonNull() ? "" : object.get("cpm_LeafPrice").getAsString());

                        db.insert(TABLE_COUPON_MASTER_TABLE, null, values);

                    if (object.get("ItemDet") != null && !object.get("ItemDet").isJsonNull()) {
                        JsonArray bookLeafJsonDetail = object.get("ItemDet").getAsJsonArray();
                        JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(bookLeafJsonDetail)));
                        readerBSDetail.beginArray();
                        while (readerBSDetail.hasNext()) {
                            JsonToken tokenBSDetail = readerBSDetail.peek();
                            if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                ContentValues contentValuesNew = new ContentValues();
                                contentValuesNew.put("itemID", objectBSDetail.get("cpt_prd_ID") == null || objectBSDetail.get("cpt_prd_ID").isJsonNull() ? "" : objectBSDetail.get("cpt_prd_ID").getAsString());
                                contentValuesNew.put("cpm_id", objectBSDetail.get("cpt_cpm_ID") == null || objectBSDetail.get("cpt_cpm_ID").isJsonNull() ? "" : objectBSDetail.get("cpt_cpm_ID").getAsString());
                                contentValuesNew.put("itemCode", objectBSDetail.get("prd_Code") == null || objectBSDetail.get("prd_Code").isJsonNull() ? "" : objectBSDetail.get("prd_Code").getAsString());
                                contentValuesNew.put("itemName", objectBSDetail.get("prd_Name") == null || objectBSDetail.get("prd_Name").isJsonNull() ? "" : objectBSDetail.get("prd_Name").getAsString());
                                contentValuesNew.put("Prd_Price", objectBSDetail.get("pru_Price") == null || objectBSDetail.get("pru_Price").isJsonNull() ? "" : objectBSDetail.get("pru_Price").getAsString());

                                    db.insert("tb_Coupon_Item_Mapping", null, contentValuesNew);
                            }
                            else {
                                readerBSDetail.skipValue();
                            }

                        }
                        readerBSDetail.endArray();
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

    public static int insertCouponMasterDetails(ArrayList<CouponCollectionDataModel> model1) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model1.size(); i++) {
            ContentValues values = new ContentValues();

                int itmid = IsStockItemExits(model1.get(i).getCpd_Cpm_ID(), db);

                if (itmid == 0) {

                    // values.put(CPH_ID, model1.get(i).getCph_ID());  //headerid
                    //values.put(CPD_ID, model1.get(i).getCpd_ID());  //detail sl no
                    values.put(CPM_ID, model1.get(i).getCpd_Cpm_ID());  //couponid
                    values.put(CPM_CODE, model1.get(i).getCpm_Code());
                    values.put(CPM_NAME, model1.get(i).getCpm_Name());
                    values.put(CPM_PRICE, model1.get(i).getCpm_Price());
                    values.put(LEAF_COUNT, model1.get(i).getLeaf_count());
                    values.put(CPM_IMAGE, model1.get(i).getCpm_Image());
                    //values.put(QTY, model1.get(i).getCpd_FinalHigherQty());

                    insertNo = (int) db.insert(TABLE_COUPON_MASTER_TABLE, null, values);

                } else {

                    // int qty = Integer.parseInt(model.get(i).getQty());
                    // db.execSQL("UPDATE " + TABLE_COUPON_ITEM_MAPPING + " SET QUANTITY = QUANTITY+ " + qty + "  WHERE ITM_ID = '" + model.get(i).getItem_ID() + "'");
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


    public static int IsStockItemExits(String cpmid, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_COUPON_MASTER_TABLE + " WHERE " + CPM_ID + " = ? ";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CPM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static int getleafcount(String cpmid, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT leaf_count FROM " + TABLE_COUPON_MASTER_TABLE + " WHERE " + CPM_ID + " = ? ";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex("leaf_count")));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }

    public static int getleafcount(String cpmid) {
        int amount = 0;

        String selectQuery = "SELECT leaf_count FROM " + TABLE_COUPON_MASTER_TABLE + " WHERE " + CPM_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getInt(cursor.getColumnIndex("leaf_count"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }

    @SuppressLint("Range")
    public static String getleafPrice(String cpmid) {
        String amount = "0.00";

        String selectQuery = "SELECT ifnull(cpm_LeafPrice,'0.00')  as cpm_LeafPrice FROM " + TABLE_COUPON_MASTER_TABLE + " WHERE " + CPM_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("cpm_LeafPrice"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }


    public static double getleafprice(String cpmid) {
        double amount = 0.00;

        try {
            String selectQuery = "SELECT ifnull(cpm_Price,'0.00') as cpm_Price FROM " + TABLE_COUPON_MASTER_TABLE + " WHERE " + CPM_ID + " = ? ";

            final SQLiteDatabase db = open();
            Cursor cursor = db.rawQuery(selectQuery, new String[]{cpmid});

            if (cursor != null && cursor.getColumnCount() != 0) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {
                    amount = cursor.getDouble(cursor.getColumnIndex("cpm_Price"));
                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.close();
            return amount;
        }
        catch (Exception ex)
        {
            return 0.00;
        }


    }



    public static ArrayList<CouponCollectionDataModel> getAllCouponDetails(String headerID) {
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM tb_Coupon_Master ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
               // data.setCph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
               // data.setCpd_ID(cursor.getString(cursor.getColumnIndex(CPD_ID)));
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex(CPM_ID)));
                data.setCpm_Code(cursor.getString(cursor.getColumnIndex(CPM_CODE)));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex(CPM_NAME)));
                data.setCpm_Price(cursor.getString(cursor.getColumnIndex(CPM_PRICE)));
                data.setLeaf_count(cursor.getString(cursor.getColumnIndex(LEAF_COUNT)));
                data.setCpm_Image(cursor.getString(cursor.getColumnIndex(CPM_IMAGE)));
               // data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

}
