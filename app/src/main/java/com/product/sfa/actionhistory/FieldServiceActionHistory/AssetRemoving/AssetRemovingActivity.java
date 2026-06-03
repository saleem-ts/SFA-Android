package com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetAssetAddRequestAHKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetAddRequestAHPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetAddRequestAHTag;
import static com.product.sfa.utils.volley.Constants.GetAssetRemoveRequestAHKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetRemoveRequestAHPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetRemoveRequestAHTag;

public class AssetRemovingActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View intentView;
    TextView tvAddRequest,tvRequestCount,tvNoData,tvTitle;
    RecyclerView rvRequestList;
    RelativeLayout rlBack;
    ProgressBar progressBar;
    String fromPage,custID;
    String[] assetHeader={"A029004","A029004"};
    String[] item={"As1001-Samsung 20 ltr 2 door Cooler ","As1001-Samsung 20 ltr 2 door Cooler "};
    String[] reference={"A029004-JW Marriot Marquis Hotel","A029004-JW Marriot Marquis Hotel"};
    private ArrayList<AssetRemovingDataModel> credList = new ArrayList<AssetRemovingDataModel>() ;
    private AssetRemovingAdapter assetRemovingAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_asset_removal_page);
            getIntentValue();
            cast();
            initItemRecyclerView();
            getItemData();
            Listener();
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
            custID = getIntent().getStringExtra("customer_id");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void Listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        tvTitle.setText(R.string.Asset_Removing);
    }

    private void initItemRecyclerView() {
        rvRequestList=findViewById(R.id.rv_request_list);
        setCustomerLayoutManager();
        assetRemovingAdapter = new AssetRemovingAdapter( this, credList);
        rvRequestList.setAdapter(assetRemovingAdapter);
    }

    private void setCustomerLayoutManager() {
        rvRequestList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void getItemData() {
        try{
            String customerId;
            if(fromPage.equals("ahHome"))
            {
                customerId="";
            }
            else
            {
                customerId=custID;
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetAssetRemoveRequestAHPHP)
                        .setTag(GetAssetRemoveRequestAHTag)
                        .setListener(this)
                        .setKeys(GetAssetRemoveRequestAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }
            else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
    //        for(int i=0;i< assetHeader.length;i++)
    //        {
    //            AssetRemovingDataModel model = new AssetRemovingDataModel();
    //            model.setAssetHeader(assetHeader[i]);
    //            model.setItem(item[i]);
    //            model.setReference(reference[i]);
    //            credList.add(model); //saving data into arraylist
    //        }
    //        assetRemovingAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        intentView=findViewById(R.id.abl_inv_loc);
        tvTitle =intentView.findViewById(R.id.tv_activity_title);
        rlBack=intentView.findViewById(R.id.rl_back);
        tvAddRequest=findViewById(R.id.tv_Request_adding);
        tvRequestCount=findViewById(R.id.tv_request_count);
        tvNoData=findViewById(R.id.tv_nodata_req_list);
        rvRequestList=findViewById(R.id.rv_request_list);
        progressBar=new ProgressBar(this);
        languageManager = new LanguageManager(this);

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
            case GetAssetRemoveRequestAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    assetRemovingAdapter.notifyDataSetChanged();

                } else {

                    tvNoData.setVisibility(View.GONE);
                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetRemoveRequestAHJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        AssetRemovingDataModel model = new AssetRemovingDataModel();
                        model.setAssetRemoveReqID(res[i][0]);
                        model.setArq_asc_ID(res[i][1]);
                        model.setArq_Remarks(res[i][2]);
                        model.setArq_img(res[i][3]);
                        model.setAtm_Code(res[i][4]);
                        if (languageManager.getLang().equals("en")) {
                            model.setAtm_Name(res[i][5]);
                            model.setCus_Name(res[i][8]);
                            model.setRot_Name(res[i][11]);
                            model.setAst_Name(res[i][14]);
                            model.setRsn_Name(res[i][17]);


                        }else {
                            model.setAtm_Name(res[i][20]);
                            model.setCus_Name(res[i][21]);
                            model.setRot_Name(res[i][22]);
                            model.setAst_Name(res[i][23]);
                            model.setRsn_Name(res[i][24]);
                        }
                        model.setCus_ID(res[i][6]);
                        model.setCus_Code(res[i][7]);
                        model.setRot_ID(res[i][9]);
                        model.setRot_Code(res[i][10]);
                        model.setAst_ID(res[i][12]);
                        model.setAst_Code(res[i][13]);
                        model.setCreatedDate(res[i][15]);
                        model.setRsn_ID(res[i][16]);
                        model.setRsn_Type(res[i][18]);
                        model.setStatus(res[i][19]);


                        credList.add(model);
                    }
                    assetRemovingAdapter.notifyDataSetChanged();
                    tvRequestCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetAssetRemoveRequestAHTag) {
            progressBar.dismiss();
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAssetAddRequestAHTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

}



