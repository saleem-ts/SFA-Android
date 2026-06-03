package com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AssetRemoveRequestPHP;
import static com.product.sfa.utils.volley.Constants.AssetRemoveRequestTag;


public class AssetRemovalRequestActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {


    View ablView;
    RelativeLayout rl_back;
    TextView tvTitle, tvRange, tvRangeCount, tvNodata;
    RecyclerView rvAssetAdding;

    ProgressBar progressBar;

    private AssetRemovalRequestAdapter assetRemovalRequestAdapter;
    private ArrayList<AssetRemovalRequestModel> removalList = new ArrayList<>();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_asset_removal_request);
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        getItemData();
        listners();
    }
        private void listners() {
            rl_back.setOnClickListener(view -> {

                finish();

            });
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
        tvTitle.setText(getResources().getString(R.string.asset_removal_requests));
//        ivMenu.setVisibility(View.VISIBLE);

    }

    private void initItemsRecyclerView() {
        rvAssetAdding = findViewById(R.id.rv_asset_adding);
        setCustomerLayoutManager();
        assetRemovalRequestAdapter = new AssetRemovalRequestAdapter(this, removalList);
        rvAssetAdding.setAdapter(assetRemovalRequestAdapter);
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

//        for (int i = 0; i < AccessPoint.length; i++) {
//            AssetTrackingHeaderKpiModel model = new AssetTrackingHeaderKpiModel();
//
//            model.setAssetheader(AccessPoint[i]);
//            model.setAssetdesc(Location[i]);
//
//            assetList.add(model); //saving data into arraylist
//
//        }
//        assetTrackingHeaderKpiAdapter.notifyDataSetChanged(); //notify to the adapater

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + AssetRemoveRequestPHP)
                    .setKeys(Constants.AssetRemoveRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId()})
                    .setTag(AssetRemoveRequestTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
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
            case AssetRemoveRequestTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    removalList.clear();
                    tvRangeCount.setVisibility(View.VISIBLE);
                    assetRemovalRequestAdapter.notifyDataSetChanged();
                } else {

                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AssetRemoveRequestJson, Constants.JSON_ARRAY_RESULT);

                    removalList.clear();

                    for (int i = 0; i < res.length; i++) {
                        AssetRemovalRequestModel model = new AssetRemovalRequestModel();
                        model.setAssetRemoveReqID(res[i][0]);
                        model.setArq_asc_ID(res[i][1]);
                        model.setArq_Remarks(res[i][2]);
                        model.setArq_img(res[i][3]);
                        model.setAtm_Code(res[i][4]);
                        model.setAtm_Name(res[i][5]);
                        model.setCus_ID(res[i][6]);
                        model.setCus_Code(res[i][7]);
                        model.setCus_Name(res[i][8]);
                        model.setRot_ID(res[i][9]);
                        model.setRot_Code(res[i][10]);
                        model.setRot_Name(res[i][11]);
                        model.setAst_ID(res[i][12]);
                        model.setAst_Code(res[i][13]);
                        model.setAst_Name(res[i][14]);
                        model.setCreatedDate(res[i][15]);
                        model.setRsn_ID(res[i][16]);
                        model.setRsn_Name(res[i][17]);
                        model.setRsn_Type(res[i][18]);
                        model.setStatus(res[i][19]);



                        removalList.add(model);
                    }
                    assetRemovalRequestAdapter.notifyDataSetChanged();
                    tvRangeCount.setText(String.valueOf(removalList.size()));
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
}