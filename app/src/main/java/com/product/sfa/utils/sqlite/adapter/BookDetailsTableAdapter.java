package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class BookDetailsTableAdapter {

    private static final String TAG = "DBBookDetailsTableAdapters";

    //Table Name
    private static final String TABLE_BOOK_DETAILS = "tb_Book_Details";
    //Columns
    private static final String ID = "id";
    private static final String CPH_ID = "cph_ID";
    private static final String CPB_ID = "cpb_ID";  //book id
    private static final String CPB_CPH_ID = "cpb_cph_ID"; // cupon header and detail id
    private static final String CPB_CPM_ID = "cpb_cpm_ID";  //coupon id
    private static final String CPB_CPD_ID = "cpb_cpd_ID";  //detail  id
    private static final String CPB_BOOKNUMBER = "cpb_BookNumber";
    private static final String IS_CHECKED = "is_checked";
    private static final String ADJ_CHECKED = "adj_checked";
    private static final String OFFLOAD_CHECKED = "offload_checked";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_BOOK_DETAILS_TABLE = "CREATE TABLE " + TABLE_BOOK_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CPH_ID + " TEXT,"
            + CPB_ID + " TEXT,"
            + CPB_CPH_ID + " TEXT,"
            + CPB_CPD_ID + " TEXT,"
            + CPB_CPM_ID + " TEXT,"
            + CPB_BOOKNUMBER + " TEXT,"
            + STATUS + " TEXT,"
            + IS_CHECKED + " TEXT,"
            + OFFLOAD_CHECKED + " TEXT,"
            + ADJ_CHECKED + " TEXT"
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

    public static int insertAllSerial(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
//                db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where item_id = "+model.get(i).getItemId()+" and batch_no = "  + model.get(i).getBatch_Code()
//                        +" and dsp_id = "  + model.get(i).getDspId());
                //db.execSQL("delete from "+ TABLE_LOAD_IN_BATCH +" where dsp_id = "  + model.get(i).getDspId());
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where cpb_cph_ID = " + model.get(i).getCpb_Cph_ID() + " and cpb_cpd_ID = "+model.get(i).getCpb_Cpd_ID() + " and cpb_ID = '"+model.get(i).getCpb_ID()+ "'");
                values.put(CPH_ID, model.get(i).getCpb_Cph_ID());
                values.put(CPB_ID, model.get(i).getCpb_ID());
                values.put(CPB_CPH_ID, model.get(i).getCpb_Cph_ID());
                values.put(CPB_CPD_ID, model.get(i).getCpb_Cpd_ID());
                values.put(CPB_CPM_ID, model.get(i).getCpb_Cpm_ID());
                values.put(CPB_BOOKNUMBER, model.get(i).getCpb_BookNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
                values.put(ADJ_CHECKED, "N");
                values.put(OFFLOAD_CHECKED, "N");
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
                String sql="delete from "+ TABLE_BOOK_DETAILS +" where  cpb_cpd_ID = "+model.get(i).getCpb_Cpd_ID() + " and cpb_ID = '"+model.get(i).getCpb_ID()+ "'";
                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where  cpb_cpd_ID = "+model.get(i).getCpb_Cpd_ID() + " and cpb_ID = '"+model.get(i).getCpb_ID()+ "'");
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
                data.setCpb_Cph_ID(cursor.getString(cursor.getColumnIndex(CPB_CPH_ID)));
                data.setCph_ID(cursor.getString(cursor.getColumnIndex(CPH_ID)));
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



    public static ArrayList<SerialArrayList> getAllBookDetailsDataByID(String cpdId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cpb_cpd_ID="+cpdId+" ";  //and Is_Checked='Y'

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
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByHeaderID(String cphId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where  cph_ID="+cphId+" ";  //and Is_Checked='Y'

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
    public static ArrayList<SerialArrayList> getAllBookDetailsDataByHeaderIDwithchecked(String cphId) {

        ArrayList<SerialArrayList> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_BOOK_DETAILS + " Where is_checked='Y'and  cph_ID="+cphId+" ";  //and Is_Checked='Y'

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


    public static void updateBookCheckedStatus(String pkey,String status) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CPB_ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateBookCheckedStatusUpdate(String pkey, String inHand, String adjStatus, String offloadStatus) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            String sql = "UPDATE " + TABLE_BOOK_DETAILS + " SET "
                    + IS_CHECKED + " = '" + inHand + "', "
                    + ADJ_CHECKED + " = '" + adjStatus + "', "
                    + OFFLOAD_CHECKED + " = '" + offloadStatus + "' "
                    + "WHERE " + CPB_ID + " = " + pkey;
            db.execSQL(sql);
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
            db.execSQL("UPDATE " + TABLE_BOOK_DETAILS + " SET IS_CHECKED = '"+status+"'  WHERE CPB_CPD_ID = " + pkey + "");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertBookDetails(ArrayList<SerialArrayList> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                String sql = "DELETE FROM " + TABLE_BOOK_DETAILS + " WHERE cpb_cph_ID = ? AND cpb_cpd_ID = ? AND cpb_ID = ?";
                db.execSQL(sql, new Object[]{model.get(i).getCpb_Cph_ID(), model.get(i).getCpb_Cpd_ID() ,model.get(i).getCpb_ID()});
//                db.execSQL("delete from "+ TABLE_BOOK_DETAILS +" where cpb_cph_ID = " + model.get(i).getCpb_Cph_ID() + " and cpb_cpd_ID = "+model.get(i).getCpb_Cpd_ID() + " and cpb_ID = '"+model.get(i).getCpb_ID()+ "'");
                values.put(CPH_ID, model.get(i).getCph_ID());
                values.put(CPB_ID, model.get(i).getCpb_ID());
                values.put(CPB_CPH_ID, model.get(i).getCpb_Cph_ID());
                values.put(CPB_CPD_ID, model.get(i).getCpb_Cpd_ID());
                values.put(CPB_CPM_ID, model.get(i).getCpb_Cpm_ID());
                values.put(CPB_BOOKNUMBER, model.get(i).getCpb_BookNumber());
                values.put(STATUS, model.get(i).getStatus());
                values.put(IS_CHECKED, model.get(i).getIsChecked());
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
