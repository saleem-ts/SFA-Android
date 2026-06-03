package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.io.IOException;
import java.io.StringReader;

public class CusOrderAmtTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_HEADER = "tb_cus_order_amt";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String CPM_PMG_ID = "cpm_pm_id";

    private static final String TOTAL_AMT = "total_Amt";
    private static final String TOTAL_QUOTATION_AMT = "total_Quotation_Amt";

    //Create table query
    private static final String CREATE_CUS_MAP_HEADER = "CREATE TABLE " + TABLE_CUS_MAP_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + TOTAL_AMT + " DOUBLE,"
            + TOTAL_QUOTATION_AMT + " DOUBLE"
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
        db.execSQL(CREATE_CUS_MAP_HEADER);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUS_MAP_HEADER);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUS_MAP_HEADER + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_CUS_MAP_HEADER);
    }

    public static void deleteCusMapHeader(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(CUS_ID, object.get("cusID") == null || object.get("cusID").isJsonNull() ? "" : object.get("cusID").getAsString());
                    values.put(TOTAL_AMT, object.get("TotalAmount") == null || object.get("TotalAmount").isJsonNull() ? 0.00 : Double.parseDouble(object.get("TotalAmount").getAsString()));
                    values.put(TOTAL_QUOTATION_AMT, object.get("TotalQuotationAmount") == null || object.get("TotalQuotationAmount").isJsonNull() ? 0.00 : Double.parseDouble(object.get("TotalQuotationAmount").getAsString()));

                    db.insert(TABLE_CUS_MAP_HEADER, null, values);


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
    public static void insertAllCusMapHeader(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUS_MAP_HEADER,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CUS_ID, strings[0]);
                values.put(TOTAL_AMT, Double.parseDouble(strings[1]));
                values.put(TOTAL_QUOTATION_AMT, Double.parseDouble(strings[2]));
                db.insert(TABLE_CUS_MAP_HEADER, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateOrderAmount(String CustID,Double totalamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Amt = total_Amt+  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateOrderAmount(SQLiteDatabase db, String CustID,Double totalamt){





            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Amt = total_Amt+  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");


        // db.close();
    }



public static void updateOrderAmountDb(SQLiteDatabase dbOuter, String CustID,Double totalamt){

        final SQLiteDatabase db = dbOuter;

            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Amt = total_Amt+  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");

        
    }
    public static void updateOrderAmountReduce(String CustID,Double totalamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Amt = total_Amt-  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static void updateQuotationAmount(String CustID,Double totalamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Quotation_Amt = total_Quotation_Amt+  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

public static void updateQuotationAmountDb(SQLiteDatabase dbOuter, String CustID,Double totalamt){

        final SQLiteDatabase db = dbOuter;

            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Quotation_Amt = total_Quotation_Amt+  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");

        
    }




    public static void updateQuotationAmountReduce(String CustID,Double totalamt){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+ TABLE_CUS_MAP_HEADER +" SET total_Quotation_Amt = total_Quotation_Amt-  " + totalamt  + "  WHERE  cus_id = '"+CustID+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static double getTotalQuoattionAmount(String CustID) {
        double amount = 0.000;

        String sumQuery = "select ifnull(sum(total_Quotation_Amt),0.000) as TotalQuotation  from tb_cus_order_amt  where cus_id='"+CustID+"' ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getDouble(cursor.getColumnIndex("TotalQuotation"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
    public static double getTotalOrderAmount(String CustID) {
        double amount = 0.000;

        String sumQuery = "select ifnull(sum(total_Amt),0.000) as Total  from tb_cus_order_amt  where cus_id='"+CustID+"' ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                amount = cursor.getDouble(cursor.getColumnIndex("Total"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return amount;
    }
}
