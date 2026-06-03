package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;

import java.util.ArrayList;


public class PromotionDetailAssignmentTableAdapterSL {

    private static final String TAG = "DBPromoAssignmentAdaptersSL";

    //Table Name
    private static final String TABLE_TEMP_ASSIGNMENT = "tb_PromotionDetailAssignmentSL";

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
    private static final String CLD_CLR_ID = "Cld_clr_id";
    //Create table query
    private static final String CREATE_PROMO_DETAIL_ASSIGNMENT_TABLE = "CREATE TABLE " + TABLE_TEMP_ASSIGNMENT
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " INTEGER,"
            + PRM_ID + " TEXT,"
            + PRM_TYPE + " TEXT,"
            + ASSIGN_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + TOT_QTY + " TEXT,"
            + CS_QTY + " TEXT,"
            + PC_QTY + " TEXT,"
            + H_UOM_ID + " INTEGER,"
            + L_UOM_ID + " INTEGER,"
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
        db.execSQL(CREATE_PROMO_DETAIL_ASSIGNMENT_TABLE);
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

    public static void deleteData(String prmID){

        final SQLiteDatabase db = open();
        db.delete(TABLE_TEMP_ASSIGNMENT, PRM_ID + " = " + prmID, null);
        db.close();
    }

    public static int insertAllPromotionDetailAssignmentItems(ArrayList<AssignmentQtyDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                    values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(PRM_TYPE, model.get(i).getPrm_Type());
                    values.put(ITM_ID, model.get(i).getItm_ID());
                 values.put(ASSIGN_ID, model.get(i).getAssign_ID());
                values.put(TOT_QTY, model.get(i).getTotQty());
                values.put(CS_QTY, model.get(i).getCsQty());
                values.put(PC_QTY, model.get(i).getPcQty());
                try {
                    values.put(H_UOM_ID, Integer.parseInt(model.get(i).getHuomid()));
                    values.put(L_UOM_ID, Integer.parseInt(model.get(i).getLuomid()));
                    values.put(DISC_VALUE, Double.parseDouble(model.get(i).getDisc_value()));
                }
                catch (Exception ex)
                {
                    values.put(H_UOM_ID, 0);
                    values.put(L_UOM_ID, 0);
                    values.put(DISC_VALUE,0.0);
                }
                values.put(DISC_AMT, Double.parseDouble(model.get(i).getDisc_amt()));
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
    public static int insertAllPromotionDetailAssignmentItems(SQLiteDatabase db, ArrayList<AssignmentQtyDataModel> model) {
        int insertNo = 0;



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(PRM_TYPE, model.get(i).getPrm_Type());
                values.put(ITM_ID, model.get(i).getItm_ID());
                values.put(ASSIGN_ID, model.get(i).getAssign_ID());
                values.put(TOT_QTY, model.get(i).getTotQty());
                values.put(CS_QTY, model.get(i).getCsQty());
                values.put(PC_QTY, model.get(i).getPcQty());
                try {
                    values.put(H_UOM_ID, Integer.parseInt(model.get(i).getHuomid()));
                    values.put(L_UOM_ID, Integer.parseInt(model.get(i).getLuomid()));
                    values.put(DISC_VALUE, Double.parseDouble(model.get(i).getDisc_value()));
                }
                catch (Exception ex)
                {
                    values.put(H_UOM_ID, 0);
                    values.put(L_UOM_ID, 0);
                    values.put(DISC_VALUE,0.0);
                }
                values.put(DISC_AMT, Double.parseDouble(model.get(i).getDisc_amt()));
                insertNo=(int)db.insert(TABLE_TEMP_ASSIGNMENT, null, values);

            }


        // db.close();
        return insertNo;
    }


