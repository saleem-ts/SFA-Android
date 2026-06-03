package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerSequenceDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class CustomerSequenceTableAdapter {
    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUS_MAP_HEADER = "tb_customer_sequence";

    //Columns
    private static final String ID = "id";
    private static final String CUS_ID = "cus_id";
    private static final String SEQ_NO = "seq_no";
    private static final String IS_VISITED = "is_visited";


    //Create table query
    private static final String CREATE_CUS_MAP_HEADER = "CREATE TABLE " + TABLE_CUS_MAP_HEADER
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CUS_ID + " TEXT,"
            + SEQ_NO + " INTEGER,"
            + IS_VISITED + " TEXT"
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

    public static long insertCustomerSequence(ArrayList<CustomerSequenceDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {
            // for (String[] strings : response) {
            for (int i = 0; i < model.size(); i++) {
                int custId = IsCustomerExits(model.get(i).getCusID(), db);
                ContentValues values = new ContentValues();
                if (custId == 0) {

                    values.put(CUS_ID, model.get(i).getCusID());
                    values.put(SEQ_NO, model.get(i).getSeqno());
                    values.put(IS_VISITED, "N");
                }
                else
                {
                    //values.put(CUS_ID, model.get(i).getCusID());
                    values.put(SEQ_NO, model.get(i).getSeqno());
                }
                    if (custId == 0) {
                        db.insert(TABLE_CUS_MAP_HEADER, null, values);
                    } else {
                        // db.update(TABLE_CUSTOMER, values, CUSTOMER_ID + " = ?", new String[]{strings[0]});
                        db.update(TABLE_CUS_MAP_HEADER, values, "cus_id = "+custId+"", null);

                    }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }
    public static int IsCustomerExits(String cusID, SQLiteDatabase db) {

        int isCustomerExits = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUS_MAP_HEADER + " WHERE " + CUS_ID + " = ?";
        // Open database for Read / Write
        //   final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isCustomerExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(CUS_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }

        //  db.close();
        return isCustomerExits;
    }




    public static int  getSequenceno(String CustID) {
        int sequence = 0;

        String sumQuery = "select seq_no  from tb_customer_sequence  where cus_id='"+CustID+"' ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                sequence = cursor.getInt(cursor.getColumnIndex("seq_no"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return sequence;
    }

    public static int  getlastvisited() {
        int sequence = 0;

        String sumQuery = "select max(s.seq_no) as seq_no  from tb_customer_sequence s" +
                " where s.cus_id in(select cus_id from tb_Customer_visit_status Where cus_id in(select customer_id from tb_Customer where isScheduled='Y' ) ) ";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                sequence = cursor.getInt(cursor.getColumnIndex("seq_no"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return sequence;
    }

}
