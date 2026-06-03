package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromoDetailDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TempReturnDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_SALES_TRANSACTION_DETAILS = "tb_tempPromoReturnDetail";

    //Columns
    private static final String ID = "id";
    private static final String PRM_ID = "prm_id";
    private static final String INVOICE_NO = "invoice_no";
    private static final String SAL_ID = "sal_id";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String SPA_PRD_ID = "spa_prd_id";
    private static final String CLD_ITM_ID = "cld_itm_id";
    private static final String CLD_ITM_NAME = "cld_itm_name";
    private static final String CASE_PRICE = "case_price";
    private static final String PIECE_PRICE = "piece_price";
    private static final String CASE_QTY = "case_qty";
    private static final String PIECE_QTY = "piece_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String UPC= "upc";
    private static final String LINE_TOTAL= "line_total";
    private static final String TOTAL_QTY= "total_qty";
    private static final String VAT_PERCENT= "vat_percent";
    private static final String STATUS = "status";
    private static final String RSN_ID = "rsn_ID";
    private static final String RSN = "rsn";
    private static final String DISCOUNT= "discount";
    private static final String SPEC = "spec";
    private static final String RET_INVOICE_NO = "ret_invoice_no";
    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String WEIGHING_ITEM = "weighing_item";



    //Create table query
    private static final String CREATE_SALES_TRANSACTION_DETAILS = "CREATE TABLE " + TABLE_SALES_TRANSACTION_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRM_ID + " TEXT,"
            + INVOICE_NO + " TEXT,"
            + CLD_ITM_ID + " TEXT,"
            + CLD_ITM_NAME + " TEXT,"
            + CASE_QTY + " TEXT,"
            + PIECE_QTY + " TEXT,"
            + H_UOM_ID + " INTEGER,"
            + L_UOM_ID + " INTEGER,"
            + CASE_PRICE + " TEXT,"
            + PIECE_PRICE + " TEXT,"
            + UPC + " TEXT,"
            + LINE_TOTAL + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + VAT_PERCENT + " TEXT,"
            + STATUS + " TEXT,"
            + RSN_ID + " TEXT,"
            + RSN + " TEXT,"
            + RET_INVOICE_NO + " TEXT,"
            + SPEC + " TEXT,"
            + ELG_RET_CASE_QTY + " TEXT,"
            + ELG_RET_PIECE_QTY + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + SAL_ID + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + SPA_PRD_ID + " TEXT"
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

        db.execSQL(CREATE_SALES_TRANSACTION_DETAILS);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SALES_TRANSACTION_DETAILS);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_SALES_TRANSACTION_DETAILS);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_SALES_TRANSACTION_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static  void deletetrxndetail(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_SALES_TRANSACTION_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllDetails(ArrayList<ReturnPromoDetailDataModel> model) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(PRM_ID, model.get(i).getPrm_id());
                values.put(INVOICE_NO, model.get(i).getInv_no());
                values.put(CLD_ITM_ID, model.get(i).getCld_itm_id());
                values.put(CLD_ITM_NAME, model.get(i).getCld_itm_name());
                values.put(CASE_QTY, model.get(i).getRcaseqty());
                values.put(PIECE_QTY,model.get(i).getRpieceqty());
                values.put(H_UOM_ID, Integer.parseInt(model.get(i).getH_uom_id()));
                values.put(L_UOM_ID,Integer.parseInt(model.get(i).getL_uom_id()));
                values.put(SAL_ID,Integer.parseInt(model.get(i).getSal_id()));
                values.put(SPA_PRM_ID,Integer.parseInt(model.get(i).getPrm_id()));
                //values.put(SPA_PRD_ID,Integer.parseInt(model.get(i).getSpa_prd_id()));
                values.put(SPEC, model.get(i).getSpec());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(UPC, model.get(i).getUpc());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(RSN, model.get(i).getRsn());
                values.put(RET_INVOICE_NO, model.get(i).getInv_no());
                values.put(SPEC, model.get(i).getSpec());
                values.put(ELG_RET_CASE_QTY, model.get(i).getEcaseqty());
                values.put(ELG_RET_PIECE_QTY,model.get(i).getEpieceqty());
                values.put(TOTAL_QTY, model.get(i).getTotalQty());
                values.put(STATUS, "Y");
                db.insert(TABLE_SALES_TRANSACTION_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllNewCollectionReqDetails exceptionp : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static ArrayList<ReturnPromoDetailDataModel> getReturnPromoDetails() {

        ArrayList<ReturnPromoDetailDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_SALES_TRANSACTION_DETAILS + " ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnPromoDetailDataModel data = new ReturnPromoDetailDataModel();
                data.setCld_itm_id(cursor.getString(cursor.getColumnIndex(CLD_ITM_ID)));
                data.setPrm_id(cursor.getString(cursor.getColumnIndex(PRM_ID)));
                data.setCld_itm_name(cursor.getString(cursor.getColumnIndex(CLD_ITM_NAME)));
                data.setInv_no(cursor.getString(cursor.getColumnIndex(INVOICE_NO)));
                data.setRcaseqty(cursor.getString(cursor.getColumnIndex(CASE_QTY)));
                data.setRpieceqty(cursor.getString(cursor.getColumnIndex(PIECE_QTY)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SAL_ID)));
                data.setSpa_prm_id(cursor.getString(cursor.getColumnIndex(SPA_PRM_ID)));
                //data.setSpa_prd_id(cursor.getString(cursor.getColumnIndex(SPA_PRD_ID)));
                data.setTotalQty(cursor.getString(cursor.getColumnIndex(TOTAL_QTY)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN_ID)));
                data.setRsn_id(cursor.getString(cursor.getColumnIndex(RSN)));
                data.setRsn(cursor.getString(cursor.getColumnIndex(RSN)));
                data.setEcaseqty(cursor.getString(cursor.getColumnIndex(ELG_RET_CASE_QTY)));
                data.setEpieceqty(cursor.getString(cursor.getColumnIndex(ELG_RET_PIECE_QTY)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


}