    public static ArrayList<AssignmentQtyDataModel> getAssignmentDetails(String clrid) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_ASSIGNMENT +  " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setHuomid(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setLuomid(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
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
        String selectQuery = "SELECT itm_ID,Sum(tot_qty) as tot_qty  FROM tb_Temp_Assignment_Qty Group by  itm_ID";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setItm_ID(cursor.getString(cursor.getColumnIndex("itm_ID")));
                data.setTotQty(cursor.getString(cursor.getColumnIndex("tot_qty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<AssignmentQtyDataModel> getFGDetails(String cld_clr_id) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        String selectQuery = "select AssignQTY.prm_ID,AssignQTY.cld_clr_id,qualitmids,Assignitmids,min_range,max_range,q_qty,a_qty from " +
                "(select A.cld_clr_id,A.prm_ID,sum(A.tot_qty) as a_qty from tb_PromotionDetailAssignmentSL A where A.cld_clr_id='"+cld_clr_id+"' and A.prm_type='FG' " +
                "group by A.cld_clr_id,A.prm_ID " +
                ") AssignQTY " +
                " " +
                "inner join " +
                " " +
                " (select Q.cld_clr_id,Q.prm_ID,sum(Q.tot_qty) as q_qty from tb_PromotionDetailQualificationSL Q  where Q.cld_clr_id='"+cld_clr_id+"' and " +
                " Q.prm_id in(select prm_id from tb_PromotionDetailAssignmentSL where  prm_type='FG'  and cld_clr_id='"+cld_clr_id+"') group by  " +
                " Q.cld_clr_id,Q.prm_ID)  Qualqty on " +
                " Qualqty.cld_clr_id=AssignQTY.cld_clr_id and Qualqty.prm_ID=AssignQTY.prm_ID " +
                " " +
                "inner join " +
                "  " +
                "  (SELECT GROUP_CONCAT(itm_ID) AS Assignitmids,A.cld_clr_id,A.prm_ID " +
                "FROM tb_PromotionDetailAssignmentSL A where A.cld_clr_id='"+cld_clr_id+"' and A.prm_type='FG' GROUP BY " +
                "    A.cld_clr_id,A.prm_ID) AssignItms on  AssignItms.cld_clr_id=AssignQTY.cld_clr_id and AssignItms.prm_ID=AssignQTY.prm_ID " +
                " " +
                " inner join " +
                " (SELECT GROUP_CONCAT(Distinct Q.itm_ID) AS qualitmids,Q.cld_clr_id,Q.prm_ID " +
                " FROM tb_PromotionDetailQualificationSL Q inner join " +
                " tb_PromotionDetailAssignmentSL A on Q.Cld_clr_id=A.Cld_clr_id  where Q.cld_clr_id='"+cld_clr_id+"' and A.prm_type='FG' " +
                " GROUP BY " +
                "    Q.cld_clr_id,Q.prm_ID) Qual_Itms on Qual_Itms.Cld_clr_id=AssignItms.Cld_clr_id and Qual_Itms.prm_ID=AssignItms.prm_ID " +
                " " +
                " inner join " +
                " ( select S.cld_clr_id,S.prm_ID,min_range,max_range from  " +
                " tb_PromotionDetailSlabRangeSL S  where S.cld_clr_id='"+cld_clr_id+"' " +
                " ) slab on slab.Cld_clr_id=Qual_Itms.Cld_clr_id and slab.prm_ID=Qual_Itms.prm_ID";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {


                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex("prm_ID")));
                data.setQualitems(cursor.getString(cursor.getColumnIndex("qualitmids")));
                data.setAssignitems(cursor.getString(cursor.getColumnIndex("Assignitmids")));
                data.setSlabfrom(cursor.getString(cursor.getColumnIndex("min_range")));
                data.setSlabto(cursor.getString(cursor.getColumnIndex("max_range")));
                data.setTotqualqty(cursor.getString(cursor.getColumnIndex("q_qty")));
                data.setTotassignqty(cursor.getString(cursor.getColumnIndex("a_qty")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotionDetails(String clrid,String cus_id) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT prm_ID,sum(tot_qty) as tot_qty" +
//                "  FROM tb_PromotionDetailAssignmentSL where cld_clr_id='"+clrid+"' and  prm_id in(select prd_id from tb_Promotion where rcp_cus_ID='"+cus_id+"' and prm_Restricted='Y') " +
//                "  group by prm_ID ";

        String selectQuery = "SELECT prm_ID, "+
        " SUM(CAST(tot_qty AS REAL)) AS tot_qty"+
        " FROM tb_PromotionDetailAssignmentSL "+
        " WHERE cld_clr_id = '"+clrid+"'" +
        " AND prm_id IN ( "+
              "  SELECT prm_id "+
               " FROM tb_Promotion "+
               " WHERE prm_type = 'FG' "+
               " AND rcp_cus_ID = '"+cus_id+"' "+
               " AND prm_Restricted = 'Y' ) GROUP BY prm_ID "+

        " UNION "+
        " SELECT prm_ID, SUM(CAST(disc_amt AS REAL)) AS tot_qty "+
        " FROM tb_PromotionDetailAssignmentSL "+
                " WHERE cld_clr_id = '"+clrid+"'" +
                " AND prm_id IN ( "+
                "  SELECT prm_id "+
                " FROM tb_Promotion "+
                " WHERE prm_type <> 'FG' "+
                " AND rcp_cus_ID = '"+cus_id+"' "+
                " AND prm_Restricted = 'Y' ) GROUP BY prm_ID ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotiondetails(String id) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "select prm_ID,SUM(tot_qty) as tot_qty from tb_PromotionDetailAssignmentSL where Cld_clr_id="+id+" and prm_ID in(select prd_id" +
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
    @SuppressLint("Range")
    public static ArrayList<AssignmentQtyDataModel> getRestrictedPromotiondetailsDisc(String id) {

        ArrayList<AssignmentQtyDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        String selectQuery = "select prm_ID,SUM(disc_amt) as disc_amt from tb_PromotionDetailAssignmentSL where  Cld_clr_id='"+id+"' and prm_ID in(select prd_id" +
                " from tb_promotion where prm_Restricted='Y')\n" +
                "  group by  prm_ID";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssignmentQtyDataModel data = new AssignmentQtyDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setDisc_amt(cursor.getString(cursor.getColumnIndex("disc_amt")));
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
