package com.product.sfa.utils.sqlite.adapter.master;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.ServiceRequestMasterDataModel;
import com.tejpratapsingh.pdfcreator.utils.FileManager;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;

public class ServiceRequestMasterTableAdapter {

    private static final String TAG = "DBCustomerCoolerSurveyAdapters";
    //Table Name
    private static final String TABLE_ASSET_TYPE = "tb_service_request_master";

    //Columns
    private static final String ID = "id";
    private static final String ASSET_ID = "AssetID";
    private static final String ASSET_NAME = "AssetName";
    private static final String ASSET_CODE = "AssetCode";
    private static final String COMPLAINT = "Complaint";
    private static final String REMARKS = "Remarks";
    private static final String CUS_ID = "Cus_ID";
    private static final String IMAGES = "Images";
    private static final String ASSET_MAND_COLUMNS = "AssetMandColumns";
    private static final String STATUS = "Status";
    private static final String CREATED_DATE = "CreatedDate";
    private static final String RESPONDED_ON = "RespondedOn";
    private static final String REQUEST_CODE = "RequestCode";
    private static final String ASSET_TYPE = "AssetType";
    private static final String TROUBLE_SHOOTS = "TroubleShoots";
    private static final String ASSIGNED_ROTID = "AssignedRotID";
    private static final String ASSIGNED_ROTCODE = "AssignedRotCode";
    private static final String ASSIGNED_ROTNAME = "AssignedRotName";
    private static final String ASSIGNED_DATE = "AssignedDate";
    private static final String ASSET_TYPE_ID = "Asset_Type_Id";
    private static final String CREATED_DATE_TIME = "CreatedDateTime";
    private static final String COMPLAINT_ID = "Complaint_Id";
    private static final String SERVICE_REQ_ID = "Service_request_id";



