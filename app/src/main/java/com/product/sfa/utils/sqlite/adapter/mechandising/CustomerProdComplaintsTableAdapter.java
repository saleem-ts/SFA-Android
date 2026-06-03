package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;

import java.util.ArrayList;

public class CustomerProdComplaintsTableAdapter {

    private static final String TAG = "logValue";


    private static final String TABLE_CUSTOMER_PRODUCT_COMPLAINTS = "tb_Customer_Product_Complaints";


    // Column names for Products Complaints
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String GEN_COMP_ID = "gen_Comp_ID";
    private static final String P_COMP_CUS_ID = "pComp_Cus_ID";
    private static final String P_COMP_CUS_NAME = "pComp_Cus_Name";
    private static final String P_COMP_CUS_MOB = "pComp_Cus_Mob";
    private static final String P_COMP_USR_ID = "pComp_Usr_ID";
    private static final String P_COMP_DPH_ID = "pComp_Dph_ID";
    private static final String P_COMP_COMP_ID = "pComp_Comp_ID";
    private static final String P_COMP_COMP_NAME = "pComp_Comp_Name";
    private static final String P_COMP_PRD_ID = "pComp_PrdID";
    private static final String P_COMP_PRD_NAME = "pComp_Prd_Name";
    private static final String P_COMP_PRD_DATE = "pComp_PrdDate";
    private static final String P_COMP_BATCH_CODE = "pComp_Batch_Code";
    private static final String P_COMP_DESC = "pComp_Desc";
    private static final String SCT_CODE = "sct_code";
    private static final String BRD_NAME = "brd_name";
    private static final String CAT_NAME = "cat_name";
    private static final String SCT_NAME = "sct_name";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String BRD_NAME_AR = "brd_nameAr";
    private static final String CAT_NAME_AR = "cat_nameAr";
    private static final String SCT_NAME_AR = "sct_nameAr";

    // Create Table query


    private static final String CREATE_PRODUCT_COMPLAINTS_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT NOT NULL,"
            + GEN_COMP_ID + " INTEGER NOT NULL,"
            + P_COMP_CUS_ID + " TEXT NOT NULL,"
            + P_COMP_CUS_NAME + " TEXT NOT NULL,"
            + P_COMP_CUS_MOB + " TEXT NOT NULL,"
            + P_COMP_USR_ID + " TEXT NOT NULL,"
            + P_COMP_DPH_ID + " TEXT NOT NULL,"
            + P_COMP_COMP_ID + " TEXT NOT NULL,"
            + P_COMP_COMP_NAME + " TEXT NOT NULL,"
            + P_COMP_PRD_ID + " TEXT NOT NULL,"
            + P_COMP_PRD_NAME + " TEXT NOT NULL,"
            + P_COMP_PRD_DATE + " TEXT NOT NULL,"
            + P_COMP_BATCH_CODE + " TEXT NOT NULL,"
            + P_COMP_DESC + " TEXT NOT NULL,"
            + SCT_CODE + " TEXT NOT NULL,"
            + BRD_NAME + " TEXT NOT NULL,"
            + CAT_NAME + " TEXT NOT NULL,"
            + SCT_NAME + " TEXT NOT NULL,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + BRD_NAME_AR + " TEXT,"
            + CAT_NAME_AR + " TEXT,"
            + SCT_NAME_AR + " TEXT"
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
        Log.d(TAG, "CustomerProdComplaintsTableAdapter onCreate: worked");
        db.execSQL(CREATE_PRODUCT_COMPLAINTS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Log.d(TAG, "onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS);
        onCreate(db);
    }

    private static void alterAndAddTableQueryForProductComplaints(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertSingleProductComplaint(CustomerProdComplaintsDBModel data) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(P_COMP_CUS_ID, data.getpComp_Cus_ID());
        values.put(TRANSACTION_ID, data.getTransactionID());
        values.put(GEN_COMP_ID,data.getGenCompID());
        values.put(P_COMP_CUS_NAME, data.getpComp_Cus_Name());
        values.put(P_COMP_CUS_MOB, data.getpComp_Cus_Mob());
        values.put(P_COMP_USR_ID, data.getpComp_Usr_ID());
        values.put(P_COMP_DPH_ID, data.getpComp_Dph_ID());
        values.put(P_COMP_COMP_ID, data.getpComp_Comp_ID());
        values.put(P_COMP_COMP_NAME, data.getpComp_Comp_Name());
        values.put(P_COMP_PRD_ID, data.getpComp_PrdID());
        values.put(P_COMP_PRD_NAME, data.getpComp_PrdName());
        values.put(P_COMP_PRD_DATE, data.getpComp_PrdDate());
        values.put(P_COMP_BATCH_CODE, data.getpComp_Batch_Code());
        values.put(P_COMP_DESC, data.getpComp_Desc());
        values.put(STATUS, data.getStatusPrdComp());
        values.put(SCT_CODE, data.getSct_code());
        values.put(SCT_NAME, data.getSct_Name());
        values.put(BRD_NAME, data.getBrd_Name());
        values.put(CAT_NAME, data.getCat_Name());
        values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(CREATED_BY, LoginSharedPref.getUsrId());
        values.put(STATUS,"N");
        values.put(SCT_NAME_AR, data.getSct_NameAr());
        values.put(BRD_NAME_AR, data.getBrd_NameAr());
        values.put(CAT_NAME_AR, data.getCat_NameAr());

        long id = db.insert(TABLE_CUSTOMER_PRODUCT_COMPLAINTS, null, values);
        db.close();
        return id;
    }

    public static void insertMultipleProductComplaints(ArrayList<CustomerProdComplaintsDBModel> list) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < list.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(GEN_COMP_ID,list.get(i).getGenCompID());
                values.put(P_COMP_CUS_ID, list.get(i).getpComp_Cus_ID());
                values.put(P_COMP_CUS_NAME, list.get(i).getpComp_Cus_Name());
                values.put(P_COMP_CUS_MOB, list.get(i).getpComp_Cus_Mob());
                values.put(P_COMP_USR_ID, list.get(i).getpComp_Usr_ID());
                values.put(P_COMP_DPH_ID, list.get(i).getpComp_Dph_ID());
                values.put(P_COMP_COMP_ID, list.get(i).getpComp_Comp_ID());
                values.put(P_COMP_COMP_NAME, list.get(i).getpComp_Comp_Name());
                values.put(P_COMP_PRD_ID, list.get(i).getpComp_PrdID());
                values.put(P_COMP_PRD_DATE, list.get(i).getpComp_PrdDate());
                values.put(P_COMP_BATCH_CODE, list.get(i).getpComp_Batch_Code());
                values.put(P_COMP_DESC, list.get(i).getpComp_Desc());
                values.put(STATUS, list.get(i).getStatusPrdComp());
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());

