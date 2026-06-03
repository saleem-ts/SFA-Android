package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempReturnListTableAdapter {

    private static final String TAG = "ReturnListDBAdapter";
    //Table Name
    private static final String TABLE_TEMP_RETURN_LIST = "tb_return_list";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String REASON = "reason_id";
    private static final String H_QTY = "h_qty";
    private static final String L_QTY = "l_qty";
    private static final String HUOM_PRICE_= "huom_price";
    private static final String LUOM_PRICE = "luom_price";
    private static final String HUOM_ACTUAL_PRICE = "huom_actual_price";
    private static final String LUOM_ACTUAL_PRICE = "luom_actual_price";
    private static final String HUOMID = "huom_id";
    private static final String LUOMID = "luom_id";
    private static final String HUOM_NAME = "huom_name";
    private static final String LUOM_NAME = "luom_name";
    private static final String HUOM_UPC = "huom_upc";
    private static final String LUOM_UPC = "luom_upc";
    private static final String ITEM_IMG = "item_img";
    private static final String VAT_ENABLE = "vat_enable";
    private static final String VAT_PERCENT = "vat_percent";
    private static final String MODE = "mode";
    private static final String DLN_NO = "dln_no";
    private static final String AMOUNT = "amount";
    private static final String DISCOUNT = "discount";
    private static final String SPEC = "spec";
    private static final String IS_HUOM_CHANGE = "is_huom_change";
    private static final String IS_LUOM_CHANGE = "is_luom_change";
    private static final String IS_APPROVED = "is_approved";
    private static final String TOTAMT_WITHOUT_PRICECHANGE = "totamt_nopricechange";
    private static final String WEIGHING_ITEM = "weighing_item";

    private static final String ITEM_NAME = "item_name";
    private static final String PAGE_NAME = "page_name";
    private static final String HIGHER_SPL_PRICE_ID = "higher_spl_price_Id";
    private static final String LOWER_SPL_PRICE_ID = "lower_spl_price_Id";


    private static final String CREATE_RETURN_LIST_TABLE = "CREATE TABLE " + TABLE_TEMP_RETURN_LIST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + REASON + " TEXT,"
            + H_QTY + " TEXT,"
            + L_QTY + " TEXT,"
            + HUOM_PRICE_ + " TEXT,"
            + LUOM_PRICE + " TEXT,"
            + HUOM_ACTUAL_PRICE + " TEXT,"
            + LUOM_ACTUAL_PRICE + " TEXT,"
            + HUOMID + " TEXT,"
            + LUOMID + " TEXT,"
            + HUOM_NAME + " TEXT,"
            + LUOM_NAME + " TEXT,"
            + HUOM_UPC + " TEXT,"
            + LUOM_UPC + " TEXT,"
            + ITEM_IMG + " TEXT,"
            + VAT_ENABLE + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + MODE + " TEXT,"
            + DLN_NO + " TEXT,"
            + AMOUNT + " TEXT,"
            + DISCOUNT + " TEXT,"
            + SPEC + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + IS_HUOM_CHANGE + " TEXT,"
            + IS_LUOM_CHANGE + " TEXT,"
            + IS_APPROVED + " TEXT,"
            + TOTAMT_WITHOUT_PRICECHANGE + " TEXT,"
            + ITEM_NAME + " TEXT,"
            + PAGE_NAME + " TEXT,"
            + HIGHER_SPL_PRICE_ID + " TEXT,"
            + LOWER_SPL_PRICE_ID + " TEXT"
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

        db.execSQL(CREATE_RETURN_LIST_TABLE);
    }
    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TEMP_RETURN_LIST);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RETURN_LIST);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_RETURN_LIST_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertReturnDetail(ReturnArrayList data) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {

                ContentValues values = new ContentValues();
                db.execSQL("delete from "+ TABLE_TEMP_RETURN_LIST +" where item_id = "+data.getItemId());
                values.put(ITEM_ID, data.getItemId());
                values.put(REASON, data.getReason());
                values.put(H_QTY, data.getCaseQty());
                values.put(L_QTY, data.getPieceQty());
                values.put(HUOM_PRICE_, data.getCasePrice());
                values.put(LUOM_PRICE, data.getPiecePrice());
                values.put(HUOM_ACTUAL_PRICE,data.getActualHuomprice());
                values.put(LUOM_ACTUAL_PRICE, data.getActualHuomprice());
                values.put(HUOMID, data.getH_uom_id());
                values.put(LUOMID, data.getL_uom_id());
                values.put(HUOM_NAME, data.getH_uom_name());
                values.put(LUOM_NAME, data.getL_uom_name());
                values.put(HUOM_UPC, data.getH_uom_upc());
                values.put(LUOM_UPC, data.getL_uom_upc());
                values.put(ITEM_IMG, data.getItem_img());
                values.put(VAT_ENABLE, data.getIsVatEnabled());
                values.put(VAT_PERCENT, data.getVatPercentage());
                values.put(MODE, data.getMode());
                values.put(DLN_NO, data.getDln_delivery_no());
                values.put(AMOUNT, data.getAmount());
                values.put(DISCOUNT, data.getDiscount());
                values.put(SPEC, data.getSpec());
                values.put(IS_APPROVED, "N");
                values.put(IS_HUOM_CHANGE, data.getHuomChange());
                values.put(IS_LUOM_CHANGE, data.getLuomChange());
                values.put(WEIGHING_ITEM, data.getWeighing_item());
                values.put(TOTAMT_WITHOUT_PRICECHANGE, data.getTotAmt_NoPriceChange());
                values.put(ITEM_NAME, data.getItemName());
                values.put(PAGE_NAME, data.getPageName());
                values.put(HIGHER_SPL_PRICE_ID, data.getHigherSpclPriceId());
                values.put(LOWER_SPL_PRICE_ID, data.getLowerSpclPriceId());
                row = db.insert(TABLE_TEMP_RETURN_LIST, null, values);


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }
    public static  void deletePReturnListTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RETURN_LIST,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<ReturnArrayList> selectReturnDetails() {
        ArrayList<ReturnArrayList> returnList = new ArrayList<>();
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_TEMP_RETURN_LIST, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    ReturnArrayList data = new ReturnArrayList();

                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setItemName(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_NAME)));
                    data.setReason(cursor.getString(cursor.getColumnIndexOrThrow(REASON)));
                    data.setCaseQty(cursor.getString(cursor.getColumnIndexOrThrow(H_QTY)));
                    data.setPieceQty(cursor.getString(cursor.getColumnIndexOrThrow(L_QTY)));
                    data.setCasePrice(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_PRICE_)));
                    data.setPiecePrice(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_PRICE)));
                    data.setH_uom_id(cursor.getString(cursor.getColumnIndexOrThrow(HUOMID)));
                    data.setL_uom_id(cursor.getString(cursor.getColumnIndexOrThrow(LUOMID)));
                    data.setH_uom_name(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_NAME)));
                    data.setL_uom_name(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_NAME)));
                    data.setH_uom_upc(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_UPC)));
                    data.setL_uom_upc(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_UPC)));
