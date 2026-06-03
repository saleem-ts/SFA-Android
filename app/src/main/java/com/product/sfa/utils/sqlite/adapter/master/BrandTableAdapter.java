package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorBrandTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;

import java.util.ArrayList;

public class BrandTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_BRAND = "tb_Brand";

    //Columns
    private static final String ID = "id";
    private static final String BRAND_ID = "brand_id";
    private static final String BRAND_NAME = "brand_name";
    private static final String BRAND_CODE = "brand_code";
    private static final String BRAND_NAME_ARABIC = "brd_NameArabic";
    private static final String BRAND_IMG = "brand_img";



    //Create table query
    private static final String CREATE_BRAND_TABLE = "CREATE TABLE " + TABLE_BRAND
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + BRAND_ID + " TEXT,"
            + BRAND_NAME + " TEXT,"
            + BRAND_CODE + " TEXT,"
            + BRAND_NAME_ARABIC + " TEXT,"
            + BRAND_IMG + " TEXT"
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
        db.execSQL(CREATE_BRAND_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_BRAND);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_BRAND + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_BRAND);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_BRAND,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllBrand(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_BRAND,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                values.put(BRAND_ID, strings[0]);
                values.put(BRAND_NAME, strings[1]);
                values.put(BRAND_CODE, strings[2]);
                values.put(BRAND_NAME_ARABIC, strings[3]);
                values.put(BRAND_IMG, strings[4]);
                db.insert(TABLE_BRAND, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllReason exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static ArrayList<SpinnerDataModel> getAllBrand() {

        ArrayList<SpinnerDataModel> List = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BRAND;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setName(cursor.getString(cursor.getColumnIndex(BRAND_CODE)));
                List.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return List;
    }


    public static  String getSingleReasonName(String id) {

        String reason = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BRAND + " WHERE " + BRAND_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery,  new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                reason = cursor.getString(cursor.getColumnIndex(BRAND_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return reason;
    }

    public static String getSingleBrandName(String brdID) {

        String brd = "";
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BRAND + " WHERE " + BRAND_ID + " = ?" ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brd = cursor.getString(cursor.getColumnIndex(BRAND_NAME));
                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brd;
    }
    public static String getBrandNameFromID(String brandID){
        String brandName = "";
        // Select All Query
        String selectQuery = "SELECT "+BRAND_NAME+" FROM " + TABLE_BRAND + " WHERE " + BRAND_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandName = (cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandName;

    }


    public static String getBrandNameArabicFromID(String brandID){
        String brandNameArabic = "";
        // Select All Query
        String selectQuery = "SELECT "+BRAND_NAME_ARABIC+" FROM " + TABLE_BRAND + " WHERE " + BRAND_ID + " = ? ";


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandID});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandNameArabic = (cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandNameArabic;

    }
    public static ArrayList<BrandDataModel> getAllBrandsWithCompitetor() {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_BRAND;
//        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a inner join tb_competitorBrand b on  b.com_brd_ID = a.brand_id ";
        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setBrd_img(cursor.getString(cursor.getColumnIndex(BRAND_IMG)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }

    public static ArrayList<BrandDataModel> getAllBrandsWithCompitetor1() {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_BRAND;
        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a inner join tb_competitorBrand b on  b.com_brd_ID = a.brand_id ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setBrd_img(cursor.getString(cursor.getColumnIndex(BRAND_IMG)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }

    public static String getBrandIDFromName(String brandName){
        String brandID = "";
        // Select All Query
        String selectQuery = "SELECT "+BRAND_ID+" FROM " + TABLE_BRAND + " WHERE " + BRAND_NAME + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandID = (cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandID;
    }

    public static String getBrandIDFromNameArabic(String brandName){
        String brandID = "";
        // Select All Query
        String selectQuery = "SELECT "+BRAND_ID+" FROM " + TABLE_BRAND + " WHERE " + BRAND_NAME_ARABIC + " = ? ";
        ;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{brandName});
        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                brandID = (cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return brandID;
    }




    public static ArrayList<BrandDataModel> getAllBrands() {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_BRAND;
        //  String selectQuery = "SELECT DISTINCT a.id,a.brd_ID,a.brd_Name,a.brand_img from tb_Brand a inner join tb_competitorBrand b on  b.com_brd_ID = a.brd_ID ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }

    public static ArrayList<BrandDataModel> getAllBrandsWithAhOutOfStock(String brdId) {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
//        String selectQuery = "SELECT * FROM " + TABLE_BRAND;
//        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a inner join tb_competitorBrand b on  b.com_brd_ID = a.brand_id ";
        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a  where a.brand_id="+brdId+" ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setBrd_img(cursor.getString(cursor.getColumnIndex(BRAND_IMG)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }
    public static ArrayList<BrandDataModel> getAllBrandsForLoadrequest() {

        ArrayList<BrandDataModel> brandDataModels = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT a.id,a.brand_id,a.brand_name,a.brd_NameArabic,a.brand_img from tb_Brand a ";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                BrandDataModel data = new BrandDataModel();
                data.setId(cursor.getInt(cursor.getColumnIndex(ID)));
                data.setBrd_id(cursor.getString(cursor.getColumnIndex(BRAND_ID)));
                data.setBrd_name(cursor.getString(cursor.getColumnIndex(BRAND_NAME)));
                data.setBrd_name_arabic(cursor.getString(cursor.getColumnIndex(BRAND_NAME_ARABIC)));
                data.setBrd_img(cursor.getString(cursor.getColumnIndex(BRAND_IMG)));
                brandDataModels.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return brandDataModels;
    }

}
