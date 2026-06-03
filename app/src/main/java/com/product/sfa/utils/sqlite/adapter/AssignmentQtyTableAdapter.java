package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;

import java.util.ArrayList;


public class AssignmentQtyTableAdapter {

    private static final String TAG = "DBPromoAssignmentAdapters";

    //Table Name
    private static final String TABLE_TEMP_ASSIGNMENT = "tb_Temp_Assignment_Qty";

    //Columns
    private static final String ID = "id";
    private static final String PRM_ID = "prm_ID";
    private static final String PRM_TYPE = "prm_type";
    private static final String DISC_VALUE = "disc_value";
    private static final String DISC_AMT = "disc_amt";
    private static final String ASSIGN_ID = "assign_ID";
    private static final String ITM_ID = "itm_ID";
    private static final String TOT_QTY = "tot_qty";
    private static final String CS_QTY = "cs_qty";
    private static final String PC_QTY = "ps_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String H_UOM_UPC = "h_uom_upc";
    private static final String L_UOM_UPC = "luom_upc";


    //Create table query
    private static final String CREATE_PROMO_ASSIGNMENT_TABLE = "CREATE TABLE " + TABLE_TEMP_ASSIGNMENT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRM_ID + " TEXT,"
            + PRM_TYPE + " TEXT,"
            + ASSIGN_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + TOT_QTY + " TEXT,"
            + CS_QTY + " TEXT,"
            + PC_QTY + " TEXT,"
            + H_UOM_ID + " INTEGER,"
            + L_UOM_ID + " INTEGER,"
            + H_UOM_UPC + " INTEGER,"
            + L_UOM_UPC + " INTEGER,"
            + DISC_VALUE + " DOUBLE,"
            + DISC_AMT + " DOUBLE"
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
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_ASSIGNMENT);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TEMP_ASSIGNMENT + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_ASSIGNMENT);
    }
    public static void deletetempAssignmentData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_ASSIGNMENT,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deletetempAssignmentData(SQLiteDatabase db){





            db.delete(TABLE_TEMP_ASSIGNMENT,null,null);


        // db.close();
    }


    public static void deleteData(String prmID){

        final SQLiteDatabase db = open();
        db.delete(TABLE_TEMP_ASSIGNMENT, PRM_ID + " = " + prmID, null);
        db.close();
    }

    public static int insertAllAssignmentItems(ArrayList<AssignmentQtyDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(PRM_TYPE, model.get(i).getPrm_Type());
                values.put(ITM_ID, model.get(i).getItm_ID());
                values.put(ASSIGN_ID, model.get(i).getAssign_ID());
                values.put(TOT_QTY, model.get(i).getTotQty());
                values.put(CS_QTY, model.get(i).getCsQty());
                values.put(PC_QTY, model.get(i).getPcQty());
                values.put(H_UOM_ID, Integer.parseInt(model.get(i).getHuomid()));
                values.put(L_UOM_ID, Integer.parseInt(model.get(i).getLuomid()));
                values.put(H_UOM_UPC, Integer.parseInt(model.get(i).getHuomupc()));
                values.put(L_UOM_UPC, Integer.parseInt(model.get(i).getLuomupc()));
                values.put(DISC_VALUE,0.00);
                values.put(DISC_AMT,0.00);
                        //values.put(DISC_VALUE, Double.parseDouble(model.get(i).getDisc_value()));
                //values.put(DISC_AMT, Double.parseDouble(model.get(i).getDisc_amt()));
                insertNo=(int)db.insert(TABLE_TEMP_ASSIGNMENT, null, values);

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

    public static ArrayList<AssignmentQtyDataModel> getAllAssignDetails() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setHuomid(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setLuomid(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setDisc_value(cursor.getString(cursor.getColumnIndex(DISC_VALUE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<AssignmentQtyDataModel> getAllAssignDetailsDb(SQLiteDatabase dbOuter) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + "";
        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setHuomid(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setLuomid(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setDisc_value(cursor.getString(cursor.getColumnIndex(DISC_VALUE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }

    public static ArrayList<AssignmentQtyDataModel> getAllAssignDetails(SQLiteDatabase db) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + "";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setHuomid(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setLuomid(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setDisc_value(cursor.getString(cursor.getColumnIndex(DISC_VALUE)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex(DISC_AMT)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }


    public static String GetCaseQty(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(CS_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetCaseQtyUom(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetCaseQtyUomUpc(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM_UPC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetPieceQty(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(PC_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetPieceQtyUom(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetPieceQtyUomUpc(String prmID,String AssgnID,String itmID) {
        String qty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + PRM_ID + " = ?" +" AND " + ASSIGN_ID + " = ?" +" AND " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prmID,AssgnID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM_UPC));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }


    public static String GetFinalQty(String itmID,String assignid) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE itm_ID ='"+itmID+"' AND assign_ID !='"+assignid+"'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(TOT_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static int getTotalQtyByItemId(String itemId) {
        int totalQty = 0;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            db = open();
            String query = "SELECT IFNULL(SUM(" + TOT_QTY + "),0) " +
                    "FROM " + TABLE_TEMP_ASSIGNMENT +
                    " WHERE " + ITM_ID + " = ?";

            cursor = db.rawQuery(query, new String[]{itemId});

            if (cursor != null && cursor.moveToFirst()) {
                totalQty = cursor.getInt(0);
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getTotalQtyByItemId exception : " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return totalQty;
    }



    public static int IsAssignmentItemExits(String Assign_ID,String PrmID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT + " WHERE " + PRM_ID + " = ?" +
                " AND " + ASSIGN_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{Assign_ID,PrmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



    public static ArrayList<AssignmentQtyDataModel> getPromotionItemsQty() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT itm_ID,tot_qty,cs_qty,ps_qty,h_uom_id,l_uom_id,h_uom_upc,luom_upc  FROM tb_Temp_Assignment_Qty";//" Group by  itm_ID";
        String selectQuery = "SELECT t.itm_ID,t.tot_qty,t.cs_qty,t.ps_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.luom_upc,r.weighing_item  FROM tb_Temp_Assignment_Qty t  INNER JOIN tb_Route_Items r\n" +
                "        ON t.itm_ID = r.prd_id";//" Group by  itm_ID";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setItm_ID(cursor.getString(cursor.getColumnIndex("itm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                data.setCsQty(cursor.getString(cursor.getColumnIndex("cs_qty")));
                data.setPcQty(cursor.getString(cursor.getColumnIndex("ps_qty")));
                data.setHuomid(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setLuomid(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setHuomupc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLuomupc(cursor.getString(cursor.getColumnIndex("luom_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<AssignmentQtyDataModel> getPromotionItemsQtyByPrmid() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT itm_ID,tot_qty,cs_qty,ps_qty,h_uom_id,l_uom_id,h_uom_upc,luom_upc  FROM tb_Temp_Assignment_Qty";//" Group by  itm_ID";
        String selectQuery = "SELECT t.prm_ID,t.itm_ID,t.tot_qty,t.cs_qty,t.ps_qty,t.h_uom_id,t.l_uom_id,t.h_uom_upc,t.luom_upc,r.weighing_item  FROM tb_Temp_Assignment_Qty t  INNER JOIN tb_Route_Items r\n" +
                "        ON t.itm_ID = r.prd_id";//" Group by  itm_ID";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex("prm_ID")));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex("itm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                data.setCsQty(cursor.getString(cursor.getColumnIndex("cs_qty")));
                data.setPcQty(cursor.getString(cursor.getColumnIndex("ps_qty")));
                data.setHuomid(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setLuomid(cursor.getString(cursor.getColumnIndex("l_uom_id")));
                data.setHuomupc(cursor.getString(cursor.getColumnIndex("h_uom_upc")));
                data.setLuomupc(cursor.getString(cursor.getColumnIndex("luom_upc")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static void deleteByPrmType(String prmType) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_ASSIGNMENT, PRM_TYPE + " = ?" ,
                new String[]{prmType});

        db.close();
    }
    @SuppressLint("Range")
    public static ArrayList<AssignmentQtyDataModel> getPromotionItemsQtyNew() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT itm_ID,sum(tot_qty) as tot_qty " +
                "  FROM tb_Temp_Assignment_Qty where prm_type='FG' group by itm_ID";//" ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setItm_ID(cursor.getString(cursor.getColumnIndex("itm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                //data.setCsQty(cursor.getString(cursor.getColumnIndex("cs_qty")));
                //data.setPcQty(cursor.getString(cursor.getColumnIndex("ps_qty")));


                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotiondetails() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "select prm_ID,SUM(tot_qty) as tot_qty from tb_Temp_Assignment_Qty where prm_ID in(select prd_id" +
                " from tb_promotion where prm_Restricted='Y')\n" +
                "  group by  prm_ID";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex("prm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotiondetails(SQLiteDatabase db) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "select prm_ID,SUM(tot_qty) as tot_qty from tb_Temp_Assignment_Qty where prm_ID in(select prd_id" +
                " from tb_promotion where prm_Restricted='Y')\n" +
                "  group by  prm_ID";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex("prm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }

    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotiondetailsAll() {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT prm_ID,CAST(SUM(CAST(tot_qty AS REAL)) AS TEXT) AS tot_qty "+
                "FROM tb_Temp_Assignment_Qty WHERE prm_ID IN ( SELECT prd_id "+
                "FROM tb_promotion WHERE prm_Restricted = 'Y')GROUP BY prm_ID "+
                "UNION "+
                "SELECT prm_ID,CAST(SUM(CAST(disc AS REAL)) AS TEXT) AS tot_qty "+
                "FROM tb_LineItemDisc WHERE prm_ID IN ( SELECT prd_id "+
                "FROM tb_promotion WHERE prm_Restricted = 'Y')GROUP BY prm_ID";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex("prm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateqty(String itemId,String prmid,Integer totqty,String uomid) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_UOM_ID, uomid);
        values.put(L_UOM_ID, "0");
        values.put(CS_QTY, String.valueOf(totqty));
        values.put(PC_QTY, "0");
        values.put(H_UOM_UPC, "1");
        values.put(L_UOM_UPC, "0");
        // updating row

        int x= db.update(TABLE_TEMP_ASSIGNMENT, values, ITM_ID + " = ? AND " + PRM_ID + " = ?  ", new String[]{itemId,prmid});
//        Log.d("Hai",String.valueOf(x)) ;
//        Log.d("TOTAL_QTY",  String.valueOf(totqty)) ;
//        Log.d("H_UOM_QTY", String.valueOf(totqty)) ;
//        Log.d("L_UOM_QTY", String.valueOf(totqty)) ;
//        Log.d("TRANSACTION_TYPE",transType) ;
//        Log.d("CLD_ITM_ID",itemId) ;
        db.close();
        //return status;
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
