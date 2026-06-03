package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class SalesPromoAssignItemsTableAdapter {

    private static final String TAG = "DBSalesPromoAssignItemsAdapters";

    //Table Name
    private static final String TABLE_PROMO_QUALIFICATION = "tb_SalesPromoAssignItems";

    //Columns
    private static final String ID = "id";
    private static final String SAL_ID = "sal_ID";
    private static final String SLD_ITM_ID = "sld_itm_ID";
    private static final String SPA_PRM_ID = "spa_prm_ID";
    private static final String SPA_PRD_ID = "spa_prd_ID";
    private static final String ELGQTY = "ElgQty";
    private static final String USEDQTY = "UsedQty";
    private static final String SPEC = "spec";
    private static final String SPI_QUALIFIEDQTY = "spi_QualifiedQty";
    private static final String WEIGHING_ITEM = "weighing_item";


    //private static final String SPA_PIECEQTY = "spa_PieceQty";

    //Create table query
    private static final String CREATE_PROMO_QUALIFICATION_TABLE = "CREATE TABLE " + TABLE_PROMO_QUALIFICATION
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + SAL_ID + " TEXT,"
            + SLD_ITM_ID + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + SPA_PRD_ID + " TEXT,"
            + SPI_QUALIFIEDQTY + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + ELGQTY + " TEXT,"
            + USEDQTY + " TEXT"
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
        db.execSQL(CREATE_PROMO_QUALIFICATION_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PROMO_QUALIFICATION);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PROMO_QUALIFICATION + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_PROMO_QUALIFICATION);
    }

    public static int exitsSalID(String salID,String prmID) {
        int isExits = 0;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + SAL_ID + " = ? AND "+ SPA_PRM_ID+ " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salID,prmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getInt(cursor.getColumnIndex(SAL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
    public static int exitsSalIDPopulate(String salID) {
        int isExits = 0;
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + SAL_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{salID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                isExits = cursor.getInt(cursor.getColumnIndex(SAL_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return isExits;
    }
    public static void deletePromoQualificationData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_PROMO_QUALIFICATION,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void updateUsedFreeQty(int itm_id,String  sal_id,String prm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_PROMO_QUALIFICATION +" SET UsedQty =UsedQty+  " + qty  + "  WHERE sal_ID='"+ sal_id +"' and spa_prm_ID='"+ prm_id +"'  and   sld_itm_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateUsedFreeQty(SQLiteDatabase db, int itm_id,String  sal_id,String prm_id,int qty){





            db.execSQL("UPDATE "+TABLE_PROMO_QUALIFICATION +" SET UsedQty =UsedQty+  " + qty  + "  WHERE sal_ID='"+ sal_id +"' and spa_prm_ID='"+ prm_id +"'  and   sld_itm_ID = '"+itm_id+"'");


        // db.close();
    }


    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_PROMO_QUALIFICATION,null,null);
            db.delete("tb_Buy_Back_Return_Batch",null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(SAL_ID, object.get("sal_ID") == null || object.get("sal_ID").isJsonNull() ? "" : object.get("sal_ID").getAsString());
                    values.put(SLD_ITM_ID, object.get("sld_itm_ID") == null || object.get("sld_itm_ID").isJsonNull() ? "" : object.get("sld_itm_ID").getAsString());
                    values.put(SPA_PRM_ID, object.get("spa_prm_ID") == null || object.get("spa_prm_ID").isJsonNull() ? "" : object.get("spa_prm_ID").getAsString());
                    values.put(SPA_PRD_ID, object.get("spa_prd_ID") == null || object.get("spa_prd_ID").isJsonNull() ? "" : object.get("spa_prd_ID").getAsString());
                    values.put(SPEC, object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                    values.put(ELGQTY, object.get("ElgQty") == null || object.get("ElgQty").isJsonNull() ? "0" : object.get("ElgQty").getAsString());
                    values.put(WEIGHING_ITEM, object.get("prd_WeighingItem") == null || object.get("prd_WeighingItem").isJsonNull() ? "" : object.get("prd_WeighingItem").getAsString());
                    values.put(USEDQTY, 0);
                    values.put(SPI_QUALIFIEDQTY, object.get("spi_QualifiedQty") == null || object.get("spi_QualifiedQty").isJsonNull() ? "0" : object.get("spi_QualifiedQty").getAsString());

                    db.insert(TABLE_PROMO_QUALIFICATION, null, values);

                    if (object.get("BatchSerial") != null && !object.get("BatchSerial").isJsonNull()) {
                        JsonArray batchSerialJsonDetail = object.get("BatchSerial").getAsJsonArray();
                        JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(batchSerialJsonDetail)));
                        readerBSDetail.beginArray();
                        while (readerBSDetail.hasNext()) {
                            JsonToken tokenBSDetail = readerBSDetail.peek();
                            if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                ContentValues contentValuesNew = new ContentValues();
                                contentValuesNew.put("slb_sal_ID", objectBSDetail.get("slb_sal_ID") == null || objectBSDetail.get("slb_sal_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sal_ID").getAsString());
                                contentValuesNew.put("slb_sld_ID", objectBSDetail.get("slb_sld_ID") == null || objectBSDetail.get("slb_sld_ID").isJsonNull() ? "" : objectBSDetail.get("slb_sld_ID").getAsString());
                                contentValuesNew.put("batch_no", objectBSDetail.get("slb_Number") == null || objectBSDetail.get("slb_Number").isJsonNull() ? "" : objectBSDetail.get("slb_Number").getAsString());
                                contentValuesNew.put("inv_id", objectBSDetail.get("inv_InvoiceID") == null || objectBSDetail.get("inv_InvoiceID").isJsonNull() ? "" : objectBSDetail.get("inv_InvoiceID").getAsString());
                                contentValuesNew.put("exp_date", objectBSDetail.get("slb_ExpiryDate") == null || objectBSDetail.get("slb_ExpiryDate").isJsonNull() ? "" : objectBSDetail.get("slb_ExpiryDate").getAsString());
                                contentValuesNew.put("ret_uom", objectBSDetail.get("slb_BaseUOM") == null || objectBSDetail.get("slb_BaseUOM").isJsonNull() ? "" : objectBSDetail.get("slb_BaseUOM").getAsString());
                                contentValuesNew.put("req_qty", objectBSDetail.get("slb_OrderedQty") == null || objectBSDetail.get("slb_OrderedQty").isJsonNull() ? "" : objectBSDetail.get("slb_OrderedQty").getAsString());
                                contentValuesNew.put("spec", object.get("prd_IsBatchItem") == null || object.get("prd_IsBatchItem").isJsonNull() ? "" : object.get("prd_IsBatchItem").getAsString());
                                contentValuesNew.put("cus_id", object.get("sal_cus_ID") == null || object.get("sal_cus_ID").isJsonNull() ? "" : object.get("sal_cus_ID").getAsString());
                                contentValuesNew.put("item_id", objectBSDetail.get("sld_itm_ID") == null || objectBSDetail.get("sld_itm_ID").isJsonNull() ? "" : objectBSDetail.get("sld_itm_ID").getAsString());
                                contentValuesNew.put("sal_ID", objectBSDetail.get("slb_id") == null || objectBSDetail.get("slb_id").isJsonNull() ? "" : objectBSDetail.get("slb_id").getAsString());
                                contentValuesNew.put("created_date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                                contentValuesNew.put("cld_clr_id", "");
                                contentValuesNew.put("ret_qty", "0");
                                contentValuesNew.put("upload_status", "N");
                                db.insert("tb_Buy_Back_Return_Batch", null, contentValuesNew);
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

    public static void insertAllItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //int itemId = IsPromoQualificationItemExits(strings[0],strings[1], db);
                //if (itemId == 0) {
                    values.put(SAL_ID, strings[0]);
                    values.put(SLD_ITM_ID, strings[1]);
                values.put(SPA_PRM_ID, strings[2]);
                values.put(SPA_PRD_ID, strings[3]);
                values.put(ELGQTY, Integer.parseInt(strings[4]));
                values.put(USEDQTY, 0);
                //values.put(SPA_PIECEQTY, strings[5]);
                //}
                //else {
//
  //                  values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
    //                values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
      //          }

        //        if (itemId == 0) {
                    db.insert(TABLE_PROMO_QUALIFICATION, null, values);
          //      }else{
            //        db.update(TABLE_PROMO_QUALIFICATION,values,QLH_ID + " = ? AND "+ QLH_PRD_ID + " = ?"
              //              ,new String[]{strings[0],strings[1]});
                //}
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static ArrayList<ReturnPromotionDataModel> GetAllData(String sal_id,String prm_id,String cusID) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,im.prd_name,(ElgQty-UsedQty) as ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusID+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                data.setSal_id(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSal_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setElgQty(cursor.getString(cursor.getColumnIndex("ElgQty")));
               // data.setPiece_assign_qty(cursor.getString(cursor.getColumnIndex("spa_PieceQty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static int GetDataNew(String sal_id,String prm_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,im.prd_name,ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id= pa.sld_itm_ID "+
                "inner join tb_Return_Items rt on rt.sld_itm_id = pa.sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        int qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static double GetDataNewDb(String sal_id,String prm_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,pa.weighing_item,im.prd_name,ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id= pa.sld_itm_ID "+
                "inner join tb_Return_Items rt on rt.sld_itm_id= pa.sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("ElgQty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static double GetDataNewDbPopulate(String sal_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,pa.weighing_item,im.prd_name,ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("ElgQty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String getWeighingFlag(String sal_id, String prm_id, String cusId) {
        String flag = "N"; // default
        String selectQuery = "SELECT " +
                "CASE " +
                "WHEN EXISTS (" +
                "   SELECT 1 " +
                "   FROM tb_SalesPromoAssignItems pa " +
                "   INNER JOIN tb_Route_Items im ON im.prd_id = pa.sld_itm_ID " +
                "   INNER JOIN tb_cus_map_detail cd ON cd.prd_id = im.prd_id " +
                "   INNER JOIN tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "   INNER JOIN tb_Customer d ON d.customer_id = ch.cus_id " +
                "   WHERE pa.sal_ID = ? AND pa.spa_prm_ID = ? AND d.customer_id = ? AND im.weighing_item = 'Y' " +
                ") THEN 'Y' ELSE 'N' END AS WeighingFlag";

        SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{sal_id, prm_id, cusId});
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                flag = cursor.getString(cursor.getColumnIndex("WeighingFlag"));
            }
            cursor.close();
        }
        db.close();
        return flag;
    }




    public static int GetData(String sal_id,String prm_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,im.prd_name,(ElgQty-UsedQty) as ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        int qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                 qty=qty+Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static int GetQualQty(String sal_id,String prm_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT CAST(spi_QualifiedQty AS INTEGER) as Qual_Qty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        int qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Integer.parseInt(cursor.getString(cursor.getColumnIndex("Qual_Qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static double GetQualQtyDb(String sal_id,String prm_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT CAST(spi_QualifiedQty AS DOUBLE) as Qual_Qty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("Qual_Qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static double GetQualQtyDbPopulate(String sal_id,String cusId) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT CAST(spi_QualifiedQty AS DOUBLE) as Qual_Qty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+"  and d.customer_id ="+cusId+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);
        double qty=0;
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                //ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                //int upc=Integer.parseInt(cursor.getString(cursor.getColumnIndex("prd_upc")));
                //int cs=Integer.parseInt(cursor.getString(cursor.getColumnIndex("spa_CaseQty")));
                qty=qty+Double.parseDouble(cursor.getString(cursor.getColumnIndex("Qual_Qty")));
//                 qty=Integer.parseInt(cursor.getString(cursor.getColumnIndex("ElgQty")));
                //qty=qty+((cs*upc)+pc);
                //model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static ArrayList<ReturnPromotionDataModel> GetAllDataNew(String sal_id,String prm_id,String cusID) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,pa.spec,im.weighing_item,im.prd_name,im.prd_NameArabic, ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and pa.spa_prm_ID="+prm_id+" and d.customer_id ="+cusID+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                data.setSal_id(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSal_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setElgQty(cursor.getString(cursor.getColumnIndex("ElgQty")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("spec")));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex("weighing_item")));
                data.setItemName_ar(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                // data.setPiece_assign_qty(cursor.getString(cursor.getColumnIndex("spa_PieceQty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static ArrayList<ReturnPromotionDataModel> GetAllDataNewPopulate(String sal_id,String cusID) {

        ArrayList<ReturnPromotionDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select DISTINCT pa.sal_ID,pa.sld_itm_ID,pa.spec,im.weighing_item,im.prd_name,Sum(pa.ElgQty) as ElgQty from tb_SalesPromoAssignItems pa " +
                "inner join tb_Route_Items im on im.prd_id=sld_itm_ID "+
                "inner join tb_cus_map_detail cd ON  cd.prd_id = im.prd_id " +
                "inner join tb_cus_map_header ch ON ch.cpm_pmg_id = cd.cpm_pmg_id " +
                "inner join tb_Customer d on d.customer_id = ch.cus_id " +
                "where pa.sal_ID="+sal_id+" and d.customer_id ="+cusID+" GROUP BY  pa.sal_ID,\n" +
                "    pa.sld_itm_ID,\n" +
                "    pa.spec,\n" +
                "    im.weighing_item,\n" +
                "    im.prd_name";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnPromotionDataModel data = new ReturnPromotionDataModel();
                data.setSal_id(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSal_itm_id(cursor.getString(cursor.getColumnIndex("sld_itm_ID")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setElgQty(cursor.getString(cursor.getColumnIndex("ElgQty")));
                data.setSpec(cursor.getString(cursor.getColumnIndex("spec")));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex("weighing_item")));
                // data.setPiece_assign_qty(cursor.getString(cursor.getColumnIndex("spa_PieceQty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static String getSinglePrmotion(String itmID,String dlnId) {
        String dlnName = "";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +
        //        " AND " + DLD_ITM_ID + " = ?";

        String selectQuery = "SELECT "+ SPA_PRM_ID +" FROM tb_SalesPromoAssignItems  WHERE " + SLD_ITM_ID + " = ?" +
                " AND " + SAL_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,dlnId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                dlnName = cursor.getString(cursor.getColumnIndex(SPA_PRM_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return dlnName;
    }

/*
    public static int IsPromoQualificationItemExits(String Qlf_ID,String itmID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION + " WHERE " + QLH_ID + " = ?" +
                " AND " + QLH_PRD_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{Qlf_ID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(QLH_PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }


    public static ArrayList<PromoQualificationDataModel> GetAllQualificationItem(String cusID) {

        ArrayList<PromoQualificationDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_PROMO_QUALIFICATION +  " WHERE " + QLH_ID + " = ? " + "   order by qld_prd_ID asc";
        String selectQuery = "Select qlh_ID,qld_prd_ID,prd_name,ifnull(cat_name,'') as cat_name,ifnull(sct_name,'') as sct_name" +
                ",ifnull(brand_name,'') as brand_name " +
                " from tb_Promo_Qualification qa inner join tb_Route_Items rt on rt.prd_id=qa.qld_prd_ID left join  " +
                "tb_category c on c.cat_id=rt.prd_cat_id " +
                "left join  " +
                "tb_sub_category sc on sc.sct_id=rt.prd_sct_id " +
                "left join  " +
                "tb_brand b on b.brand_id=rt.prd_brd_id  " +
                "where qa.qlh_ID="+cusID+"";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoQualificationDataModel data = new PromoQualificationDataModel();
                data.setQlh_ID(cursor.getString(cursor.getColumnIndex("qlh_ID")));
                data.setQld_prd_ID(cursor.getString(cursor.getColumnIndex("qld_prd_ID")));
                data.setItemname(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCategory(cursor.getString(cursor.getColumnIndex("cat_name")));
                data.setSubcategory(cursor.getString(cursor.getColumnIndex("sct_name")));
                data.setBrand(cursor.getString(cursor.getColumnIndex("brand_name")));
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
