package com.product.sfa.utils.sqlite.adapter.mechandising;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.OutOfStockSelItemModel;

import java.util.ArrayList;

public class OutOfStockSelectItemTableAdapter {

/** ############## NOTES ##############
 * > This adapter can be user for holding a list of selected item ids for out of stock class and any
    other class in this application, use oss?_type column for page/class name
 */

    private static final String TAG = "OutOfStockSelectItemTableAdapter";

    // Table Name
    private static final String TABLE_OUT_OF_STOCK_SEL_ITEM = "tb_out_of_stock_sel_items";

    private static final String ID = "id";
    private static final String OSS_ITEM_ID = "oss_item_id"; /// OUT OF STOCK SELECT- OSS
    private static final String OSS_TYPE = "oss_type"; /// OUT OF STOCK SELECT- OSS


    private static final String CREATE_OUT_OF_STOCK_SELECT_ITEM_TABLE = "CREATE TABLE " + TABLE_OUT_OF_STOCK_SEL_ITEM + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + OSS_ITEM_ID + " TEXT,"
            + OSS_TYPE + " TEXT"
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
        Loggable.d(TAG, " onCreate: ");
        db.execSQL(CREATE_OUT_OF_STOCK_SELECT_ITEM_TABLE);
    }


    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUT_OF_STOCK_SEL_ITEM);
        onCreate(db);
    }

    public static void dropAndCreate() {
        final SQLiteDatabase db = open();
        Loggable.d(TAG, " onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_OUT_OF_STOCK_SEL_ITEM);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_OUT_OF_STOCK_SEL_ITEM + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertSelItem(String itmId, String type) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            ContentValues values = new ContentValues();
            values.put(OSS_ITEM_ID, itmId);
            values.put(OSS_TYPE, type);
            db.insert(TABLE_OUT_OF_STOCK_SEL_ITEM, null, values);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, " exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<OutOfStockSelItemModel> getSelectItemForType(String type) {
        ArrayList<OutOfStockSelItemModel> filterList = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_OUT_OF_STOCK_SEL_ITEM + " WHERE " + OSS_TYPE + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{type});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                OutOfStockSelItemModel data = new OutOfStockSelItemModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setItemID(cursor.getString(cursor.getColumnIndex(OSS_ITEM_ID)));
                data.setType(cursor.getString(cursor.getColumnIndex(OSS_TYPE)));
                filterList.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return filterList;
    }

    public static long deleteItem(String type, String itmID) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_OUT_OF_STOCK_SEL_ITEM, OSS_TYPE + " = ? AND " + OSS_ITEM_ID + " = ?",
                new String[]{type, itmID});
        db.close();
        return row;
    }

    public static long deleteAllItemWithType(String type) {
        final SQLiteDatabase db = open();
        long row = 0;
        row = db.delete(TABLE_OUT_OF_STOCK_SEL_ITEM, OSS_TYPE + " = ?",
                new String[]{type});
        db.close();
        return row;
    }

}

