package com.product.sfa.utils.sqlite.adapter.master.merchandising;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.fieldservice.assettracking.assettrackingheader.AssetTrackingHeaderModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;

import java.util.ArrayList;

public class CustomerCoolersTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_CUSTOMER_COOLERS = "tb_Customer_Coolers";

    //Columns
    private static final String ID = "id";

    private static final String CLM_ID = "clm_id";
    private static final String CLT_ID = "clt_id";
    private static final String CLM_NAME = "clm_name";
    private static final String CLM_CODE = "clm_code";
    private static final String CLT_NAME = "clt_name";
    private static final String CLT_PLANOGRAM = "clt_planogram";
    private static final String CUST_ID = "cust_id";
    private static final String CLM_CAPACITY = "clt_Capacity";
    private static final String CLM_MAND_COLUMNS = "clm_MandColumns";
    private static final String CLM_ARABIC_NAME = "clm_ArabicName";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";
    private static final String STATUS = "status";
    private static final String REMOVE_STATUS = "remove_status";
    private static final String ASSETMASTERID = "AssetMasterID";
    private static final String CLT_NAME_AR = "clt_name_ar";
    private static final String CLM_CODE_AR = "clm_code_ar";
  //  private static final String TRANSID = "TransID";



    //Create table query
    private static final String CREATE_CUSTOMER_OPERATIONS_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_COOLERS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + CLM_ID + " TEXT,"
            + CLT_ID + " TEXT,"
            + CLM_NAME + " TEXT,"
            + CLM_CODE + " TEXT,"
            + CLT_NAME + " TEXT,"
            + CLT_PLANOGRAM + " TEXT,"
            + CUST_ID + " TEXT,"
            + CLM_CAPACITY + " TEXT,"
            + CLM_MAND_COLUMNS + " TEXT,"
            + CLM_ARABIC_NAME + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT,"
            + STATUS + " TEXT,"
            + REMOVE_STATUS + " TEXT,"
            + ASSETMASTERID + " TEXT,"
            + CLT_NAME_AR + " TEXT,"
            + CLM_CODE_AR + " TEXT"
          //  + TRANSID + " TEXT"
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
        Loggable.d(TAG, "CustomerCoolersTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_OPERATIONS_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CustomerCoolersTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_COOLERS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_COOLERS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertAllCustomerCoolers(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_CUSTOMER_COOLERS,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(CLM_ID, strings[0]);
                values.put(CLM_NAME, strings[1]);
                values.put(CLM_CODE, strings[2]);
                values.put(CLT_NAME, strings[3]);
                values.put(CLT_PLANOGRAM, strings[4]);
                values.put(CUST_ID, strings[5]);
                values.put(CLM_CAPACITY, strings[6]);
                values.put(CLT_ID, strings[7]);
                values.put(CLM_MAND_COLUMNS, strings[8]);
                values.put(CLM_ARABIC_NAME, strings[9]);
                values.put(REMOVE_STATUS, "");
                values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                values.put(CREATED_BY, LoginSharedPref.getUsrId());
                values.put(STATUS, "Y");
                values.put(ASSETMASTERID, strings[10]);
                values.put(CLT_NAME_AR, strings[12]);
                values.put(CLM_CODE_AR, strings[11]);
               // values.put(TRANSID, strings[11]);
                db.insert(TABLE_CUSTOMER_COOLERS, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerCoolers exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<CustomerCoolersDataModel> getAllCustomerCoolers() {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setClmName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setCltName(cursor.getString(cursor.getColumnIndex(CLT_NAME)));
                data.setCltPlanogram(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setClt_Capacity(cursor.getString(cursor.getColumnIndex(CLM_CAPACITY)));
                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }

    public static ArrayList<CustomerCoolersDataModel> getListOfCoolers(String customerID) {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();
     //   String selectQuery = "SELECT " + CLM_ID + "," + CLM_NAME + " FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setClmName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setClmCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setCltID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setClm_MandColumns(cursor.getString(cursor.getColumnIndex(CLM_MAND_COLUMNS)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));
                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }
    public static ArrayList<CustomerCoolersDataModel> getListOfMandatoryCoolers(String customerID) {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();

        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ? AND " + CLM_MAND_COLUMNS + " = ?";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{customerID,"Y"});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }

    public static ArrayList<CustomerCoolersDataModel> getCustomerCoolersByCoolerID(String clrID) {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ?";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{clrID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setClmName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setCltName(cursor.getString(cursor.getColumnIndex(CLT_NAME)));
                data.setCltPlanogram(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setClt_Capacity(cursor.getString(cursor.getColumnIndex(CLM_CAPACITY)));
                data.setCltID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));
                data.setCltNameAr(cursor.getString(cursor.getColumnIndex(CLT_NAME_AR)));

                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }
    public static ArrayList<CustomerCoolersDataModel> getCustomerCoolersByCoolerIDHistory(String transId) {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ?";
        String selectQuery = "SELECT DISTINCT S.clm_id,S.clm_name,S.clm_code,S.clt_name,S.clt_planogram,S.cust_id,S.clt_Capacity,S.clt_id,S.clm_ArabicName FROM tb_Customer_Coolers S inner join tb_coolerUpdate H " +
                "ON S.clm_id = H.clm_id Where H.transaction_id = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{transId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setClmName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setCltName(cursor.getString(cursor.getColumnIndex(CLT_NAME)));
                data.setCltPlanogram(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setClt_Capacity(cursor.getString(cursor.getColumnIndex(CLM_CAPACITY)));
                data.setCltID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));

                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }

    public static ArrayList<CustomerCoolersDataModel> getCustomerCoolersByCoolerIDHistoryForAhHome() {

        ArrayList<CustomerCoolersDataModel> coolerList = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ?";
        String selectQuery = "SELECT DISTINCT S.clm_id,S.cust_id,S.clm_name,S.clm_code,S.clt_name,S.clt_planogram,S.cust_id,S.clt_Capacity,S.clt_id,S.clm_ArabicName,  S.created_date FROM tb_Customer_Coolers S inner join tb_coolerUpdate H " +
                "ON S.clm_id = H.clm_id  ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CustomerCoolersDataModel data = new CustomerCoolersDataModel();
                data.setClmID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setClmName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setCltName(cursor.getString(cursor.getColumnIndex(CLT_NAME)));
                data.setCltPlanogram(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                data.setCustID(cursor.getString(cursor.getColumnIndex(CUST_ID)));
                data.setClt_Capacity(cursor.getString(cursor.getColumnIndex(CLM_CAPACITY)));
                data.setCltID(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));
                data.setDate(cursor.getString(cursor.getColumnIndex("created_date")));

                coolerList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return coolerList;
    }

    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderData(String cusid) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();
//        String selectQuery = "SELECT DISTINCT c.*,t.AssetTypeName as 'AssetTypeName' FROM tb_Customer_Coolers c inner join tb_asset_type t on t.AssetTypeID=c.clt_id WHERE c.cust_id="+cusid+"" ;
        String selectQuery = "SELECT DISTINCT c.*, t.AssetTypeName as 'AssetTypeName', t.AssetTypeNameArb as 'AssetTypeNameArb' " +
                "FROM tb_Customer_Coolers c " +
                "INNER JOIN tb_asset_type t ON t.AssetTypeID = c.clt_id " +
                "WHERE c.cust_id = " + cusid;

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));
                data.setAst_ID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setSerAssetID(cursor.getString(cursor.getColumnIndex("AssetTypeName")));
                data.setId(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setImg(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                data.setAssetMasterId(cursor.getString(cursor.getColumnIndex(ASSETMASTERID)));
                data.setAst_ID_arb(cursor.getString(cursor.getColumnIndex("AssetTypeNameArb")));
                data.setSerAssetCodear(cursor.getString(cursor.getColumnIndex(CLM_CODE_AR)));

                //  data.setTransid(cursor.getString(cursor.getColumnIndex(TRANSID)));

                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }


    public static ArrayList<CategoryDataModel>getAllAreaType() {

        ArrayList<CategoryDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_CUSTOMER_COOLERS;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CategoryDataModel data = new CategoryDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(CLT_NAME)));
                data.setCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setImg(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }


    public static String getSingleItemName(String prdID) {
        String prdName = "";

        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                prdName = cursor.getString(cursor.getColumnIndex(CLM_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return prdName;
    }



    public static void updateUploadStatusRemove(String id){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            ContentValues values = new ContentValues();
            values.put(REMOVE_STATUS," Asset remove requested..");
//            db.update(TABLE_CUSTOMER_COOLERS,values,ID + " = "+ id,null);
            db.update(TABLE_CUSTOMER_COOLERS,values,CLM_ID + " = "+ id,null);

            db.setTransactionSuccessful();

        } catch (Exception e) {
            Loggable.d(TAG, "updateUploadStatus exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String getRemoveStatus(String id) {
        String remove_status = "";

        // Select All Query
        String selectQuery = "SELECT remove_status FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ?" ;
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                remove_status = cursor.getString(cursor.getColumnIndex(REMOVE_STATUS));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return remove_status;
    }

    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderData(String cusid,String assttype) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();
        String selectQuery = "SELECT DISTINCT c.*, t.AssetTypeName as 'AssetTypeName' FROM tb_Customer_Coolers c INNER JOIN tb_asset_type t ON t.AssetTypeID = c.clt_id WHERE c.cust_id = " + cusid + " AND c.clt_id In (" + assttype + ")  ";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setClmNameArabic(cursor.getString(cursor.getColumnIndex(CLM_ARABIC_NAME)));
                data.setAst_ID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setSerAssetID(cursor.getString(cursor.getColumnIndex("AssetTypeName")));
                data.setId(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setImg(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
              //  data.setTransid(cursor.getString(cursor.getColumnIndex(TRANSID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }

    public static ArrayList<AssetTrackingHeaderModel> getAllReturnHeaderDataNew(String cusid,String assttype) {

        ArrayList<AssetTrackingHeaderModel> model = new ArrayList<>();
//        String selectQuery = "SELECT DISTINCT c.*, t.AssetTypeName as 'AssetTypeName' FROM tb_Customer_Coolers c INNER JOIN tb_asset_type t ON t.AssetTypeID = c.clt_id WHERE c.cust_id = " + cusid + " AND c.clt_id In (" + assttype + ")  ";
        String selectQuery = "SELECT DISTINCT c.*, t.AssetTypeName as 'AssetTypeName', d.ast_id AS 'AssetDetailID' FROM tb_Customer_Coolers c " +
                "INNER JOIN tb_asset_type t ON t.AssetTypeID = c.clt_id " +
                "LEFT JOIN tb_Asset_Details d ON t.AssetTypeID = d.ast_id " + // Adjust the join condition as per your schema
                "WHERE c.cust_id = " + cusid + " AND c.clt_id IN (" + assttype + ")";

        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                AssetTrackingHeaderModel data = new AssetTrackingHeaderModel();
                data.setSerAssetName(cursor.getString(cursor.getColumnIndex(CLM_NAME)));
                data.setAst_ID(cursor.getString(cursor.getColumnIndex(CLM_ID)));
                data.setSerAssetCode(cursor.getString(cursor.getColumnIndex(CLM_CODE)));
                data.setSerAssetID(cursor.getString(cursor.getColumnIndex("AssetTypeName")));
                data.setId(cursor.getString(cursor.getColumnIndex(CLT_ID)));
                data.setImg(cursor.getString(cursor.getColumnIndex(CLT_PLANOGRAM)));
                //  data.setTransid(cursor.getString(cursor.getColumnIndex(TRANSID)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return model;
    }



    public static String getAssetmasterid(String cusid) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(ASSETMASTERID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    public static String getAssetType(String asstId) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CLM_ID + " = ? ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{asstId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(CLT_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }

    public static String getAssetmasteridForAsset(String cusid,String clmId) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ? and " + CLM_ID + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid,clmId});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(ASSETMASTERID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    public static String getAssetmasteridForService(String cusid,String clmCode) {

        String cse_id = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_COOLERS + " WHERE " + CUST_ID + " = ?  and " + CLM_CODE + " =?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{cusid,clmCode});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                cse_id = cursor.getString(cursor.getColumnIndex(ASSETMASTERID));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return cse_id;
    }
    @SuppressLint("Range")
    public static int GetTotalAssetsCount() {
        int count = 0;

        // Select All Query
        String selectQuery = "SELECT COUNT(*) AS count1 FROM " + TABLE_CUSTOMER_COOLERS;
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null && cursor.moveToFirst()) {
            count = cursor.getInt(cursor.getColumnIndex("count1"));
            cursor.close();
        }

        db.close();
        return count;
    }


}
