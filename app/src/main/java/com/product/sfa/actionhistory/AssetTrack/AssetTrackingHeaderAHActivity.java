package com.product.sfa.actionhistory.AssetTrack;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi.AssetAddingRequestKpiAdapter;
import com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi.AssetAddingRequestKpiModel;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.AssetTrackingHeaderAHTag;

public class AssetTrackingHeaderAHActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle, tvRange, tvRangeCount, tvNodata;
    RecyclerView rvAssetAdding;

    ProgressBar progressBar;

    String transaction_id,cus_ID,fromPage;

    private AssetAddingRequestKpiAdapter assetAddingRequestKpiAdapter;
    private ArrayList<AssetAddingRequestKpiModel> itemList = new ArrayList<>();


    String[] AccessPoint = {"P123556324", "P456725884"};
    String[] Location = {"M1235145", "S1456758866"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            setContentView(R.layout.activity_asset_adding_request_kpi);
            getIntentValue();
            cast();
            initValuesToViews();
            initItemsRecyclerView();
            getItemData();
            listners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValue() {
        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
            cus_ID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void cast() {
        ablView = findViewById(R.id.abl_asset_add_track);
        tvTitle = ablView.findViewById(R.id.tv_activity_title);
        rl_back = ablView.findViewById(R.id.rl_back);

        tvRange = findViewById(R.id.tv_In_Range);
        tvRangeCount = findViewById(R.id.tv_In_Range_count);
        progressBar = new ProgressBar(this);
        tvNodata = findViewById(R.id.tv_no_data);

    }

    private void initValuesToViews() {
        tvTitle.setText(R.string.asset_tracking);
//        ivMenu.setVisibility(View.VISIBLE);

    }

    private void initItemsRecyclerView() {
        rvAssetAdding = findViewById(R.id.rv_asset_adding);
        setCustomerLayoutManager();
        assetAddingRequestKpiAdapter = new AssetAddingRequestKpiAdapter(this, itemList);
        rvAssetAdding.setAdapter(assetAddingRequestKpiAdapter);
    }


    private void setCustomerLayoutManager() {
        rvAssetAdding.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AssetTrackingHeaderAHPHP)
                        .setKeys(Constants.AssetTrackingHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_ID, CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id)})
                        .setTag(AssetTrackingHeaderAHTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case AssetTrackingHeaderAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    itemList.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    assetAddingRequestKpiAdapter.notifyDataSetChanged();
                } else {

                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AssetTrackingHeaderAHJson, Constants.JSON_ARRAY_RESULT);

                    itemList.clear();

                    for (int i = 0; i < res.length; i++) {
                        AssetAddingRequestKpiModel model = new AssetAddingRequestKpiModel();
                        model.setAssetAddReqID(res[i][0]);
                        model.setAah_slno(res[i][1]);
                        model.setAah_Name(res[i][2]);
                        model.setAah_rsn_ID(res[i][3]);
                        model.setAah_Remarks(res[i][4]);
                        model.setAah_img(res[i][5]);
                        model.setUdp_ID(res[i][6]);
                        model.setCus_ID(res[i][7]);
                        model.setCus_Code(res[i][8]);
                        model.setCus_Name(res[i][9]);
                        model.setRot_ID(res[i][10]);
                        model.setRot_Code(res[i][11]);
                        model.setRot_Name(res[i][12]);
                        model.setAst_ID(res[i][13]);
                        model.setAst_Code(res[i][14]);
                        model.setAst_Name(res[i][15]);
                        model.setCreatedDate(res[i][16]);
                        model.setRsn_ID(res[i][17]);
                        model.setRsn_Name(res[i][18]);
                        model.setStatus(res[i][19]);


                        itemList.add(model);
                    }
                    assetAddingRequestKpiAdapter.notifyDataSetChanged();
                    tvRangeCount.setText(String.valueOf(itemList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
//        }catch (Exception e){}


    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
    private void listners() {
        rl_back.setOnClickListener(view -> {

            finish();

        });
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

}