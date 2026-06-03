package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;

import java.util.ArrayList;


public class LineItemDiscTableAdapter {

    private static final String TAG = "DBLineItemDiscAdapters";

    //Table Name
    private static final String TABLE_LINE_ITEM_DISC = "tb_LineItemDisc";


    //Columns
    private static final String ID = "id";
    private static final String PRM_ID = "prm_ID";
    private static final String PRM_TYPE = "prm_Type";
    private static final String ITM_ID = "itm_ID";
    private static final String OLD_VALUE = "old_value";
    private static final String NEW_VALUE = "new_value";
    private static final String DISC = "disc";
    private static final String DISC_VALUE = "disc_value";
    private static final String TOT_QTY = "tot_qty";
    private static final String CS_QTY = "cs_qty";
    private static final String PC_QTY = "ps_qty";
    private static final String ASSIGN_ID = "assign_ID";

    //Create table query
    private static final String CREATE_LINE_ITEM_DISC_TABLE = "CREATE TABLE " + TABLE_LINE_ITEM_DISC
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSIGN_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + TOT_QTY + " INTEGER,"
            + CS_QTY + " INTEGER,"
            + PC_QTY + " INTEGER,"
            + PRM_ID + " TEXT,"
            + PRM_TYPE + " TEXT,"
            + OLD_VALUE + " DOUBLE,"
            + NEW_VALUE + " DOUBLE,"
            + DISC_VALUE + " DOUBLE,"
            + DISC + " DOUBLE"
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
        db.execSQL(CREATE_LINE_ITEM_DISC_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_LINE_ITEM_DISC);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_LINE_ITEM_DISC + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_LINE_ITEM_DISC);
    }
    public static void deletePromoRangeData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_LINE_ITEM_DISC,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deletePromoRangeData(SQLiteDatabase db){
            db.delete(TABLE_LINE_ITEM_DISC,null,null);


        // db.close();
    }



    public static void deleteData(String prmID){

        final SQLiteDatabase db = open();
        db.delete(TABLE_LINE_ITEM_DISC, PRM_ID + " = " + prmID, null);
        db.close();
    }

    public static int insertLineItemDisc(ArrayList<LineItemDiscDataModel> model) {
        final SQLiteDatabase db = open();
        int insertNo = 0;
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(ITM_ID, model.get(i).getItm_ID());
                values.put(ASSIGN_ID, model.get(i).getAssign_ID());
                values.put(TOT_QTY, Integer.parseInt(model.get(i).getTotQty()));
                values.put(CS_QTY, Integer.parseInt(model.get(i).getCsQty()));
                //values.put(PC_QTY, Integer.parseInt(model.get(i).getPcQty()));
                values.put(PRM_ID, model.get(i).getPrm_ID());
                values.put(PRM_TYPE, model.get(i).getPrm_Type());
                values.put(OLD_VALUE, model.get(i).getOld_value());
                values.put(NEW_VALUE, model.get(i).getNew_value());
                values.put(DISC, model.get(i).getDisc());
                values.put(DISC_VALUE, model.get(i).getDiscvalue());
                insertNo=(int)db.insert(TABLE_LINE_ITEM_DISC, null, values);

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReturnItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static Double GetLineItemDisc(String itmID) {
        Double disc = 0.0;
        // Select All Query
        //String selectQuery = "SELECT Sum(tot_qty) as tot_qty  FROM tb_Temp_Assignment_Qty Group by  itm_ID";
        String selectQuery = "SELECT SUM(disc)  as Disc FROM " + TABLE_LINE_ITEM_DISC +  " WHERE " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                disc = cursor.getDouble(cursor.getColumnIndex("Disc"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return disc;
    }

    public static String GetPromotionIDNew(String itmID) {
        String prmid="0";
        // Select All Query
        //String selectQuery = "SELECT Sum(tot_qty) as tot_qty  FROM tb_Temp_Assignment_Qty Group by  itm_ID";
        String selectQuery = "SELECT prm_ID FROM " + TABLE_LINE_ITEM_DISC +  " WHERE  itm_ID='0'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prmid = cursor.getString(cursor.getColumnIndex("prm_ID"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prmid;
    }


    public static String GetPromotionID(String itmID) {
        String prmid="0";
        // Select All Query
        //String selectQuery = "SELECT Sum(tot_qty) as tot_qty  FROM tb_Temp_Assignment_Qty Group by  itm_ID";
        String selectQuery = "SELECT prm_ID FROM " + TABLE_LINE_ITEM_DISC +  " WHERE " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prmid = cursor.getString(cursor.getColumnIndex("prm_ID"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prmid;
    }



    public static ArrayList<LineItemDiscDataModel> getAllAssignDetails() {

        ArrayList<LineItemDiscDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LineItemDiscDataModel data = new LineItemDiscDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setDisc(cursor.getDouble(cursor.getColumnIndex(DISC)));
                data.setDiscvalue(cursor.getDouble(cursor.getColumnIndex(DISC_VALUE)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<LineItemDiscDataModel> getAllAssignDetails(SQLiteDatabase db) {

        ArrayList<LineItemDiscDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LineItemDiscDataModel data = new LineItemDiscDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setDisc(cursor.getDouble(cursor.getColumnIndex(DISC)));
                data.setDiscvalue(cursor.getDouble(cursor.getColumnIndex(DISC_VALUE)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }


    public static ArrayList<LineItemDiscDataModel> getAllAssignDetailsDb(SQLiteDatabase dbOuter) {

        ArrayList<LineItemDiscDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        // Open database for Read / Write
        final SQLiteDatabase db = dbOuter;
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LineItemDiscDataModel data = new LineItemDiscDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setItm_ID(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setAssign_ID(cursor.getString(cursor.getColumnIndex(ASSIGN_ID)));
                data.setTotQty(cursor.getString(cursor.getColumnIndex(TOT_QTY)));
                data.setCsQty(cursor.getString(cursor.getColumnIndex(CS_QTY)));
                data.setPcQty(cursor.getString(cursor.getColumnIndex(PC_QTY)));
                data.setDisc(cursor.getDouble(cursor.getColumnIndex(DISC)));
                data.setDiscvalue(cursor.getDouble(cursor.getColumnIndex(DISC_VALUE)));
                data.setPrm_Type(cursor.getString(cursor.getColumnIndex(PRM_TYPE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }
        return model;
    }
    public static ArrayList<LineItemDiscDataModel> getRestrictedPromotiondetails() {

        ArrayList<LineItemDiscDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        String selectQuery = "select prm_ID,SUM(disc) as disc from tb_LineItemDisc where prm_ID in(select prd_id" +
                " from tb_promotion where prm_Restricted='Y')\n" +
                "  group by  prm_ID";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LineItemDiscDataModel data = new LineItemDiscDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                   data.setDisc(cursor.getDouble(cursor.getColumnIndex(DISC)));
                 model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<LineItemDiscDataModel> getRestrictedPromotiondetails(SQLiteDatabase db) {

        ArrayList<LineItemDiscDataModel> model = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC + "";
        String selectQuery = "select prm_ID,SUM(disc) as disc from tb_LineItemDisc where prm_ID in(select prd_id" +
                " from tb_promotion where prm_Restricted='Y')\n" +
                "  group by  prm_ID";
        // Open database for Read / Write

        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LineItemDiscDataModel data = new LineItemDiscDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setDisc(cursor.getDouble(cursor.getColumnIndex(DISC)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();
        return model;
    }




/*

    public static ArrayList<PromoRangeDataModel> GetRangeValue(String cusID) {

        ArrayList<PromoRangeDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_LINE_ITEM_DISC +  " WHERE " + PRM_ID + " = ? " + "   order by prr_ID asc";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PromoRangeDataModel data = new PromoRangeDataModel();
                data.setPrm_ID(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setPrr_ID(cursor.getString(cursor.getColumnIndex(PRR_ID)));
                data.setPrr_MinValue(cursor.getInt(cursor.getColumnIndex(PRR_MINVALUE)));
                data.setPrr_MaxValue(cursor.getInt(cursor.getColumnIndex(PRR_MAXVALUE)));
                data.setPrr_Value(cursor.getDouble(cursor.getColumnIndex(PRR_VALUE)));
                data.setPrr_LimitValue(cursor.getDouble(cursor.getColumnIndex(PRR_LIMITVALUE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

*/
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
