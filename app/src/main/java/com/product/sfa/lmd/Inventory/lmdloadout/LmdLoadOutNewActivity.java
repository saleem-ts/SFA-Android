package com.product.sfa.lmd.Inventory.lmdloadout;

import static com.product.sfa.utils.volley.Constants.SelGetLoadOutCountPHP;
import static com.product.sfa.utils.volley.Constants.SelGetLoadOutCountTag;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.DamageHomeActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.badReturnNew.DamageHomeNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.good.GoodReturnHomeActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.goodreturnnew.GoodReturnHomeNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.NotDeliveredHomeActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.NotDeliveredHomeNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.NotProcessedHomeActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.notprocessed.NotProcessedHomeNewActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.PartiallyDeliveredHomeActivity;
import com.product.sfa.lmd.Inventory.lmdloadout.partiallydelivered.newpartiallydelivered.PartiallyDeliveredNewHomeActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

public class LmdLoadOutNewActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    LinearLayout cvPartiallyDelivered, cvNotDelivered, cvNotProcessed, cvRework, cvDamage, cvWrongEntry, cvCollection;
    TextView tvPartialDeliveredCount, tvFullyDeliveredCount, tvNotDeliveredCount, tvNotProcessedCount, tvReworkCount, tvDamageCount, tvWrongEntryCount, tvCollectionCount, tvActivityTitle;
    TextView tvNotProcess,tvFullyDelivered,tvNotDelivered,tvPartialDelivered,tvGdRetun,tvBadReturn;
    RelativeLayout rlTitle,rlBack;
    View albView;
    private String intentFlag, empID, loadOutType, driverID;
    public ProgressBar progressBar;
    private String collectionCount, damageCount, reworkCount, wrongDeliveryCount, notDeliveredCount;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_lmd_load_out_new);
            cast();
            getIntentValues();
            listeners();
            initValuesToViews();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        empID = savedInstanceState.getString("empID");
        loadOutType = savedInstanceState.getString("loadOutType");
        driverID = savedInstanceState.getString("driverID");

    }
    public void onBackPressed() {
        finish();
    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("empID", empID);
        outState.putString("loadOutType", loadOutType);
        outState.putString("driverID", driverID);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("intentFlag")) {
            intentFlag = getIntent().getStringExtra("intentFlag");
            empID = getIntent().getStringExtra("empID");
            loadOutType = getIntent().getStringExtra("loadOutType");
            if (loadOutType.equals("V")) {
                driverID = getIntent().getStringExtra("driverID");
            } else {
                driverID = "";
            }


        } else {
            throw new RuntimeException("No intentFlag has been send via intent");
        }
    }


    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlTitle = albView.findViewById(R.id.rl_title);
            rlBack = albView.findViewById(R.id.rl_back);
            cvPartiallyDelivered = findViewById(R.id.cv_not_delivered_loadout);
            //  cvFullyDelivered = findViewById(R.id.cv_fully_delivered_loadout);
            cvNotDelivered = findViewById(R.id.cv_van_stock_inventory_good_return);
            cvNotProcessed = findViewById(R.id.cv_not_processed_loadout);
            cvRework = findViewById(R.id.cv_damage_loadout);
            cvDamage = findViewById(R.id.cv_badreturn_loadout);
            tvFullyDeliveredCount = findViewById(R.id.tv_fully_delivered_count);
            tvNotProcessedCount = findViewById(R.id.tv_not_processed_count);
            tvPartialDeliveredCount = findViewById(R.id.tv_not_delivered_count);
            tvNotDeliveredCount = findViewById(R.id.tv_return_count);
            tvReworkCount = findViewById(R.id.tv_goodreturn_count);
            tvDamageCount = findViewById(R.id.tv_badreturn_count);
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            cvNotProcessed.setOnClickListener(view -> {
                Intent intent = new Intent(LmdLoadOutNewActivity.this, NotProcessedHomeNewActivity.class);
                intent.putExtra("driverID", driverID);
                intent.putExtra("loadOutType", loadOutType);
                intent.putExtra("intentFlag", intentFlag);
                intent.putExtra("empID", empID);
                startActivity(intent);

            });
//// A       cvFullyDelivered.setOnClickListener(view -> {
////            Intent intent = new Intent(LoadOutActivity.this, FullyDeliveredHomeActivity.class);
////            startActivity(intent);
////
////        });
            cvPartiallyDelivered.setOnClickListener(view -> {
//                Intent intent = new Intent(LmdLoadOutNewActivity.this, PartiallyDeliveredHomeActivity.class);
                Intent intent = new Intent(LmdLoadOutNewActivity.this, PartiallyDeliveredNewHomeActivity.class);
                intent.putExtra("driverID", driverID);
                intent.putExtra("loadOutType", loadOutType);
                intent.putExtra("intentFlag", intentFlag);
                intent.putExtra("empId", empID);
                startActivity(intent);

            });
            cvNotDelivered.setOnClickListener(view -> {
                Intent intent = new Intent(LmdLoadOutNewActivity.this, NotDeliveredHomeNewActivity.class);
                intent.putExtra("driverID", driverID);
                intent.putExtra("loadOutType", loadOutType);
                intent.putExtra("intentFlag", intentFlag);
                intent.putExtra("empID", empID);
                startActivity(intent);

            });
            cvRework.setOnClickListener(view -> {
                Intent intent = new Intent(LmdLoadOutNewActivity.this, GoodReturnHomeNewActivity.class);
                intent.putExtra("driverID", driverID);
                intent.putExtra("loadOutType", loadOutType);
                intent.putExtra("intentFlag", intentFlag);
                intent.putExtra("empId", empID);
                startActivity(intent);

            });
            cvDamage.setOnClickListener(view -> {
                Intent intent = new Intent(LmdLoadOutNewActivity.this, DamageHomeNewActivity.class);
                intent.putExtra("driverID", driverID);
                intent.putExtra("loadOutType", loadOutType);
                intent.putExtra("intentFlag", intentFlag);
                startActivity(intent);

            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.load_out));
    }




    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW +SelGetLoadOutCountPHP)
                        .setTag(SelGetLoadOutCountTag)
                        .setListener(this)
                        .setKeys(Constants.SelGetLoadOutCountRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
            switch (String.valueOf(tag)) {
                case SelGetLoadOutCountTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelGetLoadOutCountJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            tvNotDeliveredCount.setText(res[0][0]);
                            tvNotProcessedCount.setText(res[0][1]);
                            tvPartialDeliveredCount.setText(res[0][2]);
                            tvReworkCount.setText(res[0][4]);
                            tvDamageCount.setText(res[0][5]);

                        }
                    }

                }
                break;
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}