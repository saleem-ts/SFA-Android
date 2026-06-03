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
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;


public class BookCustomerDetailsTableAdapter {

    private static final String TAG = "DBBookCustomerDetailsTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_DETAILS = "tb_Book_Customer_Details";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";
    private static final String CUS_ID = "cus_ID";  //cus id
    private static final String TRANSACTION_ID = "transaction_id";  //transaction_id
    private static final String CPB_ID = "cpb_ID";  //book id
    private static final String CPB_CPH_ID = "cpb_cph_ID"; // cupon header and detail id
    private static final String CPB_CPM_ID = "cpb_cpm_ID";  //coupon id
    private static final String CPB_CPD_ID = "cpb_cpd_ID";  //detail  id
    private static final String CPB_BOOKNUMBER = "cpb_BookNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPH_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + CPB_ID + " TEXT,"
            + CPB_CPH_ID + " TEXT,"
            + CPB_CPD_ID + " TEXT,"
            + CPB_CPM_ID + " TEXT,"
            + CPB_BOOKNUMBER + " TEXT,"
            + STATUS + " TEXT,"
            + IS_CHECKED + " TEXT"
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
        db.execSQL(CREATE_BOOK_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BOOK_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BOOK_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BOOK_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BOOK_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllBookDetails(SerialArrayList model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
                ContentValues values = new ContentValues();
               values.put(CUS_ID, model.getCus_ID());
                values.put(CPB_ID, model.getCpb_ID());
                values.put(CPB_CPH_ID, model.getCpb_Cpm_ID());
                values.put(CPB_CPM_ID, model.getCpb_Cpm_ID());
                values.put(CPB_CPD_ID, model.getCpb_Cpd_ID());
                values.put(CPB_BOOKNUMBER, model.getCpb_BookNumber());
                values.put(STATUS, model.getStatus());
                values.put(IS_CHECKED, model.getIsChecked());

                insertNo = (int) db.insert(TABLE_BOOK_DETAILS, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllSerialBook(ArrayList<SerialArrayList> model, String transaction_id) {

        int insertCount = 0;
        SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            for (int i = 0; i < model.size(); i++) {

                // SAFE DELETE
                db.delete(
                        TABLE_BOOK_DETAILS,
                        CUS_ID + "=? AND " + CPB_ID + "=?",
                        new String[]{
                                String.valueOf(model.get(i).getCus_ID()),
                                model.get(i).getCpb_ID()
                        }
                );

                ContentValues values = new ContentValues();
                values.put(CUS_ID, model.get(i).getCus_ID());
                values.put(TRANSACTION_ID, transaction_id);
                values.put(CPB_ID, model.get(i).getCpb_ID());
                values.put(CPB_CPM_ID, model.get(i).getCpb_Cpm_ID());
                values.put(CPB_BOOKNUMBER, model.get(i).getCpb_BookNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsChecked());

                long rowId = db.insert(TABLE_BOOK_DETAILS, null, values);
                if (rowId != -1) {
                    insertCount++;
                }
            }

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "insertAllSerialBook exception : " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }

        return insertCount;
    }


    public static void insertData(String json ) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_BOOK_DETAILS,null,null);
            db.delete("tb_Book_Leaf_Customer_Details",null,null);

            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CUS_ID, object.get("cac_cus_ID") == null || object.get("cac_cus_ID").isJsonNull() ? "" : object.get("cac_cus_ID").getAsString());
                    values.put(CPB_CPM_ID, object.get("cac_cpm_ID") == null || object.get("cac_cpm_ID").isJsonNull() ? "" : object.get("cac_cpm_ID").getAsString());
                    values.put(CPB_ID, object.get("cac_cpb_ID") == null || object.get("cac_cpb_ID").isJsonNull() ? "" : object.get("cac_cpb_ID").getAsString());
                    values.put(CPB_BOOKNUMBER, object.get("cpb_BookNumber") == null || object.get("cpb_BookNumber").isJsonNull() ? "" : object.get("cpb_BookNumber").getAsString());
                    values.put(STATUS, object.get("BookStatus") == null || object.get("BookStatus").isJsonNull() ? "" : object.get("BookStatus").getAsString());
                    values.put(IS_CHECKED, object.get("IsChecked") == null || object.get("IsChecked").isJsonNull() ? "" : object.get("IsChecked").getAsString());

