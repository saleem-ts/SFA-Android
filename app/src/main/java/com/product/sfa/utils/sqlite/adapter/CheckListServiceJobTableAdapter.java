package com.product.sfa.utils.sqlite.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.DatabaseHelper;

import java.util.ArrayList;

public class CheckListServiceJobTableAdapter {
    private static final String TAG = "DBLoadHeaderAdapters";

    // Table Name
    private static final String TABLE_CHECKLIST_SERVICEJOB = "tb_checklist_servicejob";

    // Columns
    private static final String ID = "id";
    private static final String JOBID = "jid";
    private static final String CHECKLISTID = "listid";
    private static final String CHECKLISTNAME = "checklistname";
    private static final String CHECKLISTNAMEAR = "checklistnamear";
    private static final String STATUS = "status";



    // Create table query
    private static final String CREATE_LOAD_HEADER_TABLE = "CREATE TABLE " + TABLE_CHECKLIST_SERVICEJOB
            + "("
            + ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + JOBID + " TEXT,"
            + CHECKLISTID + " TEXT,"
            + CHECKLISTNAME + " TEXT,"
            + CHECKLISTNAMEAR + " TEXT,"
            + STATUS + " TEXT"
            + ")";

    private static DatabaseHelper dbHelper = null;

    public static void init(Context context) {
        if (dbHelper == null) {
            dbHelper = DatabaseHelper.getInstance(context);
        }
    }

    private static synchronized SQLiteDatabase open() throws SQLException {
        if (dbHelper == null) {
            throw new IllegalStateException("DatabaseHelper is not initialized. Call init(context) first.");
        }
        return dbHelper.getWritableDatabase();
    }

    public static void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_LOAD_HEADER_TABLE);
    }

    public static void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CHECKLIST_SERVICEJOB);
        onCreate(db);
    }

    public static void deleteTableData(SQLiteDatabase db) {
        db.execSQL("delete from " + TABLE_CHECKLIST_SERVICEJOB);
    }

    public static int insertAllDetailsData(ArrayList<ServiceRequestDetailDataModel> model) {
        int insertNo = 0;
        final SQLiteDatabase db = open();
        db.beginTransaction();
        try {
            // Simple check for duplicate item_id
            db.execSQL("delete from "+ TABLE_CHECKLIST_SERVICEJOB);

            for (int i = 0; i < model.size(); i++) {

                ContentValues values = new ContentValues();
                values.put(JOBID, model.get(i).getJobId());
                values.put(CHECKLISTID, model.get(i).getChecklistid());
                values.put(CHECKLISTNAME, model.get(i).getCheckListName());
                values.put(CHECKLISTNAMEAR, model.get(i).getCheckListNameAr());
                values.put(STATUS,model.get(i).getChecked());
                insertNo = (int) db.insert(TABLE_CHECKLIST_SERVICEJOB, null, values);
            }
            db.setTransactionSuccessful();


        } catch (Exception e) {
            Log.e("DBLoadHeaderAdapters", "insertAllLoadDetailsItems exception: " + e.getMessage());
        } finally {
            db.endTransaction();
            db.close();
        }
        return insertNo;
    }
    public static void update_status(String jobid, String checklistid, String checked) {
        SQLiteDatabase db = open();
        ContentValues values = new ContentValues();
        values.put(STATUS, checked);
        //    values.put(LI_QTY, SysQty);
        //    values.put(BATCH_QTY, SysQty);

        db.update(TABLE_CHECKLIST_SERVICEJOB, values, JOBID + " = ? and " + CHECKLISTID  + " = ? " , new String[]{jobid,checklistid});

        db.close();
    }
    public static String getStatusByChecklistId(String jobId, String checklistId) {
        SQLiteDatabase db = open();
        String status = "N"; // default
        try (android.database.Cursor cursor = db.rawQuery(
                "SELECT " + STATUS + " FROM " + TABLE_CHECKLIST_SERVICEJOB + " WHERE " + JOBID + " = ? AND " + CHECKLISTID + " = ? LIMIT 1",
                new String[]{jobId, checklistId})) {
            if (cursor.moveToFirst()) {
                status = cursor.getString(0);
            }
        }
        db.close();
        return status;
    }
}
