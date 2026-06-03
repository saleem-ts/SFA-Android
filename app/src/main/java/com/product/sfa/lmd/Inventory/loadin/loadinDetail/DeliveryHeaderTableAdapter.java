package com.product.sfa.lmd.Inventory.loadin.loadinDetail;


import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;


import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.LoadInHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;

import java.util.ArrayList;

public class DeliveryHeaderTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_DELIVERY_HEADER = "tb_Delivery_Header";

    //Columns
    private static final String ID = "id";
    private static final String DSP_DISPATCH_ID = "dsp_dispatch_id";
    private static final String DELIVERY_NUMBER = "Delivery_Number";
    private static final String DLN_ID = "dln_ID";
    private static final String CUS_NAME = "cus_name";
    private static final String ORDER_ID = "order_id";
    private static final String CUS_SHORT_NAME = "cus_short_name";
    private static final String CUS_ID = "cus_id";
    private static final String OTY_ID = "oty_id";
    private static final String DATE = "date";
    private static final String TIME = "time";
    private static final String INVOICE_NO = "invoice_no";
    private static final String INVOICE_ID = "invoice_id";
    private static final String DSP_DELIVERY_TYPE = "dsp_delivery_type";
    private static final String DELIVERY_TYPE = "delivey_type";
    private static final String PAYMENT_TYPE = "payment_type";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String QTYCHANGED = "qtychanged";
    private static final String ISUPDATED = "is_update";
    private static final String DSP_ID = "dsp_id";
    private static final String DELIVERY_STATUS = "delivery_status";
    private static final String IS_LOAD_OUT = "is_loadout";
    private static final String VOID_FLAG = "void_flag";
    private static final String TYPE = "type";
    private static final String LPO_NUMBER= "lpo_number";
    private static final String LOAD_OUT_STATUS_UPLOADED = "loadout_status_uploaded";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String TOTAL_AMOUNT = "TotalAmount";
    private static final String PICK_LOCATION = "PickLocation";
    private static final String IS_PICKUP_ORDER = "is_pickup_order";
    private static final String IS_CASH_PAID = "is_cash_paid";
    private static final String DEPARTMENT_ID = "departmentId";
    private static final String IS_CASH_PAID_STATUS = "is_cash_paid_status";
    private static final String IS_TRANSFER_TO_HELPER = "is_transfer_to_helper";
    private static final String HELPER_ROUTE = "helper_route";
    private static final String ND_STATUS = "nd_status";
    private static final String ND_REASON = "nd_reason";
    private static final String DSP_ORDER_ID = "dsp_order_id";
    private static final String SALES_ID = "sales_id";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";
    private static final String ORDER_FG_EXCEPTION = "ord_Fg_Exception";




    private static final String CREATE_DELIVERY_HEADER_TABLE = "CREATE TABLE " + TABLE_DELIVERY_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + DSP_DISPATCH_ID + " TEXT,"
            + DELIVERY_NUMBER + " TEXT,"
            + DLN_ID + " TEXT,"
            + CUS_NAME + " TEXT,"
            + ORDER_ID + " TEXT,"
            + CUS_SHORT_NAME + " TEXT,"
            + DSP_ID + " TEXT,"
            + CUS_ID + " TEXT,"
            + OTY_ID + " TEXT,"
            + DATE + " TEXT,"
            + TIME + " TEXT,"
            + QTYCHANGED + " TEXT,"
            + DSP_DELIVERY_TYPE + " TEXT,"
            + DELIVERY_TYPE + " TEXT,"
            + PAYMENT_TYPE + " TEXT,"
            + DELIVERY_STATUS + " TEXT,"
            + IS_LOAD_OUT + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + ISUPDATED + " TEXT,"
            + STATUS + " TEXT,"
            + VOID_FLAG + " TEXT,"
            + LPO_NUMBER + " TEXT,"
            + LOAD_OUT_STATUS_UPLOADED + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + TOTAL_AMOUNT + " TEXT,"
            + PICK_LOCATION + " TEXT,"
            + IS_PICKUP_ORDER + " TEXT,"
            + IS_CASH_PAID + " TEXT,"
            + DEPARTMENT_ID + " TEXT,"
            + TYPE + " TEXT,"
            + IS_CASH_PAID_STATUS + " TEXT,"
            + IS_TRANSFER_TO_HELPER + " TEXT,"
            + HELPER_ROUTE + " TEXT,"
            + ND_STATUS + " TEXT,"
            + ND_REASON + " TEXT,"
            + INVOICE_NO + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + DSP_ORDER_ID + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + ORDER_FG_EXCEPTION + " TEXT,"
            + SALES_ID + " TEXT"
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

        db.execSQL(CREATE_DELIVERY_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DELIVERY_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_DELIVERY_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_DELIVERY_HEADER);
    }

    public static void deleteDeliveryHeaderData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_DELIVERY_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete delivery header data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static int insertAllDeliveryHeader(DeliveryHeaderDataModel model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            long Id = IsDeliveryHeaderExits(model.getDsp_id(), db);
            if(Id > 0){
                db.delete(TABLE_DELIVERY_HEADER,DSP_ID + " = ? " ,
                        new String[]{model.getDsp_id()});
            }
            ContentValues values = new ContentValues();
            values.put(DSP_DISPATCH_ID, model.getDsp_dispatch_id());
            values.put(DELIVERY_NUMBER, model.getDeliveryNumberLoadIn());
            // values.put(DLN_ID, model.getDlnID());
            values.put(CUS_NAME, model.getCus_name());
            values.put(ORDER_ID, model.getOrder_id());
            values.put(CUS_SHORT_NAME, model.getCus_short_name());
            values.put(DSP_ID, model.getDsp_id());
            values.put(CUS_ID, model.getCus_id());
            //values.put(QTYCHANGED, model.getQtychanged());
            values.put(DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_24) );
            values.put(DSP_DELIVERY_TYPE, "NR");
            values.put(DELIVERY_TYPE, "Normal");
            values.put(PAYMENT_TYPE, model.getPaymentType());
            values.put(DELIVERY_STATUS, "NP");
            values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            values.put(CREATED_BY, LoginSharedPref.getUsrId());
            values.put(STATUS, "Y");
            values.put(ISUPDATED, "N");
            values.put(IS_LOAD_OUT, "N");
            values.put(LOAD_OUT_STATUS_UPLOADED, "N");
            values.put(VOID_FLAG, "0");
            values.put(INVOICE_ID, model.getInvoiceId());
            values.put(INVOICE_NO, model.getInvoiceNo());
            values.put(DSP_ORDER_ID, model.getDsp_ord_id());
            values.put(SALES_ID, model.getSalesId());