                    int updatedCount = db.update(TABLE_BOOK_DETAILS, values, "cus_ID = " + object.get("cac_cus_ID") + " and cpb_cpm_ID = " + object.get("cac_cpm_ID") + " and cpb_ID = " + object.get("cac_cpb_ID") +"", null);

                    if(updatedCount <= 0){
                        db.insert(TABLE_BOOK_DETAILS, null, values);
                    }

                    if (object.get("LeafDetail") != null && !object.get("LeafDetail").isJsonNull()) {
                        JsonArray bookLeafJsonDetail = object.get("LeafDetail").getAsJsonArray();
                        JsonReader readerBSDetail = new JsonReader(new StringReader(String.valueOf(bookLeafJsonDetail)));
                        readerBSDetail.beginArray();
                        while (readerBSDetail.hasNext()) {
                            JsonToken tokenBSDetail = readerBSDetail.peek();
                            if (tokenBSDetail == JsonToken.BEGIN_OBJECT) {
                                JsonObject objectBSDetail = gson.fromJson(readerBSDetail, JsonObject.class);
                                ContentValues contentValuesNew = new ContentValues();
                                contentValuesNew.put("cus_ID", object.get("cac_cus_ID") == null || object.get("cac_cus_ID").isJsonNull() ? "" : object.get("cac_cus_ID").getAsString());
                                contentValuesNew.put("cbl_cpm_ID", object.get("cac_cpm_ID") == null || object.get("cac_cpm_ID").isJsonNull() ? "" : object.get("cac_cpm_ID").getAsString());
                                contentValuesNew.put("cbl_cpb_ID", objectBSDetail.get("cbl_cpb_ID") == null || objectBSDetail.get("cbl_cpb_ID").isJsonNull() ? "" : objectBSDetail.get("cbl_cpb_ID").getAsString());
                                contentValuesNew.put("cbl_ID", objectBSDetail.get("cbl_ID") == null || objectBSDetail.get("cbl_ID").isJsonNull() ? "" : objectBSDetail.get("cbl_ID").getAsString());
                                contentValuesNew.put("cbl_LeafNumber", objectBSDetail.get("cbl_LeafNumber") == null || objectBSDetail.get("cbl_LeafNumber").isJsonNull() ? "" : objectBSDetail.get("cbl_LeafNumber").getAsString());
                                contentValuesNew.put("status", objectBSDetail.get("LeafStatus") == null || objectBSDetail.get("LeafStatus").isJsonNull() ? "" : objectBSDetail.get("LeafStatus").getAsString());
                                contentValuesNew.put("is_checked", objectBSDetail.get("IsCheckedLeaf") == null || objectBSDetail.get("IsCheckedLeaf").isJsonNull() ? "" : objectBSDetail.get("IsCheckedLeaf").getAsString());
                                int updatedCount2 = db.update("tb_Book_Leaf_Customer_Details", contentValuesNew, "cus_ID = " + object.get("cac_cus_ID") + " and cbl_cpm_ID = " + object.get("cac_cpm_ID") + " and cbl_cpb_ID = " + objectBSDetail.get("cbl_cpb_ID") +" and cbl_ID = " + objectBSDetail.get("cbl_ID") +"", null);

                                if(updatedCount2 <= 0) {
                                    db.insert("tb_Book_Leaf_Customer_Details", null, contentValuesNew);
                                }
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

    public static int insertAllSerial(ArrayList<SerialArrayList> model,String transaction_id) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where cus_id = " + model.get(i).getCus_ID() + " and cpb_cpd_ID = "+model.get(i).getCpb_Cpd_ID() + " and cpb_ID = '"+model.get(i).getCpb_ID()+ "'");
                values.put(CUS_ID, model.get(i).getCus_ID());
                values.put(TRANSACTION_ID, transaction_id);
                values.put(CPB_ID, model.get(i).getCpb_ID());
                values.put(CPB_CPM_ID, model.get(i).getCpb_Cpm_ID());
                values.put(CPB_BOOKNUMBER, model.get(i).getCpb_BookNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED,model.get(i).getIsChecked());

                insertNo = (int) db.insert(TABLE_BOOK_DETAILS, null, values);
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

    @SuppressLint("Range")
    public static ArrayList<CouponCollectionDataModel> getAllBookDetailsData() {

        ArrayList<CouponCollectionDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CPB_CPH_ID)));
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByID(String cpdId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cpb_cpd_ID="+cpdId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));  //bookid
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));   //coupid
                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CPB_CPD_ID))); //detail id
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByHeaderID(String cphId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cph_ID="+cphId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));  //bookid
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));   //coupid
                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CPB_CPD_ID))); //detail id
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByHeaderIDwithchecked(String cphId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where is_checked='Y'and  CUS_ID="+cphId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setCus_ID(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));  //bookid
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));   //coupid
                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CPB_CPD_ID))); //detail id
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void updateBookCheckedStatus(String pkey,String status) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CUS_ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBookCheckedStatusByDetailid(String pkey,String status) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CUS_ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    @SuppressLint("Range")
    public static ArrayList<CouponCollectionDataModel> getAllVanstockforcustomerActive(String cusid) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "select count(*) as qty,c.cpb_cpm_id,c.cpb_ID,c.cpb_BookNumber,m.cpm_code,m.cpm_Name,m.leaf_count,m.cpm_Image,m.cpm_ArName from " +
                "tb_Book_Customer_Details c inner join tb_Coupon_Master m on m.cpm_id=c.cpb_cpm_id "+
                " where c.cus_id="+cusid+"  "+
                " group by  c.cpb_cpm_id,m.cpm_code,m.cpm_Name,m.leaf_count";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpb_cpm_ID")));
                data.setCount(cursor.getString(cursor.getColumnIndex("qty")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                data.setLeaf_count(cursor.getString(cursor.getColumnIndex("leaf_count")));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpb_ID")));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setCpm_Image(cursor.getString(cursor.getColumnIndex("cpm_Image")));
                data.setCpm_ArName(cursor.getString(cursor.getColumnIndex("cpm_ArName")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    @SuppressLint("Range")
    public static ArrayList<StockDataModel> getAllVanstockforcustomer(String cusid) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "select count(*) as qty,c.cpb_cpm_id,m.cpm_code,m.cpm_Name,m.cpm_Image,m.cpm_ArName from " +
                "tb_Book_Customer_Details c inner join tb_Coupon_Master m on m.cpm_id=c.cpb_cpm_id "+
        " where c.cus_id="+cusid+"  "+
        " group by  c.cpb_cpm_id,m.cpm_code,m.cpm_Name";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                StockDataModel data = new StockDataModel();
                data.setItem_id(cursor.getString(cursor.getColumnIndex("cpb_cpm_ID")));
                data.setQuantity(cursor.getString(cursor.getColumnIndex("qty")));
                data.setItemName(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                data.setItemImg(cursor.getString(cursor.getColumnIndex("cpm_Image")));
                data.setItemNameAR(cursor.getString(cursor.getColumnIndex("cpm_ArName")));


                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    @SuppressLint("Range")
    public static ArrayList<CustomerCouponDatamodel> getAllVanStockEmptBottleCouponItemDetailsBycust(String cpm_Id, String cus_id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
        String selectQuery = "select ifnull(d.h_uom_qty,'0') as h_uom_qty,A.qty,A.cpb_cpm_ID as cpm_id,M.cpm_Name,B.itemID,ri.prd_name, ifnull(s.quantity,'0') as quantity from " +
                "(select count(*) as qty,c.cpb_cpm_ID  from tb_Book_Customer_Details c where c.cus_id="+cus_id+" and  c.cpb_cpm_ID="+cpm_Id+" " +
                " group by  c.cpb_cpm_id) A " +
                " inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID " +
                " inner join tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID " +
                " INNER JOIN tb_Route_Items ri ON ri.prd_id = B.itemID  " +
                " left outer join tb_trxndetail d on d.cld_itm_id=B.itemID "+
                "             inner join tb_Stock s on s.itm_id=b.itemID" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("itemID")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setCaseqty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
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

    @SuppressLint("Range")
    public static ArrayList<CustomerCouponDatamodel> getAllVanStockEmptBottleCouponRbCountItemDetailsBycust(String cpm_Id, String cus_id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
//        String selectQuery = "SELECT IFNULL(d.h_uom_qty, '0') AS h_uom_qty, " +
//                "A.qty, " +
//                "A.cpb_cpm_ID AS cpm_id, " +
//                "M.cpm_Name, " +
//                "B.itemID, " +
//                "rb.Net_Sale_Qty, " +
//                "ri.prd_name,ri.prd_code, " +
//                "IFNULL(s.quantity, '0') AS quantity " +
//                "FROM (SELECT COUNT(*) AS qty, c.cpb_cpm_ID, c.cus_ID " +
//                "      FROM tb_Book_Customer_Details c " +
//                "      WHERE c.cus_ID = " + cus_id + " AND c.cpb_cpm_ID = " + cpm_Id + " " +
//                "      GROUP BY c.cpb_cpm_id) A " +
//                "INNER JOIN tb_Coupon_Master M ON M.cpm_id = A.cpb_cpm_ID " +
//                "INNER JOIN tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID " +
//                "INNER JOIN tb_RB_Coupon_Count rb ON rb.PrdId = B.itemID AND rb.CusId = A.cus_ID " +  // Use A.cus_ID here
//                "INNER JOIN tb_Route_Items ri ON ri.prd_id = B.itemID " +
//                "LEFT OUTER JOIN tb_trxndetail d ON d.cld_itm_id = B.itemID " +
//                "INNER JOIN tb_Stock s ON s.itm_id = B.itemID";
        String  selectQuery = "SELECT cp.* ,\n" +
                " ri.prd_name, " +
                "ri.prd_code, " +
                "ri.prd_NameArabic , COALESCE(rbA.qty, '0') AS qty "+
                "FROM tb_CouponSecurityDetail cp\n" +
                "INNER JOIN tb_Route_Items ri \n" +
                "       ON cp.prdId = ri.prd_id\n" +
                "LEFT JOIN ( " +
                "        SELECT item_id, SUM(ret_qty) AS qty " +
                "        FROM tb_ReturnEmptyBottleApproval " +
                "        GROUP BY item_id " +
                ") rbA " +
                "       ON cp.prdId = rbA.item_id\n" +
                "WHERE ri.prd_EnableSecurityDeposit = 'Y'\n" +
                "  AND ri.prd_EnableRb = 'Y' AND cp.cusID=" + cus_id + "  ";
        Log.d("CopnEmp",selectQuery);

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("prdId")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setPrd_NameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                // data.setCaseqty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                // data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpm_id")));
                // data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                // data.setVanStock(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setRbCount(cursor.getString(cursor.getColumnIndex("Quantity")));
                data.setDepositValue(cursor.getString(cursor.getColumnIndex("DepositValue")));
                data.setCes_Inv_ID(cursor.getString(cursor.getColumnIndex("ces_Inv_ID")));
                data.setInv_InvoiceID(cursor.getString(cursor.getColumnIndex("inv_InvoiceID")));
                //data.setCpm_ArName(cursor.getString(cursor.getColumnIndex("cpm_ArName")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();


        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<CustomerCouponDatamodel> getAllVanStockCouponItemDetailsBycust(String cpm_Id, String cusid, String payType) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
//        String selectQuery = "select distinct A.qty,A.cpb_cpm_ID as cpm_id,M.cpm_ArName,M.cpm_Name,B.itemID,ri.prd_code,ri.prd_name,ri.prd_NameArabic,ifnull(bq.h_uom_qty,'0') as enter_qty, ifnull(s.quantity,'0') as quantity from " +
//                "(select count(*) as qty,c.cpb_cpm_ID  from tb_Book_Customer_Details c where c.cus_id="+cus_id+" and  c.cpb_cpm_ID="+cpm_Id+" " +
//                " group by  c.cpb_cpm_id) A " +
//                " inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID " +
//                " inner join tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID " +
//                " INNER JOIN tb_Route_Items ri ON ri.prd_id = B.itemID  " +
//                " LEFT JOIN tb_Book_Sales_Temp_Qty bq ON bq.cld_itm_id = B.itemID  " +
//                " inner join tb_Stock s on s.itm_id=b.itemID" ;



        String newQuery = "CREATE TABLE TEMPSpecialPrice AS  WITH MaxStartDates AS ( "+
                " SELECT "+
                " prd_id, "+
                "   pld_uom_ID, "+
                "  MAX(h.StartDate_new) AS MaxStartDate "+
                " FROM "+
                " tb_cus_secial_price_header h "+
                " INNER JOIN "+
                " tb_cus_special_price_detail ci "+
                " ON ci.crp_prh_id = h.prh_id "+
                " WHERE "+
                " h.rcs_cus_id = "+cusid+" "+
                " AND prh_paymode = '"+payType+"' "+
                " GROUP BY "+
                " prd_id, "+
                " pld_uom_ID "+
                " ) "+
                " SELECT  "+
                " ci.prd_id, "+
                "       ci.pld_uom_ID, "+
                "      h.prh_paymode, "+
                "     ci.pld_returnprice, "+
                "    ci.pld_price, "+
                "   h.StartDate_new "+
                "FROM "+
                "tb_cus_secial_price_header h "+
                "INNER JOIN "+
                "tb_cus_special_price_detail ci "+
                "ON ci.crp_prh_id = h.prh_id "+
                "INNER JOIN "+
                "MaxStartDates ms "+
                "ON h.StartDate_new = ms.MaxStartDate "+
                "AND ci.prd_id = ms.prd_id "+
                "AND ci.pld_uom_ID = ms.pld_uom_ID "+
                "WHERE "+
                "h.rcs_cus_id = "+cusid+" "+
                "AND h.prh_paymode = '"+payType+"'";


        String secondQuery =  "CREATE TABLE FinalItemPrice AS " +
                "SELECT DISTINCT rop_prd_id prd_ID , IM.pru_uom_id,ifnull(IM.pld_price,IM.pru_price) as pru_price,ifnull(IM.pld_return_price,IM.pru_return_price) as pru_return_price " +
                "from " +
                "( select A.rop_prd_id,A.pru_uom_id,A.cashtype,A.pru_IsDefault,A.pru_upc,A.pru_price,A.pru_return_price,B.pld_returnprice as pld_return_price , B.pld_price " +
                " from " +
                " ( select rop_prd_id,pru_uom_id, '"+payType+"' 'cashtype',pru_IsDefault,pru_upc,pru_price,pru_return_price from tb_Route_Items_Sel_UOM " +
                " ) A " +
                " left outer join TEMPSpecialPrice B " +
                " ON B.prd_id=A.rop_prd_id " +
                " and B.pld_uom_ID=A.pru_uom_id  and B.prh_paymode=A.cashtype   )IM " +
                " inner join  tb_ItemUOM B ON  B.uom_id = IM.pru_uom_id " +
                //" group by pru_uom_id,pru_price "+
                " order by cast(IM.pru_upc as int) desc ";



//        String selectQuery = "select distinct A.qty,A.cpb_cpm_ID as cpm_id,M.cpm_ArName,M.cpm_Name,B.itemID,ri.prd_code,ri.prd_name,ri.prd_NameArabic,ifnull(bq.h_uom_qty,'0') as enter_qty, ifnull(s.quantity,'0') as quantity from " +
//                "(select count(*) as qty,c.cpb_cpm_ID  from tb_Book_Customer_Details c where c.cus_id="+cusid+" and  c.cpb_cpm_ID="+cpm_Id+" " +
//                " group by  c.cpb_cpm_id) A " +
//                " inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID " +
//                " inner join tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID " +
//                " INNER JOIN tb_Route_Items ri ON ri.prd_id = B.itemID  " +
//                " LEFT JOIN tb_Book_Sales_Temp_Qty bq ON bq.cld_itm_id = B.itemID  " +
//                " inner join tb_Stock s on s.itm_id=b.itemID" +
//
//                " INNER JOIN tb_cus_map_detail cus \n" +
//                "    ON cus.prd_id = B.itemID\n" +
//                "INNER JOIN tb_cus_map_header ch \n" +
//                "    ON ch.cpm_pmg_id = cus.cpm_pmg_id\n" +
//                "WHERE ch.cus_id = "+cusid+" " ;
//


         String selectQuery = "select distinct A.qty,A.cpb_cpm_ID as cpm_id,M.cpm_ArName,M.cpm_Name,B.itemID,\n" +
                 "ri.prd_code,ri.prd_ItemLongDesc,ri.pru_upc,ri.pru_uom_id, IFNULL(fp.pru_price, ri.pru_price) AS pru_price,\n" +
                 " ifnull(bq.h_uom_qty,'0') as enter_qty, \n" +
                 "ifnull(s.quantity,'0') as quantity from (select count(*) as qty,c.cpb_cpm_ID  from tb_Book_Customer_Details c where c.cus_id="+cusid+" and  \n" +
                 "c.cpb_cpm_ID="+cpm_Id+" group by  c.cpb_cpm_id) A  inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID  inner join tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID \n" +
                 "INNER JOIN (\n" +
                 "    SELECT r1.*\n" +
                 "    FROM tb_Route_Items_Sel_UOM r1\n" +
                 "    JOIN (\n" +
                 "        SELECT rop_prd_id, MIN(pru_upc) AS min_upc\n" +
                 "        FROM tb_Route_Items_Sel_UOM\n" +
                 "        GROUP BY rop_prd_id\n" +
                 "    ) r2 \n" +
                 "    ON r1.rop_prd_id = r2.rop_prd_id AND r1.pru_upc = r2.min_upc\n" +
                 ") ri ON ri.rop_prd_id = B.itemID  \n" +
                 "\n" +
                 "\n" +
                 " \n" +
                 " LEFT JOIN finalItemPrice fp \n" +
                 "    ON fp.prd_ID = B.itemID AND fp.pru_uom_id = ri.pru_uom_id\n" +
                 " \n" +
                 " LEFT JOIN tb_Book_Sales_Temp_Qty bq ON bq.cld_itm_id = B.itemID \n" +
                 " inner join tb_Stock s on s.itm_id=b.itemID INNER JOIN tb_cus_map_detail cus \n" +
                 "        ON cus.prd_id = B.itemID\n" +
                 "    INNER JOIN tb_cus_map_header ch \n" +
                 "        ON ch.cpm_pmg_id = cus.cpm_pmg_id\n" +
                 "    WHERE ch.cus_id = "+cusid+" ";







        String dropQuery1 = "drop table TEMPSpecialPrice";
        String dropQuery2 = "drop table FinalItemPrice";
        Log.d("newQuery",newQuery);
        Log.d("secondQuery",secondQuery);
        Log.d("selectQuery",selectQuery);

       // Log.d("selectQuery",selectQuery);

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor=null;
        db.beginTransaction();
        try {
            db.execSQL(newQuery);
            db.execSQL(secondQuery);
            cursor = db.rawQuery(selectQuery, null);
            db.setTransactionSuccessful();

        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        finally {
            db.endTransaction();
        }

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setPrd_ID(cursor.getString(cursor.getColumnIndex("itemID")));
                data.setPrd_Name(cursor.getString(cursor.getColumnIndex("prd_ItemLongDesc")));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setUomID(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                data.setPrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setQty(cursor.getString(cursor.getColumnIndex("qty")));
                data.setEnteredqty(cursor.getString(cursor.getColumnIndex("enter_qty")));
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpm_id")));
                data.setCpm_Name(cursor.getString(cursor.getColumnIndex("cpm_Name")));
                data.setVanStock(cursor.getString(cursor.getColumnIndex("quantity")));
               // data.setPrd_NameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCpm_ArName(cursor.getString(cursor.getColumnIndex("cpm_ArName")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        try{
            db.execSQL(dropQuery1);
            db.execSQL(dropQuery2);
        }
        catch (Exception e){
            Log.d("exception",String.valueOf(e));
        }
        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<CustomerCouponDatamodel> getCouponBookDetailsBycust(String cpm_Id, String cus_id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
        String selectQuery = "select A.cpb_cpm_ID as cpm_ID,A.cpb_ID,A.cpb_BookNumber,'N' as is_checked,M.cpm_Name  from tb_Book_Customer_Details A "+
        " inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID  "+
       " where A.cus_id="+cus_id+" and  A.cpb_cpm_ID="+cpm_Id+" ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCouponDatamodel data = new CustomerCouponDatamodel();
                data.setBookid(cursor.getString(cursor.getColumnIndex("cpb_ID")));
                data.setBookname(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                data.setCpm_ID(cursor.getString(cursor.getColumnIndex("cpm_ID")));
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

    public static void deletedata(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                String sql="delete from "+ TABLE_BOOK_DETAILS +" where   cpb_ID = '"+model.get(i).getCpb_ID()+ "'";
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where   cpb_ID = '"+model.get(i).getCpb_ID()+ "'");
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

    }

    public static void deletedataNew() {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            //for (int i = 0; i < model.size(); i++) {
              //  ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                String sql="delete from tb_Book_Customer_Details  where   cpb_ID  not in(select cbl_cpb_ID from " +
                        "tb_Book_Leaf_Customer_Details  )";
                db.execSQL("delete from tb_Book_Customer_Details  where   cpb_ID  not in(select cbl_cpb_ID from " +
                        " tb_Book_Leaf_Customer_Details  )");
            //}
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

    }

    @SuppressLint("Range")
    public static ArrayList<SerialArrayList> getAllBookDetailsDataList() {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + "  ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialArrayList data = new SerialArrayList();
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CPB_CPH_ID)));
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CPB_ID)));  //bookid
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CPB_CPM_ID)));   //coupid
                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CPB_CPD_ID))); //detail id
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex(CPB_BOOKNUMBER)));
                data.setIsChecked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static ArrayList<CouponCollectionDataModel> getAllCouponBookforcustomerActive(String cusid, String CpmId) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "SELECT cpb_BookNumber,cpb_ID from tb_Book_Customer_Details  c inner join tb_Coupon_Master m on m.cpm_id=c.cpb_cpm_ID  where c.cus_id="+cusid+ " and c.cpb_cpm_ID=" +CpmId+ " ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CouponCollectionDataModel data = new CouponCollectionDataModel();
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex("cpb_ID")));
                data.setCpb_BookNumber(cursor.getString(cursor.getColumnIndex("cpb_BookNumber")));
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }
    public static int getBookCount(String bookId) {
        int count = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_BOOK_DETAILS +" WHERE " +  CPB_ID + "= ? ";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{bookId});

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









}
