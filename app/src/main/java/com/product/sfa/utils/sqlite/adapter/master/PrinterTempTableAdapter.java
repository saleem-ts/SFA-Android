package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import java.util.ArrayList;


public class PrinterTempTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_REASON = "tb_Printer_Temp";

    //Columns
    private static final String ID = "id";
    private static final String RPR_ID = "rpr_ID";
    private static final String MAC_ID = "MacID";
    private static final String PRINTER_TYPE = "PrinterType";


    private static final String PRINTER_MODEL = "PrinterModel";


    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_REASON
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + RPR_ID + " TEXT,"
            + MAC_ID + " TEXT,"
            + PRINTER_TYPE + " TEXT,"
            + PRINTER_MODEL + " TEXT"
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
        db.execSQL(CREATE_REASON_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REASON);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REASON + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_REASON);
    }

    public static void delete(){
        final SQLiteDatabase db = open();
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REASON);
        onCreate(db);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REASON,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertPrinterDetails(String printername) {

        final SQLiteDatabase db = open();
        db.beginTransaction();
        db.delete(TABLE_REASON,null,null);
        try {
            ContentValues values = new ContentValues();
            values.put(RPR_ID, "0");
            values.put(MAC_ID, printername);
            values.put(PRINTER_TYPE, "RP");
            if(printername.contains("MIP")) {
                values.put(PRINTER_MODEL, "MIP");
            }
            else
            {
                values.put(PRINTER_MODEL, "6824");
            }
            db.insert(TABLE_REASON, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();

    }

    public static void insertAllRoute(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            db.delete(TABLE_REASON,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //SELECT PRINTF('%06d', 527);
                values.put(RPR_ID, strings[0]);
                values.put(MAC_ID, strings[1]);
                values.put(PRINTER_TYPE, strings[2]);
                values.put(PRINTER_MODEL, strings[3]);
                db.insert(TABLE_REASON, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllRoute exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<PrinterDataModel> getPrinterDetails(String printertype) {

        ArrayList<PrinterDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE " + PRINTER_TYPE + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{printertype});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PrinterDataModel data = new PrinterDataModel();
                //data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setRpr_ID(cursor.getString(cursor.getColumnIndex(RPR_ID)));
                data.setMacID(cursor.getString(cursor.getColumnIndex(MAC_ID)));
                data.setPrinterModel(cursor.getString(cursor.getColumnIndex(PRINTER_MODEL)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<PrinterDataModel> getPrinterDetailsBoth(String printertype) {

        ArrayList<PrinterDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_REASON + " WHERE PRINTERTYPE in("+printertype+")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PrinterDataModel data = new PrinterDataModel();
                //data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setRpr_ID(cursor.getString(cursor.getColumnIndex(RPR_ID)));
                data.setMacID(cursor.getString(cursor.getColumnIndex(MAC_ID)));
                data.setPrinterModel(cursor.getString(cursor.getColumnIndex(PRINTER_MODEL)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String GetPrinterMacID() {
        String macid = "";

        String sumQuery = "select MacID from  tb_Printer";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                macid = cursor.getString(cursor.getColumnIndex("MacID"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return macid;


    }



    public static  ArrayList<PrinterDataModel> GetAllPrinter() {

        ArrayList<PrinterDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_Printer " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PrinterDataModel data = new PrinterDataModel();
                data.setRpr_ID(cursor.getString(cursor.getColumnIndex(RPR_ID)));
                data.setMacID(cursor.getString(cursor.getColumnIndex(MAC_ID)));
                data.setPrinterType(cursor.getString(cursor.getColumnIndex(PRINTER_TYPE)));
                data.setPrinterModel(cursor.getString(cursor.getColumnIndex(PRINTER_MODEL)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


}