//                    data.setItem_img(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_IMG)));
                    data.setIsVatEnabled(cursor.getString(cursor.getColumnIndexOrThrow(VAT_ENABLE)));
                    data.setVatPercentage(cursor.getString(cursor.getColumnIndexOrThrow(VAT_PERCENT)));
                    data.setMode(cursor.getString(cursor.getColumnIndexOrThrow(MODE)));
                    data.setDln_delivery_no(cursor.getString(cursor.getColumnIndexOrThrow(DLN_NO)));
                    data.setAmount(cursor.getString(cursor.getColumnIndexOrThrow(AMOUNT)));
                    data.setDiscount(cursor.getString(cursor.getColumnIndexOrThrow(DISCOUNT)));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow(SPEC)));
                    data.setHuomChange(cursor.getString(cursor.getColumnIndexOrThrow(IS_HUOM_CHANGE)));
                    data.setLuomChange(cursor.getString(cursor.getColumnIndexOrThrow(IS_LUOM_CHANGE)));
                    data.setUpdatedHuomPrice(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_ACTUAL_PRICE)));
                    data.setUpdatedLuomPrice(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_ACTUAL_PRICE)));
                    data.setIs_Approved(cursor.getString(cursor.getColumnIndexOrThrow(IS_APPROVED)));
                    data.setTotAmt_NoPriceChange(cursor.getString(cursor.getColumnIndexOrThrow(TOTAMT_WITHOUT_PRICECHANGE)));

                    returnList.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Loggable.d(TAG, "Select exception: " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return returnList;
    }
    public static ArrayList<ReturnArrayList> selectReturnDetails(String pageName) {
        ArrayList<ReturnArrayList> returnList = new ArrayList<>();
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT * FROM " + TABLE_TEMP_RETURN_LIST+" WHERE " +  PAGE_NAME + "= ?", new String[]{pageName});

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    ReturnArrayList data = new ReturnArrayList();

                    data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                    data.setItemName(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_NAME)));
                    data.setReason(cursor.getString(cursor.getColumnIndexOrThrow(REASON)));
                    data.setCaseQty(cursor.getString(cursor.getColumnIndexOrThrow(H_QTY)));
                    data.setPieceQty(cursor.getString(cursor.getColumnIndexOrThrow(L_QTY)));
                    data.setCasePrice(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_PRICE_)));
                    data.setPiecePrice(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_PRICE)));
                    data.setH_uom_id(cursor.getString(cursor.getColumnIndexOrThrow(HUOMID)));
                    data.setL_uom_id(cursor.getString(cursor.getColumnIndexOrThrow(LUOMID)));
                    data.setH_uom_name(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_NAME)));
                    data.setL_uom_name(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_NAME)));
                    data.setH_uom_upc(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_UPC)));
                    data.setL_uom_upc(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_UPC)));
