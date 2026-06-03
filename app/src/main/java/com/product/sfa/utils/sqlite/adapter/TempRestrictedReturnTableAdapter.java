package com.product.sfa.utils.sqlite.adapter;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.Log;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempRestrictedReturnTableAdapter {

    private static final String TAG = "ReturnListDBAdapter";
    //Table Name
    private static final String TABLE_TEMP_RESTRICTED_RETURN = "tb_Temp_Restricted_return";

    //Columns
    private static final String ID = "id";
    private static final String ITEM_ID = "item_id";
    private static final String REASON_ID = "reason_id";
    private static final String REASON = "reason";
    private static final String H_QTY = "h_qty";
    private static final String L_QTY = "l_qty";
    private static final String HUOM_PRICE= "huom_price";
    private static final String LUOM_PRICE = "luom_price";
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
    private static final String TOTAL_QTY = "total_qty";
    private static final String DISCOUNT = "discount";
    private static final String DISC = "disc";
    private static final String SPEC = "spec";
    private static final String IS_CHANGE = "is_change";
    private static final String IS_APPROVED = "is_approved";
    private static final String SAL_ID = "slb_sal_ID";
    private static final String INV_NUMBER = "Inv_Number";
    private static final String PAGE_RET_TYPE = "page_ret_Type";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String RET_TYPE = "ret_Type";
    private static final String TRANSACTIONTYPE_NEW = "transactionType_New";
    private static final String TRANSACTION_TYPE = "trans_type";
    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String ELG_RET_H_UOM = "elg_ret_h_uom";
    private static final String ELG_RET_L_UOM = "elg_ret_L_uom";
    private static final String APPROVAL_REASON_ID = "approval_reason_id";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String INVOICE_ITEM = "invoice_item";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String CONFIRM_FLAG = "Confirm_Flag";
    private static final String CONFIRM_FLAG_N = "Confirm_Flag_N";
    private static final String ELG_INV_CASE_QTY = "elg_inv_case_qty";
    private static final String ELG_INV_PIECE_QTY = "elg_inv_piece_qty";
    private static final String ELG_INV_H_UOM = "elg_inv_h_uom";
    private static final String ELG_INV_L_UOM = "elg_inv_L_uom";



    private static final String CREATE_RETURN_LIST_TABLE = "CREATE TABLE " + TABLE_TEMP_RESTRICTED_RETURN
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ITEM_ID + " TEXT,"
            + SAL_ID + " TEXT,"
            + INV_NUMBER + " TEXT,"
            + PAGE_RET_TYPE + " TEXT,"
            + REASON_ID + " TEXT,"
            + REASON + " TEXT,"
            + H_QTY + " TEXT,"
            + L_QTY + " TEXT,"
            + HUOM_PRICE + " TEXT,"
            + LUOM_PRICE + " TEXT,"
            + HUOMID + " TEXT,"
            + LUOMID + " TEXT,"
            + HUOM_NAME + " TEXT,"
            + LUOM_NAME + " TEXT,"
            + HUOM_UPC + " TEXT,"
            + LUOM_UPC + " TEXT,"
            + ITEM_IMG + " BLOB,"
            + VAT_ENABLE + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + MODE + " TEXT,"
            + DLN_NO + " TEXT,"
            + AMOUNT + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + DISCOUNT + " TEXT,"
            + DISC + " TEXT,"
            + SPEC + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + PRM_TRN_ID + " TEXT,"
            + RET_TYPE + " TEXT,"
            + IS_CHANGE + " TEXT,"
            + IS_APPROVED + " TEXT,"
            + ELG_RET_CASE_QTY + " TEXT,"
            + ELG_RET_PIECE_QTY + " TEXT,"
            + ELG_RET_H_UOM + " TEXT,"
            + ELG_RET_L_UOM + " TEXT,"
            + TRANSACTION_TYPE + " TEXT,"
            + TRANSACTIONTYPE_NEW + " TEXT,"
            + APPROVAL_REASON_ID + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + INVOICE_ITEM + " TEXT,"
            + CONFIRM_FLAG + " TEXT,"
            + CONFIRM_FLAG_N + " TEXT,"
            + ELG_INV_CASE_QTY + " TEXT,"
            + ELG_INV_PIECE_QTY + " TEXT,"
            + ELG_INV_H_UOM + " TEXT,"
            + ELG_INV_L_UOM + " TEXT"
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
        db.execSQL("delete from "+ TABLE_TEMP_RESTRICTED_RETURN);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEMP_RESTRICTED_RETURN);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + CREATE_RETURN_LIST_TABLE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static long insertReturnDetail(ReturnArrayList data, String PageName,String flag) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        long row = 0;
        try {

            ContentValues values = new ContentValues();
            values.put(ITEM_ID, data.getItemId());
            values.put(SAL_ID, data.getSal_id());
            values.put(INV_NUMBER, data.getDln_delivery_no());
            values.put(REASON_ID, data.getRsn_id());
            values.put(REASON, data.getReason());
            values.put(H_QTY, data.getCaseQty());
            values.put(L_QTY, data.getPieceQty());
            values.put(HUOM_PRICE, data.getCasePrice());
            values.put(LUOM_PRICE, data.getPiecePrice());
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
            values.put(ELG_RET_CASE_QTY, data.getEcaseqty());
            values.put(ELG_RET_PIECE_QTY, data.getEpieceqty());
            values.put(ELG_RET_H_UOM, data.getElgHUom());
            values.put(ELG_RET_L_UOM, data.getElgLUom());
            values.put(AMOUNT, data.getAmount());
            values.put(DISC, data.getDisc());
//            values.put(DISCOUNT, data.getDiscount());
            values.put(DISCOUNT, (data.getDiscount() == null || data.getDiscount().trim().isEmpty()) ? "0" : data.getDiscount());
            values.put(SPEC, data.getSpec());
            values.put(WEIGHING_ITEM, data.getWeighing_item());
            values.put(SPA_PRM_ID, data.getSpa_prm_id());
            if (data.getPrn_trn_id() == null || data.getPrn_trn_id().equals("null")) {
                values.put(PRM_TRN_ID, "0");
            }
            else
            {
                values.put(PRM_TRN_ID, data.getPrn_trn_id());
            }

            values.put(TRANSACTIONTYPE_NEW, data.getTransTypenew());
            values.put(TRANSACTION_TYPE, data.getTransactionType());
            values.put(PAGE_RET_TYPE, PageName);
            values.put(TOTAL_QTY, data.getTotalQty());
            values.put(INVOICE_ITEM, flag);
            values.put(RET_TYPE, "RE");
            values.put(IS_CHANGE, "");
            values.put(APPROVAL_REASON_ID, "0");
            values.put(APPROVAL_STATUS, "N");
            values.put(CONFIRM_FLAG, data.getConfirmFlag());
            values.put(CONFIRM_FLAG_N, data.getConfirmFlag());
            values.put(ELG_INV_CASE_QTY, data.getEcaseInvqty());
            values.put(ELG_INV_PIECE_QTY, data.getEpieceInvqty());
            values.put(ELG_INV_H_UOM, data.getElgHUom());
            values.put(ELG_INV_L_UOM, data.getElgLUom());
            row = db.insert(TABLE_TEMP_RESTRICTED_RETURN, null, values);


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return row;
    }
    public static long insertBuyReturnDetail(ArrayList<ReturnArrayList> data,String PageName) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < data.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(ITEM_ID, data.get(i).getItemId());
                values.put(SAL_ID, data.get(i).getSal_id());
                values.put(INV_NUMBER, data.get(i).getInvoiceNo());
                values.put(REASON_ID, data.get(i).getRsn_id());
                values.put(REASON, data.get(i).getReason());
                values.put(H_QTY, data.get(i).getCaseQty());
                values.put(L_QTY, data.get(i).getPieceQty());
                values.put(HUOM_PRICE, data.get(i).getCasePrice());
                values.put(LUOM_PRICE, data.get(i).getPiecePrice());
                values.put(HUOMID, data.get(i).getH_uom_id());
                values.put(LUOMID, data.get(i).getL_uom_id());
                values.put(HUOM_NAME, data.get(i).getH_uom_name());
                values.put(LUOM_NAME, data.get(i).getL_uom_name());
                values.put(HUOM_UPC, data.get(i).getH_uom_upc());
                values.put(LUOM_UPC, data.get(i).getL_uom_upc());
                values.put(ITEM_IMG, data.get(i).getItem_img());
                values.put(VAT_ENABLE, data.get(i).getIsVatEnabled());
                values.put(VAT_PERCENT, data.get(i).getVatPercentage());
                values.put(MODE, data.get(i).getMode());
                values.put(DLN_NO, data.get(i).getInvoiceNo());
                values.put(ELG_RET_CASE_QTY, data.get(i).getEcaseqty());
                values.put(ELG_RET_PIECE_QTY, data.get(i).getEpieceqty());
                values.put(ELG_RET_H_UOM, data.get(i).getElgHUom());
                values.put(ELG_RET_L_UOM, data.get(i).getElgLUom());
                values.put(AMOUNT, data.get(i).getAmount());
                values.put(DISCOUNT, data.get(i).getDiscount());
                values.put(DISC, data.get(i).getDisc());
                values.put(SPEC, data.get(i).getSpec());
                if (data.get(i).getSpa_prm_id() == null || data.get(i).getSpa_prm_id().equals("null")) {
                    values.put(SPA_PRM_ID, "0");
                } else {
                    values.put(SPA_PRM_ID, data.get(i).getSpa_prm_id());
                }

                if (data.get(i).getPrn_trn_id() == null || data.get(i).getPrn_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, data.get(i).getPrn_trn_id());
                } else {
                    values.put(PRM_TRN_ID, data.get(i).getPrn_trn_id());
                }

                values.put(TRANSACTIONTYPE_NEW, data.get(i).getTransTypenew());
                values.put(TRANSACTION_TYPE, data.get(i).getTransactionType());
                values.put(PAGE_RET_TYPE, PageName);
                values.put(TOTAL_QTY, data.get(i).getTotalQty());
                values.put(RET_TYPE, "RE");
                values.put(IS_CHANGE, "");
                values.put(APPROVAL_REASON_ID, "0");
                values.put(APPROVAL_STATUS, "N");
                values.put(CONFIRM_FLAG, data.get(i).getConfirmFlag());
                values.put(CONFIRM_FLAG_N, data.get(i).getConfirmFlagN());
                values.put(WEIGHING_ITEM, data.get(i).getWeighing_item());
                values.put(INVOICE_ITEM, data.get(i).getInvoice_item());
                values.put(ELG_INV_CASE_QTY, data.get(i).getEcaseInvqty());
                values.put(ELG_INV_PIECE_QTY, data.get(i).getEpieceInvqty());
                values.put(ELG_INV_H_UOM, data.get(i).getElgInvHuom());
                values.put(ELG_INV_L_UOM, data.get(i).getElgInvLUom());
                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN, null, values);
            }


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static long insertAddReturnDetail(ArrayList<ReturnArrayList> data) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < data.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(ITEM_ID, data.get(i).getItemId());
                values.put(SAL_ID, data.get(i).getSal_id());
                values.put(INV_NUMBER, data.get(i).getInvoiceNo());
                values.put(REASON_ID, data.get(i).getRsn_id());
                values.put(REASON, data.get(i).getReason());
                values.put(H_QTY, data.get(i).getCaseQty());
                values.put(L_QTY, data.get(i).getPieceQty());
                values.put(HUOM_PRICE, data.get(i).getCasePrice());
                values.put(LUOM_PRICE, data.get(i).getPiecePrice());
                values.put(HUOMID, data.get(i).getH_uom_id());
                values.put(LUOMID, data.get(i).getL_uom_id());
                values.put(HUOM_NAME, data.get(i).getH_uom_name());
                values.put(LUOM_NAME, data.get(i).getL_uom_name());
                values.put(HUOM_UPC, data.get(i).getH_uom_upc());
                values.put(LUOM_UPC, data.get(i).getL_uom_upc());
                values.put(ITEM_IMG, data.get(i).getItem_img());
                values.put(VAT_ENABLE, data.get(i).getIsVatEnabled());
                values.put(VAT_PERCENT, data.get(i).getVatPercentage());
                values.put(MODE, data.get(i).getMode());
                values.put(DLN_NO, data.get(i).getInvoiceNo());
                values.put(ELG_RET_CASE_QTY, data.get(i).getEcaseqty());
                values.put(ELG_RET_PIECE_QTY, data.get(i).getEpieceqty());
                values.put(AMOUNT, data.get(i).getAmount());
                values.put(DISCOUNT, data.get(i).getDiscount());
                values.put(SPEC, data.get(i).getSpec());
                values.put(SPA_PRM_ID, data.get(i).getSpa_prm_id());
                if (data.get(i).getPrn_trn_id() == null || data.get(i).getPrn_trn_id().equals("null")) {
                    values.put(PRM_TRN_ID, data.get(i).getPrn_trn_id());
                } else {
                    values.put(PRM_TRN_ID, data.get(i).getPrn_trn_id());
                }

                values.put(TRANSACTIONTYPE_NEW, data.get(i).getTransTypenew());
                values.put(TRANSACTION_TYPE, data.get(i).getTransactionType());
                values.put(TOTAL_QTY, data.get(i).getTotalQty());
                values.put(RET_TYPE, "RE");
                values.put(IS_CHANGE, "");
                values.put(CONFIRM_FLAG, data.get(i).getConfirmFlag());
                values.put(CONFIRM_FLAG_N, data.get(i).getConfirmFlag());
                insertNo = (int) db.insert(TABLE_TEMP_RESTRICTED_RETURN, null, values);
            }


            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    @SuppressLint("Range")
    public static int IsItemExits(String itmId, String invNumber, String transTypeNew,String flag) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND "+ INV_NUMBER+ " = ? AND "+ TRANSACTIONTYPE_NEW+ " = ? AND "+ INVOICE_ITEM+ " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,invNumber,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    @SuppressLint("Range")
    public static int IsItemBuyBackExits(String itmId, String invNumber, String transTypeNew,String flag) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND "+ INV_NUMBER+ " = ? AND "+ TRANSACTIONTYPE_NEW+ " = ? AND "+ INVOICE_ITEM+ " = ? ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmId,invNumber,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(ITEM_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }
    public static  void deleteTempTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RESTRICTED_RETURN, null, null);

            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static  void deletePReturnListTable(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TEMP_RESTRICTED_RETURN,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    @SuppressLint("Range")
    public static ArrayList<ReturnArrayList> getSalesDetailsReturn() {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(HUOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(LUOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HUOMID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LUOMID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(HUOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(LUOM_UPC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setElgHUom(cursor.getString(cursor.getColumnIndex(ELG_RET_H_UOM)));
                data.setElgLUom(cursor.getString(cursor.getColumnIndex(ELG_RET_L_UOM)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrm_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(VAT_ENABLE)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex(TRANSACTIONTYPE_NEW)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(APPROVAL_REASON_ID)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList> getSalesDetailsReturnNew() {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(HUOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(LUOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HUOMID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LUOMID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(HUOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(LUOM_UPC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setElgHUom(cursor.getString(cursor.getColumnIndex(ELG_RET_H_UOM)));
                data.setElgLUom(cursor.getString(cursor.getColumnIndex(ELG_RET_L_UOM)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(VAT_ENABLE)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex(TRANSACTIONTYPE_NEW)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(APPROVAL_REASON_ID)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setDisc(cursor.getString(cursor.getColumnIndex(DISC)));
                data.setInvoice_item(cursor.getString(cursor.getColumnIndex(INVOICE_ITEM)));
                data.setConfirmFlag(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG)));
                data.setConfirmFlagN(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG_N)));
                data.setEcaseInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_CASE_QTY)));
                data.setEpieceInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_PIECE_QTY)));
                data.setElgInvHuom(cursor.getString(cursor.getColumnIndex(ELG_INV_H_UOM)));
                data.setElgInvLUom(cursor.getString(cursor.getColumnIndex(ELG_INV_L_UOM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static int getTotQty(String itemid, String invoiceNo, String transTypeNew,String flag) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(TOTAL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    @SuppressLint("Range")
    public static double getTotQtyDb(String itemid, String invoiceNo, String transTypeNew,String flag) {

        double batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getDouble(cursor.getColumnIndex(TOTAL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    @SuppressLint("Range")
    public static int getCaseQty(String itemid, String invoiceNo, String transTypeNew,String flag) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    @SuppressLint("Range")
    public static String getCaseQtyKg(String itemid, String invoiceNo, String transTypeNew,String flag) {

        String  batch = "0";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getString(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static int getPieceQty(String itemid, String invoiceNo, String transTypeNew,String flag) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }

    @SuppressLint("Range")
    public static double getCaseQtyDb(String itemid, String invoiceNo, String transTypeNew,String flag) {

        double batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getDouble(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static double getPieceQtyDb(String itemid, String invoiceNo, String transTypeNew,String flag) {

        double batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getDouble(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static void updateBatchQty(String itemid, String batchQty,String invNo,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOTAL_QTY, batchQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,flag});
        Log.d("val", String.valueOf(x));
    }
    public static void updateBatchQtyNew(String itemid, String batchQty,String invNo,String pageName) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOTAL_QTY, batchQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? " , new String[]{itemid,invNo,pageName});
        Log.d("val", String.valueOf(x));
    }
    public static void updateNewBatchQty(String itemid, String batchQty,String invNo,String transType,String prnTrnId,String prmId,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOTAL_QTY, batchQty);
        values.put(PRM_TRN_ID, prnTrnId);
        values.put(SPA_PRM_ID, prmId);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transType,flag});
        Log.d("val", String.valueOf(x));
    }

    public static void updateQty(String itemid,String HuomId,String LuomId, String hQty,String LQty,String invNo,String transtype,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, hQty);
        values.put(L_QTY, LQty);
        values.put(HUOMID, HuomId);
        values.put(LUOMID, LuomId);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transtype,flag});
        Log.d("val", String.valueOf(x));
    }
    public static void updateQtySerial(String itemid,String HuomId,String LuomId, String hQty,String LQty,String invNo,String transtype,String spec) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, hQty);
        values.put(L_QTY, LQty);
        values.put(HUOMID, HuomId);
        values.put(LUOMID, LuomId);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + SPEC  + " = ? " , new String[]{itemid,invNo,transtype,spec});
        Log.d("val", String.valueOf(x));
    }
    public static void updateQtyNew(String itemid, String hQty,String LQty,String invNo,String transtype,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, hQty);
        values.put(L_QTY, LQty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transtype,flag});
        Log.d("val", String.valueOf(x));
    }

    public static int IsExists() {
        int isExists = 0;
        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN ;

        final SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery(selectQuery, null);

            if (cursor != null && cursor.moveToFirst()) {
                isExists = cursor.getInt(0); // Retrieves the count from the first column
            }
        } catch (SQLiteException e) {
            // Handle database exception
            e.printStackTrace();
        } finally {
            if (cursor != null) {
                cursor.close();
            }
            // Close the database
            cursor.close();
        }

        return isExists;
    }
    public static void deleteByItemId(String itemId, String invNumber, String spec,String pageName,String transType) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN, ITEM_ID + " = ?  and " + INV_NUMBER + " = ? and " +  SPEC + " = ? and " + PAGE_RET_TYPE + " = ? and " + TRANSACTIONTYPE_NEW + " = ? " ,
                new String[]{itemId,invNumber,spec,pageName,transType});

        db.close();
    }
    public static void deleteByItemIdPrm(String itemId, String invNumber, String spec,String pageName,String transType,String prmId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN, ITEM_ID + " = ?  and " + INV_NUMBER + " = ? and " +  SPEC + " = ? and " + PAGE_RET_TYPE + " = ? and " + TRANSACTIONTYPE_NEW + " = ? and " + SPA_PRM_ID + " = ? " ,
                new String[]{itemId,invNumber,spec,pageName,transType,prmId});

        db.close();
    }
    public static void deleteByPageName(String pageName) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN, PAGE_RET_TYPE + " = ? " ,
                new String[]{pageName});

        db.close();
    }
    public static void deleteByItemIdByPrmId(String prmId, String invNumber, String pageName) {

        // ✅ Do NOT delete if prmId is null, empty, or "0"
        if (prmId == null || prmId.trim().isEmpty() || "0".equals(prmId)) {
            return;
        }

        SQLiteDatabase db = open();

        db.delete(
                TABLE_TEMP_RESTRICTED_RETURN,
                SPA_PRM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + PAGE_RET_TYPE + " = ?",
                new String[]{prmId, invNumber, pageName}
        );

        db.close();
    }
    public static void updateStatusWithReasonInvoice(String itemId,String invoiceId,String approvalStatus,String reasonId,String transType,String retType) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(APPROVAL_REASON_ID, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID + " = ? AND " + SAL_ID + " = ? AND " + TRANSACTION_TYPE + " = ? AND " + RET_TYPE + " = ? ", new String[]{itemId,invoiceId,transType,retType});
        db.close();
        //return status;
    }
    public static int getNullOrEmptyApprovalStatusCount(String pageName) {
        int count = 0;

        String selectQuery = "SELECT COUNT(*) FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + PAGE_RET_TYPE + " = ? AND (" +
                APPROVAL_STATUS + " IS NULL OR " +
                APPROVAL_STATUS + " = '' OR " +
                APPROVAL_STATUS + " = 'N')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{pageName});

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(0); // First column is COUNT(*)
            cursor.close();
        }

        db.close();
        return count;
    }
    @SuppressLint("Range")
    public static int getcaseqty(String itemid, String invoiceNo, String transTypeNew,String flag) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static double getcaseqtydb(String itemid, String invoiceNo, String transTypeNew,String flag) {

        double batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    @SuppressLint("Range")
    public static int getLqty(String itemid,String invoiceNo,String transTypeNew,String flag) {
        int batch = 0;

        String selectQuery = "SELECT " + L_QTY + " FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid, invoiceNo, transTypeNew,flag});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    batch = cursor.getInt(cursor.getColumnIndex(L_QTY));
                } while (cursor.moveToNext());
            } else {
                Log.d("DB_DEBUG", "No matching rows found");
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    @SuppressLint("Range")
    public static double getLqtydb(String itemid,String invoiceNo,String transTypeNew,String flag) {
        double batch = 0;

        String selectQuery = "SELECT " + L_QTY + " FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + INVOICE_ITEM + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid, invoiceNo, transTypeNew,flag});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    batch = cursor.getInt(cursor.getColumnIndex(L_QTY));
                } while (cursor.moveToNext());
            } else {
                Log.d("DB_DEBUG", "No matching rows found");
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static void updateNewQty(String itemid, String hqty,String lqty,String batchqty,String invNo, String transTypeNew,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, hqty);
        values.put(L_QTY, lqty);
        values.put(TOTAL_QTY, batchqty);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ?  and "+ TRANSACTIONTYPE_NEW  + " = ? and "+ INVOICE_ITEM  + " = ?" , new String[]{itemid,invNo,transTypeNew,flag});
        Log.d("val", String.valueOf(x));
    }
    public static boolean isNoDataBuy(String itemId, String invNumber,String pageRetType,String transType,String prmId) {
        boolean isValid = false;

        String selectQuery = "SELECT COUNT(*) as count FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " +
                PAGE_RET_TYPE + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + SPA_PRM_ID + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber, pageRetType,transType,prmId});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(cursor.getColumnIndex("count"));
                // Return true if no matching rows found
                isValid = (count == 0);
            }
            cursor.close();
        }
        db.close();

        return isValid;
    }
    public static void deleteByItemIdBuy(String invNumber,String pageName,String transType,String prmId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN, INV_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + TRANSACTIONTYPE_NEW + " = ? and " + SPA_PRM_ID + " = ? " ,
                new String[]{invNumber,pageName,transType,prmId});

        db.close();
    }
    public static void deleteByItemIdBuyNew(String invNumber,String pageName,String prmId) {
        final SQLiteDatabase db = open();

        db.delete(TABLE_TEMP_RESTRICTED_RETURN, INV_NUMBER + " = ? and " + PAGE_RET_TYPE + " = ? and " + PRM_TRN_ID + " = ? " ,
                new String[]{invNumber,pageName,prmId});

        db.close();
    }
