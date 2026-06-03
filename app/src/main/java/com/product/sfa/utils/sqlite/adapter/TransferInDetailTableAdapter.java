package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;
import java.util.List;

public class TransferInDetailTableAdapter{
    private static final String TAG = "DBTransInDAdapters";

    //Table Name
    private static final String TABLE_TRANSFER_IN_DETAIL = "tb_TransferIn_detail";

    //Columns
    private static final String ID = "id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String ITEM_CODE = "item_code";
    private static final String HUOM = "Huom";
    private static final String HUOM_QTY = "Huom_qty";
    private static final String CHUOM_QTY = "CHuom_qty";
    private static final String LUOM = "Luom";
    private static final String LUOM_QTY = "Luom_qty";
    private static final String CLUOM_QTY = "CLuom_qty";
    private static final String TOT_QTY = "tot_qty";




    //Create table query
    private static final String CREATE_TRANSFER_IN_DETAIL_TABLE = "CREATE TABLE " + TABLE_TRANSFER_IN_DETAIL
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRANSACTION_ID + " TEXT,"
            + ITEM_CODE + " TEXT,"
            + HUOM + " TEXT,"
            + HUOM_QTY + " TEXT,"
            + CHUOM_QTY + " TEXT,"
            + LUOM + " TEXT,"
            + LUOM_QTY + " TEXT,"
            + CLUOM_QTY + " TEXT,"
            + TOT_QTY + " TEXT"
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
        db.execSQL(CREATE_TRANSFER_IN_DETAIL_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFER_IN_DETAIL);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TRANSFER_IN_DETAIL + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TRANSFER_IN_DETAIL);
    }
    {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TRANSFER_IN_DETAIL,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllTransferInDetailData(VanTransferDataModel model, String TransferCode) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            ContentValues values = new ContentValues();
            values.put(TRANSACTION_ID, TransferCode);
            values.put(ITEM_CODE, model.getItemCode());
            values.put(HUOM, model.getHUOM());
            values.put(HUOM_QTY, model.getHQty());
            values.put(LUOM, model.getLUOM());
            values.put(LUOM_QTY, model.getLQty());
            values.put(CHUOM_QTY, model.getAdjQty());
            values.put(CLUOM_QTY, model.getLAdjQty());
            values.put(TOT_QTY, "0");
            insertNo = (int) db.insert(TABLE_TRANSFER_IN_DETAIL, null, values);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllStockItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static void updateCHQTY(String id,String CODE, String tstatus) {

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CHUOM_QTY, tstatus);
        db.update(TABLE_TRANSFER_IN_DETAIL, values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ?  " , new String[]{id,CODE});

        db.close();
        //return status;
    }public static void updateCLQTY(String id,String CODE, String tstatus) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CLUOM_QTY, tstatus );
        // updating row

        db.update(TABLE_TRANSFER_IN_DETAIL, values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ?  " , new String[]{id,CODE});
        db.close();
        //return status;
    }

    public static void update_Total_qty(String Transid, String CODE,double qty) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOT_QTY, qty );
        // updating row

        db.update(TABLE_TRANSFER_IN_DETAIL, values, TRANSACTION_ID + " = ? AND " + ITEM_CODE + " = ?  " , new String[]{Transid,CODE});
        db.close();
        //return status;
    }

    public static ArrayList<VanTransferDataModel> getAllTransferInDetailData(String TransferCode) {

        ArrayList<VanTransferDataModel> model = new ArrayList<>();
        //String selectQuery = "SELECT * FROM " + TABLE_TRANSFER_IN_DETAIL +  " WHERE " + TRANSACTION_ID + " = ?";
       // String selectQuery = "SELECT DISTINCT " + ITEM_CODE+ "," + HUOM + "," + HUOM_QTY + "," +  LUOM + "," +  LUOM_QTY + "," +  CHUOM_QTY + "," +  CLUOM_QTY + "  FROM " + TABLE_TRANSFER_IN_DETAIL +  " WHERE " + TRANSACTION_ID + " = ?";
        String selectQuery = "SELECT DISTINCT \n" +
                "    tid.item_code,\n" +
                "    tid.Huom,\n" +
                "    tid.Huom_qty,\n" +
                "    tid.Luom,\n" +
                "    tid.LUOM_QTY,\n" +
                "    tid.CHuom_qty,\n" +
                "    tid.CLuom_qty,\n" +
                "    ri.weighing_item\n" +
                "FROM tb_TransferIn_Detail AS tid\n" +
                "LEFT JOIN tb_Route_Items AS ri\n" +
                "       ON tid.item_code = ri.prd_id\n" +
                "WHERE tid.transaction_id = ?";
/*"SELECT DISTINCT " + PRD_ID + "," + PRD_NAME + "," + CUST_ID + "," +
                PRD_BRD_ID + "," + PRD_CAT_ID + "," + PRD_SCT_ID + "," + PRD_CODE + " FROM " +
                TABLE_CUSTOMER_PRODUCTS + " WHERE " + Query;*/
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{TransferCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                VanTransferDataModel data = new VanTransferDataModel();
             //   data.setTransferCode(cursor.getString(cursor.getColumnIndex(TRANSACTION_ID)));
                data.setItemCode(cursor.getString(cursor.getColumnIndex(ITEM_CODE)));
                data.setHUOM(cursor.getString(cursor.getColumnIndex(HUOM)));
                data.setHQty(cursor.getString(cursor.getColumnIndex(HUOM_QTY)));
                data.setLUOM(cursor.getString(cursor.getColumnIndex(LUOM)));
                data.setLQty(cursor.getString(cursor.getColumnIndex(LUOM_QTY)));
                data.setAdjQty(cursor.getString(cursor.getColumnIndex(CHUOM_QTY)));
                data.setLAdjQty(cursor.getString(cursor.getColumnIndex(CLUOM_QTY)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static void insertAllTransferInDetailData(List<VanTransferDataModel> tempList, String TransferCode) {
        if (tempList == null || tempList.isEmpty() || TransferCode == null) {
            Log.e(TAG, "insertAllTransferInDetailData: Empty data, skipping insert.");
            return;
        }

        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (VanTransferDataModel model : tempList) {
                ContentValues values = new ContentValues();
                values.put(TRANSACTION_ID, TransferCode);
                values.put(ITEM_CODE, model.getItemCode());
                values.put(HUOM, model.getHUOM());
                values.put(HUOM_QTY, model.getHQty());
                values.put(LUOM, model.getLUOM());
                values.put(LUOM_QTY, model.getLQty());
                values.put(CHUOM_QTY, model.getAdjQty());
                values.put(CLUOM_QTY, model.getLAdjQty());
                values.put(TOT_QTY, "0");

                db.insert(TABLE_TRANSFER_IN_DETAIL, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Log.e(TAG, "insertAllTransferInDetailData Exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
    }

}