    //Create table query
    private static final String CREATE_CUSTOMER_SURVEY_TABLE = "CREATE TABLE " + TABLE_ASSET_TYPE
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + ASSET_ID + " TEXT,"
            + ASSET_NAME + " TEXT,"
            + ASSET_CODE + " TEXT,"
            + COMPLAINT + " TEXT,"
            + REMARKS + " TEXT,"
            + CUS_ID + " TEXT,"
            + IMAGES + " TEXT,"
            + ASSET_MAND_COLUMNS + " TEXT,"
            + STATUS + " TEXT,"
            + CREATED_DATE + " TEXT,"
            + RESPONDED_ON + " TEXT,"
            + REQUEST_CODE + " TEXT,"
            + ASSET_TYPE + " TEXT,"
            + TROUBLE_SHOOTS + " TEXT,"
            + ASSIGNED_ROTID + " TEXT,"
            + ASSIGNED_ROTCODE + " TEXT,"
            + ASSIGNED_ROTNAME + " TEXT,"
            + ASSIGNED_DATE + " TEXT,"
            + ASSET_TYPE_ID + " TEXT,"
            + CREATED_DATE_TIME + " TEXT,"
            + COMPLAINT_ID + " TEXT,"
            + SERVICE_REQ_ID + " TEXT"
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
        Loggable.d(TAG, "SurveyTableAdapter onCreate: ");
        db.execSQL(CREATE_CUSTOMER_SURVEY_TABLE);
    }



    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from "+ TABLE_ASSET_TYPE);
    }
    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        Loggable.d(TAG, "CaptureImageCompetitorTableAdapter onUpgrade: ");
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ASSET_TYPE);
        onCreate(db);
    }

    private static void alterAndAddTableQuery(SQLiteDatabase db, String columnName, String columnType) {
        db.execSQL("ALTER TABLE " + TABLE_ASSET_TYPE + " ADD COLUMN " + columnName + " " + columnType + ";");
    }

    public static void insertData(String json) {

        int counter = 0;
        Gson gson = new Gson();
        JsonReader reader = new JsonReader(new StringReader(json));
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            reader.beginArray();
            db.delete(TABLE_ASSET_TYPE,null,null);
            while (reader.hasNext()) {
                JsonToken token = reader.peek();
                if (token == JsonToken.BEGIN_OBJECT) {
                    JsonObject object = gson.fromJson(reader, JsonObject.class);
                    ContentValues values = new ContentValues();

                    values.put(ASSET_ID, object.get("AssetID") == null || object.get("AssetID").isJsonNull() ? "" : object.get("AssetID").getAsString());
                    values.put(ASSET_NAME, object.get("AssetName") == null || object.get("AssetName").isJsonNull() ? "" : object.get("AssetName").getAsString());
                    values.put(ASSET_CODE, object.get("AssetCode") == null || object.get("AssetCode").isJsonNull() ? "" : object.get("AssetCode").getAsString());
                    values.put(COMPLAINT, object.get("Complaint") == null || object.get("Complaint").isJsonNull() ? "" : object.get("Complaint").getAsString());
                    values.put(REMARKS, object.get("Remarks") == null || object.get("Remarks").isJsonNull() ? "" : object.get("Remarks").getAsString());
                    values.put(CUS_ID, object.get("cus_ID") == null || object.get("cus_ID").isJsonNull() ? "" : object.get("cus_ID").getAsString());
                    values.put(IMAGES, object.get("Images") == null || object.get("Images").isJsonNull() ? "" : object.get("Images").getAsString());
                    values.put(ASSET_MAND_COLUMNS, object.get("AssetMandColumns") == null || object.get("AssetMandColumns").isJsonNull() ? "" : object.get("AssetMandColumns").getAsString());
                    values.put(STATUS, object.get("Status") == null || object.get("Status").isJsonNull() ? "" : object.get("Status").getAsString());
                    values.put(CREATED_DATE, object.get("CreatedDate") == null || object.get("CreatedDate").isJsonNull() ? "" : object.get("CreatedDate").getAsString());
                    values.put(RESPONDED_ON, object.get("RespondedOn") == null || object.get("RespondedOn").isJsonNull() ? "" : object.get("RespondedOn").getAsString());
                    values.put(REQUEST_CODE, object.get("RequestCode") == null || object.get("RequestCode").isJsonNull() ? "" : object.get("RequestCode").getAsString());
                    values.put(ASSET_TYPE, object.get("AssetType") == null || object.get("AssetType").isJsonNull() ? "" : object.get("AssetType").getAsString());
                    values.put(TROUBLE_SHOOTS, object.get("TroubleShoots") == null || object.get("TroubleShoots").isJsonNull() ? "" : object.get("TroubleShoots").getAsString());
                    values.put(ASSIGNED_ROTID, object.get("AssignedRotID") == null || object.get("AssignedRotID").isJsonNull() ? "" : object.get("AssignedRotID").getAsString());
                    values.put(ASSIGNED_ROTCODE, object.get("AssignedRotCode") == null || object.get("AssignedRotCode").isJsonNull() ? "" : object.get("AssignedRotCode").getAsString());
                    values.put(ASSIGNED_ROTNAME, object.get("AssignedRotName") == null || object.get("AssignedRotName").isJsonNull() ? "" : object.get("AssignedRotName").getAsString());
                    values.put(ASSIGNED_DATE, object.get("AssignedDate") == null || object.get("AssignedDate").isJsonNull() ? "" : object.get("AssignedDate").getAsString());
                    values.put(CREATED_DATE_TIME, object.get("CreatedTime") == null || object.get("CreatedTime").isJsonNull() ? "" : object.get("CreatedTime").getAsString());
                    values.put(ASSET_TYPE_ID, object.get("AssetTypeID") == null || object.get("AssetTypeID").isJsonNull() ? "" : object.get("AssetTypeID").getAsString());
                    values.put(COMPLAINT_ID, object.get("ComplaintID") == null || object.get("ComplaintID").isJsonNull() ? "" : object.get("ComplaintID").getAsString());
                    values.put(SERVICE_REQ_ID, object.get("RequestID") == null || object.get("RequestID").isJsonNull() ? "" : object.get("RequestID").getAsString());

                    db.insert(TABLE_ASSET_TYPE, null, values);


                } else {
                    reader.skipValue();
                }

                if (counter++ % 1000 == 0) {
                    db.setTransactionSuccessful();
                    db.endTransaction();
                    db.beginTransaction();
                }
            }
            reader.endArray();
            db.setTransactionSuccessful();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            db.endTransaction();
        }
        db.close();
    }

    public static void insertAllAssetType(String[][] response) {
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            db.delete(TABLE_ASSET_TYPE, null, null);
            //  db.execSQL("DELETE FROM "+ TABLE_CUSTOMER);
            for (String[] strings : response) {

                ContentValues values = new ContentValues();
                values.put(ASSET_ID, strings[0]);
                values.put(ASSET_NAME, strings[1]);
                values.put(ASSET_CODE, strings[2]);
                values.put(COMPLAINT, strings[3]);
                values.put(REMARKS, strings[4]);
                values.put(CUS_ID, strings[5]);
                values.put(IMAGES, strings[6]);
                values.put(ASSET_MAND_COLUMNS, strings[7]);
                values.put(STATUS, strings[8]);
                values.put(CREATED_DATE, strings[9]);
                values.put(RESPONDED_ON, strings[10]);
                values.put(REQUEST_CODE, strings[11]);
                values.put(ASSET_TYPE, strings[12]);
                values.put(TROUBLE_SHOOTS, strings[13]);
                values.put(ASSIGNED_ROTID, strings[14]);
                values.put(ASSIGNED_ROTCODE, strings[15]);
                values.put(ASSIGNED_ROTNAME, strings[16]);
                values.put(ASSIGNED_DATE, strings[17]);
                db.insert(TABLE_ASSET_TYPE, null, values);

            }
            db.setTransactionSuccessful();
        } catch (Exception e) {
            Loggable.d(TAG, "insertAllCaptureImage exception : " + e.getMessage());
        } finally {
            db.endTransaction();
        }
        db.close();
    }



    public static ArrayList<ServiceRequestMasterDataModel> getAllAreaType() {

        ArrayList<ServiceRequestMasterDataModel> model = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT DISTINCT * FROM " + TABLE_ASSET_TYPE;

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, null);

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                ServiceRequestMasterDataModel data = new ServiceRequestMasterDataModel();
                data.setAsset_id(cursor.getString(cursor.getColumnIndex(ASSET_ID)));
                data.setAsset_name(cursor.getString(cursor.getColumnIndex(ASSET_NAME)));
                data.setAsset_code(cursor.getString(cursor.getColumnIndex(ASSET_CODE)));
                model.add(data);
                cursor.moveToNext();
            }
            cursor.close();
        }
        db.close();
        return model;
    }

    public static ArrayList<CaptureImageAssetTrackingArrayList> getImgData(String id) {

        ArrayList<CaptureImageAssetTrackingArrayList> imageCaptureList = new ArrayList<>();
        // Select All Query
        String selectQuery = "SELECT * FROM " + TABLE_ASSET_TYPE + " WHERE " + REQUEST_CODE + " = ?";

        // Open database for Read / Write
        final SQLiteDatabase db = open();
        Cursor cursor = db.rawQuery(selectQuery, new String[]{id});

        if (cursor != null) {
            cursor.moveToFirst();
            while (!cursor.isAfterLast()) {
                CaptureImageAssetTrackingArrayList data = new CaptureImageAssetTrackingArrayList();
                data.setImageUrl(cursor.getString(cursor.getColumnIndex(IMAGES)));
                imageCaptureList.add(data);

                cursor.moveToNext();
            }
            cursor.close();
        }

        db.close();
        return imageCaptureList;
    }
}