//    public static String GetHRetUomQty(String itmID,String invNumber,String pageName,String flag) {
//        String qty = "0";
//        // Select All Query
//        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
//        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +  " WHERE " + ITEM_ID + " = ?" +" AND " + INV_NUMBER + " = ?" + " AND " + TRANSACTIONTYPE_NEW IN('GR','BR')+ " = ?" + " AND " + INVOICE_ITEM + " = ?";
//        // Open database for Read / Write
//        final SQLiteDatabase db = open();
//        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,invNumber,pageName,flag});
//
//        if (cursor != null) {
//            cursor.moveToFirst();
//            while (!cursor.isAfterLast()) {
//                qty = cursor.getString(cursor.getColumnIndex(H_QTY));
//
//                cursor.moveToNext();
//            }
//            cursor.close();
//        }
//
//        db.close();
//        return qty;
//    }
    public static String GetHRetUomQty(String itmID, String invNumber, String flag) {
        String qty = "0";

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + ITEM_ID + " = ?" +
                " AND " + INV_NUMBER + " = ?" +
                " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" +
                " AND " + INVOICE_ITEM + " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID, invNumber, flag});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    qty = cursor.getString(cursor.getColumnIndex(H_QTY));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static String GetLRetUomQty(String itmID,String invNumber,String flag) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +  " WHERE " + ITEM_ID + " = ?" +" AND " + INV_NUMBER + " = ?"
                + " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" +
                " AND " + INVOICE_ITEM + " = ? ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,invNumber,flag});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }

    public static ArrayList<ReturnArrayList> getSalesDetailsReturnNewApp() {
        ArrayList<ReturnArrayList> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        String query =
                "SELECT " +
                        "r.item_id, r.slb_sal_ID, r.h_qty, r.l_qty, r.huom_id, r.luom_id, " +
                        "r.huom_price, r.luom_price, r.vat_percent, r.reason_id, r.amount, r.transactionType_New, " +
                        "rb.batch_no, rb.exp_date, rb.add_batch, rb.batch_qty " +
                        "FROM tb_Temp_Restricted_return r " +
                        "LEFT JOIN tb_Temp_Restricted_return_batch rb " +
                        "ON r.item_id = rb.item_id AND r.Inv_Number = rb.Inv_Number " +
                        "WHERE r.trans_type IN ('GR', 'BR') " +

                        "UNION ALL " +

                        "SELECT " +
                        "r.item_id, r.slb_sal_ID, r.h_qty, r.l_qty, r.huom_id, r.luom_id, " +
                        "r.huom_price, r.luom_price, r.vat_percent, r.reason_id, r.amount,r.transactionType_New, " +
                        "bb.batch_no, bb.exp_date, bb.add_batch, bb.batch_qty " +
                        "FROM tb_Temp_Restricted_return r " +
                        "LEFT JOIN tb_Temp_Buy_Back_Return_Batch bb " +
                        "ON r.item_id = bb.item_id AND r.Inv_Number = bb.Inv_Number " +
                        "WHERE r.trans_type = 'BBF'";

        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null && cursor.moveToFirst()) {
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();

                data.setItemId(cursor.getString(cursor.getColumnIndex("item_id")));
                data.setSal_id(cursor.getString(cursor.getColumnIndex("slb_sal_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("h_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("l_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("huom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("luom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex("huom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex("luom_price")));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex("vat_percent")));
                data.setAmount(cursor.getString(cursor.getColumnIndex("amount")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex("reason_id")));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex("transactionType_New")));

                // Batch info (may be null)
                data.setBatch_Code(cursor.isNull(cursor.getColumnIndex("batch_no")) ? "" : cursor.getString(cursor.getColumnIndex("batch_no")));
                data.setBatch_Date(cursor.isNull(cursor.getColumnIndex("exp_date")) ? "" : cursor.getString(cursor.getColumnIndex("exp_date")));
                data.setAddNewBatchFlag(cursor.isNull(cursor.getColumnIndex("add_batch")) ? "" : cursor.getString(cursor.getColumnIndex("add_batch")));
                data.setBatchQty(cursor.isNull(cursor.getColumnIndex("batch_qty")) ? "" : cursor.getString(cursor.getColumnIndex("batch_qty")));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList> getManualDetailsReturnApp(String transType) {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        // Updated SQL query with trans type filter
        String query =
                "SELECT " +
                        "  r.item_id, r.slb_sal_ID, r.h_qty, r.l_qty, " +
                        "  r.huom_id, r.luom_id, r.huom_price, " +
                        "  r.luom_price, r.vat_percent, r.reason_id, " +
                        "  r.amount, r.transactionType_New, " +
                        "  b.batch_no, b.exp_date, b.add_batch, " +
                        "  b.batch_qty " +
                        "FROM tb_Temp_Restricted_return r " +
                        "JOIN tb_Temp_Restricted_return_batch b " +
                        "  ON r.item_id = b.item_id " +
                        " AND r.Inv_Number = b.Inv_Number " +
                        "WHERE b.add_batch = 'M' " +
                        "  AND r.transactionType_New = ?";  // <-- filter here

        Cursor cursor = db.rawQuery(query, new String[]{transType});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                ReturnArrayList data = new ReturnArrayList();

                // ---------- Item-level fields ----------
                data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                data.setSal_id(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndexOrThrow("h_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndexOrThrow("l_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndexOrThrow("huom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndexOrThrow("luom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndexOrThrow("huom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndexOrThrow("luom_price")));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndexOrThrow("vat_percent")));
                data.setAmount(cursor.getString(cursor.getColumnIndexOrThrow("amount")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndexOrThrow("reason_id")));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndexOrThrow("transactionType_New")));

                // ---------- Batch-level fields ----------
                data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("batch_no")));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("exp_date")));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndexOrThrow("add_batch"))); // always "M"
                data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("batch_qty")));

                model.add(data);
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList> getManualDetailsReturn(String transType) {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        final SQLiteDatabase db = open();

        // Updated SQL query with trans type filter
        String query =
                "SELECT " +
                        "  r.item_id, r.slb_sal_ID, r.h_qty, r.l_qty, " +
                        "  r.huom_id, r.luom_id, r.huom_price, " +
                        "  r.luom_price, r.vat_percent, r.reason_id, " +
                        "  r.amount, r.transactionType_New, " +
                        "  b.batch_no, b.exp_date, b.add_batch, " +
                        "  b.batch_qty " +
                        "FROM tb_Temp_Restricted_return r " +
                        "JOIN tb_Temp_Restricted_return_batch b " +
                        "  ON r.item_id = b.item_id " +
                        " AND r.Inv_Number = b.Inv_Number " +
                        "WHERE b.add_batch = 'M' " +
                        "  AND r.transactionType_New = ?";  // <-- filter here

        Cursor cursor = db.rawQuery(query, new String[]{transType});

        if (cursor != null && cursor.moveToFirst()) {
            do {
                ReturnArrayList data = new ReturnArrayList();

                // ---------- Item-level fields ----------
                data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow("item_id")));
                data.setSal_id(cursor.getString(cursor.getColumnIndexOrThrow("slb_sal_ID")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndexOrThrow("h_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndexOrThrow("l_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndexOrThrow("huom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndexOrThrow("luom_id")));
                data.setCasePrice(cursor.getString(cursor.getColumnIndexOrThrow("huom_price")));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndexOrThrow("luom_price")));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndexOrThrow("vat_percent")));
                data.setAmount(cursor.getString(cursor.getColumnIndexOrThrow("amount")));
                data.setRsn_id(cursor.getString(cursor.getColumnIndexOrThrow("reason_id")));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndexOrThrow("transactionType_New")));

                // ---------- Batch-level fields ----------
                data.setBatch_Code(cursor.getString(cursor.getColumnIndexOrThrow("batch_no")));
                data.setBatch_Date(cursor.getString(cursor.getColumnIndexOrThrow("exp_date")));
                data.setAddNewBatchFlag(cursor.getString(cursor.getColumnIndexOrThrow("add_batch"))); // always "M"
                data.setBatchQty(cursor.getString(cursor.getColumnIndexOrThrow("batch_qty")));

                model.add(data);
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return model;
    }
    @SuppressLint("Range")
    public static String getUomHIDFromCode(String itemId,String invNumber){
        String uomID = "0";
        // Select All Query
        String selectQuery = "SELECT "+  HUOMID +" FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? " + " AND " + INV_NUMBER + " = ?";
        ;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                uomID = cursor.getString(cursor.getColumnIndex(HUOMID));
            }
            cursor.close();
        }

        db.close();
        return uomID;
    }

    @SuppressLint("Range")
    public static String getLUomIDFromCode(String itemId,String invNumber){
        String uomID = "0";
        // Select All Query
        String selectQuery = "SELECT "+  LUOMID +" FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? " + " AND " + INV_NUMBER + " = ?";
        ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemId, invNumber});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                uomID = cursor.getString(cursor.getColumnIndex(LUOMID));
            }
            cursor.close();
        }

        db.close();
        return uomID;
    }
    public static void updateQtyWithReasonInvoice(String itemId,String invoiceId,String spec,String approvalStatus,String transType,String retType) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID + " = ? AND " + SAL_ID + " = ? AND " + SPEC + " = ? AND " + TRANSACTIONTYPE_NEW + " = ? AND " + RET_TYPE + " = ? ", new String[]{itemId,invoiceId,spec,transType,retType});
        db.close();
        //return status;
    }
    public static int getTotQtyNew(String itemid,String invoiceNo,String transTypeNew) {

        int batch = 0;
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN + " WHERE " + ITEM_ID + " = ? AND " + INV_NUMBER + " = ? AND " + TRANSACTIONTYPE_NEW + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itemid,invoiceNo,transTypeNew});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                batch = cursor.getInt(cursor.getColumnIndex(TOTAL_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return batch;
    }
    public static ArrayList<ReturnArrayList> getReturnData() {

        ArrayList<ReturnArrayList> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(HUOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(LUOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HUOMID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LUOMID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(HUOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(LUOM_UPC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setElgHUom(cursor.getString(cursor.getColumnIndex(ELG_RET_H_UOM)));
                data.setElgLUom(cursor.getString(cursor.getColumnIndex(ELG_RET_L_UOM)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(VAT_ENABLE)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex(TRANSACTIONTYPE_NEW)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(APPROVAL_REASON_ID)));
                data.setConfirmFlag(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG)));
                data.setConfirmFlagN(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG_N)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setInvoice_item(cursor.getString(cursor.getColumnIndex(INVOICE_ITEM)));
                data.setEcaseInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_CASE_QTY)));
                data.setEpieceInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_PIECE_QTY)));
                data.setElgInvHuom(cursor.getString(cursor.getColumnIndex(ELG_INV_H_UOM)));
                data.setElgInvLUom(cursor.getString(cursor.getColumnIndex(ELG_INV_L_UOM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList> getSalesDetailsData() {

        ArrayList<ReturnArrayList> model = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + CONFIRM_FLAG + " = 'Y' OR " +
                APPROVAL_STATUS + " = 'R'";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITEM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndex(HUOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndex(LUOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(H_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(L_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(HUOMID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(LUOMID)));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex(HUOM_UPC)));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex(LUOM_UPC)));
                data.setAmount(cursor.getString(cursor.getColumnIndex(AMOUNT)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setReason(cursor.getString(cursor.getColumnIndex(REASON)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setElgHUom(cursor.getString(cursor.getColumnIndex(ELG_RET_H_UOM)));
                data.setElgLUom(cursor.getString(cursor.getColumnIndex(ELG_RET_L_UOM)));
                data.setDiscount(cursor.getString(cursor.getColumnIndex(DISCOUNT)));
                data.setPrn_trn_id(cursor.getString(cursor.getColumnIndex(PRM_TRN_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setItem_img(cursor.getBlob(cursor.getColumnIndex(ITEM_IMG)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setIsVatEnabled(cursor.getString(cursor.getColumnIndex(VAT_ENABLE)));
                data.setVatPercentage(cursor.getString(cursor.getColumnIndex(VAT_PERCENT)));
                data.setTransTypenew(cursor.getString(cursor.getColumnIndex(TRANSACTIONTYPE_NEW)));
                data.setTransactionType(cursor.getString(cursor.getColumnIndex(TRANSACTION_TYPE)));
                data.setInvoiceNo(cursor.getString(cursor.getColumnIndex(INV_NUMBER)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setApprovalReasonId(cursor.getString(cursor.getColumnIndex(APPROVAL_REASON_ID)));
                data.setConfirmFlag(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG)));
                data.setConfirmFlagN(cursor.getString(cursor.getColumnIndex(CONFIRM_FLAG_N)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setEcaseInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_CASE_QTY)));
                data.setEpieceInvqty(cursor.getString(cursor.getColumnIndex(ELG_INV_PIECE_QTY)));
                data.setElgInvHuom(cursor.getString(cursor.getColumnIndex(ELG_INV_H_UOM)));
                data.setElgInvLUom(cursor.getString(cursor.getColumnIndex(ELG_INV_L_UOM)));
                data.setInvoice_item(cursor.getString(cursor.getColumnIndex(INVOICE_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<ReturnArrayList> getReturnDataForCalculation() {
        ArrayList<ReturnArrayList> model = new ArrayList<>();

        // Select only required columns
        String selectQuery = "SELECT " +
                ITEM_ID + ", " +
                HUOM_PRICE + ", " +
                LUOM_PRICE + ", " +
                H_QTY + ", " +
                L_QTY + ", " +
                DISCOUNT +
                " FROM " + TABLE_TEMP_RESTRICTED_RETURN;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            do {
                ReturnArrayList data = new ReturnArrayList();
                data.setItemId(cursor.getString(cursor.getColumnIndexOrThrow(ITEM_ID)));
                data.setCasePrice(cursor.getString(cursor.getColumnIndexOrThrow(HUOM_PRICE)));
                data.setPiecePrice(cursor.getString(cursor.getColumnIndexOrThrow(LUOM_PRICE)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndexOrThrow(H_QTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndexOrThrow(L_QTY)));
                data.setDiscount(cursor.getString(cursor.getColumnIndexOrThrow(DISCOUNT)));

                model.add(data);
            } while (cursor.moveToNext());

            cursor.close();
        }

        db.close();
        return model;
    }
    public static void updateQtyNew(String itemid,String invNumber,String HuomId,String LuomId,String HUomName,String LUomName, String hQty,String LQty, String hprice,String LPrice,String discount,String amount,String confirmFlag,String transtype,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, hQty);
        values.put(L_QTY, LQty);
        values.put(HUOMID, HuomId);
        values.put(LUOMID, LuomId);
        values.put(HUOM_NAME, HUomName);
        values.put(LUOM_NAME, LUomName);
        values.put(HUOM_PRICE, hprice);
        values.put(LUOM_PRICE, LPrice);
        values.put(DISCOUNT, discount);
        values.put(AMOUNT, amount);
        values.put(CONFIRM_FLAG_N, confirmFlag);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNumber,transtype,flag});
        Log.d("val", String.valueOf(x));
    }
    public static void updateQtyWithFlag(String itemid, String caseQty,String pieceQty, String hUomId,String lUomId,String hPrice,String lprice,String discount,String amount,String confirmFlag,String invNo,String transType,String prnTrnId,String prmId,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, caseQty);
        values.put(L_QTY, pieceQty);
        values.put(HUOMID, hUomId);
        values.put(LUOMID, lUomId);
        values.put(HUOM_PRICE, hPrice);
        values.put(LUOM_PRICE, lprice);
        values.put(DISCOUNT, discount);
        values.put(AMOUNT, amount);
        values.put(CONFIRM_FLAG, confirmFlag);
        values.put(CONFIRM_FLAG_N, confirmFlag);
        values.put(PRM_TRN_ID, prnTrnId);
        values.put(SPA_PRM_ID, prmId);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transType,flag});
        Log.d("val", String.valueOf(x));
    }
    public static String GetHRetUomQtyNew(String itmID, String invNumber) {
        String qty = "0";

        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +
                " WHERE " + ITEM_ID + " = ?" +
                " AND " + INV_NUMBER + " = ?" +
                " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" ;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID, invNumber});

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                do {
                    qty = cursor.getString(cursor.getColumnIndex(H_QTY));
                } while (cursor.moveToNext());
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String GetLRetUomQtyNew(String itmID,String invNumber) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_TEMP_RESTRICTED_RETURN +  " WHERE " + ITEM_ID + " = ?" +" AND " + INV_NUMBER + " = ?"
                + " AND " + TRANSACTIONTYPE_NEW + " IN ('GR', 'BR')" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID,invNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static void updateCasePieceQty(String itemid, String caseQty,String pieceQty, String hUomId,String lUomId,String hPrice,String lPrice,String discount,String amount,String confirmFlag,String invNo,String transType,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(H_QTY, caseQty);
        values.put(L_QTY, pieceQty);
        values.put(HUOMID, hUomId);
        values.put(LUOMID, lUomId);
        values.put(HUOM_PRICE, hPrice);
        values.put(LUOM_PRICE, lPrice);
        values.put(DISCOUNT, discount);
        values.put(AMOUNT, amount);
        values.put(CONFIRM_FLAG, confirmFlag);
        values.put(CONFIRM_FLAG_N, confirmFlag);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transType,flag});
        Log.d("val", String.valueOf(x));
    }

    public static void updateFlag(String itemid,String confirmFlag,String invNo,String transType,String flag) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(CONFIRM_FLAG, confirmFlag);
        values.put(CONFIRM_FLAG_N, confirmFlag);

        int x= db.update(TABLE_TEMP_RESTRICTED_RETURN, values, ITEM_ID  + " = ? and " + INV_NUMBER  + " = ? and " + TRANSACTIONTYPE_NEW  + " = ? and " + INVOICE_ITEM  + " = ? " , new String[]{itemid,invNo,transType,flag});
        Log.d("val", String.valueOf(x));
    }


}