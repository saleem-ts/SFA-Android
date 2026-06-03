package com.product.sfa.utils.sqlite.adapter.master;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;


public class RouteTableAdapter {

    private static final String TAG = "DBAdapters";

    //Table Name
    private static final String TABLE_REASON = "tb_Route";

    //Columns
    private static final String ID = "id";
    private static final String INV_SEQ = "InvSeq";
    private static final String ORD_SEQ = "OrdSeq";
    private static final String AR_SEQ = "ARSeq";
    private static final String ADV_SEQ = "AdvSeq";
    private static final String ALT_INV_SEQ = "AltInvSeq";
    private static final String ALT_INV_YEAR = "AltInvYear";
    private static final String VANTOVAN_SEQ = "VatToVanSeq";
    private static final String SERVICE_REQ_SEQ = "ServiceReqSeq";
    private static final String RET_SEQ = "RtnSeq";
    private static final String PRICE_CHANGE_SEQ = "PriceChangeSeq";
    private static final String OPN_BAD_RTN_SEQ = "OpnBadrtnSeq";
    private static final String ROT_TRANSFER_SEQ = "rot_transferSeq";
    private static final String RETURN_SEQ = "ReturnSeq";
    private static final String SURVEY_SEQ = "SurveySeq";



    //Create table query
    private static final String CREATE_REASON_TABLE = "CREATE TABLE " + TABLE_REASON
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + INV_SEQ + " INTEGER NOT NULL,"
            + ORD_SEQ + " INTEGER NOT NULL,"
            + AR_SEQ + " INTEGER NOT NULL,"
            + ADV_SEQ + " INTEGER NOT NULL,"
            + VANTOVAN_SEQ + " INTEGER NOT NULL,"
            + ALT_INV_SEQ + " INTEGER NOT NULL,"
            + ALT_INV_YEAR + " INTEGER NOT NULL,"
            + SERVICE_REQ_SEQ + " INTEGER NOT NULL,"
            + RET_SEQ + " INTEGER NOT NULL,"
            + PRICE_CHANGE_SEQ + " INTEGER NOT NULL,"
            + OPN_BAD_RTN_SEQ + " INTEGER NOT NULL,"
            + ROT_TRANSFER_SEQ + " INTEGER NOT NULL,"
            + RETURN_SEQ + " INTEGER NOT NULL,"
            + SURVEY_SEQ + " INTEGER NOT NULL"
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
        db.execSQL(CREATE_REASON_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REASON);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_REASON + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_REASON);
    }

    public static void deleteReasonData(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.delete(TABLE_REASON,null,null);
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "delete ar data exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void insertAllRoute(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {

            //db.delete(TABLE_REASON,null,null);
            for (String[] strings : response) {
                ContentValues values = new ContentValues();
                //SELECT PRINTF('%06d', 527);
                values.put(INV_SEQ, Integer.parseInt(strings[0]));
                values.put(ORD_SEQ, Integer.parseInt(strings[1]));
                values.put(AR_SEQ, Integer.parseInt(strings[2]));
                values.put(ADV_SEQ, Integer.parseInt(strings[3]));
                values.put(ALT_INV_SEQ, Integer.parseInt(strings[4]));
                values.put(ALT_INV_YEAR, Integer.parseInt(strings[5]));
                values.put(VANTOVAN_SEQ, Integer.parseInt(strings[6]));
                values.put(SERVICE_REQ_SEQ, Integer.parseInt(strings[7]));
                values.put(RET_SEQ, Integer.parseInt(strings[8]));
                values.put(PRICE_CHANGE_SEQ, Integer.parseInt(strings[9]));
                values.put(OPN_BAD_RTN_SEQ, Integer.parseInt(strings[10]));
                values.put(ROT_TRANSFER_SEQ, Integer.parseInt(strings[11]));
                values.put(RETURN_SEQ, Integer.parseInt(strings[12]));
                values.put(SURVEY_SEQ, Integer.parseInt(strings[13]));
                db.insert(TABLE_REASON, null, values);
            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllRoute exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static boolean dataexist() {
        boolean retdata = false;

        String sumQuery = "SELECT  InvSeq from  tb_Route";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                retdata = true;
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return retdata;


    }
    @SuppressLint("Range")
    public static boolean dataExists() {
        boolean exists = false;
        String count="0";
        String query = "SELECT COUNT(*) as count1 FROM tb_Route";
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(query, null);

        if (cursor != null) {
            if (cursor.moveToFirst()) {
                //exists = cursor.getInt(0) > 0;
                count = cursor.getString(cursor.getColumnIndex("count1"));
                if(count.equals("0"))
                {
                    exists = false;
                }
                else {
                    exists = true;
                }
            }
            cursor.close();
        }
        db.close();
        return exists;

    }


    @SuppressLint("Range")
    public static String GetAltInvYear() {
        String invseq = "0";

        String sumQuery = "select AltInvYear from  tb_Route";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                invseq = cursor.getString(cursor.getColumnIndex("AltInvYear"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return invseq;


    }

    public static String GetNextInvSequence() {
        String invseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select InvSeq+1 from  tb_Route)) as InvSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                invseq = cursor.getString(cursor.getColumnIndex("InvSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return invseq;


    }
    public static String GetNextAltInvSequence() {
        String invseq = "0";

        String sumQuery = "SELECT PRINTF('%05d',(select AltInvSeq+1 from  tb_Route)) as InvSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                invseq = cursor.getString(cursor.getColumnIndex("InvSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return invseq;


    }
    public static String GetNextArSequence() {
        String arseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select ArSeq+1 from  tb_Route)) as ArSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                arseq = cursor.getString(cursor.getColumnIndex("ArSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return arseq;


    }
    public static String GetNextSurveySequence() {
        String surveySeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select SurveySeq+1 from  tb_Route)) as SurveySeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                surveySeq = cursor.getString(cursor.getColumnIndex("SurveySeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return surveySeq;


    }

    public static String GetNextAdvSequence() {
        String advseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select AdvSeq+1 from  tb_Route)) as AdvSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                advseq = cursor.getString(cursor.getColumnIndex("AdvSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return advseq;


    }

    public static String GetNextOrdSequence() {
        String ordseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select OrdSeq+1 from  tb_Route)) as OrdSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ordseq = cursor.getString(cursor.getColumnIndex("OrdSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return ordseq;


    }
    public static String GetNextVanToVanSequence() {
        String vanToVanseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select VatToVanSeq+1 from  tb_Route)) as VatToVanSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                vanToVanseq = cursor.getString(cursor.getColumnIndex("VatToVanSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return vanToVanseq;


    }

    public static void UpdateInvSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  InvSeq=InvSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateInvSequence exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateInvSequence(SQLiteDatabase db){





            db.execSQL("UPDATE tb_Route SET  InvSeq=InvSeq+1");

        // db.close();
    }


    public static void UpdateAltInvSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  AltInvSeq=AltInvSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateAltInvSequence exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateAltInvSequence(SQLiteDatabase db){



            db.execSQL("UPDATE tb_Route SET  AltInvSeq=AltInvSeq+1");


        // db.close();
    }

    public static void UpdateArSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  ArSeq=ArSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateArSequence(SQLiteDatabase db){
            db.execSQL("UPDATE tb_Route SET  ArSeq=ArSeq+1");
            db.setTransactionSuccessful();
    }
    public static void UpdateSurveySequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  SurveySeq=SurveySeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateAdvSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  AdvSeq=AdvSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void UpdateOrdSequenceDb(SQLiteDatabase dbOuter){

        final SQLiteDatabase db = dbOuter;

            db.execSQL("UPDATE tb_Route SET  OrdSeq=OrdSeq+1");

    }
    public static void UpdateOrdSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  OrdSeq=OrdSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void UpdateOrdSequencewithlatestdata(int seq){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  OrdSeq="+seq+"");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateVatToVanSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  VatToVanSeq=VatToVanSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static void UpdateRtnSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  RtnSeq=RtnSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String GetNextRtnSequence() {
        String rtnSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select RtnSeq+1 from  tb_Route)) as rtnSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                rtnSeq = cursor.getString(cursor.getColumnIndex("rtnSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return rtnSeq;


    }

    public static String GetServiceReqSequence() {
        String ServiceReqSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select ServiceReqSeq+1 from  tb_Route)) as ServiceReqSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceReqSeq = cursor.getString(cursor.getColumnIndex("ServiceReqSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return ServiceReqSeq;


    }

    public static void UpdateServiceReqSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  ServiceReqSeq=ServiceReqSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String GetPriceChangeSequence() {
        String PriceSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select PriceChangeSeq+1 from  tb_Route)) as PriceChangeSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PriceSeq = cursor.getString(cursor.getColumnIndex("PriceChangeSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return PriceSeq;


    }

    public static void UpdatePriceChangeSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  PriceChangeSeq=PriceChangeSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }


    public static String GetOpnRetSequence() {
        String PriceSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select OpnBadrtnSeq+1 from  tb_Route)) as OpnBadrtnSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                PriceSeq = cursor.getString(cursor.getColumnIndex("OpnBadrtnSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return PriceSeq;


    }

    public static void UpdateOpnRetSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  OpnBadrtnSeq=OpnBadrtnSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void UpdateTransferSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  rot_transferSeq=rot_transferSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String GetNextTransferSequence() {
        String rot_transferSeq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select rot_transferSeq+1 from  tb_Route)) as rot_transferSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                rot_transferSeq = cursor.getString(cursor.getColumnIndex("rot_transferSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return rot_transferSeq;


    }


    public static void UpdateArSequencewithlatestdata(int seq){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  ARSeq="+seq+"");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void UpdateInvSequencewithlatestdata(int seq){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  InvSeq="+seq+"");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static String GetNextInvRetSequence() {
        String invseq = "0";

        String sumQuery = "SELECT PRINTF('%06d',(select ReturnSeq+1 from  tb_Route)) as ReturnSeq";


        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(sumQuery, null);

        if (cursor != null && cursor.getColumnCount() != 0) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                invseq = cursor.getString(cursor.getColumnIndex("ReturnSeq"));
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return invseq;


    }
    public static void UpdateRetInvSequence(){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  ReturnSeq=ReturnSeq+1");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateInvRetSequence exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }
    public static void UpdateRetInvSequence(SQLiteDatabase db){




            db.execSQL("UPDATE tb_Route SET  ReturnSeq=ReturnSeq+1");


        // db.close();
    }
    public static void UpdateRetInvSequencewithlatestdata(int seq){

        final SQLiteDatabase db = open();
        db.beginTransaction();

        try {
            db.execSQL("UPDATE tb_Route SET  ReturnSeq="+seq+"");
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "updateCollectionNumber exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static String[] getSingleRouteSequenceData() {
        final SQLiteDatabase db = open();
        Cursor cursor = null;
        String[] data = new String[]{"0", "0", "0", "0","0","0","0","0"}; // default values

        try {
            cursor = db.query(TABLE_REASON,
                    new String[]{INV_SEQ, ORD_SEQ, AR_SEQ, RETURN_SEQ,ADV_SEQ,ROT_TRANSFER_SEQ,SURVEY_SEQ,PRICE_CHANGE_SEQ},
                    null,
                    null,
                    null,
                    null,
                    null,
                    "1"); // Limit 1 row

            if (cursor != null && cursor.moveToFirst()) {
                data[0] = cursor.getString(cursor.getColumnIndexOrThrow(INV_SEQ));
                data[1] = cursor.getString(cursor.getColumnIndexOrThrow(ORD_SEQ));
                data[2] = cursor.getString(cursor.getColumnIndexOrThrow(AR_SEQ));
                data[3] = cursor.getString(cursor.getColumnIndexOrThrow(RETURN_SEQ));
                data[4] = cursor.getString(cursor.getColumnIndexOrThrow(ADV_SEQ));
                data[5] = cursor.getString(cursor.getColumnIndexOrThrow(ROT_TRANSFER_SEQ));
                data[6] = cursor.getString(cursor.getColumnIndexOrThrow(SURVEY_SEQ));
                data[7] = cursor.getString(cursor.getColumnIndexOrThrow(PRICE_CHANGE_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getSingleRouteSequenceData exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return data;
    }
    public static boolean isAllInvSeqAndReturnSeqGreaterThanZero() {
        SQLiteDatabase db = open();
        Cursor cursor = null;
        boolean allGreaterThanZero = true;

        try {
            // If any row has InvSeq = 0 or ReturnSeq = 0, we don't want to proceed
            String query = "SELECT 1 FROM " + TABLE_REASON +
                    " WHERE " + INV_SEQ + " = 0 OR " + RETURN_SEQ + " = 0 LIMIT 1";

            cursor = db.rawQuery(query, null);

            if (cursor != null && cursor.moveToFirst()) {
                allGreaterThanZero = false;  // Found a row with 0 — block the process
            }
        } catch (Exception e) {
            Loggable.d(TAG, "Check InvSeq and ReturnSeq > 0 failed: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return allGreaterThanZero;
    }

    public static String getZeroSequenceMessageIfAny() {
        SQLiteDatabase db = open();
        Cursor cursor = null;
        String message = "";

        try {
            String query = "SELECT " + INV_SEQ + ", " + RETURN_SEQ + " FROM " + TABLE_REASON + " LIMIT 1";
            cursor = db.rawQuery(query, null);

            if (cursor != null && cursor.moveToFirst()) {
                int invSeq = cursor.getInt(cursor.getColumnIndexOrThrow(INV_SEQ));
                int returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(RETURN_SEQ));

                boolean isInvZero = invSeq == 0;
                boolean isReturnZero = returnSeq == 0;

                if (isInvZero && isReturnZero) {
                    message = "At the start of the day, both the Invoice sequence and Return sequence are showing as zero. Would you like to proceed?";
                } else if (isInvZero) {
                    message = "At the start of the day, the Invoice sequence is showing as zero. Would you like to proceed?";
                } else if (isReturnZero) {
                    message = "At the start of the day, the Return sequence is showing as zero. Would you like to proceed?";
                }
            }
        } catch (Exception e) {
            Loggable.d(TAG, "Error checking zero InvSeq/ReturnSeq: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return message;
    }

    public static String getZeroSequenceMessageIfAnySend() {
        SQLiteDatabase db = open();
        Cursor cursor = null;
        String message = "";

        try {
            String query = "SELECT " + INV_SEQ + ", " + RETURN_SEQ + " FROM " + TABLE_REASON + " LIMIT 1";
            cursor = db.rawQuery(query, null);

            if (cursor != null && cursor.moveToFirst()) {
                int invSeq = cursor.getInt(cursor.getColumnIndexOrThrow(INV_SEQ));
                int returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(RETURN_SEQ));

                boolean isInvZero = invSeq == 0;
                boolean isReturnZero = returnSeq == 0;

                if (isInvZero && isReturnZero) {
                    message = "Invoice sequence and Return sequence are zero";
                } else if (isInvZero) {
                    message = "Invoice sequence is zero";
                } else if (isReturnZero) {
                    message = "Return sequence is zero";
                }
            }
        } catch (Exception e) {
            Loggable.d(TAG, "Error checking zero InvSeq/ReturnSeq: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return message;
    }
    public static int getInvSeq() {
        int invSeq = -1; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + INV_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                invSeq = cursor.getInt(cursor.getColumnIndexOrThrow(INV_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getInvSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return invSeq;
    }

    public static int getReturnSeq() {
        int returnSeq = -1; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + RETURN_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(RETURN_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getReturnSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return returnSeq;
    }

    public static void updateInvSeq(String newInvSeq) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(INV_SEQ, newInvSeq);

        try {
            db.update(TABLE_REASON, values, null, null); // no WHERE clause since only one row
        } catch (Exception e) {
            Loggable.d(TAG, "updateInvSeq exception: " + e.getMessage());
        } finally {
            db.close();
        }
    }

    public static void updateRetSeq(String newRetSeq) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(RETURN_SEQ, newRetSeq);

        try {
            db.update(TABLE_REASON, values, null, null); // no WHERE clause since only one row
        } catch (Exception e) {
            Loggable.d(TAG, "updateInvSeq exception: " + e.getMessage());
        } finally {
            db.close();
        }
    }
    public static boolean isRouteTableEmpty() {
        SQLiteDatabase db = open();
        Cursor cursor = null;
        boolean isEmpty = true;

        try {
            cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_REASON, null);
            if (cursor.moveToFirst()) {
                int count = cursor.getInt(0);
                isEmpty = (count == 0); // true if count is 0
            }
        } catch (Exception e) {
            Loggable.d(TAG, "isRouteTableEmpty exception: " + e.getMessage());
            isEmpty = true; // assume empty on failure
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return isEmpty;
    }

    public static int getInvSeq1() {
        int invSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + INV_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                invSeq = cursor.getInt(cursor.getColumnIndexOrThrow(INV_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getInvSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return invSeq;
    }

    public static int getReturnSeq1() {
        int returnSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + RETURN_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(RETURN_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getReturnSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return returnSeq;
    }

    public static int getArSeq1() {
        int returnSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + AR_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(AR_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getReturnSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return returnSeq;
    }

    public static int getAdvanceSeq1() {
        int returnSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + ADV_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(ADV_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getReturnSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return returnSeq;
    }
    public static int getOrderSeq1() {
        int returnSeq = 0; // Default value in case nothing is found
        SQLiteDatabase db = open();
        Cursor cursor = null;

        try {
            cursor = db.rawQuery("SELECT " + ORD_SEQ + " FROM " + TABLE_REASON + " LIMIT 1", null);
            if (cursor.moveToFirst()) {
                returnSeq = cursor.getInt(cursor.getColumnIndexOrThrow(ORD_SEQ));
            }
        } catch (Exception e) {
            Loggable.d(TAG, "getReturnSeq exception: " + e.getMessage());
        } finally {
            if (cursor != null) cursor.close();
            db.close();
        }

        return returnSeq;
    }









}
