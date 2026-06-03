package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class SuggestedLoadReqTableAdapter {
    private static final String TAG = "DBCompetitorAdapters";
    //Table Name
    private static final String TABLE_CUSTOMER_ITEMS = "tb_SuggestedLoadReq";

    //Columns
    private static final String ID = "id";
    private static final String PRD_ID = "prd_id";
    private static final String H_QTY = "h_qty";
    private static final String L_QTY = "l_qty";
    private static final String H_UOM = "h_uom";
    private static final String L_UOM = "l_uom";
    private static final String TOT_PIECE = "tot_piece";
    private static final String CREATED_DATE = "created_date";
    private static final String CREATED_BY = "created_by";
    private static final String MODIFIED_DATE = "modified_date";
    private static final String MODIFIED_BY = "modified_by";

    //Create table query
    private static final String CREATE_CUSTOMER_ITEM_TABLE = "CREATE TABLE " + TABLE_CUSTOMER_ITEMS
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + PRD_ID + " TEXT,"
            + H_QTY + " TEXT,"
            + L_QTY + " TEXT,"
            + H_UOM + " TEXT,"
            + L_UOM + " TEXT,"
            + TOT_PIECE + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + CREATED_BY + " TEXT,"
            + MODIFIED_DATE + " TEXT,"
            + MODIFIED_BY + " TEXT"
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

        db.execSQL(CREATE_CUSTOMER_ITEM_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CUSTOMER_ITEMS);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_CUSTOMER_ITEMS + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CUSTOMER_ITEMS);
    }

    public static void deleteCustomerItemsData() {

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_CUSTOMER_ITEMS, null, null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllSuggestLoadReqItems(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                int prdId = IsItemExits(strings[2], db);   //strings[7]
                if (prdId == 0) {
                    values.put(PRD_ID, strings[2]);
                    //values.put(CUS_ID, strings[7]);
                    values.put(TOT_PIECE, strings[1]);

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(getUomForSinglePrd(strings[2]));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(strings[1]));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[0];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[0];


                    values.put(H_QTY,String.valueOf(higheruomqty));
                    values.put(L_QTY, String.valueOf(hloweruomqty));
                    values.put(H_UOM, HigherUOMname);
                    values.put(L_UOM, LowerUOMname);

                    values.put(CREATED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(CREATED_BY, LoginSharedPref.getUsrId());
                } else {
                    values.put(TOT_PIECE, strings[1]);

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(getUomForSinglePrd(strings[2]));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(strings[1]));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[0];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[0];


                    values.put(H_QTY,String.valueOf(higheruomqty));
                    values.put(L_QTY, String.valueOf(hloweruomqty));
                    values.put(H_UOM, HigherUOMname);
                    values.put(L_UOM, LowerUOMname);

                    values.put(MODIFIED_DATE, DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                    values.put(MODIFIED_BY, LoginSharedPref.getUsrId());
                }


                if (prdId == 0) {
                    db.insert(TABLE_CUSTOMER_ITEMS, null, values);
                } else {
                    db.update(TABLE_CUSTOMER_ITEMS, values, PRD_ID + " = ?"
                            , new String[]{strings[0]});
                }

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCustomerItem exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String getHUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_QTY));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getLUomQty(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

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

    public static String getHUom(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(H_UOM));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }
    public static String getLUom(String itmID) {
        String qty = "0";
        // Select All Query
        //String selectQuery = "SELECT * FROM " + TABLE_RETURN_ITEMS +  " WHERE " + DLN_ID + " = ?" +" AND " + DLD_ITM_ID + " = ?";
        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS +  " WHERE " + PRD_ID + " = ?";
        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{itmID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                qty = cursor.getString(cursor.getColumnIndex(L_UOM));

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return qty;
    }



    public static int IsItemExits(String prdID, SQLiteDatabase db) {

        int isExits = 0;


        String selectQuery = "SELECT * FROM " + TABLE_CUSTOMER_ITEMS + " WHERE " + PRD_ID + " = ?";

        Cursor cursor = db.rawQuery(selectQuery, new String[]{prdID});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {

                isExits = Integer.parseInt(cursor.getString(cursor.getColumnIndex(PRD_ID)));

                cursor.moveToNext();
            }
            cursor.close();
        }
        return isExits;
    }


    private static String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private static String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }
    public static ArrayList<SpinnerDataModelUOM> getUomForSinglePrd(String prd) {

        ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT A.pru_uom_id,B.uom_name,A.pru_IsDefault,A.pru_price,A.pru_upc from tb_Route_Items_Sel_UOM A inner join " +
                "tb_ItemUOM B ON  B.uom_id = A.pru_uom_id where A.rop_prd_id = ? order by CAST(A.pru_upc AS INT) desc" ;


        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{prd});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                SpinnerDataModelUOM data = new SpinnerDataModelUOM();
                data.setUomID(cursor.getString(cursor.getColumnIndex("pru_uom_id")));
                String name = cursor.getString(cursor.getColumnIndex("uom_name")) + "(" + cursor.getString(cursor.getColumnIndex("pru_upc")) + ")";
                data.setUomName(name);
                data.setIsDefault(cursor.getString(cursor.getColumnIndex("pru_IsDefault")));
                data.setPrice(cursor.getString(cursor.getColumnIndex("pru_price")));
                data.setUpc(cursor.getString(cursor.getColumnIndex("pru_upc")));

                list.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        // db.close();

//        Collections.sort(list, new Comparator<SpinnerDataModelUOM>() {
//            @Override
//            public int compare(SpinnerDataModelUOM lhs, SpinnerDataModelUOM rhs) {
//                return  Integer.parseInt(rhs.getUpc()) - Integer.parseInt(lhs.getUpc());
//            }
//        });

        return list;
    }

}

