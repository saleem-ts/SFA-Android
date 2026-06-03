package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import java.util.ArrayList;

public class CollectionDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_COLLECTION_REQ_DETAILS= "tb_Collection_Req_Details";

    //Columns
    private static final String ID = "id";
    private static final String CLD_CLR_ID = "cld_clr_id";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CLD_CASE_PRICE = "cld_CasePrice";
    private static final String CLD_PIECE_PRICE = "cld_PiecePrice";
    private static final String CLD_CASE_QTY = "cld_case_qty";
    private static final String CLD_PIECE_QTY = "cld_piece_qty";
    private static final String CLD_QTY = "cld_qty";
    private static final String CLD_PRICE = "cld_price";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";


    //Create table query
    private static final String CREATE_COLLECTION_REQ_DETAILS_TABLE = "CREATE TABLE " + TABLE_COLLECTION_REQ_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLD_CLR_ID + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CLD_CASE_PRICE + " TEXT,"
            + CLD_PIECE_PRICE + " TEXT,"
            + CLD_CASE_QTY + " TEXT,"
            + CLD_PIECE_QTY + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT"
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

        db.execSQL(CREATE_COLLECTION_REQ_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_COLLECTION_REQ_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_COLLECTION_REQ_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_COLLECTION_REQ_DETAILS);
    }
    public static void insertAllCollectionReqDetails(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.execSQL("delete from "+ TABLE_COLLECTION_REQ_DETAILS);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CLD_CLR_ID, strings[0]);
                values.put(CLD_ITM_ID, strings[1]);
                values.put(CLD_CASE_PRICE, strings[6]);
                values.put(CLD_PIECE_PRICE, strings[7]);
                values.put(CLD_CASE_QTY, strings[5]);
                values.put(CLD_PIECE_QTY, strings[4]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
             //   String clrId = getCldClrID(strings[0],db);
              //  if(clrId.equals("0")){
                    db.insert(TABLE_COLLECTION_REQ_DETAILS, null, values);
             //   }
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCompetitorActivity exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CollectionReqDetailsDataModel> getCollectionDetails(String clrID) {

        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CollectionReqDetailsDataModel data = new CollectionReqDetailsDataModel();
                data.setReqQty(cursor.getString(cursor.getColumnIndex(CLD_QTY)));
                data.setQty(cursor.getString(cursor.getColumnIndex(CLD_QTY)));
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setPrice(cursor.getString(cursor.getColumnIndex(CLD_PRICE)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static String getCldClrID(String cldClrId,SQLiteDatabase db) {
        String id = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ?";
        // Open database for Read / Write
      //  final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cldClrId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                id = cursor.getString(cursor.getColumnIndex(CLD_CLR_ID));
                cursor.moveToNext();
            }
            cursor.close();
        }

    //    db.close();
        return id;
    }


    public static String getReqQty(String clrID,String itmID) {
        String reqQty = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_COLLECTION_REQ_DETAILS + " WHERE " + CLD_CLR_ID + " = ? AND " +
                CLD_ITM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrID,itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reqQty = cursor.getString(cursor.getColumnIndex(CLD_QTY));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reqQty;
    }

}