//                    data.setItem_img(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_IMG)));
                    data.setIsVatEnabled(cursor.getString(cursor.getColumnIndexOrThrow(VAT_ENABLE)));
                    data.setVatPercentage(cursor.getString(cursor.getColumnIndexOrThrow(VAT_PERCENT)));
                    data.setMode(cursor.getString(cursor.getColumnIndexOrThrow(MODE)));
                    data.setDln_delivery_no(cursor.getString(cursor.getColumnIndexOrThrow(DLN_NO)));
                    data.setAmount(cursor.getString(cursor.getColumnIndexOrThrow(AMOUNT)));
                    data.setDiscount(cursor.getString(cursor.getColumnIndexOrThrow(DISCOUNT)));
                    data.setSpec(cursor.getString(cursor.getColumnIndexOrThrow(SPEC)));
                    data.setHuomChange(cursor.getString(cursor.getColumnIndexOrThrow(IS_HUOM_CHANGE)));
                    data.setLuomChange(cursor.getString(cursor.getColumnIndexOrThrow(IS_LUOM_CHANGE)));
                    data.setUpdatedHuomPrice(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_ACTUAL_PRICE)));
                    data.setUpdatedLuomPrice(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_ACTUAL_PRICE)));
                    data.setIs_Approved(cursor.getString(cursor.getColumnIndexOrThrow(IS_APPROVED)));
                    data.setTotAmt_NoPriceChange(cursor.getString(cursor.getColumnIndexOrThrow(TOTAMT_WITHOUT_PRICECHANGE)));
                    data.setWeighing_item(cursor.getString(cursor.getColumnIndexOrThrow(WEIGHING_ITEM)));
                    data.setHigherSpclPriceId(cursor.getString(cursor.getColumnIndexOrThrow(HIGHER_SPL_PRICE_ID)));
                    data.setLowerSpclPriceId(cursor.getString(cursor.getColumnIndexOrThrow(LOWER_SPL_PRICE_ID)));

                    returnList.add(data);
                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Loggable.d(TAG, "Select exception: " + e.getMessage());
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            db.close();
        }

        return returnList;
    }

    public static void UpdateHUomPrice(String ItemId,String Price,String approved){

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(HUOM_PRICE_,Price);
        values.put(HUOM_ACTUAL_PRICE,Price);
        values.put(IS_APPROVED,approved);

        db.update(TABLE_TEMP_RETURN_LIST,values,ITEM_ID +" = ?  ",new String[]{ItemId});
        db.close();
    }
    public static void UpdateLUomPrice(String ItemId,String Price,String approved){

        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(LUOM_PRICE,Price);
        values.put(LUOM_ACTUAL_PRICE,Price);
        values.put(IS_APPROVED,approved);

        db.update(TABLE_TEMP_RETURN_LIST,values,ITEM_ID +" = ?  ",new String[]{ItemId});
        db.close();
    }
    public static void deleteByItemId(String itemId,String spec,String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RETURN_LIST, ITEM_ID + " = ?  and " + SPEC + " = ? and " + PAGE_NAME + " = ?  " ,
                new String[]{itemId,spec,pageName});

        db.close();
    }
}
