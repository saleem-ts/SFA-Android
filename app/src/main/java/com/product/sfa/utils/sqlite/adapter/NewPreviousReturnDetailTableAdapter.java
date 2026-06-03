package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;

import java.util.ArrayList;

public class NewPreviousReturnDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_PREVIOUS_RETURN_DETAILS = "tb_New_Previous_Return_Details";

    //Columns
    private static final String ID = "id";
    private static final String HEAD_ID = "head_id";
    private static final String DLN_ID = "dln_id";
    private static final String RSN_ID = "rsn_id";
    private static final String ITM_ID = "itm_id";
    private static final String CASEPRICE = "caseprice";
    private static final String PIECEPRICE = "pieceprice";
    private static final String EPIECEQTY = "epieceqty";
    private static final String RPIECEQTY = "rpieceqty";
    private static final String ECASEQTY = "ecaseqty";
    private static final String RCASEQTY = "rcaseqty";
    private static final String ORD_ID = "ord_id";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String UPC = "upc";
    private static final String LINETOTAL = "linetotal";
    private static final String CASEADJQTY = "caseadjqty";
    private static final String PIECEADJQTY = "pieceadjqty";
    private static final String CASERTNQTY = "casertnqty";
    private static final String PIECERTNQTY = "piecertnqty";
    private static final String CASEFINQTY = "casefinqty";
    private static final String PIECEFINQTY = "piecefinqty";
    private static final String MODE = "mode";
    private static final String DLN_DELIVERY_NO = "dln_delivery_no";



    //Create table query
    private static final String CREATE_NEW_PREVIOUS_RETURN_DETAILS_TABLE = "CREATE TABLE " + TABLE_NEW_PREVIOUS_RETURN_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEAD_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + DLN_ID + " TEXT,"
            + RSN_ID + " TEXT,"
            + CASEPRICE + " TEXT,"
            + PIECEPRICE + " TEXT,"
            + ECASEQTY + " TEXT,"
            + EPIECEQTY + " TEXT,"
            + RCASEQTY + " TEXT,"
            + RPIECEQTY + " TEXT,"
            + ORD_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + UPC + " TEXT,"
            + LINETOTAL + " TEXT,"
            + CASEADJQTY + " TEXT,"
            + PIECEADJQTY + " TEXT,"
            + CASERTNQTY + " TEXT,"
            + PIECERTNQTY + " TEXT,"
            + CASEFINQTY + " TEXT,"
            + PIECEFINQTY + " TEXT,"
            + MODE + " TEXT,"
            + DLN_DELIVERY_NO + " TEXT"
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

        db.execSQL(CREATE_NEW_PREVIOUS_RETURN_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_PREVIOUS_RETURN_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_PREVIOUS_RETURN_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static int insertAllPreviousReturnDetails(ArrayList<PreviousReturnDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(HEAD_ID, model.get(i).getHead_id());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(DLN_ID, model.get(i).getDln_id());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(CASEPRICE, model.get(i).getCaseprice());
                values.put(PIECEPRICE, model.get(i).getPieceprice());
                values.put(ECASEQTY, model.get(i).getEcaseqty());
                values.put(EPIECEQTY, model.get(i).getEpieceqty());
                values.put(RCASEQTY, model.get(i).getRcaseqty());
                values.put(RPIECEQTY, model.get(i).getRpieceqty());
                values.put(ORD_ID, model.get(i).getOrd_id());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(UPC, model.get(i).getUpc());
                values.put(LINETOTAL, model.get(i).getLineTotal());
                values.put(CASEADJQTY, model.get(i).getCsAdjQty());
                values.put(PIECEADJQTY, model.get(i).getPcAdjQty());
                values.put(CASERTNQTY, model.get(i).getRqty());
                values.put(PIECERTNQTY, model.get(i).getPcRqty());
                values.put(CASEFINQTY, model.get(i).getCsFinQty());
                values.put(PIECEFINQTY, model.get(i).getPcFinQty());
                values.put(MODE, model.get(i).getMode());
                values.put(DLN_DELIVERY_NO, model.get(i).getDln_delivery_no());
                insertNo = (int) db.insert(TABLE_NEW_PREVIOUS_RETURN_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllPreviousReturnDetails exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }


    public static ArrayList<PreviousReturnDetailsDataModel> getNewPreviousReturnDetails(String Head_ID) {

        ArrayList<PreviousReturnDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_PREVIOUS_RETURN_DETAILS + " WHERE " + HEAD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Head_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousReturnDetailsDataModel data = new PreviousReturnDetailsDataModel();
                data.setDln_id(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ECASEQTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(EPIECEQTY)));
                data.setRcaseqty(cursor.getString(cursor.getColumnIndex(RCASEQTY)));
                data.setRpieceqty(cursor.getString(cursor.getColumnIndex(RPIECEQTY)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setOrd_id(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setDln_delivery_no(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NO)));

                Double subTotal = Double.parseDouble(cursor.getString(cursor.getColumnIndex(RCASEQTY)))*Double.parseDouble(cursor.getString(cursor.getColumnIndex(CASEPRICE)))+
                        Double.parseDouble(cursor.getString(cursor.getColumnIndex(RPIECEQTY)))*Double.parseDouble(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                String SubTot=String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subTotal);
                data.setAmount(SubTot);
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<PreviousReturnDetailsDataModel> getPreviousReturnDetails(String Head_ID) {

        ArrayList<PreviousReturnDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_NEW_PREVIOUS_RETURN_DETAILS + " WHERE " + HEAD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{Head_ID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousReturnDetailsDataModel data = new PreviousReturnDetailsDataModel();
                data.setDln_id(cursor.getString(cursor.getColumnIndex(DLN_ID)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setItem_id(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ECASEQTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(EPIECEQTY)));
                data.setRcaseqty(cursor.getString(cursor.getColumnIndex(RCASEQTY)));
                data.setRpieceqty(cursor.getString(cursor.getColumnIndex(RPIECEQTY)));
                data.setCaseprice(cursor.getString(cursor.getColumnIndex(CASEPRICE)));
                data.setPieceprice(cursor.getString(cursor.getColumnIndex(PIECEPRICE)));
                data.setOrd_id(cursor.getString(cursor.getColumnIndex(ORD_ID)));
                data.setUpc(cursor.getString(cursor.getColumnIndex(UPC)));
                data.setLineTotal(cursor.getString(cursor.getColumnIndex(LINETOTAL)));
                data.setMode(cursor.getString(cursor.getColumnIndex(MODE)));
                data.setDln_delivery_no(cursor.getString(cursor.getColumnIndex(DLN_DELIVERY_NO)));
//                data.setCsAdjQty(cursor.getString(cursor.getColumnIndex(CASEADJQTY)));
//                data.setPcAdjQty(cursor.getString(cursor.getColumnIndex(PIECEADJQTY)));
//                data.setRqty(cursor.getString(cursor.getColumnIndex(CASERTNQTY)));
//                data.setPcRqty(cursor.getString(cursor.getColumnIndex(PIECERTNQTY)));
//                data.setCsFinQty(cursor.getString(cursor.getColumnIndex(CASEFINQTY)));
//                data.setPcFinQty(cursor.getString(cursor.getColumnIndex(PIECEFINQTY)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}
