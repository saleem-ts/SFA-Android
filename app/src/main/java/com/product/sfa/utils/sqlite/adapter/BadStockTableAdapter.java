package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;

import java.util.ArrayList;


public class BadStockTableAdapter {

    private static final String TAG = "DBBadStockAdapters";

    //Table Name
    private static final String TABLE_BAD_STOCK = "tb_Bad_Stock";

    //Columns
    private static final String ID = "id";
    private static final String ITM_ID = "itm_id";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String QUANTITY = "quantity";
    private static final String OFFLOADQTY = "offloadqty";
    private static final String ADJQTY = "adjqty";
    private static final String ENDSTK = "endstk";
    private static final String UPC = "upc";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";


    //Create table query
    private static final String CREATE_BAD_STOCK_TABLE = "CREATE TABLE " + TABLE_BAD_STOCK
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITM_ID + " TEXT,"
            + CASE_QTY + " DOUBLE,"
            + PIECE_QTY + " DOUBLE,"
            + QUANTITY + " DOUBLE,"
            + OFFLOADQTY + " DOUBLE,"
            + ADJQTY + " DOUBLE,"
            + ENDSTK + " DOUBLE,"
            + UPC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + SPEC + " TEXT,"
            + "UNIQUE("+ITM_ID+")"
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
        db.execSQL(CREATE_BAD_STOCK_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BAD_STOCK);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BAD_STOCK + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BAD_STOCK);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BAD_STOCK,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void deleteStockItemsData(SQLiteDatabase db){
        //try {
        db.delete(TABLE_BAD_STOCK,null,null);
        //} catch (Exception e) {
        //    Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        //}
    }



    public static int insertAllBadStockDetails(ArrayList<BadStockDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(CASE_QTY, Double.parseDouble(model.get(i).getCase_qty()));
                values.put(PIECE_QTY, Double.parseDouble(model.get(i).getPiece_qty()));
                values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                values.put(UPC, model.get(i).getUpc());
                values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                values.put(SPEC, model.get(i).getSpec());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_BAD_STOCK, null, values);
                } else {
                    db.update(TABLE_BAD_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    int qty = Integer.parseInt(model.get(i).getQuantity());
                    int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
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
    public static int insertAllBadStockDetails(SQLiteDatabase db, ArrayList<BadStockDataModel> model) {
        int insertNo = 0;



            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    values.put(CASE_QTY, Double.parseDouble(model.get(i).getCase_qty()));
                    values.put(PIECE_QTY, Double.parseDouble(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    values.put(UPC, model.get(i).getUpc());
                    values.put(WEIGHING_ITEM, model.get(i).getWeighingItem());
                    values.put(SPEC, model.get(i).getSpec());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_BAD_STOCK, null, values);
                } else {
                    db.update(TABLE_BAD_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    int qty = Integer.parseInt(model.get(i).getQuantity());
                    int case_qty = Integer.parseInt(model.get(i).getCase_qty());
                    int piece_qty = Integer.parseInt(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }


        // db.close();
        return insertNo;
    }

    public static int insertAllBadStockDetailsOpen(ArrayList<BadStockDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
                    db.insert(TABLE_BAD_STOCK, null, values);
                } else {
                    db.update(TABLE_BAD_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
                    double case_qty = Double.parseDouble(model.get(i).getCase_qty());
                    double piece_qty = Double.parseDouble(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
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
    public static int insertAllBadStockDetailsOpenNew(SQLiteDatabase db,ArrayList<LoadDetailsDataModel> model) {
        int insertNo = 0;
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

                if (itmid == 0)
                {
                    values.put(ITM_ID, model.get(i).getItem_id());
                    //values.put(CASE_QTY, Integer.parseInt(model.get(i).getCase_qty()));
                    //values.put(PIECE_QTY, Integer.parseInt(model.get(i).getPiece_qty()));
                    values.put(QUANTITY, Double.parseDouble(model.get(i).getQuantity()));
                    //values.put(OFFLOADQTY, Integer.parseInt(model.get(i).getOffloadqty()));
                    //values.put(ADJQTY, Integer.parseInt(model.get(i).getAdjqty()));
                    values.put(OFFLOADQTY, 0);
                    values.put(ADJQTY, 0);
                    values.put(ENDSTK, 0);
                    values.put(UPC, model.get(i).getUpc());
                    values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    //insertNo = (int) db.insert(TABLE_STOCK, null, values);
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                }
                else
                {

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }
                if (itmid == 0) {
//                    insertNo = db.insert(TABLE_BAD_STOCK, null, values);
                    insertNo = (int) db.insert(TABLE_BAD_STOCK, null, values);

                } else {
                    db.update(TABLE_BAD_STOCK, values, ITM_ID + " = ?", new String[]{model.get(i).getItem_id()});
                    double qty = Double.parseDouble(model.get(i).getQuantity());
//                    double case_qty = Double.parseDouble(model.get(i).getCase_qty());
//                    double piece_qty = Double.parseDouble(model.get(i).getPiece_qty());
                    String SQL= "UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'";
                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY = QUANTITY+ " + qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
//                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET CASE_QTY = CASE_QTY+ " + case_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
//                    db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET PIECE_QTY = PIECE_QTY+ " + piece_qty  + "  WHERE ITM_ID = '"+model.get(i).getItem_id()+"'");
                }
            }

        return insertNo;
    }

    public static void insertAllBadStockDetails() {

        final SQLiteDatabase db = open();
        db.beginTransaction();
        db.delete(TABLE_BAD_STOCK,null,null);
        try {
            ContentValues values = new ContentValues();
            values.put(ITM_ID, "1");
            values.put(QUANTITY, "106");

            db.insert(TABLE_BAD_STOCK, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

    }
    public static int IsStockItemExits(String itmId, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK + " WHERE " + ITM_ID + " = ?";


        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId});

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

    public static int IsItemExits(int itm_id){

        final SQLiteDatabase db = open();
        db.beginTransaction();
        int isExits = 0;
        try {



            String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK + " WHERE " + ITM_ID + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(itm_id)});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                    cursor.moveToNext();
                }
                cursor.close();
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return isExits;
    }
    public static int IsItemExits(SQLiteDatabase db, int itm_id){



        int isExits = 0;



            String selectQuery = "SELECT * FROM " + TABLE_BAD_STOCK + " WHERE " + ITM_ID + " = ?";


            Cursor cursor = db.rawQuery(selectQuery, new String[]{String.valueOf(itm_id)});

            if (cursor != null) {
                cursor.moveToFirst();
                while (!cursor.isAfterLast()) {

                    isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITM_ID)));

                    cursor.moveToNext();
                }
                cursor.close();
            }




        // db.close();
        return isExits;
    }




    public static ArrayList<BadStockDataModel> getAllItems() {
        ArrayList<BadStockDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT *,b.weighing_item FROM tb_Bad_Stock a inner join tb_Route_Items b on b.prd_id= a.itm_id WHERE quantity > 0 order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BadStockDataModel data = new BadStockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setItem_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                data.setOffloadqty(cursor.getString(cursor.getColumnIndex(OFFLOADQTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnableorderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnablereturnhold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static ArrayList<BadStockDataModel> getAllItems(SQLiteDatabase db) {
        ArrayList<BadStockDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT *,b.weighing_item FROM tb_Bad_Stock a inner join tb_Route_Items b on b.prd_id= a.itm_id WHERE quantity > 0 order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        //final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BadStockDataModel data = new BadStockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setItem_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setEnableorderhold(cursor.getString(cursor.getColumnIndex("EnableOrderHold")));
                data.setEnablesaleshold(cursor.getString(cursor.getColumnIndex("EnableSalesHold")));
                data.setEnablereturnhold(cursor.getString(cursor.getColumnIndex("EnableReturnHold")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));

                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return list;
    }
    public static int getBadStockCount() {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) TOTAL FROM " + TABLE_BAD_STOCK ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                count = cursor.getInt(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return count;
    }
    public static ArrayList<BadStockDataModel> getAllItemsFiltered(String Query) {
        ArrayList<BadStockDataModel> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Bad_Stock a INNER JOIN tb_Route_Items b ON a.itm_id=b.prd_id WHERE " + Query;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BadStockDataModel data = new BadStockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static String getFinalQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT  QUANTITY  FROM " + TABLE_BAD_STOCK +  " WHERE  " + ITM_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});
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

    public static void updateStockQty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }
    public static void updateStockQtyWeighing(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQtyWeighing(SQLiteDatabase db, int itm_id,double qty){





            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");


        // db.close();
    }

    public static void updateStockQtySales(int itm_id,String qty,String weighing_item){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if(weighing_item.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"'");

            }
            else {
                int qtyInt =Integer.parseInt(qty);
                db.execSQL("UPDATE " + TABLE_BAD_STOCK + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "'");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateStockQtySales(SQLiteDatabase db,int itm_id,String qty,String weighing_item){


            if(weighing_item.equals("Y")){
                double qtyDb = Double.parseDouble(qty);
                db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET QUANTITY =QUANTITY-  " + qtyDb  + "  WHERE ITM_ID = '"+itm_id+"'");

            }
            else {
                int qtyInt =Integer.parseInt(qty);
                db.execSQL("UPDATE " + TABLE_BAD_STOCK + " SET QUANTITY =QUANTITY-  " + qtyInt + "  WHERE ITM_ID = '" + itm_id + "'");
            }

    }
    public static void updateoffloadqty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateoffloadqty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateoffloadqty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET OFFLOADQTY =OFFLOADQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }

    public static void updateEndStk(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
 public static void updateEndStk(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateEndStk(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ENDSTK =ENDSTK+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
    }

    public static void updateadjqty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
        public static void updateadjqty(SQLiteDatabase db,int itm_id,int qty){

//            final SQLiteDatabase db = open();
//            db.beginTransaction();
//
//            try {
                db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//                db.setTransactionSuccessful();
//            } catch (Exception e) {
//                Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//            } finally {
//                db.endTransaction();
//            }
//            db.close();
        }
    public static void updateadjqty(int itm_id,double qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateadjqty(SQLiteDatabase db,int itm_id,double qty){

//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
            db.execSQL("UPDATE "+TABLE_BAD_STOCK+" SET ADJQTY =ADJQTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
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
public static ArrayList<BadStockDataModel> getPDFAllItems() {
    ArrayList<BadStockDataModel> list = new ArrayList<>();
    // Select All Query
    String selectQuery = "SELECT s.*,ifnull(br.total_qty_br,0)  as total_qty_br FROM tb_Bad_Stock s  left join " +
            " (select id.cld_itm_id,sum(id.total_qty) as total_qty_br from tb_InvoiceDetail id inner join tb_InvoiceHeader ih on ih.id=id.cld_clr_id " +
            " where id.trans_type in('BR') and ih.void_flag='0' " +
            " group by cld_itm_id) br on s.itm_id=br.cld_itm_id";

    // Open database for Read / Write
    final SQLiteDatabase db = open();
    Cursor cursor = db.rawQuery(selectQuery, null);

    if (cursor != null) {
        cursor.moveToFirst();
        while (!cursor.isAfterLast()) {
            BadStockDataModel data = new BadStockDataModel();
            data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
            data.setQuantity(cursor.getString(cursor.getColumnIndex(QUANTITY)));
            data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
            data.setPiece_qty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
            data.setCase_qty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
            data.setOffloadqty(cursor.getString(cursor.getColumnIndex(OFFLOADQTY)));
            data.setAdjqty(cursor.getString(cursor.getColumnIndex(ADJQTY)));
            data.setBrqty(cursor.getString(cursor.getColumnIndex("total_qty_br")));
            list.add(data);
            cursor.moveToNext();
        }
        cursor.close();
    }

    db.close();
    return list;
}
}
