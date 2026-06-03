package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.FocDataModel;

import java.util.ArrayList;


public class FocTableAdapter {

    private static final String TAG = "DBFocAdapters";

    //Table Name
    private static final String TABLE_FOC = "tb_Foc";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String QUANTITY = "quantity";
    private static final String CUSTOMER_CODE = "customer_code";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_FOC_TABLE = "CREATE TABLE " + TABLE_FOC
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + QUANTITY + " TEXT,"
            + CUSTOMER_CODE + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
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
        db.execSQL(CREATE_FOC_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOC);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_FOC + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_FOC);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_FOC,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete tb_foc data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void insertAllFocItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int itemId = IsFocItemExits(strings[1],strings[0], db);
                if (itemId == 0) {
                    values.put(CUSTOMER_CODE, strings[0]);
                    values.put(ITM_ID, strings[1]);
                    values.put(QUANTITY, strings[2]);
                }
                else {
                    //values.put(CUSTOMER_CODE, strings[0]);
                    //values.put(ITM_ID, strings[1]);
                    values.put(QUANTITY, strings[2]);

                }

                if (itemId == 0) {
                    db.insert(TABLE_FOC, null, values);
                }else{
                    //db.update(TABLE_FOC,values,ITM_ID + " = ? AND "+ CUSTOMER_CODE + " = ?"
                    //        ,new String[]{strings[2]});
                    db.update(TABLE_FOC, values, "customer_code = "+strings[0]+" and itm_id="+strings[1]+"", null);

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


    public static int IsFocItemExits(String itmId,String cusID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_FOC + " WHERE " + ITM_ID + " = ?" +
                " AND " + CUSTOMER_CODE + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }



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
    public static void updateStockQtyFOC(int itm_id, String qty, String weighing_item, String cusId) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if ("Y".equalsIgnoreCase(weighing_item)) {
                double qtyDb = Double.parseDouble(qty);
                db.execSQL(
                        "UPDATE " + TABLE_FOC +
                                " SET QUANTITY = QUANTITY - " + qtyDb +
                                " WHERE ITM_ID = '" + itm_id + "'" +
                                " AND CUSTOMER_CODE = '" + cusId + "'"
                );
            } else {
                int qtyInt = Integer.parseInt(qty);
                db.execSQL(
                        "UPDATE " + TABLE_FOC +
                                " SET QUANTITY = QUANTITY - " + qtyInt +
                                " WHERE ITM_ID = '" + itm_id + "'" +
                                " AND CUSTOMER_CODE = '" + cusId + "'"
                );
            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateStockQty exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

    public static void updateStockQtyFOC(SQLiteDatabase db,int itm_id, String qty, String weighing_item, String cusId) {

       // final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            if ("Y".equalsIgnoreCase(weighing_item)) {
                double qtyDb = Double.parseDouble(qty);
                db.execSQL(
                        "UPDATE " + TABLE_FOC +
                                " SET QUANTITY = QUANTITY - " + qtyDb +
                                " WHERE ITM_ID = '" + itm_id + "'" +
                                " AND CUSTOMER_CODE = '" + cusId + "'"
                );
            } else {
                int qtyInt = Integer.parseInt(qty);
                db.execSQL(
                        "UPDATE " + TABLE_FOC +
                                " SET QUANTITY = QUANTITY - " + qtyInt +
                                " WHERE ITM_ID = '" + itm_id + "'" +
                                " AND CUSTOMER_CODE = '" + cusId + "'"
                );
            }

//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateStockQty exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//            db.close();
//        }
    }

    public static void updateStockQty(int itm_id,double qty,String cusId){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
//            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE CUSTOMER_CODE = '"+itm_id+"' AND  = '"+cusId+"'");
            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"' AND CUSTOMER_CODE = '"+cusId+"'");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQty(SQLiteDatabase db,int itm_id,double qty,String cusId){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE CUSTOMER_CODE = '"+itm_id+"' AND  = '"+cusId+"'");
            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"' AND CUSTOMER_CODE = '"+cusId+"'");

//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateStockQtySales(int itm_id,String qty,String cusId,String weighingItem){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if(weighingItem.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"' AND CUSTOMER_CODE = '"+cusId+"'");

            }
            else {
                int qtyInt = Integer.parseInt(qty);
//            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE CUSTOMER_CODE = '"+itm_id+"' AND  = '"+cusId+"'");
                db.execSQL("UPDATE " + TABLE_FOC + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "' AND CUSTOMER_CODE = '" + cusId + "'");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQtySales(SQLiteDatabase db, int itm_id,String qty,String cusId,String weighingItem){





            if(weighingItem.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"' AND CUSTOMER_CODE = '"+cusId+"'");

            }
            else {
                int qtyInt = Integer.parseInt(qty);
//            db.execSQL("UPDATE "+TABLE_FOC +" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE CUSTOMER_CODE = '"+itm_id+"' AND  = '"+cusId+"'");
                db.execSQL("UPDATE " + TABLE_FOC + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "' AND CUSTOMER_CODE = '" + cusId + "'");
            }


        // db.close();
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