//            values.put(LPO_NUMBER, model.getLpoNumber());
//            values.put(TOTAL_AMOUNT, model.getTotalamount());
//            values.put(PICK_LOCATION, model.getPickLocation());
//            values.put(IS_PICKUP_ORDER, model.getIsPickupOrder());
//            values.put(IS_CASH_PAID, model.getIsCashPaid());
//            values.put(DEPARTMENT_ID, model.getDepartmentId());
//            values.put(IS_CASH_PAID_STATUS, model.getIsCashPaidStatus());
            values.put(IS_TRANSFER_TO_HELPER, "N");
            values.put(HELPER_ROUTE, "0");
            values.put(ND_STATUS, "N");
            values.put(ND_REASON, "0");
            //values.put(TYPE, model.getType());
            values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            insertNo = (int) db.insert(TABLE_DELIVERY_HEADER, null, values);
            Log.d("Hai",String.valueOf(insertNo));
//            for(int i = 0; i < dspIdList.size();i++){
//        //    deleteSingleDspId(db,dspIdList.get(i).getDsp_id());
//                db.delete(TABLE_DELIVERY_HEADER,DSP_ID + " = ?", new String[] {dspIdList.get(i).getDsp_id()});
//            }

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllDeliveryHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }

        db.close();
        return insertNo;
    }



    public static long IsDeliveryHeaderExits(String dspId, SQLiteDatabase db) {

        long isTranExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ? ";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(DSP_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //db.close();
        return isTranExits;
    }


    public static long IsDeliveryExits(String dspId) {
        long isTranExits = 0;
        SQLiteDatabase db = null;
        Cursor cursor = null;

        try {
            // Open the database
            db = open();

//            // Enable Write-Ahead Logging (WAL) mode
//            db.execSQL("PRAGMA journal_mode=WAL;");

            // Query to check if the delivery exists
            String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ?";
            cursor = db.rawQuery(selectQuery, new String[]{dspId});

            if (cursor != null && cursor.moveToFirst()) {
                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(DSP_ID)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the cursor and database
            if (cursor != null) cursor.close();
            if (db != null) db.close();
        }

        return isTranExits;
    }



    //    public static long IsDeliveryExits(String dspId) {
//
//        long isTranExits = 0;
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ? ";
//        // Open database for Read / Write
//        //   final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspId});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//
//                isTranExits = Long.parseLong(cursor.getString(cursor.getColumnIndex(DSP_ID)));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return isTranExits;
//    }
    public static ArrayList<DeliveryHeaderDataModel> getAllDispatchedData(String cusId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?" +
        //        " AND " + ISUPDATED + " = ?    AND " + IS_LOAD_OUT + " = ? ORDER BY CREATED_DATE DESC" ;
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?" +
                " AND " + ISUPDATED + " = ? AND " + IS_LOAD_OUT + " = ?  and invoice_id= 0"+" ORDER BY CREATED_DATE DESC" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{cusId,"N","N"});// new String[]{cusId,"N","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDsp_dispatch_id(cursor.getString(cursor.getColumnIndex(DSP_DISPATCH_ID)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INVOICE_NO)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
                data.setDsp_ord_id(cursor.getString(cursor.getColumnIndex(DSP_ORDER_ID)));
                data.setSalesId(cursor.getString(cursor.getColumnIndex(SALES_ID)));
                data.setNd_status(cursor.getString(cursor.getColumnIndex(ND_STATUS)));
                data.setNdReason(cursor.getString(cursor.getColumnIndex(ND_REASON)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllDispatchedDataForPreOrder(String cusId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?" +
        //        " AND " + ISUPDATED + " = ?    AND " + IS_LOAD_OUT + " = ? ORDER BY CREATED_DATE DESC" ;
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + CUS_ID + " = ?" +
                " AND " + ISUPDATED + " = ? AND " + IS_LOAD_OUT + " = ?  and "+INVOICE_ID+" >0 " +" ORDER BY CREATED_DATE DESC" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,new String[]{cusId,"N","N"});// new String[]{cusId,"N","N"});
        Log.d("selectQuery",selectQuery);
        Log.d("cusId",cusId);
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setDsp_dispatch_id(cursor.getString(cursor.getColumnIndex(DSP_DISPATCH_ID)));
                data.setDeliveryNumberLoadIn(cursor.getString(cursor.getColumnIndex(DELIVERY_NUMBER)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INVOICE_NO)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setOrder_id(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INVOICE_NO)));
                data.setDsp_ord_id(cursor.getString(cursor.getColumnIndex(DSP_ORDER_ID)));
                data.setSalesId(cursor.getString(cursor.getColumnIndex(SALES_ID)));
                data.setNd_status(cursor.getString(cursor.getColumnIndex(ND_STATUS)));
                data.setNdReason(cursor.getString(cursor.getColumnIndex(ND_REASON)));
                data.setDeliveryStatus(cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS)));
                data.setPaymentType(cursor.getString(cursor.getColumnIndex(PAYMENT_TYPE)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllDeliveryNotDelHeaderData(String cusId) {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DELIVERY_STATUS + " = ? and " + LOAD_OUT_STATUS_UPLOADED + " = ? and " + CUS_ID + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"NP","N",cusId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int updateDeliveryStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(DELIVERY_STATUS, status);
        updated = db.update(TABLE_DELIVERY_HEADER, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static ArrayList<DeliveryHeaderDataModel> getAllDeliveryNotDelData() {

        ArrayList<DeliveryHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DELIVERY_STATUS + " = ? and " + LOAD_OUT_STATUS_UPLOADED + " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{"ND","N"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                DeliveryHeaderDataModel data = new DeliveryHeaderDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setDsp_id(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setCus_id(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                //  data.setNdreasoinid(cursor.getString(cursor.getColumnIndex(ND_REASON)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int updateIsLoadOutStatusUploaded(int pkey) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(LOAD_OUT_STATUS_UPLOADED, "Y");
        updated = db.update(TABLE_DELIVERY_HEADER, contentValues, ID + " = " + pkey, null);
        db.close();
        return updated;
    }
    public static void updateNDStatusandReason(String dspid,String reasonid,String status){
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ND_STATUS,status);
        values.put(ND_REASON,reasonid);
        db.update(TABLE_DELIVERY_HEADER,values,DSP_ID +" = ?",new String[]{dspid});
        db.close();
    }
    public static String getndreasonid(String dspID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(ND_REASON));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static String getDeliveryStatus(String dspID) {

        String name = "";
        // Select All Query
        String selectQuery = "SELECT delivery_status FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex(DELIVERY_STATUS));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    public static void updateIsUpdate(String dln_ID, String flag,String delStatus,String loadOutStatusUploaded) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(ISUPDATED, flag );
        //   values.put(DELIVERY_STATUS, "NP" );
        values.put(DELIVERY_STATUS,delStatus);
        values.put(LOAD_OUT_STATUS_UPLOADED,loadOutStatusUploaded);
        values.put(ND_STATUS,"N");
        db.update(TABLE_DELIVERY_HEADER, values, DSP_ID + " = ?  "  , new String[]{dln_ID});
        db.close();
        //return status;
    }
    public static int updateIsUpdateStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(ISUPDATED, status);
        updated = db.update(TABLE_DELIVERY_HEADER, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static String getqtychangedstatus(String dspid) {
        String amount = "0";

        String sumQuery = "SELECT   ifnull(qtychanged,0) as TOTAL FROM "
                + TABLE_DELIVERY_HEADER + " WHERE  dsp_id="+dspid+"";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("TOTAL"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;


    }
    public static String getIsCashPaidStatus(String dspid) {

        String id = "";
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " WHERE " + DSP_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{dspid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getString(cursor.getColumnIndex(IS_CASH_PAID_STATUS));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return id;
    }

    public static int updateIsLoadOutStatus(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(IS_LOAD_OUT, status);
        updated = db.update(TABLE_DELIVERY_HEADER, contentValues, DSP_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static String getOrderTotalAmount(String CustID,String ordid) {
        String amount = "0";

        String sumQuery = "select ifnull(sum(TotalAmount),0) as Total  from tb_Delivery_Header INV  where cus_id='"+CustID+"' and payment_type='CR' and dsp_id='"+ordid+"'";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("Total"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static int updateIsLoadOutStatusPD(String dspID,String status) {

        int updated;
        // Open database for Read / Write
        final SQLiteDatabase db = open();

        ContentValues contentValues = new ContentValues();
        contentValues.put(IS_LOAD_OUT, status);
        updated = db.update(TABLE_DELIVERY_HEADER, contentValues, DSP_DISPATCH_ID + " = ?",
                new String[]{dspID});
        db.close();
        return updated;
    }
    public static String getcountofnd(String cusid) {

        String name = "0";
        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS COUNT1   FROM " + TABLE_DELIVERY_HEADER + " WHERE is_update='N' and nd_status='N' and  " + CUS_ID + " = ? and delivery_status = 'NP'";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                name = cursor.getString(cursor.getColumnIndex("COUNT1"));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return name;
    }
    @SuppressLint("Range")
    public static ArrayList<LoadInHeaderDataModel> getAllLoadHeaderData() {

        ArrayList<LoadInHeaderDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_HEADER + " ORDER BY " + CREATED_DATE + " DESC";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                LoadInHeaderDataModel data = new LoadInHeaderDataModel();
                data.setOrderId(cursor.getString(cursor.getColumnIndex(ORDER_ID)));
                data.setPkey(cursor.getString(cursor.getColumnIndex(ID)));
                data.setTime(cursor.getString(cursor.getColumnIndex(TIME)));
                data.setDate(cursor.getString(cursor.getColumnIndex(DATE)));
                data.setCusId(cursor.getString(cursor.getColumnIndex(CUS_ID)));
                data.setDspId(cursor.getString(cursor.getColumnIndex(DSP_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static int[] getDeliveryHeaderSummary() {
        int[] counts = new int[3];


        final SQLiteDatabase db = DBHelper.getReadableDatabase();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(
                    "SELECT " +
                            "COUNT(*) AS total, " +
                            "SUM(CASE WHEN delivery_status IN ('FD', 'PD') THEN 1 ELSE 0 END) AS delivered, " +
                            "SUM(CASE WHEN delivery_status IN ('ND', 'NP') THEN 1 ELSE 0 END) AS pending " +
                            "FROM " + TABLE_DELIVERY_HEADER,
                    null
            );

            if (cursor.moveToFirst()) {
                counts[0] = cursor.getInt(0); // total rows
                counts[1] = cursor.getInt(1); // delivered rows
                counts[2] = cursor.getInt(2); // pending rows
            }

        } finally {
            if (cursor != null) cursor.close();
        }

        return counts;
    }
    public static void updateDelnoteInvoiceType(String dspID,String Status,String CusID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(DELNOTE_INVOICETYPE,Status);
            db.update(TABLE_DELIVERY_HEADER, values, DSP_ID + " = ? and " + CUS_ID  + " = ? "   , new String[]{dspID,CusID});

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updatePaymentType(String dspID,String paymentType,String CusID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(PAYMENT_TYPE,paymentType);
            db.update(TABLE_DELIVERY_HEADER, values, DSP_ID + " = ? and " + CUS_ID  + " = ? "   , new String[]{dspID,CusID});

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}

