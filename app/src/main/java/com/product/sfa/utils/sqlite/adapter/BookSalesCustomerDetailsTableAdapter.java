package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;


public class BookSalesCustomerDetailsTableAdapter {

    private static final String TAG = "DBBookSalesCustomerDetailsTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_DETAILS = "tb_Book_Sales_Customer_Details";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";
    private static final String CUS_ID = "cus_ID";  //cus id
    private static final String CPB_ID = "cpb_ID";  //book id
    private static final String CPB_CPH_ID = "cpb_cph_ID"; // cupon header and detail id
    private static final String CPB_CPM_ID = "cpb_cpm_ID";  //coupon id
    private static final String CPB_CPD_ID = "cpb_cpd_ID";  //detail  id
    private static final String CPB_BOOKNUMBER = "cpb_BookNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String STATUS = "status";
    private static final String CLD_CLR_ID = "cld_clr_id";



    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CPH_ID + " TEXT,"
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

    public static int insertAllBookDetails(CouponCollectionDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
                ContentValues values = new ContentValues();
               values.put(CUS_ID, model.getCph_ID());
                values.put(CPB_ID, model.getCpb_ID());
                values.put(CPB_CPH_ID, model.getCpb_Cph_ID());
                values.put(CPB_CPM_ID, model.getCpb_Cpm_ID());
                values.put(CPB_CPD_ID, model.getCpb_Cpd_ID());
                values.put(CPB_BOOKNUMBER, model.getCpb_BookNumber());
                values.put(STATUS, model.getStatus());
                values.put(IS_CHECKED, model.getIs_checked());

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

    public static int insertAllSerial(ArrayList<SerialArrayList> model,String pkey) {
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
                values.put(CLD_CLR_ID, pkey);
                values.put(CUS_ID, model.get(i).getCus_ID());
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



    public static ArrayList<StockDataModel> getAllVanstockforcustomer(String cusid) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_STOCK ;
        String selectQuery = "select count(*) as qty,c.cpb_cpm_id,m.cpm_code,m.cpm_Name from " +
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
                list.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return list;
    }

    public static ArrayList<CustomerCouponDatamodel> getAllVanStockCouponItemDetailsBycust(String cpm_Id, String cus_id) {
        ArrayList<CustomerCouponDatamodel> model = new ArrayList<>();
//        String selectQuery="";
        String selectQuery = "select A.qty,A.cpb_cpm_ID as cpm_id,M.cpm_Name,B.itemID,ri.prd_name, ifnull(s.quantity,'0') as quantity from " +
                "(select count(*) as qty,c.cpb_cpm_ID  from tb_Book_Customer_Details c where c.cus_id="+cus_id+" and  c.cpb_cpm_ID="+cpm_Id+" " +
                " group by  c.cpb_cpm_id) A " +
                " inner join tb_Coupon_Master M on M.cpm_id=A.cpb_cpm_ID " +
                " inner join tb_Coupon_Item_Mapping B ON B.cpm_id = A.cpb_cpm_ID " +
                " INNER JOIN tb_Route_Items ri ON ri.prd_id = B.itemID  " +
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

    public static ArrayList<SerialArrayList>getCouponBookData(String headId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS +" WHERE " + CLD_CLR_ID  + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headId});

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





}
