package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.util.Log;

import androidx.annotation.RequiresApi;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;

import java.io.IOException;
import java.io.StringReader;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;


public class RecentOrderDeliveryHeaderTableAdapter {
    private static final String TAG = "RecentOrderDeliveryHeaderAdapter";

    //Table Name
    private static final String TABLE_RECENT_ORDERS = "tb_recent_order_delivery_header";

    //Columns
    private static final String ID = "id";
    private static final String ORD_ID = "ord_id";
    private static final String ORDERNO = "orderNo";
    private static final String ORD_CUSID = "ord_cusID";
    private static final String ORD_DISCOUNT = "ord_Discount";
    private static final String ORD_SUBTOT_WODISCOUNT = "ord_SubTot_WODiscount";
    private static final String ORD_SUBTOTAL = "ord_SubTotal";
    private static final String ORD_VAT = "ord_VAT";
    private static final String ORD_GRANDTOTAL = "ord_GrandTotal";
    private static final String ORD_DATE = "ord_date";
    private static final String ORD_DATE_NEW = "ord_date_new";
    private static final String ORD_EXP_DATE = "ord_ExpDate";
    private static final String ORD_TIME = "ord_time";
    private static final String ORD_LPO_NUMBER = "ord_LPO_Number";
    private static final String ORD_IS_DELIVERED = "ord_is_delivered";
    private static final String ORD_PAYMODE = "ord_paymode";
    private static final String ORD_INSTANT = "ord_instant";
    private static final String DELNOTE_INVOICETYPE = "delnote_invoicetype";
    private static final String STATUS = "status";
    private static final String CREATED_DATE = "created_date";
    private static final String C_DATE = "c_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_SUB_CATEGORY_TABLE = "CREATE TABLE " + TABLE_RECENT_ORDERS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ORD_ID + " TEXT,"
            + ORDERNO + " TEXT,"
            + ORD_CUSID + " TEXT,"
            + ORD_DISCOUNT + " TEXT,"
            + ORD_SUBTOT_WODISCOUNT + " TEXT,"
            + ORD_SUBTOTAL + " TEXT,"
            + ORD_VAT + " TEXT,"
            + ORD_GRANDTOTAL + " TEXT,"
            + ORD_DATE + " DATE,"
            + ORD_DATE_NEW + " DATE,"
            + ORD_EXP_DATE + " DATE,"
            + ORD_TIME + " TEXT,"
            + ORD_IS_DELIVERED + " TEXT,"
            + ORD_PAYMODE + " TEXT,"
            + ORD_LPO_NUMBER + " TEXT,"
            + ORD_INSTANT + " TEXT,"
            + DELNOTE_INVOICETYPE + " TEXT,"
            + STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + C_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_SUB_CATEGORY_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_RECENT_ORDERS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_RECENT_ORDERS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_RECENT_ORDERS);
    }

    public static  void deletetrxnhdr(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_RECENT_ORDERS, ORD_INSTANT + " = 'N'", null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_RECENT_ORDERS,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(ORD_ID, object.get("ord_ID") == null || object.get("ord_ID").isJsonNull() ? "" : object.get("ord_ID").getAsString());
                    values.put(ORDERNO, object.get("OrderNo") == null || object.get("OrderNo").isJsonNull() ? "" : object.get("OrderNo").getAsString());
                    values.put(ORD_CUSID, object.get("ord_cusID") == null || object.get("ord_cusID").isJsonNull() ? "" : object.get("ord_cusID").getAsString());
                    values.put(ORD_DISCOUNT, object.get("ord_Discount") == null || object.get("ord_Discount").isJsonNull() ? "" : object.get("ord_Discount").getAsString());
                    values.put(ORD_SUBTOT_WODISCOUNT, object.get("ord_SubTot_WODiscount") == null || object.get("ord_SubTot_WODiscount").isJsonNull() ? "" : object.get("ord_SubTot_WODiscount").getAsString());
                    values.put(ORD_SUBTOTAL, object.get("ord_SubTotal") == null || object.get("ord_SubTotal").isJsonNull() ? "" : object.get("ord_SubTotal").getAsString());
                    values.put(ORD_VAT, object.get("ord_VAT") == null || object.get("ord_VAT").isJsonNull() ? "" : object.get("ord_VAT").getAsString());
                    values.put(ORD_GRANDTOTAL, object.get("ord_GrandTotal") == null || object.get("ord_GrandTotal").isJsonNull() ? "" : object.get("ord_GrandTotal").getAsString());
                    values.put(ORD_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
                    values.put(ORD_PAYMODE, object.get("ord_PayMode") == null || object.get("ord_PayMode").isJsonNull() ? "" : object.get("ord_PayMode").getAsString());
                    values.put(ORD_TIME, object.get("CreatedTime") == null || object.get("CreatedTime").isJsonNull() ? "" : object.get("CreatedTime").getAsString());
                    values.put(ORD_LPO_NUMBER, object.get("ord_LPO_Number") == null || object.get("ord_LPO_Number").isJsonNull() ? "" : object.get("ord_LPO_Number").getAsString());
               //     values.put(ORD_EXP_DATE, object.get("ord_expDelDate") == null || object.get("ord_expDelDate").isJsonNull() ? "" : object.get("ord_expDelDate").getAsString());

                    values.put(STATUS, "OP");
                    values.put(DELNOTE_INVOICETYPE, "");
                    values.put(ORD_IS_DELIVERED, "N");
                    values.put(ORD_INSTANT, "N");
                    String dateValue = object.get("CDate") == null || object.get("CDate").isJsonNull() ? "" : object.get("CDate").getAsString();
                    if (!dateValue.isEmpty()) {
                        // Append 00-00-00-000 to the date
                        dateValue = dateValue + "-00-00-00-000";
                    }
                    String dateValue1 = object.get("ord_expDelDate") == null || object.get("ord_expDelDate").isJsonNull() ? "" : object.get("ord_expDelDate").getAsString();

                    try {
                        // Step 1: Define the input date format (from your database)
                        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");

                        // Step 2: Define the desired output format (DD-MMM-YYYY)
                        SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MMM-yyyy");

                        // Step 3: Parse the input date
                        Date date = inputFormat.parse(dateValue1);

                        // Step 4: Format the date to desired output
                        values.put(ORD_EXP_DATE, String.valueOf(outputFormat.format(date)));


                    } catch (Exception e) {
                        e.printStackTrace();
                       // return inputDate; // Return the same if any error occurs
                    }



                    // Put the value into the content values
                    values.put(C_DATE, dateValue);



                    String dateStr = object.get("ord_expDelDate") == null || object.get("ord_expDelDate").isJsonNull() ? "" : object.get("ord_expDelDate").getAsString();

                    // Parse the date string to a LocalDate object
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
                    LocalDate dateObj = LocalDate.parse(dateStr, formatter);

                    // Format the LocalDate object as desired
                    DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

                    String S=dateObj.format(outputFormatter);

                    values.put(ORD_DATE_NEW,S );

                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                    db.insert(TABLE_RECENT_ORDERS, null, values);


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

    @RequiresApi(api = Build.VERSION_CODES.O)
    public static int insertNewCollectionHeader(CollectionHeaderDataModel model) {
        final SQLiteDatabase db = open();
        int pKey = 0;
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(ORD_ID,model.getClr_collection_number());
            values.put(ORDERNO,model.getClr_collection_number());
            values.put(ORD_CUSID, model.getCus_id());
            // values.put(ORD_DISCOUNT, model.getDiscount());
            values.put(ORD_DISCOUNT, "0.00");
            values.put(ORD_SUBTOT_WODISCOUNT, model.getSubTotal());
            values.put(ORD_SUBTOTAL, model.getSubTotal());
            values.put(ORD_VAT, model.getVat());
            values.put(ORD_GRANDTOTAL, model.getTotalAmount());
            //values.put(ORD_DATE, strings[8]);
            values.put(ORD_PAYMODE, model.getPayment_type());
            //values.put(ORD_TIME, strings[10]);
            values.put(STATUS, "OP");
            values.put(ORD_IS_DELIVERED, "N");
            values.put(ORD_INSTANT, "Y");
            values.put(ORD_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(ORD_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
//            String dateStr = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1);
//            // Parse the date string to a LocalDate object
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
//            LocalDate dateObj = LocalDate.parse(dateStr, formatter);
//
//            // Format the LocalDate object as desired
//            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");
//
//            String S=dateObj.format(outputFormatter);
            values.put(ORD_DATE_NEW, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

            // values.put(ORD_DATE_NEW,S );


            pKey = (int) db.insert(TABLE_RECENT_ORDERS, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return pKey;
    }

    public static int insertNewCollectionHeaderDb(SQLiteDatabase dbOuter,CollectionHeaderDataModel model) {

        int pKey = 0;
        final SQLiteDatabase db = dbOuter;

            ContentValues values = new ContentValues();
            values.put(ORD_ID,model.getClr_collection_number());
            values.put(ORDERNO,model.getClr_collection_number());
            values.put(ORD_CUSID, model.getCus_id());
            // values.put(ORD_DISCOUNT, model.getDiscount());
            values.put(ORD_DISCOUNT, "0.00");
            values.put(ORD_SUBTOT_WODISCOUNT, model.getSubTotal());
            values.put(ORD_SUBTOTAL, model.getSubTotal());
            values.put(ORD_VAT, model.getVat());
            values.put(ORD_GRANDTOTAL, model.getTotalAmount());
            //values.put(ORD_DATE, strings[8]);
            values.put(ORD_PAYMODE, model.getPayment_type());
            //values.put(ORD_TIME, strings[10]);
            values.put(STATUS, "OP");
            values.put(ORD_IS_DELIVERED, "N");
            values.put(ORD_INSTANT, "Y");
            values.put(ORD_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            values.put(ORD_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));
//            String dateStr = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1);
//            // Parse the date string to a LocalDate object
//            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
//            LocalDate dateObj = LocalDate.parse(dateStr, formatter);
//
//            // Format the LocalDate object as desired
//            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");
//
//            String S=dateObj.format(outputFormatter);
            values.put(ORD_DATE_NEW, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));

            // values.put(ORD_DATE_NEW,S );


            pKey = (int) db.insert(TABLE_RECENT_ORDERS, null, values);


        return pKey;
    }


    public static void insertRecentOrderDeliveryHeaderData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_ORDERS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(ORD_ID, strings[0]);
                values.put(ORDERNO, strings[1]);
                values.put(ORD_CUSID, strings[2]);
                values.put(ORD_DISCOUNT, strings[3]);
                values.put(ORD_SUBTOT_WODISCOUNT, strings[4]);
                values.put(ORD_SUBTOTAL, strings[5]);
                values.put(ORD_VAT, strings[6]);
                values.put(ORD_GRANDTOTAL, strings[7]);
                values.put(ORD_DATE, strings[8]);
                values.put(ORD_PAYMODE, strings[9]);
                values.put(ORD_TIME, strings[10]);
                values.put(STATUS, "OP");
                values.put(ORD_IS_DELIVERED, "N");
                values.put(ORD_INSTANT, "N");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_ORDERS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    public static void insertRecentOrderDeliveryHeaderDataNew(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_RECENT_ORDERS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(ORD_ID, strings[0]);
                values.put(ORDERNO, strings[1]);
                values.put(ORD_CUSID, strings[2]);
                values.put(ORD_DISCOUNT, strings[3]);
                values.put(ORD_SUBTOT_WODISCOUNT, strings[4]);
                values.put(ORD_SUBTOTAL, strings[5]);
                values.put(ORD_VAT, strings[6]);
                values.put(ORD_GRANDTOTAL, strings[7]);
                values.put(ORD_DATE, strings[8]);
                values.put(ORD_PAYMODE, strings[9]);
                values.put(ORD_TIME, strings[10]);
                values.put(STATUS, "OP");
                values.put(ORD_IS_DELIVERED, "N");
                String dateStr = strings[8];
                // Parse the date string to a LocalDate object
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
                LocalDate dateObj = LocalDate.parse(dateStr, formatter);

                // Format the LocalDate object as desired
                DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

                String S=dateObj.format(outputFormatter);

                values.put(ORD_DATE_NEW,S );

                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_RECENT_ORDERS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

//    public static int insertNewCollectionHeader(CollectionHeaderDataModel model) {
//        final SQLiteDatabase db = open();
//        int pKey = 0;
//        db.beginTransaction();
//        try {
//            ContentValues values = new ContentValues();
//            values.put(TRANSACTION_ID, model.getTransaction_id());
//            values.put(ORD_ID, strings[0]);
//            values.put(ORDERNO,model.getClr_collection_number());
//            values.put(ORD_CUSID, model.getCus_id());
//            values.put(ORD_DISCOUNT, model.getDiscount());
//            values.put(ORD_SUBTOT_WODISCOUNT, model.getSubTotal());
//            values.put(ORD_SUBTOTAL, model.getSubTotal());
//            values.put(ORD_VAT, model.getVat());
//            values.put(ORD_GRANDTOTAL, model.getTotalAmount());
//            values.put(ORD_DATE, strings[8]);
//            values.put(ORD_PAYMODE, model.getPayment_type());
//            values.put(ORD_TIME, strings[10]);
//            values.put(STATUS, "OP");
//            values.put(ORD_IS_DELIVERED, "N");
//            pKey = (int) db.insert(TABLE_NEW_COLLECTION_HEADER, null, values);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "insertNewCollectionHeader exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//        return pKey;
//    }




    @SuppressLint("Range")
    public static ArrayList<RecentSalesHomeModel> getAllOrderDeliveryHeaderData(String customerID) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
        String selectQuery = "SELECT id,ord_ExpDate,ord_cusID as sal_cus_ID,orderNo as sal_txn_ID,ord_id as sal_ID,ord_date as sld_date,ord_time as sld_time,ord_date as date,ord_ExpDate as date,ord_paymode,ord_LPO_Number from tb_recent_order_delivery_header where ord_is_delivered='N' and status<> 'R' and ord_cusID= "+ customerID +"  " +
                " order by date(ORD_DATE) ASC , time(ord_time) ASC";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new RecentSalesHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setSalTxnId(cursor.getString(cursor.getColumnIndex("sal_txn_ID")));
                data.setSalID(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSalesDate(cursor.getString(cursor.getColumnIndex("sld_date")));
                data.setSalesTime(cursor.getString(cursor.getColumnIndex("sld_time")));
                data.setOrd_paymode(cursor.getString(cursor.getColumnIndex("ord_paymode")));
                data.setLpo_number(cursor.getString(cursor.getColumnIndex("ord_LPO_Number")));
                data.setExpDelSate(cursor.getString(cursor.getColumnIndex("ord_ExpDate")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    @SuppressLint("Range")
    public static ArrayList<RecentSalesHomeModel> getAllOrderDeliveryHeaderDataByID(String saltrxnid) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
        String selectQuery = "SELECT ord_LPO_Number,id,ord_cusID as sal_cus_ID,orderNo as sal_txn_ID,ord_id as sal_ID,ord_date as sld_date,ord_time as sld_time,ord_date as date,ord_paymode," +
                "ord_Discount,ord_SubTot_WODiscount,ord_SubTotal,ord_VAT,ord_GrandTotal from tb_recent_order_delivery_header where  orderNo= '"+ saltrxnid +"'  " +
                " ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new RecentSalesHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setSalTxnId(cursor.getString(cursor.getColumnIndex("sal_txn_ID")));
                data.setSalID(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSalesDate(cursor.getString(cursor.getColumnIndex("sld_date")));
                data.setSalesTime(cursor.getString(cursor.getColumnIndex("sld_time")));
                data.setOrd_paymode(cursor.getString(cursor.getColumnIndex("ord_paymode")));
                data.setDiscount_od(cursor.getString(cursor.getColumnIndex("ord_Discount")));
                data.setSubtotalwo_od(cursor.getString(cursor.getColumnIndex("ord_SubTot_WODiscount")));
                data.setSubtotal_od(cursor.getString(cursor.getColumnIndex("ord_SubTotal")));
                data.setVatamount_od(cursor.getString(cursor.getColumnIndex("ord_VAT")));
                data.setGrandtotal(cursor.getString(cursor.getColumnIndex("ord_GrandTotal")));
                data.setLpo_number(cursor.getString(cursor.getColumnIndex("ord_LPO_Number")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    @SuppressLint("Range")
    public static String getOrderTotalAmount(String CustID, String ordid) {
        String amount = "0";

        String sumQuery = "select ifnull(sum(ord_GrandTotal),0) as Total  from tb_recent_order_delivery_header INV  where ord_CusID='"+CustID+"' and ord_paymode='CR' and ord_id='"+ordid+"'";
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
    public static String getOrderTotalAmount(SQLiteDatabase db, String CustID, String ordid) {
        String amount = "0";

        String sumQuery = "select ifnull(sum(ord_GrandTotal),0) as Total  from tb_recent_order_delivery_header INV  where ord_CusID='"+CustID+"' and ord_paymode='CR' and ord_id='"+ordid+"'";

        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("Total"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        // db.close();
        return amount;
    }

    @SuppressLint("Range")
    public static String getLponumber(String saltrxnid) {
        String amount = "";

        String sumQuery = "select ifnull(ord_LPO_Number,'') as ord_LPO_Number  from tb_recent_order_delivery_header INV  where orderNo='"+saltrxnid+"' ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("ord_LPO_Number"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static String getSalTrxnid(String salid) {
        String amount = "";

        String sumQuery = "select ifnull(orderNo,'') as orderno  from tb_recent_order_delivery_header INV  where ord_id='"+salid+"' ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getString(cursor.getColumnIndex("orderno"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }

    @SuppressLint("Range")
    public static String getTotalAmount(String CustID) {
        String amount = "0";

        String sumQuery = "select ifnull(sum(ord_GrandTotal),0) as Total  from tb_recent_order_delivery_header INV  where ord_CusID='"+CustID+"' and status in('OP','ND')";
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


    @SuppressLint("Range")
    public static ArrayList<RecentSalesHomeModel> getAllOrderDeliveryHeaderDataAll(String Status) {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
        String selectQuery ="";
        if(Status.equals("All"))
        {
            selectQuery="SELECT h.ord_paymode,h.id,ord_cusID as sal_cus_ID,c.customer_code,c.customer_name as customername,c.cus_NameArabic,h.orderNo as sal_txn_ID,h.ord_id as sal_ID,h.ord_ExpDate as sld_date,ord_time as sld_time,h.ord_date as date,h.status  from tb_recent_order_delivery_header h" +
                    " inner join tb_customer c on c.customer_id=h.ord_cusID    " +  //where ord_is_delivered='N'
                    " order by ord_id desc";
        }
        else {
            selectQuery = "SELECT h.ord_paymode,h.id,h.ord_cusID as sal_cus_ID,c.customer_code,c.customer_name as customername,c.cus_NameArabic,h.orderNo as sal_txn_ID,h.ord_id as sal_ID,h.ord_ExpDate as sld_date,ord_time as sld_time,h.ord_date as date,h.status from tb_recent_order_delivery_header h " +
                    " inner join tb_customer c on c.customer_id=h.ord_cusID where  h.status='"+Status+"' " +
                    " order by ord_id desc";  //ord_is_delivered='N' and
        }
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new RecentSalesHomeModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex("id")));
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                data.setCustCode(cursor.getString(cursor.getColumnIndex("customer_code")));
                data.setCustName(cursor.getString(cursor.getColumnIndex("customername")));
                data.setArabicName(cursor.getString(cursor.getColumnIndex("cus_NameArabic")));
                data.setSalTxnId(cursor.getString(cursor.getColumnIndex("sal_txn_ID")));
                data.setSalID(cursor.getString(cursor.getColumnIndex("sal_ID")));
                data.setSalesDate(cursor.getString(cursor.getColumnIndex("sld_date")));
                data.setSalesTime(cursor.getString(cursor.getColumnIndex("sld_time")));
                data.setOrdDelstatus(cursor.getString(cursor.getColumnIndex("status")));
                data.setOrderpaymode(cursor.getString(cursor.getColumnIndex("ord_paymode")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    @SuppressLint("Range")
    public static ArrayList<RecentSalesHomeModel> getAllOrderDeliveryHeaderDataAllNew() {

        ArrayList<RecentSalesHomeModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_RECENT_SALES + " WHERE " + SAL_CUS_ID + " = ? GROUP BY " + SAL_ID ;
        String selectQuery ="";

        selectQuery="SELECT distinct ord_cusID as sal_cus_ID from tb_recent_order_delivery_header h where ifnull(ord_instant,'N')='N' ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentSalesHomeModel data = new RecentSalesHomeModel();
                data.setSalCusId(cursor.getString(cursor.getColumnIndex("sal_cus_ID")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateIsDelivered(String OrderID,String Status){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ORD_IS_DELIVERED,Status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderID +"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateIsDelivered(SQLiteDatabase db, String OrderID,String Status){





            ContentValues values = new ContentValues();
            values.put(ORD_IS_DELIVERED,Status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderID +"'",null);


        // db.close();
    }


//    public static void updateOpentoNotDelivered(String cusID){
//
//        final SQLiteDatabase db = open();
//        db.beginTransaction();
//
//        try {
//            ContentValues values = new ContentValues();
//            values.put(STATUS,"ND");
//            db.update(TABLE_RECENT_ORDERS,values,ORD_CUSID + " = "+ cusID +"" ,null);
//            db.setTransactionSuccessful();
//        } catch (Exception e) {
//            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
//        } finally {
//            db.endTransaction();
//        }
//        db.close();
//    }

    public static void updateOpentoNotDelivered(String cusID) {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE " + TABLE_RECENT_ORDERS + " SET STATUS = 'ND'  WHERE STATUS='OP' AND ORD_CUSID = '" + cusID + "'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateNotDeliveredtoDelivered(String OrderID,String status){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(STATUS,status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderID +"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateNotDeliveredtoDelivered(SQLiteDatabase db, String OrderID,String status){





            ContentValues values = new ContentValues();
            values.put(STATUS,status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderID +"'",null);


        // db.close();
    }


    public static void updateStatus(String OrderNumber,String status){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(STATUS,status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderNumber +"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void updateStatusDb(SQLiteDatabase dbOuter, String OrderNumber,String status){

        final SQLiteDatabase db = dbOuter;
        

        try {
            ContentValues values = new ContentValues();
            values.put(STATUS,status);
            db.update(TABLE_RECENT_ORDERS,values,ORD_ID + " = '"+ OrderNumber +"'",null);
            
        } catch (Exception e) {  } 
        
    }


    /*
    public static ArrayList<RecentOrderHomeModel> getRecentOrderItems(String orderId) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + ORDERID  + " = ? GROUP BY a.odd_itm_id,c.sort_id" ;  //,b.prd_upc,ifnull(f.pld_CasePrice,b.prd_case_price) prd_case_price,ifnull(f.pld_PiecePrice,b.prd_piece_price) prd_piece_price
        String selectQuery = "SELECT a.odd_caseQty,a.odd_pieceQty,a.odd_h_uom_id,a.odd_l_uom_id ,a.odd_itm_id,a.ord_cus_id,b.prd_name,b.prd_cat_id,b.prd_sct_id,b.prd_NameArabic FROM tb_recent_orders a " +
                "inner join tb_Route_Items b ON  b.prd_id = a.odd_itm_id " +
                "inner join tb_cus_map_detail c ON  c.prd_id = a.odd_itm_id " +
                "inner join tb_cus_map_header d ON d.cpm_pmg_id = c.cpm_pmg_id and d.cus_id = a.ord_cus_id " +
                "inner join tb_Customer e on e.Customer_id=a.ord_cus_id " +
                "left OUTER join tb_Customer_Items f ON f.prd_id = a.odd_itm_id and e.customer_id = f.rcs_cus_ID " +
                "WHERE a.orderId = '"+orderId+"' order by CAST(ifnull(b.sort_id,0) as INT)" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(ODD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                //data.setCasePrice(cursor.getString(cursor.getColumnIndex("prd_case_price")));
                //data.setPiecePrice(cursor.getString(cursor.getColumnIndex("prd_piece_price")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(ODD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                data.sethUomId(cursor.getString(cursor.getColumnIndex(ODD_H_UOM_ID)));
                data.setlUomId(cursor.getString(cursor.getColumnIndex(ODD_L_UOM_ID)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                //data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
                data.setCatID(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdArabicName(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
//                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                //data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));

                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RecentOrderHomeModel> getFilteredRecentItems(String Query) {

        ArrayList<RecentOrderHomeModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_DELIVERY_DETAILS + " WHERE " + Query;
//        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Customer_Items b INNER JOIN tb_Route_Items c ON a.odd_itm_id=b.prd_id=c.prd_id WHERE " + Query;
        String selectQuery = "SELECT * FROM tb_recent_orders a INNER JOIN tb_Customer_Items b ON b.prd_id = a.odd_itm_id INNER JOIN tb_Route_Items c ON a.odd_itm_id=c.prd_id WHERE " + Query  + "GROUP BY a.odd_itm_id" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RecentOrderHomeModel data = new  RecentOrderHomeModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(ODD_ITM_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex("prd_name")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("pld_CasePrice")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("pld_PiecePrice")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(ODD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(ODD_PIECEQTY)));
                data.setUpc(cursor.getString(cursor.getColumnIndex("prd_upc")));
//                data.setOdd_TotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setDatetime(cursor.getString(cursor.getColumnIndex(CREATED_DATE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

     */
    public static int gettotaldelCountForToday() {
        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Today's date in dd-MMM-yyyy format (e.g., 31-Oct-2025)
            String today = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault())
                    .format(new Date());

            String query = "SELECT COUNT(*) FROM " + TABLE_RECENT_ORDERS +
                    " WHERE " + STATUS + " IN ('ND','FD','PD')" +
                    " AND " + ORD_EXP_DATE + " = ?";

            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }

        } catch (Exception e) {
            Log.e("DB", "Error counting recent orders: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return count;
    }
    public static int getPendingDeliveryCountForToday() {
        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Today's date in dd-MMM-yyyy format (e.g., 31-Oct-2025)
            String today = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault())
                    .format(new Date());

            String query = "SELECT COUNT(*) FROM " + TABLE_RECENT_ORDERS +
                    " WHERE " + STATUS + " = 'ND'" +
                    " AND " + ORD_EXP_DATE + " = ?";

            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }

        } catch (Exception e) {
            Log.e("DB", "Error counting pending deliveries: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return count;
    }
    public static int getTodaysDeliveryCount() {
        int count = 0;
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Today's date as dd-MMM-yyyy (e.g., 31-Oct-2025)
            String today = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault())
                    .format(new Date());

            String query = "SELECT COUNT(*) FROM " + TABLE_RECENT_ORDERS +
                    " WHERE " + STATUS + " IN ('PD', 'FD')" +
                    " AND " + ORD_EXP_DATE + " = ?";

            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }

        } catch (Exception e) {
            Log.e("DB", "Error counting today's delivered: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return count;
    }
    public static int[] getTodayDeliverySummary() {
        int[] counts = new int[3];  // [0]=pending, [1]=delivered, [2]=total
        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            // Today's date in dd-MMM-yyyy format
            String today = new SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault())
                    .format(new Date());

            String query = "SELECT " +
                    "SUM(CASE WHEN " + STATUS + " IN ('ND','OP' )THEN 1 ELSE 0 END) AS pendingCount, " +
                    "SUM(CASE WHEN " + STATUS + " IN ('PD', 'FD') THEN 1 ELSE 0 END) AS deliveredCount, " +
                    "SUM(CASE WHEN " + STATUS + " IN ('ND', 'PD', 'FD','OP') THEN 1 ELSE 0 END) AS totalCount " +
                    "FROM " + TABLE_RECENT_ORDERS +
                    " WHERE " + ORD_EXP_DATE + " = ?";

            cursor = db.rawQuery(query, new String[]{today});

            if (cursor != null && cursor.moveToFirst()) {
                counts[0] = cursor.getInt(0); // Pending (ND)
                counts[1] = cursor.getInt(1); // Delivered Today (PD, FD)
                counts[2] = cursor.getInt(2); // Total (ND + PD + FD)
            }

        } catch (Exception e) {
            Log.e("DB", "Error fetching delivery summary: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return counts;
    }
    public static void updateOrderType(String OrderID,String Status,String ordCusID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(ORD_PAYMODE,Status);
            db.update(TABLE_RECENT_ORDERS, values, ORD_ID + " = ? and " + ORD_CUSID  + " = ? "   , new String[]{OrderID,ordCusID});

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateDelnoteInvoiceType(String OrderID,String Status,String ordCusID){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(DELNOTE_INVOICETYPE,Status);
            db.update(TABLE_RECENT_ORDERS, values, ORD_ID + " = ? and " + ORD_CUSID  + " = ? "   , new String[]{OrderID,ordCusID});

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
}