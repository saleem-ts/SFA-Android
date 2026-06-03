package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.sqlite.model.PreviousLoadRequestDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;

import java.util.ArrayList;

public class PreviousLoadRequestTableAdapter {
    private static final String TAG = "RecentOrdersAdapter";

    //Table Name
    private static final String TABLE_PREVIOUS_LOADREQUEST = "tb_previous_loadrequest";

    //Columns
    private static final String ID = "id";
    private static final String LRD_ID = "lrd_ID";
    private static final String LRD_LRH_ID = "lrd_lrh_ID";
    private static final String PRD_NAME = "prd_Name";
    private static final String PRD_ID = "prd_ID";
    private static final String LRD_CASEQTY = "lrd_caseQty";
    private static final String LRD_PIECEQTY = "lrd_pieceQty";
    private static final String LRD_DATE = "lrd_date";
    private static final String LRD_TIME = "lrd_time";
    private static final String LRD_NUMBER = "lrd_number";
    private static final String DATE = "date";
    private static final String PRD_NAME_ARABIC = "prd_Name_Arabic";
    private static final String PRD_H_UOM_ID = "prd_h_uom_id";
    private static final String PRD_L_UOM_ID = "prd_l_uom_id";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";

    private static final String CREATE_PREVIOUS_LOADREQUEST_TABLE = "CREATE TABLE " + TABLE_PREVIOUS_LOADREQUEST
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + LRD_ID + " TEXT,"
            + LRD_LRH_ID + " TEXT,"
            + PRD_NAME + " TEXT,"
            + PRD_ID + " TEXT,"
            + LRD_CASEQTY + " TEXT,"
            + LRD_PIECEQTY + " TEXT,"
            + LRD_DATE + " TEXT,"
            + LRD_TIME + " TEXT,"
            + LRD_NUMBER + " TEXT,"
            + DATE + " TEXT,"
            + PRD_NAME_ARABIC + " TEXT,"
            + PRD_H_UOM_ID + " TEXT,"
            + PRD_L_UOM_ID + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT"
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

