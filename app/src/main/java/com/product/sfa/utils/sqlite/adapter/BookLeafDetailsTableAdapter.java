package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class BookLeafDetailsTableAdapter {

    private static final String TAG = "DBBookLeafDetailsTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_DETAILS = "tb_Book_Leaf_Details";
    //Columns
    private static final String ID = "id";
    private static final String CBL_ID = "cbl_ID";
    private static final String CBL_CPB_ID = "cbl_cpb_ID";  //book id
    private static final String CBL_CPH_ID = "cbl_cph_ID"; // cupon header and detail id
    private static final String CBL_CPM_ID = "cbl_cpm_ID";  //coupon id
    private static final String CBL_CPD_ID = "cbl_cpd_ID";  //detail  id
    private static final String CBL_LEAFNUMBER = "cbl_LeafNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CBL_ID + " TEXT,"
            + CBL_CPH_ID + " TEXT,"
            + CBL_CPD_ID + " TEXT,"
            + CBL_CPB_ID + " TEXT,"
            + CBL_CPM_ID + " TEXT,"
            + CBL_LEAFNUMBER + " TEXT,"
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
               // values.put(CPH_ID, model.getCph_ID());
                values.put(CBL_ID, model.getCpb_ID());
                values.put(CBL_CPH_ID, model.getCpb_Cph_ID());
                values.put(CBL_CPD_ID, model.getCpb_Cpm_ID());
                values.put(CBL_CPB_ID, model.getCpb_Cpd_ID());
                values.put(CBL_CPM_ID, model.getCpb_Cpd_ID());
                values.put(CBL_LEAFNUMBER, model.getCpb_BookNumber());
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

    public static int insertAllSerialLeaf(ArrayList<SerialLeafArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where cbl_cph_ID = " + model.get(i).getCbl_Cph_ID() + " and cbl_cpd_ID = "+model.get(i).getCbl_Cpd_ID() + " and cbl_cpb_ID = '"+model.get(i).getCbl_Cpb_ID()+ "' " +
                        " and  cbl_ID = '"+model.get(i).getCbl_ID()+ "' ");
                values.put(CBL_ID, model.get(i).getCbl_ID());
                values.put(CBL_CPH_ID, model.get(i).getCbl_Cph_ID());
                values.put(CBL_CPD_ID, model.get(i).getCbl_Cpd_ID());
                values.put(CBL_CPB_ID, model.get(i).getCbl_Cpb_ID());
                values.put(CBL_CPM_ID, model.get(i).getCbl_Cpm_ID());
                values.put(CBL_LEAFNUMBER, model.get(i).getCbl_LeafNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsCheckedLeaf());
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
    public static int countSerialLeaf(ArrayList<SerialLeafArrayList> model) {
        int insertCount = 0; // This will count the number of successful inserts
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from " + TABLE_BOOK_DETAILS + " where cbl_cph_ID = " + model.get(i).getCbl_Cph_ID()
                        + " and cbl_cpd_ID = " + model.get(i).getCbl_Cpd_ID()
                        + " and cbl_cpb_ID = '" + model.get(i).getCbl_Cpb_ID() + "' "
                        + " and cbl_ID = '" + model.get(i).getCbl_ID() + "' ");

                values.put(CBL_ID, model.get(i).getCbl_ID());
                values.put(CBL_CPH_ID, model.get(i).getCbl_Cph_ID());
                values.put(CBL_CPD_ID, model.get(i).getCbl_Cpd_ID());
                values.put(CBL_CPB_ID, model.get(i).getCbl_Cpb_ID());
                values.put(CBL_CPM_ID, model.get(i).getCbl_Cpm_ID());
                values.put(CBL_LEAFNUMBER, model.get(i).getCbl_LeafNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsCheckedLeaf());

                long result = db.insert(TABLE_BOOK_DETAILS, null, values);
                if (result != -1) {
                    insertCount++; // Increment the count if the insert was successful
                }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertCount; // Return the count of successful inserts
    }


    public static void deletedata(ArrayList<SerialLeafArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where  cbl_cpd_ID = "+model.get(i).getCbl_Cpd_ID() + " and cbl_cpb_ID = '"+model.get(i).getCbl_Cpb_ID()+ "' " +
                        " and  cbl_ID = '"+model.get(i).getCbl_ID()+ "' ");

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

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
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CBL_CPH_ID)));
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //leafid
                data.setCpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCpb_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCpb_Cpd_ID(cursor.getString(cursor.getColumnIndex(CBL_CPD_ID))); //detail id
                data.setCbl_BookLeaf(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIs_checked(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SerialLeafArrayList> getAllBookDetailsDataList() {

        ArrayList<SerialLeafArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " ORDER BY " + ID + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialLeafArrayList data = new SerialLeafArrayList();
                data.setCbl_Cph_ID(cursor.getString(cursor.getColumnIndex(CBL_CPH_ID)));
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //leafid
                data.setCbl_Cpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCbl_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCbl_Cpd_ID(cursor.getString(cursor.getColumnIndex(CBL_CPD_ID))); //detail id
                data.setCbl_LeafNumber(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIsCheckedLeaf(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SerialLeafArrayList> getAllBookLeafDetailsDataByID(String cpbId) {

        ArrayList<SerialLeafArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cbl_cpb_ID="+cpbId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialLeafArrayList data = new SerialLeafArrayList();
                data.setCbl_Cph_ID(cursor.getString(cursor.getColumnIndex(CBL_CPH_ID)));
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //leafid
                data.setCbl_Cpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCbl_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCbl_Cpd_ID(cursor.getString(cursor.getColumnIndex(CBL_CPD_ID))); //detail id
                data.setCbl_LeafNumber(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIsCheckedLeaf(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<SerialLeafArrayList> getAllBookDetailsDataByHeaderID(String cphId) {

        ArrayList<SerialLeafArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cbl_cpb_ID="+cphId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialLeafArrayList data = new SerialLeafArrayList();
                data.setCbl_Cph_ID(cursor.getString(cursor.getColumnIndex(CBL_CPH_ID)));
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //bookid
                data.setCbl_Cpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCbl_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCbl_Cpd_ID(cursor.getString(cursor.getColumnIndex(CBL_CPD_ID))); //detail id
                data.setCbl_LeafNumber(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIsCheckedLeaf(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
                data.setStatus(cursor.getString(cursor.getColumnIndex(STATUS)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<SerialLeafArrayList> getAllBookDetailsDataByHeaderIDWithchecked(String cphId) {

        ArrayList<SerialLeafArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where   cbl_cph_ID="+cphId+" ";  //and Is_Checked='Y'

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SerialLeafArrayList data = new SerialLeafArrayList();
                data.setCbl_Cph_ID(cursor.getString(cursor.getColumnIndex(CBL_CPH_ID)));
                data.setCbl_ID(cursor.getString(cursor.getColumnIndex(CBL_ID)));  //bookid
                data.setCbl_Cpb_ID(cursor.getString(cursor.getColumnIndex(CBL_CPB_ID)));  //bookid
                data.setCbl_Cpm_ID(cursor.getString(cursor.getColumnIndex(CBL_CPM_ID)));   //coupid
                data.setCbl_Cpd_ID(cursor.getString(cursor.getColumnIndex(CBL_CPD_ID))); //detail id
                data.setCbl_LeafNumber(cursor.getString(cursor.getColumnIndex(CBL_LEAFNUMBER)));
                data.setIsCheckedLeaf(cursor.getString(cursor.getColumnIndex(IS_CHECKED)));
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
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CBL_CPB_ID = " + pkey + "");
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
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CBL_CPD_ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    //insertion after clearing app and startday
    public static int insertBookLeafDetails(ArrayList<SerialLeafArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                String sql = "DELETE FROM " + TABLE_BOOK_DETAILS + " WHERE cbl_cph_ID = ? AND cbl_cpd_ID = ? AND cbl_cpb_ID = ? AND cbl_ID = ?";
                db.execSQL(sql, new Object[]{model.get(i).getCbl_Cph_ID(), model.get(i).getCbl_Cpd_ID() ,model.get(i).getCbl_Cpb_ID() ,model.get(i).getCbl_ID()});
                values.put(CBL_ID, model.get(i).getCbl_ID());
                values.put(CBL_CPH_ID, model.get(i).getCbl_Cph_ID());
                values.put(CBL_CPD_ID, model.get(i).getCbl_Cpd_ID());
                values.put(CBL_CPB_ID, model.get(i).getCbl_Cpb_ID());
                values.put(CBL_CPM_ID, model.get(i).getCbl_Cpm_ID());
                values.put(CBL_LEAFNUMBER, model.get(i).getCbl_LeafNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsCheckedLeaf());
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

}
