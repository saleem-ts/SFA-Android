package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class TransferOutDetailTableAdapter {

    private static final String TAG = "DBTransOutDAdapters";

    //Table Name
    private static final String TABLE_TRANSFEROUT_DETAILS = "tb_TransferOut_Details";

    //Columns
    private static final String ID = "id";
    private static final String TRNOUT_HEADER_ID = "trnout_header_id";
    private static final String ITM_ID = "itm_id";
    private static final String CURR_HI_QTY = "curr_hi_qty";
    private static final String CURR_LO_QTY = "curr_lo_qty";
    private static final String CURR_HI_UOM = "curr_hi_uom";
    private static final String CURR_LO_UOM = "curr_lo_uom";
    private static final String TRN_HI_QTY = "trn_hi_qty";
    private static final String TRN_LO_QTY = "trn_lo_qty";
    private static final String TRN_HI_UOM = "trn_hi_uom";
    private static final String TRN_LO_UOM = "trn_lo_uom";
    private static final String BAL_HI_QTY = "bal_hi_qty";
    private static final String BAL_LO_QTY = "bal_lo_qty";
    private static final String BAL_HI_UOM = "bal_hi_uom";
    private static final String BAL_LO_UOM = "bal_lo_uom";
    private static final String CONFIRM_HI_QTY = "confirm_hi_qty";
    private static final String CONFIRM_LO_QTY = "confirm_lo_qty";
    private static final String CONFIRM_HI_UOM = "confirm_Hi_uom";
    private static final String CONFIRM_LO_UOM = "confirm_lo_uom";
    private static final String ADJ_HI_QTY = "adj_hi_qty";
    private static final String ADJ_LO_QTY = "adj_lo_qty";
    private static final String ADJ_HI_UOM = "adj_hi_uom";
    private static final String ADJ_LO_UOM = "adj_lo_uom";
    private static final String CAT_ID = "cat_Id";
    private static final String SUBCAT_ID = "subcat_Id";
    private static final String TRANSACTION_ID = "transaction_id";
    private static final String TOT_QTY = "tot_qty";


    private static final String CREATED_DATE = "created_date";


    //Create table query
    private static final String CREATE_TRANSFEROUT_DETAILS_TABLE = "CREATE TABLE " + TABLE_TRANSFEROUT_DETAILS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + TRNOUT_HEADER_ID + " TEXT,"
            + ITM_ID + " TEXT,"
            + CURR_HI_QTY + " TEXT,"
            + CURR_LO_QTY + " TEXT,"
            + CURR_HI_UOM + " TEXT,"
            + CURR_LO_UOM + " TEXT,"
            + TRN_HI_QTY + " TEXT,"
            + TRN_LO_QTY + " TEXT,"
            + TRN_HI_UOM + " TEXT,"
            + TRN_LO_UOM+ " TEXT,"
            + BAL_HI_QTY + " TEXT,"
            + BAL_LO_QTY + " TEXT,"
            + BAL_HI_UOM + " TEXT,"
            + BAL_LO_UOM + " TEXT,"
            + CONFIRM_HI_QTY + " TEXT,"
            + CONFIRM_LO_QTY + " TEXT,"
            + CONFIRM_HI_UOM + " TEXT,"
            + CONFIRM_LO_UOM + " TEXT,"
            + ADJ_HI_QTY + " TEXT,"
            + ADJ_LO_QTY + " TEXT,"
            + ADJ_HI_UOM + " TEXT,"
            + ADJ_LO_UOM + " TEXT,"
            + CAT_ID + " TEXT,"
            + SUBCAT_ID + " TEXT,"
            + TRANSACTION_ID + " TEXT,"
            + TOT_QTY + " TEXT,"
            + CREATED_DATE + " TEXT"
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
        db.execSQL(CREATE_TRANSFEROUT_DETAILS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRANSFEROUT_DETAILS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_TRANSFEROUT_DETAILS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_TRANSFEROUT_DETAILS);
    }
    public static void deleteStockItemsData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_TRANSFEROUT_DETAILS,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static int insertAllTransferOutDetailsDataNew(ArrayList<TransferOutDataModel> model,String transferIdG,int pkey) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(TRNOUT_HEADER_ID, pkey);
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(TRN_HI_QTY, model.get(i).getTrnOutHUomQty());
                values.put(TRN_LO_QTY, model.get(i).getTrnOutLUomQty());
                values.put(TRN_HI_UOM, model.get(i).getTrnOutHUom());
                values.put(TRN_LO_UOM, model.get(i).getTrnOutLUom());
                values.put(BAL_HI_QTY, model.get(i).getBalHUomQty());
                values.put(BAL_LO_QTY, model.get(i).getBalLUomQty());
                values.put(BAL_HI_UOM, model.get(i).getBalHUom());
                values.put(BAL_LO_UOM, model.get(i).getBalLUom());
                values.put(CONFIRM_HI_QTY, "0");
                values.put(CONFIRM_LO_QTY, "0");
                values.put(ADJ_HI_QTY, "0");
                values.put(ADJ_LO_QTY,"0");
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, transferIdG);
                values.put(TOT_QTY, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //   if (model.get(i).getApproval_status().equals("A"))
                insertNo = (int) db.insert(TABLE_TRANSFEROUT_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }
    public static int insertAllTransferOutDetailsDataNew(SQLiteDatabase db,ArrayList<TransferOutDataModel> model,String transferIdG,int pkey) {
        int insertNo = 0;

            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(TRNOUT_HEADER_ID, pkey);
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(TRN_HI_QTY, model.get(i).getTrnOutHUomQty());
                values.put(TRN_LO_QTY, model.get(i).getTrnOutLUomQty());
                values.put(TRN_HI_UOM, model.get(i).getTrnOutHUom());
                values.put(TRN_LO_UOM, model.get(i).getTrnOutLUom());
                values.put(BAL_HI_QTY, model.get(i).getBalHUomQty());
                values.put(BAL_LO_QTY, model.get(i).getBalLUomQty());
                values.put(BAL_HI_UOM, model.get(i).getBalHUom());
                values.put(BAL_LO_UOM, model.get(i).getBalLUom());
                values.put(CONFIRM_HI_QTY, "0");
                values.put(CONFIRM_LO_QTY, "0");
                values.put(ADJ_HI_QTY, "0");
                values.put(ADJ_LO_QTY,"0");
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, transferIdG);
                values.put(TOT_QTY, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            //   if (model.get(i).getApproval_status().equals("A"))
                insertNo = (int) db.insert(TABLE_TRANSFEROUT_DETAILS, null, values);
            }
            db.setTransactionSuccessful();

        return insertNo;
    }
    public static int insertAllTransferOutDetailsDataNewApproval(ArrayList<TransferOutDataModel> model,String transferIdG,int pkey) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(TRNOUT_HEADER_ID, pkey);
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(TRN_HI_QTY, model.get(i).getTrnOutHUomQty());
                values.put(TRN_LO_QTY, model.get(i).getTrnOutLUomQty());
                values.put(TRN_HI_UOM, model.get(i).getTrnOutHUom());
                values.put(TRN_LO_UOM, model.get(i).getTrnOutLUom());
                values.put(BAL_HI_QTY, model.get(i).getBalHUomQty());
                values.put(BAL_LO_QTY, model.get(i).getBalLUomQty());
                values.put(BAL_HI_UOM, model.get(i).getBalHUom());
                values.put(BAL_LO_UOM, model.get(i).getBalLUom());
                values.put(CONFIRM_HI_QTY, "0");
                values.put(CONFIRM_LO_QTY, "0");
                values.put(ADJ_HI_QTY, "0");
                values.put(ADJ_LO_QTY,"0");
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, transferIdG);
                values.put(TOT_QTY, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
               if (model.get(i).getApproval_status().equals("A"))
                insertNo = (int) db.insert(TABLE_TRANSFEROUT_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static int insertAllTransferOutDetailsDataNewApproval(SQLiteDatabase db,ArrayList<TransferOutDataModel> model,String transferIdG,int pkey) {
        int insertNo = 0;
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(TRNOUT_HEADER_ID, pkey);
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(TRN_HI_QTY, model.get(i).getTrnOutHUomQty());
                values.put(TRN_LO_QTY, model.get(i).getTrnOutLUomQty());
                values.put(TRN_HI_UOM, model.get(i).getTrnOutHUom());
                values.put(TRN_LO_UOM, model.get(i).getTrnOutLUom());
                values.put(BAL_HI_QTY, model.get(i).getBalHUomQty());
                values.put(BAL_LO_QTY, model.get(i).getBalLUomQty());
                values.put(BAL_HI_UOM, model.get(i).getBalHUom());
                values.put(BAL_LO_UOM, model.get(i).getBalLUom());
                values.put(CONFIRM_HI_QTY, "0");
                values.put(CONFIRM_LO_QTY, "0");
                values.put(ADJ_HI_QTY, "0");
                values.put(ADJ_LO_QTY,"0");
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, transferIdG);
                values.put(TOT_QTY, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
               if (model.get(i).getApproval_status().equals("A"))
                insertNo = (int) db.insert(TABLE_TRANSFEROUT_DETAILS, null, values);
            }

        return insertNo;
    }
    public static int insertAllTransferOutDetailsData(ArrayList<TransferOutDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (int i = 0; i < model.size(); i++) {
                ContentValues values = new ContentValues();
                values.put(TRNOUT_HEADER_ID, model.get(i).getTrnOut_header_id());
                values.put(ITM_ID, model.get(i).getItmId());
                values.put(CURR_HI_QTY, model.get(i).getCurrStkHUomQty());
                values.put(CURR_LO_QTY, model.get(i).getCurrStkLUomQty());
                values.put(CURR_HI_UOM, model.get(i).getCurrStkHUom());
                values.put(CURR_LO_UOM, model.get(i).getCurrStkLUom());
                values.put(TRN_HI_QTY, model.get(i).getTrnOutHUomQty());
                values.put(TRN_LO_QTY, model.get(i).getTrnOutLUomQty());
                values.put(TRN_HI_UOM, model.get(i).getTrnOutHUom());
                values.put(TRN_LO_UOM, model.get(i).getTrnOutLUom());
                values.put(BAL_HI_QTY, model.get(i).getBalHUomQty());
                values.put(BAL_LO_QTY, model.get(i).getBalLUomQty());
                values.put(BAL_HI_UOM, model.get(i).getBalHUom());
                values.put(BAL_LO_UOM, model.get(i).getBalLUom());
                values.put(CONFIRM_HI_QTY, model.get(i).getConfirmHQty());
                values.put(CONFIRM_LO_QTY, model.get(i).getConfirmLQty());
                values.put(ADJ_HI_QTY, model.get(i).getAdjHQty());
                values.put(ADJ_LO_QTY, model.get(i).getAdjLQty());
                values.put(CAT_ID, model.get(i).getCatId());
                values.put(SUBCAT_ID, model.get(i).getSubCatId());
                values.put(TRANSACTION_ID, model.get(i).getTransferCode());
                values.put(TOT_QTY, "0");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                insertNo = (int) db.insert(TABLE_TRANSFEROUT_DETAILS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllLoadDetailsItems exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
        return insertNo;
    }

    public static ArrayList<TransferOutDataModel> getAllTransferOutDetails(String headerID) {
        ArrayList<TransferOutDataModel> model = new ArrayList<>();
       // String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_DETAILS +  " WHERE " + TRNOUT_HEADER_ID + " = ?";
        String selectQuery = "SELECT t.*, r.Spec , r.weighing_item FROM tb_TransferOut_Details t JOIN tb_Route_Items r ON t.itm_id = r.prd_id  WHERE t.TRNOUT_HEADER_ID "+ " = ?";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TransferOutDataModel data = new TransferOutDataModel();
                data.setItmId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setCurrStkHUomQty(cursor.getString(cursor.getColumnIndex(CURR_HI_QTY)));
                data.setCurrStkHUom(cursor.getString(cursor.getColumnIndex(CURR_HI_UOM)));
                data.setCurrStkLUomQty(cursor.getString(cursor.getColumnIndex(CURR_LO_QTY)));
                data.setCurrStkLUom(cursor.getString(cursor.getColumnIndex(CURR_LO_UOM)));
                data.setTrnOutHUomQty(cursor.getString(cursor.getColumnIndex(TRN_HI_QTY)));
                data.setTrnOutHUom(cursor.getString(cursor.getColumnIndex(TRN_HI_UOM)));
                data.setTrnOutLUomQty(cursor.getString(cursor.getColumnIndex(TRN_LO_QTY)));
                data.setTrnOutLUom(cursor.getString(cursor.getColumnIndex(TRN_LO_UOM)));
                data.setBalHUomQty(cursor.getString(cursor.getColumnIndex(BAL_HI_QTY)));
                data.setBalHUom(cursor.getString(cursor.getColumnIndex(BAL_HI_UOM)));
                data.setBalLUomQty(cursor.getString(cursor.getColumnIndex(BAL_LO_QTY)));
                data.setBalLUom(cursor.getString(cursor.getColumnIndex(BAL_LO_UOM)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));
                data.setSpec(cursor.getString(cursor.getColumnIndex("Spec")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateConfirmHQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_TRANSFEROUT_DETAILS+" SET CONFIRM_HI_QTY = CONFIRM_HI_QTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateConfirmLQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_TRANSFEROUT_DETAILS+" SET CONFIRM_LO_QTY = CONFIRM_LO_QTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void updateAdjHQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_TRANSFEROUT_DETAILS+" SET ADJ_HI_QTY =ADJ_HI_QTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void updateAdjLQty(int itm_id,int qty){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE "+TABLE_TRANSFEROUT_DETAILS+" SET ADJ_LO_QTY =ADJ_LO_QTY+  " + qty  + "  WHERE ITM_ID = '"+itm_id+"'");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<TransferOutDataModel> getAllTransferOutDetailsReconfirmData(String headerID) {
        ArrayList<TransferOutDataModel> model = new ArrayList<>();
      //  String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_DETAILS +  " WHERE " + TRNOUT_HEADER_ID + " = ? AND (confirm_hi_qty<>'0' OR confirm_lo_qty<>'0')";
        String selectQuery = "SELECT tod.*, ri.weighing_item " +
                "FROM " + TABLE_TRANSFEROUT_DETAILS + " tod " +
                "LEFT JOIN  tb_Route_Items ri " +
                "ON tod.itm_id = ri.prd_id " +
                "WHERE tod." + TRNOUT_HEADER_ID + " = ? " +
                "AND (tod.confirm_hi_qty <> '0' OR tod.confirm_lo_qty <> '0')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TransferOutDataModel data = new TransferOutDataModel();
                data.setItmId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setTrnOutHUomQty(cursor.getString(cursor.getColumnIndex(TRN_HI_QTY)));
                data.setTrnOutHUom(cursor.getString(cursor.getColumnIndex(TRN_HI_UOM)));
                data.setTrnOutLUomQty(cursor.getString(cursor.getColumnIndex(TRN_LO_QTY)));
                data.setTrnOutLUom(cursor.getString(cursor.getColumnIndex(TRN_LO_UOM)));
                data.setConfirmHUOM(cursor.getString(cursor.getColumnIndex(CONFIRM_HI_UOM)));
                data.setConfirmLUOM(cursor.getString(cursor.getColumnIndex(CONFIRM_LO_UOM)));
                data.setConfirmHQty(cursor.getString(cursor.getColumnIndex(CONFIRM_HI_QTY)));
                data.setConfirmLQty(cursor.getString(cursor.getColumnIndex(CONFIRM_LO_QTY)));
                data.setAdjHUOM(cursor.getString(cursor.getColumnIndex(ADJ_HI_UOM)));
                data.setAdjLUOM(cursor.getString(cursor.getColumnIndex(ADJ_LO_UOM)));
                data.setAdjHQty(cursor.getString(cursor.getColumnIndex(ADJ_HI_QTY)));
                data.setAdjLQty(cursor.getString(cursor.getColumnIndex(ADJ_LO_QTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<TransferOutDataModel> getAllTransferOutDetailsReconfirmAHData(String headerID) {
        ArrayList<TransferOutDataModel> model = new ArrayList<>();
        String selectQuery = "SELECT * FROM " + TABLE_TRANSFEROUT_DETAILS +  " WHERE " + TRANSACTION_ID + " = ? AND (confirm_hi_qty<>'0' OR confirm_lo_qty<>'0')";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{headerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                TransferOutDataModel data = new TransferOutDataModel();
                data.setItmId(cursor.getString(cursor.getColumnIndex(ITM_ID)));
                data.setTrnOutHUomQty(cursor.getString(cursor.getColumnIndex(TRN_HI_QTY)));
                data.setTrnOutHUom(cursor.getString(cursor.getColumnIndex(TRN_HI_UOM)));
                data.setTrnOutLUomQty(cursor.getString(cursor.getColumnIndex(TRN_LO_QTY)));
                data.setTrnOutLUom(cursor.getString(cursor.getColumnIndex(TRN_LO_UOM)));
                data.setConfirmHQty(cursor.getString(cursor.getColumnIndex(CONFIRM_HI_QTY)));
                data.setConfirmLQty(cursor.getString(cursor.getColumnIndex(CONFIRM_LO_QTY)));
                data.setConfirmHUOM(cursor.getString(cursor.getColumnIndex(CONFIRM_HI_UOM)));
                data.setConfirmLUOM(cursor.getString(cursor.getColumnIndex(CONFIRM_LO_UOM)));
                data.setAdjHQty(cursor.getString(cursor.getColumnIndex(ADJ_HI_QTY)));
                data.setAdjLQty(cursor.getString(cursor.getColumnIndex(ADJ_LO_QTY)));
                data.setAdjHUOM(cursor.getString(cursor.getColumnIndex(ADJ_HI_UOM)));
                data.setAdjLUOM(cursor.getString(cursor.getColumnIndex(ADJ_LO_UOM)));
                data.setCatId(cursor.getString(cursor.getColumnIndex(CAT_ID)));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex(SUBCAT_ID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static void updateTranOutReconfirmQuantities(ArrayList<TransferOutDataModel> model){
        final SQLiteDatabase db = open();
        for (int i = 0; i < model.size(); i++) {
            ContentValues values = new ContentValues();
            values.put(CONFIRM_HI_UOM, model.get(i).getConfirmHUOM());
            values.put(CONFIRM_LO_UOM, model.get(i).getConfirmLUOM());
            values.put(CONFIRM_HI_QTY, model.get(i).getConfirmHQty());
            values.put(CONFIRM_LO_QTY, model.get(i).getConfirmLQty());
            values.put(ADJ_HI_QTY, model.get(i).getAdjHQty());
            values.put(ADJ_LO_QTY, model.get(i).getAdjLQty());
            values.put(ADJ_HI_UOM, model.get(i).getAdjHUOM());
            values.put(ADJ_LO_UOM, model.get(i).getAdjLUOM());
            db.update(TABLE_TRANSFEROUT_DETAILS, values, ITM_ID + " = ?", new String[]{model.get(i).getItmId()});
        }
        db.close();
    }

    public static void update_Total_qty(String Transid, String CODE,String qty) {
        int status = -1;
        final SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(TOT_QTY, qty );
        // updating row

        db.update(TABLE_TRANSFEROUT_DETAILS, values, TRNOUT_HEADER_ID + " = ? AND " + ITM_ID + " = ?  " , new String[]{Transid,CODE});
        db.close();
        //return status;
    }

}