        db.execSQL(CREATE_PREVIOUS_LOADREQUEST_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PREVIOUS_LOADREQUEST);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_PREVIOUS_LOADREQUEST + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_PREVIOUS_LOADREQUEST);
    }

    public static void insertPreviousLoadRequestData(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(LRD_ID, strings[0]);
                values.put(LRD_LRH_ID, strings[1]);
                values.put(PRD_NAME, strings[2]);
                values.put(PRD_ID, strings[3]);
                values.put(LRD_CASEQTY, strings[4]);
                values.put(PRD_H_UOM_ID, strings[5]);
                values.put(LRD_PIECEQTY, strings[6]);
                values.put(PRD_L_UOM_ID, strings[7]);
                values.put(LRD_DATE, strings[8]);
                values.put(LRD_TIME, strings[9]);
                values.put(LRD_NUMBER, strings[10]);
                values.put(DATE, strings[11]);
                values.put(PRD_NAME_ARABIC, strings[12]);
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                db.insert(TABLE_PREVIOUS_LOADREQUEST, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "Insert exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static ArrayList<PreviousLoadRequestDataModel> getAllPreviousHeaderData() {

        ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();
//        String selectQuery = "SELECT * FROM " + TABLE_PREVIOUS_LOADREQUEST + " WHERE " + LRD_LRH_ID ;
        String selectQuery = "SELECT id,lrd_number,lrd_lrh_ID,'PV' as type,lrd_date,lrd_time,date from tb_previous_loadrequest where lrd_lrh_ID GROUP BY  lrd_lrh_ID " +
                "union "+
                "select lh.id,lh.header_ID as lrd_number,lh.id as lrd_ID,'CR' as type,lh.date as lrd_date,lh.time as lrd_time,lh.created_date as date  from tb_LoadRequest_Header lh inner join tb_LoadRequest_Detail ld " +
                "on lh.id=ld.header_ID   where lh.status='c' GROUP BY  lh.id order by date desc ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousLoadRequestDataModel data = new PreviousLoadRequestDataModel();
                data.setpKey(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setLrdId(cursor.getString(cursor.getColumnIndex(LRD_NUMBER)));
                data.setLrdLrhId(cursor.getString(cursor.getColumnIndex(LRD_LRH_ID)));
                data.setReqDate(cursor.getString(cursor.getColumnIndex(LRD_DATE)));
                data.setReqTime(cursor.getString(cursor.getColumnIndex(LRD_TIME)));
                data.setType(cursor.getString(cursor.getColumnIndex("type")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<PreviousLoadRequestDataModel> getPreviousLoadRequestItems(String lrdLrhId) {

        ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM tb_previous_loadrequest a INNER JOIN  tb_Route_Items b ON a.prd_ID=b.prd_id WHERE " + LRD_LRH_ID  + " = ? order by CAST(ifnull(b.sort_id,0) as INT)";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{lrdLrhId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousLoadRequestDataModel data = new  PreviousLoadRequestDataModel();
                data.setPrdName(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrdId(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex(LRD_CASEQTY)));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex(LRD_PIECEQTY)));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex(PRD_H_UOM_ID)));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex(PRD_L_UOM_ID)));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<RouteItemDataModel> getAllRouteItemsWithSuggestLoadReqNew(int count, String query1, String query2)  {

        ArrayList<RouteItemDataModel> model = new ArrayList<>();
        // Select All Query


        String selectQuery = "select A.* FROM (SELECT a.prd_id,a.prd_name,a.prd_code,a.prd_cat_id,a.prd_sct_id,a.prd_brd_id,a.prd_NameArabic,-1 as sort_id,ifnull(ot.case_qty,slr.h_qty) as case_qty," +
                "ifnull(ot.piece_qty,slr.l_qty) as piece_qty,ifnull(ot.higher_uom_id,slr.h_uom) as higher_uom_id,ifnull(ot.lower_uom_id,slr.l_uom) as lower_uom_id,ifnull(ot.lower_uom_upc,0)" +
                " as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(ot.higher_uom_name,0) as higher_uom_name,ifnull(ot.lower_uom_name,0) " +
                " as lower_uom_name FROM tb_SuggestedLoadREq slr " +
                " inner join tb_Route_Items a on slr.prd_id=a.prd_id " +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = slr.prd_id  " +query1+
                " union  " +
                " SELECT prd_id,prd_name,prd_code,prd_cat_id,prd_sct_id,prd_brd_id,prd_NameArabic,sort_id,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
                " ifnull(ot.higher_uom_id,( "+
                "                        SELECT pru_uom_id " +
                "                        FROM tb_Route_Items_Sel_UOM " +
                "                        WHERE rop_prd_id = a.prd_id " +
                "                        ORDER BY pru_upc DESC "  +
                "                        LIMIT 1 " +
                "                    )) as higher_uom_id,ifnull(ot.lower_uom_id,( " +
                "                                    SELECT pru_uom_id " +
                "                                    FROM tb_Route_Items_Sel_UOM " +
                "                                   WHERE rop_prd_id = a.prd_id " +
                "                                   ORDER BY pru_upc ASC " +
                "                                    LIMIT 1 " +
                "                                )) as lower_uom_id," +
                "ifnull(ot.lower_uom_upc,0) as lower_uom_upc,ifnull(ot.higher_uom_upc,0) as higher_uom_upc,ifnull(ot.higher_uom_name,0) as higher_uom_name," +
                "ifnull(ot.lower_uom_name,0) as lower_uom_name FROM tb_Route_Items a " +
                "LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_ID = a.prd_id   " +
                "where prd_id not in(select prd_id from tb_SuggestedLoadREq  ) "+query2+" )A order by CAST(ifnull(sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50 ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                RouteItemDataModel data = new RouteItemDataModel();
                data.setPrd_id(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setItm_name(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrd_code(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrd_nameArabic(cursor.getString(cursor.getColumnIndex(PRD_NAME_ARABIC)));
                data.setH_uom_Qty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setL_uom_Qty(cursor.getString(cursor.getColumnIndex("piece_qty")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setL_uom_upc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setH_uom_upc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<PreviousLoadRequestDataModel> getPreviousLoadRequestItemsNew(String lrdLrhId,int count,String query)  {

        ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();
        // Select All Query
//        String selectQuery = " select A.* from(SELECT a.prd_Name,a.prd_ID,a.lrd_caseQty,a.lrd_pieceQty,b.prd_cat_id,b.prd_sct_id," +
//                "a.prd_Name_Arabic,a.prd_h_uom_id,a.prd_l_uom_id,-1 as sort_id  FROM tb_previous_loadrequest a INNER JOIN  tb_Route_Items b ON a.prd_ID=b.prd_id WHERE " + LRD_LRH_ID  + " = ? " +query2+
//                " union " +
//                " select a.prd_Name,a.prd_ID,'0' lrd_caseQty,'0' as lrd_pieceQty,a.prd_cat_id,a.prd_sct_id, " +
//                " a.prd_NameArabic as prd_NameArabic,0 as prd_h_uom_id,0 as prd_l_uom_id,a.sort_id FROM tb_Route_Items a where a.prd_id  not in(select prd_ID from tb_previous_loadrequest where lrd_lrh_ID='"+lrdLrhId+"' ) "+query1+")A " +
//                " order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";
        String selectQuery = " select A.* from(SELECT b.prd_Name,b.prd_code,a.prd_ID,ifnull(ot.case_qty,a.lrd_caseQty) as case_qty,ifnull(ot.piece_qty,a.lrd_pieceQty) as piece_qty," +
                " ifnull(ot.higher_uom_id,a.prd_h_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,a.prd_l_uom_id) as lower_uom_id," +
                " b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic," +
                " -1 as sort_id  FROM tb_previous_loadrequest a " +
                " INNER JOIN  tb_Route_Items b ON a.prd_ID=b.prd_id " +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_id = a.prd_ID WHERE lrd_lrh_ID = ? " +query+
                " union  " +
                " select b.prd_Name,b.prd_code,b.prd_ID,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty," +
                " ifnull(ot.higher_uom_id,( " +
                "  SELECT pru_uom_id " +
                "  FROM tb_Route_Items_Sel_UOM " +
                "  WHERE rop_prd_id = b.prd_id " +
                "  ORDER BY pru_upc DESC " +
                "  LIMIT 1 " +
                " )) as higher_uom_id,ifnull(ot.lower_uom_id,( " +
                "  SELECT pru_uom_id " +
                "  FROM tb_Route_Items_Sel_UOM " +
                "  WHERE rop_prd_id = b.prd_id " +
                " AND pru_uom_id NOT IN " +
                " (SELECT pru_uom_id " +
                " FROM tb_Route_Items_Sel_UOM " +
                " WHERE rop_prd_id = b.prd_id " +
                " ORDER BY pru_upc DESC "+
                " LIMIT 1) " +
                "  ORDER BY pru_upc ASC " +
                "  LIMIT 1 " +
                " )) as lower_uom_id," +
                "b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as prd_NameArabic,b.sort_id FROM tb_Route_Items b " +
                "LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_id = b.prd_ID " +
                " where b.prd_id  not in(select prd_ID from tb_previous_loadrequest " +
                " where lrd_lrh_ID='"+lrdLrhId+"' ) "+query+" )A  order by CAST(ifnull(A.sort_id,0) as INT) LIMIT 50 OFFSET ("+count+" - 1) * 50  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{lrdLrhId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousLoadRequestDataModel data = new  PreviousLoadRequestDataModel();
                data.setPrdName(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrdId(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
//                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
//                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
    public static ArrayList<PreviousLoadRequestDataModel> getPreviousLoadRequestNew(String lrdLrhId,int count,String query)  {

        ArrayList<PreviousLoadRequestDataModel> model = new ArrayList<>();

        String selectQuery = " SELECT  *,quantity/higher_uom_upc as h_van_stock,quantity % higher_uom_upc as l_van_stock from(select A.* from(SELECT b.prd_Name," +
                "b.prd_code,a.prd_ID,ifnull(ot.case_qty,a.lrd_caseQty) as case_qty,ifnull(ot.piece_qty,a.lrd_pieceQty) as piece_qty,\n" +
                " ifnull(ot.higher_uom_id,a.prd_h_uom_id) as higher_uom_id,ifnull(ot.lower_uom_id,a.prd_l_uom_id) as lower_uom_id,\n" +
                "RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name, 0 as weighing_item, b.prd_cat_id,b.prd_sct_id,\n" +
                " b.prd_brd_id,b.prd_NameArabic, -1 as sort_id,ifnull(e.quantity,0) as quantity  FROM tb_previous_loadrequest a \n" +
                " INNER JOIN  tb_Route_Items b ON a.prd_ID=b.prd_id  \n" +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_id = a.prd_ID \n" +
                " left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                " WHERE lrd_lrh_ID = ? " +query+
                " union  \n" +
                " select b.prd_Name,b.prd_code,b.prd_ID,ifnull(ot.case_qty,0) as case_qty,ifnull(ot.piece_qty,0) as piece_qty,\n" +
                " RT1.h_pru_uom_id as higher_uom_id,RT2.l_pru_uom_id as lower_uom_id,RT2.l_pru_upc as lower_uom_upc,RT1.h_pru_upc as higher_uom_upc,\n" +
                "  RT1.h_uom_name as higher_uom_name,RT2.l_uom_name as lower_uom_name,\n" +
                " b.weighing_item,b.prd_cat_id,b.prd_sct_id,b.prd_brd_id,b.prd_NameArabic as prd_NameArabic,b.sort_id,ifnull(e.quantity,0) as quantity FROM tb_Route_Items b \n" +
                " left outer join (  select min(cast(IU.id as INTEGER)) as 'hid', pru_upc as h_pru_upc,pru_uom_id as h_pru_uom_id,pru_price as h_pru_price,\n" +
                " u.uom_name as h_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id group BY rop_prd_id) RT1 on \n" +
                " RT1.rop_prd_id= b.prd_id\n" +
                " left outer join (select max(cast(IU.id as INTEGER)) as 'lid', pru_upc as l_pru_upc,pru_uom_id as l_pru_uom_id,pru_price as l_pru_price,u.uom_name as\n" +
                " l_uom_name,rop_prd_id from tb_Route_Items_Sel_UOM IU inner join tb_ItemUOM u on u.uom_id=iu.pru_uom_id \t\n" +
                " group BY rop_prd_id) RT2 on RT2.rop_prd_id= b.prd_id \n" +
                " left outer join tb_Stock e ON e.itm_id=b.prd_id\n" +
                " LEFT OUTER JOIN tb_temp_LoadRequest_Detail ot on ot.item_id = b.prd_ID  where b.prd_id  \n" +
                " not in(select prd_ID from tb_previous_loadrequest  where lrd_lrh_ID='"+lrdLrhId+"' ) "+query+" )A  " +
                " order by CAST(ifnull(A.sort_id,0) as INT)  LIMIT 300 OFFSET ("+count+" - 1) * 300)B  ";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{lrdLrhId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PreviousLoadRequestDataModel data = new  PreviousLoadRequestDataModel();
                data.setPrdName(cursor.getString(cursor.getColumnIndex(PRD_NAME)));
                data.setPrdId(cursor.getString(cursor.getColumnIndex(PRD_ID)));
                data.setPrdCode(cursor.getString(cursor.getColumnIndex("prd_code")));
                data.setPrdNameArabic(cursor.getString(cursor.getColumnIndex("prd_NameArabic")));
                data.setCaseQty(cursor.getString(cursor.getColumnIndex("case_qty")));
                data.setPieceQty(cursor.getString(cursor.getColumnIndex("piece_qty")));
//                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
//                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
//                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
//                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setCatId(cursor.getString(cursor.getColumnIndex("prd_cat_id")));
                data.setSubCatId(cursor.getString(cursor.getColumnIndex("prd_sct_id")));
                data.setPrd_brd_id(cursor.getString(cursor.getColumnIndex("prd_brd_id")));
                data.setH_uom_id(cursor.getString(cursor.getColumnIndex("higher_uom_id")));
                data.setL_uom_id(cursor.getString(cursor.getColumnIndex("lower_uom_id")));
                data.setH_uom_name(cursor.getString(cursor.getColumnIndex("higher_uom_name")));
                data.setL_uom_name(cursor.getString(cursor.getColumnIndex("lower_uom_name")));
                data.setHigherUpc(cursor.getString(cursor.getColumnIndex("higher_uom_upc")));
                data.setLowerUpc(cursor.getString(cursor.getColumnIndex("lower_uom_upc")));
                data.setH_van_stock(cursor.getString(cursor.getColumnIndex("h_van_stock")));
                data.setL_van_stock(cursor.getString(cursor.getColumnIndex("l_van_stock")));
                data.setStockQty(cursor.getString(cursor.getColumnIndex("quantity")));
                data.setWeighingItem(cursor.getString(cursor.getColumnIndex("weighing_item")));
                model.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }
}
