package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.customer.customeroperation.salesjob.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;

import java.util.ArrayList;

public class PendingReturnDetailTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_NEW_PENDING_RETURN_DETAILS = "tb_Pending_Return_Details";

    //Columns
    private static final String ID = "id";
    private static final String HEAD_ID = "head_id";
    private static final String TRANS_TYPE = "trans_type";
    private static final String DLN_ID = "dln_id";
    private static final String RSN_ID = "rsn_id";
    private static final String ITM_ID = "itm_id";
    private static final String H_UOM_PRICE = "h_uom_price";
    private static final String L_UOM_PRICE = "l_uom_price";
    private static final String H_UOM_QTY = "h_uom_qty";
    private static final String L_UOM_QTY = "l_uom_qty";
    private static final String ADJ_UOM_QTY = "adj_uom_qty";
    private static final String H_UOM_ID = "h_uom_id";
    private static final String ADJ_UOM_ID = "adj_uom_id";
    private static final String L_UOM_ID = "l_uom_id";
    private static final String H_UOM_UPC = "h_uom_upc";
    private static final String ADJ_UOM_UPC = "adj_h_uom_upc";
    private static final String L_UOM_UPC = "l_uom_upc";
    private static final String REQ_UOM_QTY = "req_uom_qty";
    private static final String REQ_UOM_ID = "req_uom_id";
    private static final String ORD_ID = "ord_id";
    private static final String CUS_ID = "cus_id";
    private static final String DISCOUNT = "discount";
    private static final String CREATED_DATE_TIME = "created_date_time";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String UPC = "upc";
    private static final String RET_ID = "ret_id";
    private static final String LINETOTAL = "linetotal";
    private static final String VATPERC = "vatperc";
    private static final String VATAMT = "vatamt";
    private static final String RETURN_NUMBER = "return_number";
    private static final String ELG_RET_CASE_QTY = "elg_ret_case_qty";
    private static final String ELG_RET_PIECE_QTY = "elg_ret_piece_qty";
    private static final String PRM_TRN_ID = "prm_trn_id";
    private static final String SPA_PRM_ID = "spa_prm_id";
    private static final String MODE = "mode";
    private static final String DLN_DELIVERY_NO = "dln_delivery_no";
    private static final String UOM = "uom";
    private static final String TOTAL_QTY = "total_qty";
    private static final String INVOICE_ID = "invoice_id";
    private static final String SPEC = "spec";
    private static final String WEIGHING_ITEM = "weighing_item";
    private static final String REASON_ID = "reason_id";
    private static final String APPROVAL_STATUS = "approval_status";
    private static final String EXCESS_QTY = "excess_qty";
    private static final String SLD_ID= "sld_ID";



    //Create table query
    private static final String CREATE_NEW_PENDING_RETURN_DETAILS_TABLE = "CREATE TABLE " + TABLE_NEW_PENDING_RETURN_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + HEAD_ID + " TEXT,"
            + TRANS_TYPE + " TEXT,"
            + ITM_ID + " TEXT,"
            + DLN_ID + " TEXT,"
            + H_UOM_QTY + " TEXT,"
            + L_UOM_QTY + " TEXT,"
            + H_UOM_ID + " TEXT,"
            + L_UOM_ID + " TEXT,"
            + H_UOM_UPC + " TEXT,"
            + L_UOM_UPC + " TEXT,"
            + H_UOM_PRICE + " TEXT,"
            + L_UOM_PRICE + " TEXT,"
            + ADJ_UOM_QTY + " TEXT,"
            + ADJ_UOM_ID + " TEXT,"
            + ADJ_UOM_UPC + " TEXT,"
            + ORD_ID + " TEXT,"
            + RETURN_NUMBER + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + UPC + " TEXT,"
            + CUS_ID + " TEXT,"
            + LINETOTAL + " TEXT,"
            + RET_ID + " TEXT,"
            + VATPERC + " TEXT,"
            + VATAMT + " TEXT,"
            + SPA_PRM_ID + " TEXT,"
            + RSN_ID + " TEXT,"
            + ELG_RET_CASE_QTY + " TEXT,"
            + ELG_RET_PIECE_QTY + " TEXT,"
            + DISCOUNT + " DOUBLE,"
            + PRM_TRN_ID + " TEXT,"
            + MODE + " TEXT,"
            + DLN_DELIVERY_NO + " TEXT,"
            + UOM + " TEXT,"
            + TOTAL_QTY + " TEXT,"
            + SPEC + " TEXT,"
            + REQ_UOM_QTY + " TEXT,"
            + REQ_UOM_ID + " TEXT,"
            + INVOICE_ID + " TEXT,"
            + WEIGHING_ITEM + " TEXT,"
            + REASON_ID + " TEXT,"
            + APPROVAL_STATUS + " TEXT,"
            + EXCESS_QTY + " TEXT,"
            + SLD_ID + " TEXT"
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

        db.execSQL(CREATE_NEW_PENDING_RETURN_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NEW_PENDING_RETURN_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_NEW_PENDING_RETURN_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static  void deletetrxnhdr(){
        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_PENDING_RETURN_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static int insertAllPreviousReturnDetails(ArrayList<PreviousReturnDetailsDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(HEAD_ID, model.get(i).getHead_id());
                values.put(TRANS_TYPE, model.get(i).getTranstype());
                values.put(ITM_ID, model.get(i).getItem_id());
                values.put(DLN_ID, model.get(i).getDln_id());
                values.put(RSN_ID, model.get(i).getRsn_id());
                values.put(H_UOM_QTY, model.get(i).getDld_h_qty());
                values.put(L_UOM_QTY, model.get(i).getDld_l_qty());
                values.put(H_UOM_UPC, model.get(i).getH_uom_upc());
                values.put(L_UOM_UPC, model.get(i).getL_uom_upc());
                values.put(H_UOM_ID, model.get(i).getDld_h_uom_id());
                values.put(L_UOM_ID, model.get(i).getDld_l_uom_id());
                values.put(H_UOM_PRICE, model.get(i).getDld_h_price());
                values.put(L_UOM_PRICE, model.get(i).getDld_l_price());
                values.put(ADJ_UOM_QTY, model.get(i).getAdj_h_qty());
                values.put(ADJ_UOM_ID, model.get(i).getAdj_h_uom_id());
                values.put(REQ_UOM_QTY, model.get(i).getReqHQTy());
                values.put(REQ_UOM_ID, model.get(i).getReqHuomid());
                values.put(ORD_ID, model.get(i).getOrd_id());
                values.put(CUS_ID, model.get(i).getCusId());
                values.put(RET_ID, model.get(i).getRet_id());
                values.put(CREATED_DATE_TIME, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(DISCOUNT, "0.00");
                values.put(UPC, model.get(i).getUpc());
                values.put(LINETOTAL, model.get(i).getLineTotal());
                values.put(VATPERC, model.get(i).getVatPercent());
                values.put(VATAMT, model.get(i).getVatamt());
                values.put(SPA_PRM_ID, model.get(i).getPrm_id());
                values.put(ELG_RET_CASE_QTY, model.get(i).getEcaseqty());
                values.put(ELG_RET_PIECE_QTY,model.get(i).getEpieceqty());
                values.put(MODE, model.get(i).getMode());
                values.put(DLN_DELIVERY_NO, model.get(i).getDln_delivery_no());
                values.put(UOM, model.get(i).getUom());
                values.put(SPEC, model.get(i).getSpec());
                values.put(TOTAL_QTY, model.get(i).getOdd_totalQty());
                values.put(INVOICE_ID, model.get(i).getInvoiceId());
                values.put(RETURN_NUMBER, model.get(i).getReturnNumber());
                values.put(WEIGHING_ITEM, model.get(i).getWeighing_item());
                values.put(EXCESS_QTY, model.get(i).getExcessQty());
                values.put(SLD_ID, model.get(i).getSal_id());
                values.put(TRANS_TYPE, model.get(i).getTranstype());
                values.put(REASON_ID, "0");
                values.put(APPROVAL_STATUS, "");
                insertNo = (int) db.insert(TABLE_NEW_PENDING_RETURN_DETAILS, null, values);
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
    public static ArrayList<ReturnDataModel> getAllReturnDetails(String requestNumber, String cusId) {

        ArrayList<ReturnDataModel> model = new ArrayList<>();
        // Select All Query
       // String selectQuery = "SELECT * FROM " + TABLE_NEW_PENDING_RETURN_DETAILS+ " WHERE " + RETURN_NUMBER+ " = ? and " + CUS_ID + " = ?";
        String selectQuery = "SELECT DISTINCT RET_ID,SPEC,ITM_ID,REQ_UOM_QTY,REQ_UOM_QTY,REQ_UOM_ID,H_UOM_QTY,H_UOM_ID,L_UOM_QTY,L_UOM_ID,ADJ_UOM_QTY,ADJ_UOM_ID,WEIGHING_ITEM,REASON_ID,APPROVAL_STATUS,EXCESS_QTY,SLD_ID,elg_ret_piece_qty,TRANS_TYPE FROM " + TABLE_NEW_PENDING_RETURN_DETAILS+ " WHERE " + RETURN_NUMBER+ " = ? " ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{requestNumber});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ReturnDataModel data = new ReturnDataModel();
                data.setItemId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setReq_h_qty(cursor.getString(cursor.getColumnIndex(REQ_UOM_QTY)));
                data.setReq_h_uom_id(cursor.getString(cursor.getColumnIndex(REQ_UOM_ID)));
                data.setRet_h_qty(cursor.getString(cursor.getColumnIndex(H_UOM_QTY)));
                data.setRet_l_qty(cursor.getString(cursor.getColumnIndex(L_UOM_QTY)));
                data.setRet_h_uom_id(cursor.getString(cursor.getColumnIndex(H_UOM_ID)));
                data.setReq_l_qty(cursor.getString(cursor.getColumnIndex("elg_ret_piece_qty")));
                data.setReq_l_uom_id(cursor.getString(cursor.getColumnIndex(L_UOM_ID)));
                data.setAdj_h_qty(cursor.getString(cursor.getColumnIndex(ADJ_UOM_QTY)));
                data.setAdj_h_uom_id(cursor.getString(cursor.getColumnIndex(ADJ_UOM_ID)));
                data.setWeighing_item(cursor.getString(cursor.getColumnIndex(WEIGHING_ITEM)));
                data.setSpec(cursor.getString(cursor.getColumnIndex(SPEC)));
                data.setRet_id(cursor.getString(cursor.getColumnIndex(RET_ID)));
                data.setReasonId(cursor.getString(cursor.getColumnIndex(REASON_ID)));
                data.setApprovalStatus(cursor.getString(cursor.getColumnIndex(APPROVAL_STATUS)));
                data.setExcessQty(cursor.getString(cursor.getColumnIndex(EXCESS_QTY)));
                data.setSal_id(cursor.getString(cursor.getColumnIndex(SLD_ID)));
                data.setTransType(cursor.getString(cursor.getColumnIndex(TRANS_TYPE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void deleteRejectedReturn(String ret_number){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_NEW_PENDING_RETURN_DETAILS,RETURN_NUMBER + " = '"+ ret_number+"'",null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateDeliveryOrderID exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateQtyWithReason(String itemId,String approvalStatus,String reasonId,String retNumber) {
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(REASON_ID, reasonId);
        values.put(APPROVAL_STATUS, approvalStatus);
        // updating row

        db.update(TABLE_NEW_PENDING_RETURN_DETAILS, values, ITM_ID + " = ? AND " + RETURN_NUMBER + " = ? ", new String[]{itemId,retNumber});
        db.close();
        //return status;
    }

}

