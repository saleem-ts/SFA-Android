package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;


public class NewRequiredPartsTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_REQUIRED_PARTS_DETAILS = "tb_new_required_parts";


    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String H_UOM_NAME = "h_uom_name";
    private static final String REQ_ID = "req_id";
    private static final String CUS_ID = "cus_id";
    private static final String REMARKS = "remarks";
    private static final String JOB_ID = "job_id";
    private static final String TRANSACTION_ID = "transaction_id";

    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";




    //Create table query
    private static final String CREATE_SALES_TRANSACTION_SERVICE_JOB_DETAILS ="CREATE TABLE " + TABLE_REQUIRED_PARTS_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + REQ_ID + " TEXT,"
            + H_UOM_NAME + " TEXT,"
            + CUS_ID + " TEXT,"
            + JOB_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + REMARKS + " TEXT"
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

        db.execSQL(CREATE_SALES_TRANSACTION_SERVICE_JOB_DETAILS);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REQUIRED_PARTS_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REQUIRED_PARTS_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllSalesDetails(ArrayList<SalesDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(CLD_CLR_ID, model.get(i).getCld_clr_id());
                values.put(H_UOM_QTY, model.get(i).getH_uom_qty());
                values.put(H_UOM_ID, model.get(i).getH_uom_id());
                values.put(REQ_ID, model.get(i).getReq_id());
                values.put(H_UOM_NAME, model.get(i).getH_uom_name());
                values.put(TRANSACTION_ID, model.get(i).getTransactionId());
                values.put(REMARKS, model.get(i).getRemarks());
                values.put(CUS_ID ,model.get(i).getCusId());
                values.put(JOB_ID ,model.get(i).getJobId());

                values.put(CREATED_DATE_TIME,  DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "N");

                db.insert(TABLE_REQUIRED_PARTS_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteTableRequiredItem(String reqId,String transId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REQUIRED_PARTS_DETAILS,REQ_ID + " = "+ reqId+" and " + TRANSACTION_ID + " = " + transId,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int getRowCount() {
        int count = 0;

        // Select the count of rows in the table
        String countQuery = "SELECT COUNT(*) FROM tb_required_parts_items";

        // Open the database for read
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0); // The count is in the first column (index 0)
            }
            cursor.close();
        }

        db.close();

        return count;
    }
    public static ArrayList<SalesDetailDataModel> getNewOrderRequestData(String pkey, String cusId) {

        ArrayList<SalesDetailDataModel> model = new ArrayList<>();



        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,"+cusId+ " as cus_id, "+
                "ot.h_uom_qty as h_uom_qty,ot.h_uom_id as h_uom_id, "+
                "a.prd_name,a.prd_NameArabic,a.prd_Code,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,-1 as sort_id,ot.remarks "+
                "FROM tb_required_parts_items ot inner join tb_Route_Items a ON  a.prd_id = ot.cld_itm_id inner join tb_Customer d "+
                //"on d.Customer_id="+cusId+
                " WHERE d.Customer_id="+cusId+
                " union SELECT a.prd_id,a.prd_NameArabic_Long_Description, a.prd_item_long_desc ,c.cus_id,0 "+
                "as h_uom_qty,ifnull(e.pru_uom_id,0) as h_uom_id, "+
                "a.prd_name,a.prd_NameArabic,a.prd_code, "+
                "a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,a.sort_id,'' as remarks FROM tb_Route_Items a inner join tb_cus_map_detail b ON "+
                "b.prd_id = a.prd_id inner join tb_cus_map_header c ON c.cpm_pmg_id = b.cpm_pmg_id inner join tb_Customer d on "+
                "d.Customer_id=c.cus_id left OUTER join tb_Customer_Items f ON f.prd_id = a.prd_id and d.customer_id = f.rcs_cus_id "+
                " inner JOIN tb_Route_Items_Sel_UOM e ON e.rop_prd_id=a.prd_id " +
                "WHERE a.EnableSalesHold='N' and c.cus_id = "+cusId+
                ")A group by a.prd_id order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 10";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel data = new SalesDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex("prd_id")));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setItm_name_arabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setItm_code(cursor.getString(cursor.getColumnIndex("prd_Code")));
                data.setH_uom_qty(cursor.getString(cursor.getColumnIndex("h_uom_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("h_uom_id")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatID(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setBrandId(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setRemarks(cursor.getString(cursor.getColumnIndex("remarks")));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE_TIME)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REQUIRED_PARTS_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getSingleIdServiceJob(String transID) {

        String SalesID = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REQUIRED_PARTS_DETAILS + " WHERE " + TRANSACTION_ID
                + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                SalesID = cursor.getString(cursor.getColumnIndex(ID));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return SalesID;
    }
    public static  void deleteRequiredParts(String reqId){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REQUIRED_PARTS_DETAILS,REQ_ID + " = "+ reqId+"   ",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deleteRecord(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REQUIRED_PARTS_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<SalesDetailDataModel> getRequiredPartsNotUpload(String jobId) {
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REQUIRED_PARTS_DETAILS + " WHERE " + JOB_ID + " = ? and "+STATUS+" = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{jobId,"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setItmId(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                list.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                list.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static String getSingleRemark(String jobId) {

        String remark = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REQUIRED_PARTS_DETAILS+ " WHERE " + JOB_ID + " = ? and "+STATUS + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{jobId,"N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                remark = cursor.getString(cursor.getColumnIndex(REMARKS));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return remark;
    }
    public static long updateStatus(String ids) {
        long id = -1;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(STATUS, "Y");
            id = db.update(TABLE_REQUIRED_PARTS_DETAILS, values,
                    ID + " = " + ids, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCoolerCleanliness exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

        return id;

    }
    public static ArrayList<SalesDetailDataModel> getRequiredParts(String jobId) {
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_REQUIRED_PARTS_DETAILS + " WHERE " + JOB_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{jobId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                list.setTransactionId(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                list.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                list.setItmId(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                list.setH_uom_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                list.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                list.setRemarks(cursor.getString(cursor.getColumnIndex(REMARKS)));


                model.add(list);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int getRequiredPartsCount(String jobId) {

        int itemCount = 0;

        String countQuery =
                "SELECT COUNT(*) AS item_count FROM " +
                        TABLE_REQUIRED_PARTS_DETAILS +
                        " WHERE " + JOB_ID + " = ?";

        // Open database
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(countQuery, new String[]{jobId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                itemCount = cursor.getInt(cursor.getColumnIndexOrThrow("item_count"));
            }
            cursor.close();
        }

        db.close();
        return itemCount;
    }

}