                db.insert(TABLE_CUSTOMER_PRODUCT_COMPLAINTS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.d(TAG, "insertMultipleGeneralComp: " + e.getLocalizedMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerProdComplaintsDBModel> getAllUserData(String gCompId) {

        ArrayList<CustomerProdComplaintsDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " WHERE " + GEN_COMP_ID + " = ? " + " AND " + STATUS + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{gCompId,"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerProdComplaintsDBModel data = new CustomerProdComplaintsDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setGenCompID(cursor.getInt(cursor.getColumnIndex(GEN_COMP_ID)));
                data.setpComp_Cus_ID(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_ID)));
                data.setpComp_Cus_Name(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_NAME)));
                data.setpComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_MOB)));
                data.setpComp_Usr_ID(cursor.getString(cursor.getColumnIndex(P_COMP_USR_ID)));
                data.setpComp_Dph_ID(cursor.getString(cursor.getColumnIndex(P_COMP_DPH_ID)));
                data.setpComp_Comp_ID(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_ID)));
                data.setpComp_Comp_Name(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_NAME)));
                data.setpComp_PrdID(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_ID)));
                data.setpComp_PrdName(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_NAME)));
                data.setpComp_PrdDate(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_DATE)));
                data.setpComp_Batch_Code(cursor.getString(cursor.getColumnIndex(P_COMP_BATCH_CODE)));
                data.setpComp_Desc(cursor.getString(cursor.getColumnIndex(P_COMP_DESC)));
                data.setStatusPrdComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }

    public static ArrayList<CustomerProdComplaintsDBModel> getSingleUserData(String gCompId) {

        ArrayList<CustomerProdComplaintsDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " WHERE " + GEN_COMP_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{gCompId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerProdComplaintsDBModel data = new CustomerProdComplaintsDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setGenCompID(cursor.getInt(cursor.getColumnIndex(GEN_COMP_ID)));
                data.setpComp_Cus_ID(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_ID)));
                data.setpComp_Cus_Name(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_NAME)));
                data.setpComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_MOB)));
                data.setpComp_Usr_ID(cursor.getString(cursor.getColumnIndex(P_COMP_USR_ID)));
                data.setpComp_Dph_ID(cursor.getString(cursor.getColumnIndex(P_COMP_DPH_ID)));
                data.setpComp_Comp_ID(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_ID)));
                data.setpComp_Comp_Name(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_NAME)));
                data.setpComp_PrdID(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_ID)));
                data.setpComp_PrdName(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_NAME)));
                data.setpComp_PrdDate(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_DATE)));
                data.setpComp_Batch_Code(cursor.getString(cursor.getColumnIndex(P_COMP_BATCH_CODE)));
                data.setpComp_Desc(cursor.getString(cursor.getColumnIndex(P_COMP_DESC)));
                data.setStatusPrdComp(cursor.getString(cursor.getColumnIndex(STATUS)));
                data.setSct_code(cursor.getString(cursor.getColumnIndex(SCT_CODE)));
                data.setSct_Name(cursor.getString(cursor.getColumnIndex(SCT_NAME)));
                data.setBrd_Name(cursor.getString(cursor.getColumnIndex(BRD_NAME)));
                data.setCat_Name(cursor.getString(cursor.getColumnIndex(CAT_NAME)));
                data.setSct_NameAr(cursor.getString(cursor.getColumnIndex(SCT_NAME_AR)));
                data.setBrd_NameAr(cursor.getString(cursor.getColumnIndex(BRD_NAME_AR)));
                data.setCat_NameAr(cursor.getString(cursor.getColumnIndex(CAT_NAME_AR)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }


    public static int getCustomerProductComplaintTableCount() {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS;
        Cursor cursor = db.rawQuery(countQuery, null);
        count = cursor.getCount();
        cursor.close();

        return count;
    }

    public static int getCustomerProductComplaintTableCount(String cusID) {
        int count;
        final SQLiteDatabase db = open();

        String countQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " WHERE " + P_COMP_CUS_ID + " = ? AND " + STATUS + " = ?";
        Cursor cursor = db.rawQuery(countQuery, new String[]{cusID, "N"});
        count = cursor.getCount();
        cursor.close();
        return count;
    }


    public static int updateProductComplaintsStatus( String id) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS,"Y");
        values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
        values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
        // updating row
        status = db.update(
                TABLE_CUSTOMER_PRODUCT_COMPLAINTS,
                values,
                ID + " = ? ",
                new String[]{
                        String.valueOf(id)
                }
        );
        db.close();
        return status;
    }

    public static void deleteRows(String pkey) {

        final SQLiteDatabase db = open();
        String whereClause = GEN_COMP_ID + " = ?";
        String[] whereArgs = new String[] { pkey };
        db.delete(TABLE_CUSTOMER_PRODUCT_COMPLAINTS,whereClause,whereArgs);
        db.close();

    }

    public static void deleteOneRecord(String genID,String transId) {

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        db.delete(TABLE_CUSTOMER_PRODUCT_COMPLAINTS,GEN_COMP_ID + " = ? " + "AND " + TRANSACTION_ID + " = ? ",
                new String[]{genID, transId});

        db.close();

    }

    public static ArrayList<CustomerProdComplaintsDBModel> getAllProductComplaintNotUploaded() {

        ArrayList<CustomerProdComplaintsDBModel> contactList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " WHERE "  + STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();

        Cursor cursor = db.rawQuery(selectQuery, new String[]{"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerProdComplaintsDBModel data = new CustomerProdComplaintsDBModel();
                data.setID(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setGenCompID(cursor.getInt(cursor.getColumnIndex(GEN_COMP_ID)));
                data.setpComp_Cus_ID(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_ID)));
                data.setTransactionID(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setpComp_Cus_Name(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_NAME)));
                data.setpComp_Cus_Mob(cursor.getString(cursor.getColumnIndex(P_COMP_CUS_MOB)));
                data.setpComp_Usr_ID(cursor.getString(cursor.getColumnIndex(P_COMP_USR_ID)));
                data.setpComp_Dph_ID(cursor.getString(cursor.getColumnIndex(P_COMP_DPH_ID)));
                data.setpComp_Comp_ID(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_ID)));
                data.setpComp_Comp_Name(cursor.getString(cursor.getColumnIndex(P_COMP_COMP_NAME)));
                data.setpComp_PrdID(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_ID)));
                data.setpComp_PrdName(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_NAME)));
                data.setpComp_PrdDate(cursor.getString(cursor.getColumnIndex(P_COMP_PRD_DATE)));
                data.setpComp_Batch_Code(cursor.getString(cursor.getColumnIndex(P_COMP_BATCH_CODE)));
                data.setpComp_Desc(cursor.getString(cursor.getColumnIndex(P_COMP_DESC)));
                data.setStatusPrdComp(cursor.getString(cursor.getColumnIndex(STATUS)));

                contactList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return contactList;
    }
    public static float getInvoiceCount(String transactionId) {
        float amount = 0;

        String sumQuery = "SELECT COUNT(" + ID + ") TOTAL" + " FROM "
                + TABLE_CUSTOMER_PRODUCT_COMPLAINTS + " WHERE " + TRANSACTION_ID + " = ?";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, new String[]{transactionId});

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getFloat(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;



    }

}
