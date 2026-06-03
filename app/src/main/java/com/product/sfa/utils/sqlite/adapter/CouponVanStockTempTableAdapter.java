package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class CouponVanStockTempTableAdapter {
    private static final String TAG = "DBCouponVanStockTempTableAdapters";

    //Table Name
    private static final String TABLE_COUPON_VAN_STOCK_TEMP = "tb_Coupon_Van_Stock_Temp";
    //Columns
    private static final String ID = "id";
    private static final String CPM_BOOK_NUMBER= "cpb_BookNumber";
    private static final String CPM_ID = "cpmID";
    private static final String CPM_BKID = "cpbkID";
    private static final String IS_CHECKED = "is_checked";
    private static final String ADJ_CHECKED = "adj_checked";
    private static final String OFFLOAD_CHECKED = "offload_checked";
    private static final String QTY = "qty";


    //Create table query
    private static final String CREATE_COUPON_VAN_STOCK_TABLE_TEMP = "CREATE TABLE " + TABLE_COUPON_VAN_STOCK_TEMP
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPM_ID + " TEXT,"
            + CPM_BKID + " TEXT,"
            + CPM_BOOK_NUMBER + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + ADJ_CHECKED + " TEXT,"
            + OFFLOAD_CHECKED + " TEXT,"
            + QTY + " TEXT"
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
        db.execSQL(CREATE_COUPON_VAN_STOCK_TABLE_TEMP);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_VAN_STOCK_TEMP);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COUPON_VAN_STOCK_TEMP + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_COUPON_VAN_STOCK_TEMP);
    }

    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COUPON_VAN_STOCK_TEMP);
        onCreate(db);
    }


    public static void deleteStockItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_COUPON_VAN_STOCK_TEMP, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllCouponVanStock(ArrayList<CouponCollectionDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
             //   int itmid = IsStockItemExits(model.get(i).getItem_id(), db);

             //   if (itmid == 0) {
                    values.put(CPM_ID, model.get(i).getCpm_ID());
                    values.put(QTY, model.get(i).getQty());
                    values.put(CPM_BKID, model.get(i).getCpb_ID());
                    values.put(CPM_BOOK_NUMBER, model.get(i).getCpb_BookNumber());
                    values.put(IS_CHECKED, model.get(i).getIs_checked());
                    values.put(ADJ_CHECKED, model.get(i).getAdjChecked());
                    values.put(OFFLOAD_CHECKED, model.get(i).getOffloadChecked());

                    insertNo = (int) db.insert(TABLE_COUPON_VAN_STOCK_TEMP, null, values);
                }


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }




    public static int updateCouponVanStock(ArrayList<StockDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                int qty = Integer.parseInt(model.get(i).getQuantity());
                String qry="UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET QTY = QTY+ " + qty + "  WHERE itemID = '" + model.get(i).getItem_id() + "'";
                db.execSQL("UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET QTY = QTY+ " + qty + "  WHERE itemID = '" + model.get(i).getItem_id() + "'");

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }



    public static int updateCouponVanStockReduce(ArrayList<StockDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();

                int qty = Integer.parseInt(model.get(i).getQuantity());
                String qry="UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET QTY = QTY- " + qty + "  WHERE itemID = '" + model.get(i).getItem_id() + "'";
                db.execSQL("UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET QTY = QTY- " + qty + "  WHERE itemID = '" + model.get(i).getItem_id() + "'");

            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }




//
//    public static ArrayList<StockDataModel> getAllItemstockforreturn() {
//        ArrayList<StockDataModel> list = new ArrayList<>();
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
//
//
//        String selectQuery = "Select a.*,b.* from tb_Coupon_Van_Stock_Temp a inner join tb_Coupon_Master b on b.cpm_id=a.itemID ";
//
//
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, null);
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                StockDataModel data = new StockDataModel();
//                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
//                data.setQuantity(cursor.getString(cursor.getColumnIndex(QTY)));
//                data.setAdj_qty("0");
//                data.setRet_qty(cursor.getString(cursor.getColumnIndex(QTY)));
//                data.setItemName(cursor.getString(cursor.getColumnIndex("cpm_Name")));
//                list.add(data);
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return list;
//    }

    public static ArrayList<CouponCollectionDataModel> getAllVanStockDetailsNameById(String cpm_Id){
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery="SELECT * FROM tb_Coupon_Van_Stock_Temp c  " +
                "WHERE c.cpmID = "+cpm_Id+"   ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setIs_checked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpbkID")));
                data.setAdjChecked(cursor.getString(cursor.getColumnIndex("adj_checked")));
                data.setOffloadChecked(cursor.getString(cursor.getColumnIndex("offload_checked")));
                //data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CouponCollectionDataModel> getAllVanStock(){
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery="SELECT * FROM tb_Coupon_Van_Stock_Temp c ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setIs_checked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpbkID")));
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpmID")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CouponCollectionDataModel> getAllVanStockSerial(){
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery="SELECT * FROM tb_Coupon_Van_Stock_Temp c ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setIs_checked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpbkID")));
                data.setAdjChecked(cursor.getString(cursor.getColumnIndex("adj_checked")));
                data.setOffloadChecked(cursor.getString(cursor.getColumnIndex("offload_checked")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateBookCheckedStatusUpdate(String pkey, String inHand, String adjStatus, String offloadStatus) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            String sql = "UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET "
                    + IS_CHECKED + " = '" + inHand + "', "
                    + ADJ_CHECKED + " = '" + adjStatus + "', "
                    + OFFLOAD_CHECKED + " = '" + offloadStatus + "' "
                    + "WHERE " + CPM_BKID + " = " + pkey;
            db.execSQL(sql);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<SerialArrayList> getAllVanStockDetailsNameByIdnew(String cpm_Id) {
        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT a.*, b.cpb_cpm_ID, c.cpm_id, b.cpb_BookNumber,b.is_checked,c.cpm_Name FROM  " +
                "tb_Coupon_Van_Stock_Temp a INNER JOIN tb_Book_Details b ON a.itemID = b.cpb_cpm_ID INNER JOIN tb_Coupon_Master c ON b.cpb_cpm_ID = c.cpm_id " +
                " inner join tb_Coupon_Collection_Header h on h.cph_ID=B.cpb_cph_ID " +
                "WHERE c.cpm_id = " + cpm_Id + "  and b.is_checked='Y' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<SerialArrayList> getAllVanStockDetailsNameByIdnewcust(String cpm_Id) {
        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT a.*, b.cpb_cpm_ID, c.cpm_id, b.cpb_ID,b.cpb_BookNumber,b.is_checked,c.cpm_Name FROM  " +
                "tb_Coupon_Van_Stock_Temp a INNER JOIN tb_Book_Temp_Customer_Details b ON a.itemID = b.cpb_cpm_ID" +
                " INNER JOIN tb_Coupon_Master c ON b.cpb_cpm_ID = c.cpm_id " +
                " WHERE c.cpm_id = " + cpm_Id + "   ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setQty(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpb_ID")));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CustomerCouponDatamodel> getAllVanStockCouponItemDetails(String cpm_Id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
        String selectQuery = "SELECT a.*,b.itemID,d.cpm_Name,ri.prd_name FROM tb_Coupon_Van_Stock_Temp a INNER JOIN tb_Coupon_Master d ON d.cpm_id = a.itemID INNER JOIN tb_Coupon_Item_Mapping b ON b.cpm_id = a.itemID INNER JOIN tb_Route_Items ri ON ri.prd_id = b.itemID WHERE d.cpm_id =" + cpm_Id + " AND EXISTS( SELECT 1 FROM tb_Load_Details ld WHERE ld.itm_id = b.itemID)";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setVanStock(cursor.getString(cursor.getColumnIndex(QTY)));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();


        return model;
    }


    public static ArrayList<CustomerCouponDatamodel> getAllVanStockCouponItemDetailsBycust(String cpm_Id,String cus_id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
        String selectQuery = "SELECT a.qty,b.itemID,d.cpm_id,d.cpm_Name,ri.prd_name, ifnull(s.quantity,'0') as quantity FROM tb_Coupon_Van_Stock_Temp a" +
                " INNER JOIN tb_Coupon_Master d ON d.cpm_id = a.itemID INNER JOIN " +
                "tb_Coupon_Item_Mapping b ON b.cpm_id = a.itemID INNER JOIN " +
                "tb_Route_Items ri ON ri.prd_id = b.itemID " +
                " inner join tb_Stock s on s.itm_id=b.itemID "+
                "WHERE d.cpm_id =" + cpm_Id + " " ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("itemID")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpm_id")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                data.setVanStock(cursor.getString(cursor.getColumnIndex("quantity")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();


        return model;
    }

    public static ArrayList<CouponCollectionDataModel> getAllVanStockDetailslist(){
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery="select A.* from(SELECT sum(a.qty) as qty,b.cpm_ID,b.cpm_Name,b.leaf_count FROM  \n" +
                " tb_Coupon_Van_Stock_Temp a  INNER JOIN tb_Coupon_Master b ON b.cpm_ID = a.itemID \n" +
                " group by b.cpm_ID, b.cpm_Name)A  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setCount(cursor.getString(cursor.getColumnIndex("leaf_count")));
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex("cpm_ID")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<CouponCollectionDataModel> getAllVanStockDetailslistData(){
        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery="select A.* from(SELECT sum(a.qty) as qty,b.cpm_ID,b.cpm_Name,b.cpm_Price FROM  \n" +
                " tb_Coupon_Van_Stock_Temp a  INNER JOIN tb_Coupon_Master b ON b.cpm_ID = a.itemID \n" +
                " group by b.cpm_ID, b.cpm_Name)A  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setCpm_Price(cursor.getString(cursor.getColumnIndex("cpm_Price")));
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex("cpm_ID")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void udatevanstocktozero() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET qty=0 ");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void udateChecked(String checked, String Bknum) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET IS_CHECKED = '"+checked+"'  WHERE CPM_BOOK_NUMBER = " + Bknum + "");

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<CustomerCouponDatamodel> getAllBookDetailsNameById(String cpm_Id){
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
        String selectQuery="SELECT a.*, b.cpb_cpm_ID, c.cpm_id, b.cpb_BookNumber,b.is_checked,c.cpm_Name FROM  " +
                "tb_Coupon_Van_Stock_Temp a INNER JOIN tb_Book_Details b ON a.itemID = b.cpb_cpm_ID INNER JOIN tb_Coupon_Master c ON b.cpb_cpm_ID = c.cpm_id " +
                " inner join tb_Coupon_Collection_Header h on h.cph_ID=B.cpb_cph_ID "+
                "WHERE c.cpm_id = "+cpm_Id+"  and b.is_checked='Y' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setBook(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setIs_checked(cursor.getString(cursor.getColumnIndex("is_checked")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateBookCheckedQtyUpdate(String pkey, String inHand, String Qty) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            if (inHand.equals("Y")) {
                String sql = "UPDATE " + TABLE_COUPON_VAN_STOCK_TEMP + " SET "
                        + QTY + " = '" + Qty + "' "
                        + "WHERE " + CPM_BKID + " = " + pkey;
                db.execSQL(sql);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

}
